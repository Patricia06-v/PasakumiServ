@echo off
set JAVA_HOME=C:\Program Files\Eclipse Adoptium\jdk-21.0.9.10-hotspot
set PATH=%JAVA_HOME%\bin;%PATH%
echo Starting application with Java 21...
java -version
echo.
mvnw.cmd spring-boot:run
pause
