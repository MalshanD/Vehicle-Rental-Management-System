pipeline {
    agent any

    environment {
        DOCKER_IMAGE = 'adomicarts/vehicle-rental-system'
        DOCKER_CREDENTIALS_ID = 'samin-docker'
    }

    stages {
        stage('SCM Checkout') {
            steps {
                retry(3) {
                    git branch: 'main', url: 'https://github.com/Janendra De silva/Vehicle-Rental-Management-System.git'
                }
            }
        }

        stage('Build Maven Project') {
            steps {
                // Skip tests to speed up build, remove -DskipTests if you want to run them
                bat 'mvn clean package -DskipTests'
            }
        }

        stage('Build Docker Image') {
            steps {
                bat "docker build -t ${DOCKER_IMAGE}:%BUILD_NUMBER% ."
            }
        }

        stage('Login to Docker Hub') {
            steps {
                withCredentials([string(credentialsId: DOCKER_CREDENTIALS_ID, variable: 'DOCKER_PASSWORD')]) {
                    script {
                        // Assuming the username is part of the image name or fixed
                        bat "docker login -u adomicarts -p %DOCKER_PASSWORD%"
                    }
                }
            }
        }

        stage('Push Image') {
            steps {
                bat "docker push ${DOCKER_IMAGE}:%BUILD_NUMBER%"
            }
        }
    }

    post {
        always {
            bat 'docker logout'
        }
        success {
            echo 'Pipeline completed successfully!'
        }
        failure {
            echo 'Pipeline failed!'
        }
    }
}
