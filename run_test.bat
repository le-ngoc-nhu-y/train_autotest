@echo off
set JAVA_HOME=d:\trainningtest\jdk21\jdk-21.0.8
set Path=d:\trainningtest\apache-maven-3.9.6\bin;%Path%
cd /d d:\trainningtest\AutomationTest
mvn test -Dtest=AmadeusAPITest
pause
