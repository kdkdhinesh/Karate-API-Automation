pipeline {
    agent any
    
    environment {
        GITLAB_CREDS = credentials('gitlab-auth')
        ENV = "QA"
    }

    stages {
        stage('Setup and Build') {
            steps {
                script {
                    def karateTags = "@get,@post,@put,@delete"
                    
                    // Added -Dmaven.test.failure.ignore=true to prevent build crash on failure
                    bat """
                        mvn clean test ^
                        -Dkarate.env=${ENV} ^
                        -Dkarate.options="--tags ${karateTags}" ^
                        -DargLine="-Dkarate.env=${ENV}" ^
                        -Dmaven.test.failure.ignore=true
                    """
                }
            }
        }
    }

    post {
        always {
            echo "Generating Cucumber and JUnit Reports..."
            
            // 1. Standard JUnit Report (visible in Test Result Trend)
            junit allowEmptyResults: true, testResults: '**/target/surefire-reports/*.xml'
            
            // 2. Visual Cucumber Report (requires Cucumber Reports plugin)
            cucumber buildStatus: 'UNSTABLE',
                     fileIncludePattern: '**/target/surefire-reports/*.json',
                     jsonReportDirectory: 'target',
                     sortingMethod: 'ALPHABETICAL'

            archiveArtifacts allowEmptyArchive: true, artifacts: '**/target/karate-reports/**'
        }
    }
}