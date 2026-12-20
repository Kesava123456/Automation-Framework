pipeline {
    agent { label 'ui-tests' }
    options {
        timeout(time: 20, unit: 'MINUTES')
        buildDiscarder(logRotator(numToKeepStr: '15'))
        skipDefaultCheckout(true)
    }
    parameters {
        choice(name: 'SUITE', choices: ['regression', 'smoke', 'deployment', 'bank'], description: 'Bank uses QA Playground. Deployment uses BASE_URL.')
        choice(name: 'BROWSER', choices: ['chrome', 'edge'], description: 'Browser installed on the agent')
        string(name: 'BASE_URL', defaultValue: '', description: 'Trusted HTTP(S) test URL for deployment')
        string(name: 'EXPECTED_TITLE', defaultValue: '', description: 'Exact landing page title for deployment')
    }
    stages {
        stage('Checkout') {
            steps {
                deleteDir()
                checkout scm
            }
        }
        stage('Browser tests') {
            steps {
                script {
                    if (!(params.SUITE in ['smoke', 'regression', 'deployment', 'bank'])) {
                        error('Unknown test suite')
                    }
                    if (params.SUITE == 'deployment' && (!params.BASE_URL?.trim() || !params.EXPECTED_TITLE?.trim())) {
                        error('Deployment requires BASE_URL and EXPECTED_TITLE')
                    }
                    withEnv(["UI_BROWSER=${params.BROWSER}", "UI_BASE_URL=${params.BASE_URL}",
                             "UI_EXPECTED_TITLE=${params.EXPECTED_TITLE}", 'UI_HEADLESS=true']) {
                        def bindings = params.SUITE == 'bank' ? [usernamePassword(
                            credentialsId: 'qaplayground-bank', usernameVariable: 'BANK_USERNAME',
                            passwordVariable: 'BANK_PASSWORD')] : []
                        withCredentials(bindings) {
                            if (isUnix()) {
                                sh 'sh ./mvnw -B clean test -Dsuite="$SUITE"'
                            } else {
                                bat 'call mvnw.cmd -B clean test -Dsuite=%SUITE%'
                            }
                        }
                    }
                }
            }
            post {
                always {
                    archiveArtifacts artifacts: 'target/extent/**,target/surefire-reports/TEST-*.xml', allowEmptyArchive: true
                    junit testResults: 'target/surefire-reports/TEST-*.xml', allowEmptyResults: false
                }
            }
        }
    }
}
