pipeline {
    agent { label 'ui-tests' }
    triggers { pollSCM('H/15 * * * *') }
    options {
        timeout(time: 20, unit: 'MINUTES')
        buildDiscarder(logRotator(numToKeepStr: '15'))
        skipDefaultCheckout(true)
        disableConcurrentBuilds()
    }
    parameters {
        choice(name: 'SUITE', choices: ['all', 'regression', 'smoke', 'deployment', 'bank'], description: 'All runs every case against QA and local fixtures. Deployment requires a URL and title.')
        booleanParam(name: 'USE_BANK_CREDENTIALS', defaultValue: false, description: 'Use the Jenkins credential instead of the public demo row')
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
                    if (!(params.SUITE in ['all', 'smoke', 'regression', 'deployment', 'bank'])) {
                        error('Unknown test suite')
                    }
                    if (params.SUITE == 'deployment' && (!params.BASE_URL?.trim() || !params.EXPECTED_TITLE?.trim())) {
                        error('Deployment requires BASE_URL and EXPECTED_TITLE')
                    }
                    def settings = ["UI_BROWSER=${params.BROWSER}", 'UI_HEADLESS=true',
                                    "GROUPS_TO_RUN=${params.SUITE == 'all' ? '.*' : params.SUITE}",
                                    "UI_ENV=${params.SUITE == 'all' ? 'qa' : 'local'}"]
                    if (params.SUITE == 'deployment') {
                        settings.add("UI_BASE_URL=${params.BASE_URL}")
                        settings.add("UI_EXPECTED_TITLE=${params.EXPECTED_TITLE}")
                    }
                    withEnv(settings) {
                        def bindings = params.USE_BANK_CREDENTIALS && (params.SUITE in ['bank', 'all']) ? [usernamePassword(
                            credentialsId: 'qaplayground-bank', usernameVariable: 'BANK_USERNAME',
                            passwordVariable: 'BANK_PASSWORD')] : []
                        withCredentials(bindings) {
                            if (isUnix()) {
                                sh 'sh ./mvnw -B clean test -Dsuite="$GROUPS_TO_RUN"'
                            } else {
                                bat 'call mvnw.cmd -B clean test "-Dsuite=%GROUPS_TO_RUN%"'
                            }
                        }
                    }
                }
            }
            post {
                always {
                    archiveArtifacts artifacts: 'target/extent/**,target/surefire-reports/TEST-*.xml,target/logs/tests.jsonl', allowEmptyArchive: true
                    junit testResults: 'target/surefire-reports/TEST-*.xml', allowEmptyResults: false
                }
            }
        }
    }
}
