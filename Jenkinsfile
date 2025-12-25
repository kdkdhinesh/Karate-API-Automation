pipeline {
    agent any
    
    environment {
        // Ensure 'gitlab-auth' exists in Jenkins Credentials
        GITLAB_CREDS = credentials('gitlab-auth')
        ENV = "QA"
    }

    stages {
        stage('Setup and Build') {
            steps {

                script {
                    def karateTags = "@get,@post,@put,@delete"
                    
                    // Use 'bat' for Windows, 'sh' for Linux/Mac
                    // Since you are on Windows, I used 'bat' here.
                    bat """
                        mvn clean test ^
                        -Dkarate.env=${ENV} ^
                        -Dkarate.options="--tags ${karateTags}" ^
                        -DargLine="-Dkarate.env=${ENV}"
                    """
                }
            }
        }
    }

    post {
        always {
            echo "Archiving Karate Reports..."
            junit '**/target/surefire-reports/*.xml'
            archiveArtifacts artifacts: '**/target/karate-reports/**'
        }
    }
}