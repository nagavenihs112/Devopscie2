
pipeline {
    agent any

    tools {
        jdk 'JDK 21'
        maven 'Maven-3.10.2'
    }

    stages {

        stage('Checkout GitHub') {
            steps {
                echo 'Checking out source code from GitHub'
                checkout scm
            }
        }

        stage('Build and Test') {
            steps {
                echo 'Building Maven project and running JUnit tests'
                bat 'mvn clean verify'
            }
            post {
                always {
                    junit 'target/surefire-reports/*.xml'
                }
            }
        }

        stage('SonarQube Analysis') {
            steps {
                echo 'Running SonarQube analysis'
                withSonarQubeEnv('SonarQube-Local') {
                    bat 'mvn sonar:sonar -Dsonar.projectKey=Devopscie2 -Dsonar.projectName=Devopscie2'
                }
            }
        }
    }

    post {
        success {
            echo 'SUCCESS: Build, tests and SonarQube analysis completed!'
        }
        failure {
            echo 'FAILED: Check the Jenkins Console Output.'
        }
        always {
            echo 'Pipeline execution completed.'
        }
    }
}
