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

	    post{
        always{
            echo "Generating Reports"
            cucumber jsonReportDirectory: "target",
                    fileIncludePattern: "surefire-reports/*.json",
                    sortingMethod: 'ALPHABETICAL'

            allure([
                    includeProperties: false,
                    jdk              : '',
                    properties       : [],
                    reportBuildPolicy: 'ALWAYS',
                    results          : [
                            [path: 'target/surefire-reports']
                    ]
            ])
		
        }
    }
}