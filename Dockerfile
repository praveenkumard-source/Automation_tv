# Base image with OpenJDK 21
FROM eclipse-temurin:21-jdk-jammy

# Install system dependencies & Node.js 20
RUN apt-get update && apt-get install -y \
    curl \
    gnupg \
    && curl -fsSL https://deb.nodesource.com/setup_20.x | bash - \
    && apt-get install -y \
    maven \
    unzip \
    nodejs \
    && rm -rf /var/lib/apt/lists/*


# Set up work directory
WORKDIR /app

# Copy project files
COPY . .

# Install web-trigger dependencies
WORKDIR /app/web-trigger
RUN npm install

# Go back to root
WORKDIR /app

# Expose web-trigger port
EXPOSE 4000

# Create input/output directories for volume mounts
RUN mkdir -p /app/input /app/output

# Entrypoint: Start the web-trigger server
CMD ["node", "web-trigger/server.js"]
