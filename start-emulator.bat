@echo off
REM Script to start the Delivery Carrier Emulator Service

echo Starting Delivery Carrier Emulator Service...
echo Service will run on port 8888

REM Navigate to the emulation directory
cd /d "%~dp0"

REM Start the service using Maven
mvn spring-boot:run

pause