#!/bin/bash

cd /home/local/idata2306-group8/idata2306-application-development || exit 1

git pull origin main

mvn clean package -DskipTests

pkill -f 'java.*StayFinder-1.0.0.jar'

nohup java -jar target/StayFinder-1.0.0.jar > backend.log 2>&1 &

echo "Backend updated and restarted."

