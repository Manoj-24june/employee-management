pipeline {
    agent any

    stages {
        stage('Checkout') {
            steps {
                git branch: 'master',
                    url: 'https://github.com/Manoj-24june/employee-management.git'
            }
        }

        stage('Build') {
            steps {
                sh 'mvn clean compile'
            }
        }

        stage('Test') {
            steps {
                sh 'mvn test'
            }
        }

        stage('Package') {
            steps {
                sh 'mvn package -DskipTests'
            }
        }
    }

    post {
        success {
            echo 'Build and tests completed successfully!'
            archiveArtifacts artifacts: 'target/*.jar',
                             fingerprint: true
        }
        failure {
            echo 'Pipeline failed. Check the console output.'
        }
    }
}