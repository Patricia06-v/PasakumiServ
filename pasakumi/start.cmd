@echo off
cd target
java -Dspring.profiles.active=h2 -jar pasakumi-0.0.1-SNAPSHOT.jar
pause
