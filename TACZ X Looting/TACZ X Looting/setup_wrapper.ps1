$ErrorActionPreference = "Stop"

# Create directories
New-Item -ItemType Directory -Force -Path "gradle/wrapper" | Out-Null

# Define URLs
$wrapperJarUrl = "https://raw.githubusercontent.com/gradle/gradle/v8.5.0/gradle/wrapper/gradle-wrapper.jar"
$wrapperPropsUrl = "https://raw.githubusercontent.com/gradle/gradle/v8.5.0/gradle/wrapper/gradle-wrapper.properties"
$gradlewUrl = "https://raw.githubusercontent.com/gradle/gradle/v8.5.0/gradlew"
$gradlewBatUrl = "https://raw.githubusercontent.com/gradle/gradle/v8.5.0/gradlew.bat"

# Download files
Write-Host "Downloading gradle-wrapper.jar..."
Invoke-WebRequest -Uri $wrapperJarUrl -OutFile "gradle/wrapper/gradle-wrapper.jar"

Write-Host "Downloading gradle-wrapper.properties..."
Invoke-WebRequest -Uri $wrapperPropsUrl -OutFile "gradle/wrapper/gradle-wrapper.properties"

Write-Host "Downloading gradlew..."
Invoke-WebRequest -Uri $gradlewUrl -OutFile "gradlew"

Write-Host "Downloading gradlew.bat..."
Invoke-WebRequest -Uri $gradlewBatUrl -OutFile "gradlew.bat"

Write-Host "Done downloading wrapper files."

# Update properties to a specific version if needed
# content of downloaded properties might point to a distribution
$propsPath = "gradle/wrapper/gradle-wrapper.properties"
$content = Get-Content $propsPath
# Ensure we use a binary distribution that works
# $content = $content -replace "distributionUrl=.*", "distributionUrl=https\://services.gradle.org/distributions/gradle-8.5-bin.zip"
# Set-Content -Path $propsPath -Value $content

Write-Host "Gradle wrapper setup complete."
