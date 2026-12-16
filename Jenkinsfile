pipeline {
    agent any

    stages {
        stage('Checkout') {
            steps {
                echo 'Source code checked out from GitHub'
            }
        }

        stage('Build') {
            steps {
                echo 'Building Spring Boot application'
            }
        }

        stage('Test') {
            steps {
                echo 'Running unit tests'
            }
        }
    }
}