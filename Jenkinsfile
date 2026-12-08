pipeline {
    agent any

    stages {
        stage('Checkout') {
            steps {
                git branch: 'main', url: 'https://github.com/<your-username>/selenium-framework.git'
            }
        }
        stage('Run Selenium Tests') {
            steps {
                bat 'mvn clean test -Denv=qa -Dbrowser=chrome -Dheadless=true'
            }
        }
    }

    post {
        always {
            junit allowEmptyResults: true, testResults: 'target/surefire-reports/*.xml'
            archiveArtifacts artifacts: 'target/ExtentReport.html, target/logs/**, target/surefire-reports/**', allowEmptyArchive: true
        }
    }
}