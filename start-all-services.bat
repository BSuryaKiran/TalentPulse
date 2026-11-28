@echo off
title TalentPulse - Starting Microservices Architecture
echo ===================================================================
echo               TALENTPULSE - MICROSERVICES LAUNCHER
echo ===================================================================

set JAVA_HOME=C:\Program Files\Java\jdk-21
set PATH=%JAVA_HOME%\bin;%PATH%

echo [1/5] Launching Eureka Discovery Server (Port 8761)...
start "TalentPulse - Eureka Server [8761]" cmd /k "cd /d %~dp0backend\eureka-server && set JAVA_HOME=C:\Program Files\Java\jdk-21 && .\mvnw.cmd spring-boot:run"

echo Waiting 12 seconds for Eureka Server to initialize...
ping 127.0.0.1 -n 12 >nul

echo [2/5] Launching API Gateway (Port 8080)...
start "TalentPulse - API Gateway [8080]" cmd /k "cd /d %~dp0backend\api-gateway && set JAVA_HOME=C:\Program Files\Java\jdk-21 && .\mvnw.cmd spring-boot:run"

echo Waiting 6 seconds...
ping 127.0.0.1 -n 6 >nul

echo [3/5] Launching Auth Service (Port 8081)...
start "TalentPulse - Auth Service [8081]" cmd /k "cd /d %~dp0backend\auth-service && set JAVA_HOME=C:\Program Files\Java\jdk-21 && .\mvnw.cmd spring-boot:run"

echo [4/5] Launching Job Service (Port 8083)...
start "TalentPulse - Job Service [8083]" cmd /k "cd /d %~dp0backend\job-service && set JAVA_HOME=C:\Program Files\Java\jdk-21 && .\mvnw.cmd spring-boot:run"

echo [5/5] Launching Application Service (Port 8084)...
start "TalentPulse - Application Service [8084]" cmd /k "cd /d %~dp0backend\application-service && set JAVA_HOME=C:\Program Files\Java\jdk-21 && .\mvnw.cmd spring-boot:run"

echo ===================================================================
echo All 5 microservices have been launched in separate terminal windows!
echo.
echo - Eureka Dashboard:  http://localhost:8761
echo - API Gateway:       http://localhost:8080
echo - Frontend Website:  http://localhost:5173
echo ===================================================================
