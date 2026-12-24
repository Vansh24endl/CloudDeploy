pipeline {
  agent any
  environment { IMAGE_NAME = 'clouddeploy-api' }
  stages {
    stage('Checkout') { steps { checkout scm } }
    stage('Build and Test') {
      steps { dir('app') { sh 'mvn clean verify' } }
    }
    stage('Build Docker Image') {
      steps { sh 'docker build -t ${IMAGE_NAME}:${BUILD_NUMBER} ./app' }
    }
    stage('Smoke Test') {
      steps {
        sh '''
          docker rm -f clouddeploy-test || true
          docker run -d --name clouddeploy-test -p 18080:8080 ${IMAGE_NAME}:${BUILD_NUMBER}
          for i in $(seq 1 20); do
            if curl -fsS http://localhost:18080/health; then break; fi
            sleep 3
          done
          curl -fsS http://localhost:18080/health
          docker rm -f clouddeploy-test
        '''
      }
    }
  }
  post { always { sh 'docker image prune -f || true' } }
}
