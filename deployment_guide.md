# Deployment Guide for Android TV Automation

This guide explains how to host this automation project.

## ⚠️ Critical Constraint: Physical Device Access
**Cannot easily host this on a standard cloud server (Vercel, AWS Lambda, DigitalOcean Droplet) and control a physical Android TV in your home/office.**

-   **Reason**: Cloud servers are on the internet. Your Android TV is on your local WiFi. The server cannot "see" your TV's IP address (e.g., `192.168.1.x`).
-   **Exception**: If you use a VPN (like Tailscale) to connect the cloud server to your home network, it might work, but it is slow and complex.

---

## Recommended Deployment: "Local Server"

The best way to "host" this is effectively running it on a local computer (Mac Mini, PC, Laptop) that stays on in the same network as the TV.

1.  **Configure IP**:
    -   Open `src/test/java/com/framework/core/DriverManager.java`.
    -   Update `ANDROID_TV_UDID` to match your TV's actual IP address.

2.  **Run the Web Trigger**:
    ```bash
    cd web-trigger
    npm start
    ```

3.  **Access Remotely**:
    -   Use **Ngrok** to expose your local port 3000 to the internet.
    -   Command: `ngrok http 3000`
    -   You will get a public URL (e.g., `https://random-name.ngrok-free.app`).
    -   You can open this URL on your phone or laptop anywhere to trigger the automation on your TV at home.

---

## Docker Deployment & Distribution (Recommended)

This project is containerized for easy distribution. It works on any machine.

### Prerequisites (For the End User)
1.  **Docker Desktop** installed and running.
### Connecting to Local Emulator (Mac/Windows)
If running an Android Emulator on the same machine as Docker:
1.  **Use specific UDID:** Do NOT use `127.0.0.1` or `localhost`.
    *   **Mac/Windows:** Use `host.docker.internal:5555`
    *   **Linux:** Use host IP (e.g. `172.17.0.1:5555`)
2.  **Enable Remote Access (Emulator):**
    *   Ensure ADB is running and listening.
    *   Usually `host.docker.internal:5555` works out of the box on Docker Desktop.

### Quick Start (Run the Image)
Anyone can run this by mounting their own local folders.

1.  **Create Folders:**
    ```bash
    mkdir -p input output
    ```
    *Put your APK inside the `input` folder.*

2.  **Run Container:**
    
    *Mac/Linux:*
    ```bash
    docker run -d \
      -p 4000:4000 \
      --name android-automation \
      -v "$(pwd)/input:/app/input" \
      -v "$(pwd)/output:/app/output" \
      -v "$HOME/.android:/root/.android" \
      gray-media-automation:latest
    ```
    *(Note: `-v "$HOME/.android:/root/.android"` shares your computer's ADB keys so you don't get "Authentication Failed")*

    *Windows (PowerShell):*
    ```powershell
    docker run -d `
      -p 4000:4000 `
      --name android-automation `
      -v "${PWD}/input:/app/input" `
      -v "${PWD}/output:/app/output" `
      -v "$env:USERPROFILE\.android:/root/.android" `
      gray-media-automation:latest
    ```
    *Note: Replace `gray-media-automation:latest` with your Docker Hub image name if you pushed it.*

### 1. Build the Image (For Developer)
```bash
docker build -t gray-media-automation:latest .
```

### 2. Distribute the Image
**Option A: Push to Docker Hub (Easiest)**
```bash
docker login
docker tag gray-media-automation:latest yourusername/gray-media-automation:v1
docker push yourusername/gray-media-automation:v1
```
*Users can then just `docker pull yourusername/gray-media-automation:v1`.*

**Option B: Save as File (Offline)**
```bash
docker save -o gray-media-automation.tar gray-media-automation:latest
```
*Users can load it with `docker load -i gray-media-automation.tar`.*

### 3. Run the Container (Universal Method)
Anyone can run the automation by mounting their own local folders for input (APKs) and output (Screenshots).

**Mac / Linux:**
```bash
# Create folders if they don't exist
mkdir -p input output

docker run -d \
  --network host \
  --name android-automation \
  -v "$(pwd)/input:/app/input" \
  -v "$(pwd)/output:/app/output" \
  gray-media-automation:latest
```

**Windows (PowerShell):**
```powershell
md input, output

docker run -d `
  --network host `
  --name android-automation `
  -v "${PWD}\input:/app/input" `
  -v "${PWD}\output:/app/output" `
  gray-media-automation:latest
```

*Note: Put your APK inside the `input` folder. Results will appear in `output`.*

### 4. Trigger Automation
Once running, trigger the test by sending a POST request. You need to update the config to point to your specific APK filename.

**Step A: Configure (Point to your APK)**
```bash
curl -X POST http://localhost:4000/api/save-file \
  -H "Content-Type: application/json" \
  -d '{
    "filePath": "/app/src/test/resources/config.json",
    "content": "{\"APK_PATH\": \"/app/input/YOUR_APK_NAME.apk\", \"SS_CAPTURE_FOLDER\": \"/app/output\", \"PACKAGE_NAME\": \"com.quickplay.app.graymedia.kwtx\"}" 
  }'
```

**Step B: Run**
```bash
curl -X POST http://localhost:4000/api/run-tv-automation
```

*(Note: The Frontend UI handles this automatically. The curl command above is for manual/headless usage).*
