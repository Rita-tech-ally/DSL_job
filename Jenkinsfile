
pipeline {
    agent any

    stages {
        stage('Linux Information') {
            steps {
                echo 'Linux Job Started'
                sh '''
                    whoami
                    hostname
                    date
                '''
            }
        }

        stage('Git Information') {
            steps {
                echo 'Git Job Started'
                sh '''
                    git --version
                    pwd
                '''
            }
        }

        stage('System Information') {
            steps {
                echo 'System Information'
                sh '''
                    uname -a
                    df -h
                    free -m
                '''
            }
        }
    }

    post {
        success {
            echo 'Pipeline executed successfully!'
        }
        failure {
            echo 'Pipeline execution failed!'
        }
    }
}
