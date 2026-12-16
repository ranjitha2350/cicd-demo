pipeline {
    agent any

    tools {
        maven 'Maven-3.9'
    }

    stages {
        stage('Checkout') {
            steps {
                echo 'Source code checked out from GitHub'
            }
        }

        stage('Build') {
            steps {
                sh 'mvn -version'
                sh 'mvn clean package'
            }
        }

        stage('Test') {
            steps {
                echo 'Build and tests completed'
            }
        }

        stage('Docker Build') {
            steps {
                sh 'docker build -t cicd-demo:${BUILD_NUMBER} .'
            }
        }
    }
}