
pipeline {
    agent any

    stages {

        stage('Checkout') {
            steps {
                git branch: 'main',
                    url: 'https://github.com/vvce24cseaiml0190-prog/StudentGradeCalculator.git'
            }
        }

        stage('Build') {
            steps {
                bat '"C:\\maven\\apache-maven-3.10.3\\bin\\mvn.cmd" clean compile'
            }
        }

        stage('Test') {
            steps {
                bat '"C:\\maven\\apache-maven-3.10.3\\bin\\mvn.cmd" test'
            }
        }

        stage('SonarQube Analysis') {
            steps {
                withSonarQubeEnv('SonarQube-Local') {
                    bat '"C:\\maven\\apache-maven-3.10.3\\bin\\mvn.cmd" org.sonarsource.scanner.maven:sonar-maven-plugin:5.2.0.4988:sonar -Dsonar.projectKey=StudentGradeCalculator'
                }
            }
        }
    }
}



