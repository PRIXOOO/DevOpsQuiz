pipeline {
    agent any

    options {
        skipDefaultCheckout()
        disableConcurrentBuilds()
    }

    triggers {
        pollSCM('H/2 * * * *')
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build & Check') {
            steps {
                sh './build.sh'
            }
        }

        stage('Test') {
            steps {
                sh './test.sh'
            }
        }

        stage('Deploy') {
            steps {
                sh '''
                    set -eu
                    commit="$(git rev-parse HEAD)"
                    candidate="devopsquiz:$commit"
                    docker build --tag "$candidate" .
                    docker volume create devopsquiz-scores
                    docker run --rm --volume devopsquiz-scores:/app/data "$candidate" --check
                    docker tag "$candidate" devopsquiz:latest
                '''
            }
        }
    }

    post {
        success {
            echo 'Pipeline réussi. L’image validée est disponible sous devopsquiz:latest.'
        }

        failure {
            echo 'Build échoué. Consultez le journal du pipeline pour identifier l’étape en erreur.'
        }
    }
}
