#!/usr/bin/env groovy

pipeline {
    agent any
    stages {
        stage('docker push images to registries') {
            steps {
                sh 'docker-compose up -d'
            }
        }
    }
}
