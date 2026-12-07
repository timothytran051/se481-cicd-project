pipeline {
    agent any

    tools {
        maven 'Maven'
    }

    environment {
        DOCKER_IMAGE = 'timothytran051/se481-task-manager'
    }

    triggers {
        pollSCM('H/2 * * * *')
    }

    stages {
        stage('Compile') {
            steps {
                sh 'mvn clean compile'
            }
        }

        stage('Test') {
            steps {
                sh 'mvn test'
            }
            post {
                always {
                    junit 'target/surefire-reports/*.xml'
                }
            }
        }

        stage('Package') {
            steps {
                sh 'mvn package -DskipTests'
                archiveArtifacts artifacts: 'target/task-manager-1.0.0.jar'
            }
        }

        stage('Build Docker Image') {
            steps {
                sh 'docker build -t $DOCKER_IMAGE:latest .'
            }
        }

        stage('Test Docker Container') {
            steps {
                sh 'docker run --rm $DOCKER_IMAGE:latest'
            }
        }

        stage('Push to Docker Hub') {
            steps {
                withCredentials([usernamePassword(
                    credentialsId: 'dockerhub-credentials',
                    usernameVariable: 'DOCKER_USERNAME',
                    passwordVariable: 'DOCKER_TOKEN'
                )]) {
                    sh '''
                        set +x
                        export DOCKER_CONFIG="$(mktemp -d)"
                        trap 'rm -rf "$DOCKER_CONFIG"' EXIT
                        echo "$DOCKER_TOKEN" | docker login -u "$DOCKER_USERNAME" --password-stdin
                        docker push "$DOCKER_IMAGE:latest"
                        docker logout
                    '''
                }
            }
        }
    }
    post {
        success {
            mail to: 'timothytran051@gmail.com',
                 subject: "BUILD SUCCESS: ${env.JOB_NAME} #${env.BUILD_NUMBER}",
                 body: """
                 The CI/CD pipeline completed successfully.

                 Project: ${env.JOB_NAME}
                 Build Number: ${env.BUILD_NUMBER}
                 Status: SUCCESS

                 The application was compiled, tested, packaged,
                 and published to Docker Hub.

                 Build URL: ${env.BUILD_URL}
                 """
        }

        failure {
            mail to: 'timothytran051@gmail.com',
                 subject: "BUILD FAILURE: ${env.JOB_NAME} #${env.BUILD_NUMBER}",
                 body: """
                 The CI/CD pipeline encountered a failure.

                 Project: ${env.JOB_NAME}
                 Build Number: ${env.BUILD_NUMBER}
                 Status: FAILURE

                 Check the Jenkins console output for details.

                 Build URL: ${env.BUILD_URL}
                 """
        }
    }
}