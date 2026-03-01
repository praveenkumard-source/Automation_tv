# End-to-End Setup Guide: Cloud Run & Remote Appium Architecture

This document provides a complete, generalized setup guide to deploy a Java Automation Framework to Google Cloud Run and execute it against a physical Android TV or Fire TV using a local Appium proxy. These instructions are designed to work on Mac, Windows, and Linux.

## Phase 1: Local Machine Prerequisites & Appium Setup

You need to set up your local machine (a laptop or desktop connected to the same Wi-Fi as your TV) to act as the "bridge" between Google Cloud and your physical TV.

### 1. Install Node.js & Appium
Ensure you have [Node.js](https://nodejs.org/) installed, then install Appium globally via your terminal/command prompt:
```bash
npm install -g appium
appium driver install uiautomator2
```

### 2. Install Cloudflare Tunnel (cloudflared)
You need a secure tunnel to expose your local Appium server to the cloud. Install `cloudflared` for your operating system by following the official [Cloudflare Downloads Page](https://developers.cloudflare.com/cloudflare-one/connections/connect-networks/downloads/).
*(Examples: `brew install cloudflared` on Mac, `choco install cloudflared` on Windows, or via `apt-get` on Debian/Ubuntu).*

### 3. Install Android SDK Platform-Tools
Appium needs `adb` (Android Debug Bridge) to communicate with the TV.
- If you have Android Studio installed, the SDK is already on your machine. Ensure your `ANDROID_HOME` or `ANDROID_SDK_ROOT` environment variables are properly exported in your `.bashrc`, `.zshrc`, or Windows System Properties.
- If not, download the standalone [SDK Platform-Tools](https://developer.android.com/studio/releases/platform-tools), extract it, and add the folder path to your system's `PATH` variable.

---

## Phase 2: Connecting to Your Physical TV

Your local machine needs to establish a local connection to the physical TV via Wi-Fi.

### 1. Enable TV Debugging
- On your **Android TV** or **Fire TV**, open the device **Settings** > **Developer Options**. *(If Developer Options is hidden, go to Settings > About, and click "Build Number" or the device name 7 times).*
- Enable **Network Debugging** (or ADB Debugging).
- Find and write down the TV's IP address by checking your Network/Wi-Fi connection settings (e.g., `192.168.1.55`).

### 2. Connect via ADB
On your computer (connected to the exact same Wi-Fi as the TV), open a terminal and run:
```bash
adb connect <TV_IP_ADDRESS>:5555
```
*(Example: `adb connect 192.168.1.55:5555`).*

> [!IMPORTANT]
> **Check your TV Screen!** The very first time you connect, your TV will show a prompt asking: **"Allow USB Debugging?"**. Use your TV remote, check the box that says **"Always allow from this computer"**, and click **OK**.
> Then, run the `adb connect` command one more time to ensure it says `connected to <IP>:5555`.

---

## Phase 3: Start the Appium Tunnel

Now start the Appium server and expose it securely to the internet.

### 1. Start Appium
In a new terminal window, start the server:
```bash
appium --allow-insecure adb_shell
```
*(Leave this terminal window open and running).*

### 2. Start Cloudflare Tunnel
In another new terminal window, securely expose the Appium port (4723):
```bash
cloudflared tunnel --url http://127.0.0.1:4723
```
Copy the generated Cloudflare URL (e.g., `https://random-words.trycloudflare.com`). **Leave this terminal running.**

---

## Phase 4: Google Cloud Run Deployment

Bundle your automation repository into a Docker container and deploy it to Google Cloud. 

Variables to replace in the commands below:
- `<PROJECT_ID>`: Your Google Cloud Project ID.
- `<REGION>`: The region you deploy to (e.g., `us-central1` or `asia-south1`).
- `<REPO_NAME>`: The name of your Google Artifact Registry repository.

### 1. Authenticate with Google Cloud
Ensure you have the [Google Cloud CLI (`gcloud`)](https://cloud.google.com/sdk/docs/install) installed. Log in and configure Docker:
```bash
gcloud auth login
gcloud config set project <PROJECT_ID>

# Authenticate Docker specifically for your chosen GCP region
gcloud auth configure-docker <REGION>-docker.pkg.dev
```

*(Optional: If you haven't created your docker repository yet, create it now)*
```bash
gcloud artifacts repositories create <REPO_NAME> --repository-format=docker --location=<REGION>
```

### 2. Build and Push the Docker Container
Open a terminal in the root directory of your Java automation project (where your `Dockerfile` is located):
```bash
# Build the image targeting Cloud Run's native architecture (linux/amd64)
docker build --platform linux/amd64 -t <REGION>-docker.pkg.dev/<PROJECT_ID>/<REPO_NAME>/automation-tv:latest .

# Push the built image to Artifact Registry
docker push <REGION>-docker.pkg.dev/<PROJECT_ID>/<REPO_NAME>/automation-tv:latest
```

### 3. Deploy to Cloud Run
Deploy the container to Cloud Run as a web service:
```bash
gcloud run deploy automation-tv \
  --image <REGION>-docker.pkg.dev/<PROJECT_ID>/<REPO_NAME>/automation-tv:latest \
  --platform managed \
  --region <REGION> \
  --allow-unauthenticated \
  --memory 2Gi \
  --timeout=3600
```
This generates your live Cloud Run Backend URL (e.g., `https://automation-tv-...run.app`). Ensure your React frontend's `.env` configuration (`VITE_AUTOMATION_URL`) matches this cloud URL.

---

## Phase 5: Execute the Test from Frontend

Everything is wired up. Use the web application's front end to trigger the remote action.

### 1. Start the React Frontend
Navigate to the frontend project folder in a terminal and start the server:
```bash
npm install
npm run dev
```

### 2. Configure Global Variables
Open your browser to the web app (`localhost:5173`) and go to the **Global Variables** tab:
- **`ANDROID_TV_UDID`**: Enter your physical TV's IP Address AND Port *(e.g., `192.168.1.55:5555` — The exact IP you connected to via ADB in Phase 2)*.
- **`APPIUM_URL`**: Enter the Cloudflare URL *(e.g., `https://random-words.trycloudflare.com` — Generated in Phase 3)*.
- **`APK_PATH`**: Enter the absolute path to the `.apk` file located on your local machine *(e.g., `C:\Users\John\Downloads\app.apk` on Windows, or `/Users/Jane/Desktop/app.apk` on Mac/Linux)*.

### 3. Run Automation
Click the **Run Automation** button! 

**Execution Flow Under the Hood:**
1. The React frontend sends the provided variables via an API request to the Google Cloud Run server.
2. The Cloud Run container spins up its internal Java tests.
3. The Java driver reaches out to the secure Cloudflare tunnel URL, forwarding all commands.
4. The Appium server running locally on your computer receives those commands.
5. Appium securely streams the local `.apk` file direct to the device, then natively pushes the WebDriver gestures over Wi-Fi directly to your physical television.
