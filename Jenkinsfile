#!/usr/bin/env groovy

pipeline {
    agent any
    stages {
//        stage('Run kotlin:kapt') {
//            steps {
//                sh './mvnw kotlin:kapt'
//            }
//        }
        stage('stop docker-compose for test if it still running'){
            steps {
                sh 'docker-compose -f docker-compose-test.yml down'
            }
        }
        stage('boot build image') {
            steps {
                sh 'docker-compose -f docker-compose-test.yml up -d'
                sh './mvnw clean kotlin:kapt kotlin:compile install'
                sh 'docker-compose -f docker-compose-test.yml down'
            }
        }
        stage('docker push images to registries') {
            steps {
                sh 'docker-compose -f docker-compose.yml build'
                sh 'docker-compose push'
            }
        }
        stage('docker stack deploy') {
            steps {
                sh 'env profile=ci docker stack deploy --compose-file docker-swarm.yml smart-sokhtmon'
            }
        }
    }
}
