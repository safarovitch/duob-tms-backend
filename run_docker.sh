#!/bin/sh
cd /root/duobtms

# Start PostgreSQL container
echo "Starting PostgreSQL container..."
/usr/bin/docker run -d --name duobtms_postgres \
    -e POSTGRES_DB=duobtms \
    -e POSTGRES_USER=duobuser \
    -e POSTGRES_PASSWORD=duobpass \
    -p 5432:5432 \
    postgres:14

# Wait for PostgreSQL to start
echo "Waiting for PostgreSQL to start..."
sleep 15

# Start the application
echo "Starting duobtms application..."
/usr/bin/java -jar target/duob-tms-0.0.1-SNAPSHOT.jar
