pipeline {
    agent {
        label 'build-pod-au-dlm-preingestion-dev' 
    }
    
    environment {
        // Use the credentials ID you created earlier
        GITLAB_CREDS = credentials('gitlab-auth')
        ENV = "QA"
    }

    stages {
        stage('Setup and Build') {
            steps {
                container('mvnjdk17') {
                    script {
                        // The comma between tags acts as an "OR" operator
                        // This will run any scenario marked with @get OR @post OR @put OR @delete
                        def karateTags = "@get,@post,@put,@delete"
                        
                        sh """
                            mvn clean test \
                            -Dkarate.env=${ENV} \
                            -Dkarate.options="--tags ${karateTags}" \
                            -DargLine="-Dkarate.env=${ENV}"
                        """
                    }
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