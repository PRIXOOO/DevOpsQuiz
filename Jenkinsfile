pipeline {
    agent any

    options {
        skipDefaultCheckout()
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
    }

    post {
        success {
            echo 'Build réussi. DevOpsQuiz a été compilé et le contrôle de démarrage a réussi.'
        }

        failure {
            echo 'Build échoué. Consultez le journal du pipeline pour identifier l’étape en erreur.'
        }
    }
}
