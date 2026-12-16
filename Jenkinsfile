pipeline {
    agent any

    tools {
        maven 'Maven-3.9'
    }

    stages {
        stage('Checkout') {
            steps {
                echo 'Source code checked out from GitHub'
            }
        }

        stage('Build') {
            steps {
                sh 'mvn -version'
                sh 'mvn clean package'
            }
        }

        stage('Test') {
            steps {
                echo 'Build and tests completed'
            }
        }

        stage('Docker Build') {
            steps {
                sh 'docker build -t cicd-demo:${BUILD_NUMBER} .'
            }
        }


        stage('Docker Push') {
            steps {
                withCredentials([usernamePassword(
                credentialsId: 'dockerhub-credentials',
                usernameVariable: 'DOCKERHUB_USERNAME',
                passwordVariable: 'DOCKERHUB_TOKEN'
            )]) {
            sh '''
                set +x

                echo "$DOCKERHUB_TOKEN" | docker login \
                    -u "$DOCKERHUB_USERNAME" \
                    --password-stdin

                docker tag cicd-demo:${BUILD_NUMBER} \
                    "$DOCKERHUB_USERNAME/cicd-demo:${BUILD_NUMBER}"

                docker push "$DOCKERHUB_USERNAME/cicd-demo:${BUILD_NUMBER}"

                docker logout
            '''
            }
        }
        }



stage('Deploy to Kubernetes') {
    steps {
        withCredentials([
            string(
                credentialsId: 'k8s-deployer-token',
                variable: 'K8S_TOKEN'
            )
        ]) {
            sh '''
                set +x

                kubectl \
                  --server=https://host.docker.internal:14335 \
                  --certificate-authority=/tmp/ca.crt \
                  --tls-server-name=localhost \
                  --token="$K8S_TOKEN" \
                  set image deployment/cicd-demo \
                  cicd-demo=ranjitha1823/cicd-demo:${BUILD_NUMBER} \
                  -n cicd-demo

                kubectl \
                  --server=https://host.docker.internal:14335 \
                  --certificate-authority=/tmp/ca.crt \
                  --tls-server-name=localhost \
                  --token="$K8S_TOKEN" \
                  rollout status deployment/cicd-demo \
                  -n cicd-demo \
                  --timeout=120s
            '''
        }
    }
}

}
}