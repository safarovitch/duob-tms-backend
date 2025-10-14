#!/bin/bash
cd /root/duobtms

# Check if postgres container is running
if ! docker ps | grep -q duobtms_postgres; then
    echo "Starting PostgreSQL container..."
    docker run -d --name duobtms_postgres \
        -e POSTGRES_DB=duobtms \
        -e POSTGRES_USER=duobuser \
        -e POSTGRES_PASSWORD=duobpass \
        -p 5432:5432 \
        postgres:14
    sleep 10
fi

# Start the application
echo "Starting duobtms application..."
java -jar target/duob-tms-0.0.1-SNAPSHOT.jar
