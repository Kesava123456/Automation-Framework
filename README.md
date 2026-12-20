# Selenium UI automation

See the [framework structure and suite guide](docs/framework.md) for package locations, environments and TestNG XML runs.

## Run every case in Chrome on Windows

Double-click **Run-AllChrome.cmd** or run `.\Run-AllChrome.ps1` in PowerShell. Chrome opens one case at a time. Use `.\Run-AllChrome.ps1 -Headless` for a background run. With both BANK_USERNAME and BANK_PASSWORD unset, the bank test uses the public standard_user demo row on the QA Playground login page. Set both variables to override it. The launcher checks the QA Playground login page title for DEP-01 and runs all TestNG groups. Open `target/extent/index.html` for results and browser versions.

## Run locally

Use JDK 17 or newer and Chrome or Edge. The Maven Wrapper downloads Maven 3.9.11 on first use. Selenium Manager resolves the browser driver. Allow network access for initial downloads or provision caches on the agent.

From the repository root in PowerShell, run

```powershell
.\mvnw.cmd clean test
Start-Process .\target\extent\index.html
.\mvnw.cmd clean test -Dsuite=smoke -Dbrowser=edge -Dheadless=false
```

On Linux use `sh ./mvnw clean test`. Each clean run replaces the reports. Surefire produces JUnit XML under `target/surefire-reports`. Extent Spark embeds screenshots for failed browser tests. Limit access to reports since screenshots and error messages may contain application data.

| Suite | Target | Coverage |
| --- | --- | --- |
| regression (default) | Bundled tasks.html | Valid and blank task submissions |
| smoke | Bundled tasks.html | Valid submission |
| deployment | Configured URL | Exact browser title after navigation |
| bank | QA Playground SecureBank | Login, logout, accounts, transactions, profile and transfer form |

## Run the bank login test

Use the standard test account at https://qaplayground.com/bank/login. In PowerShell, enter the credentials at the prompt.

```powershell
$account = Get-Credential -Message 'QA Playground bank account'
try {
    $env:BANK_USERNAME = $account.UserName
    $env:BANK_PASSWORD = $account.GetNetworkCredential().Password
    .\mvnw.cmd clean test -Dsuite=bank
} finally {
    Remove-Item Env:BANK_USERNAME, Env:BANK_PASSWORD -ErrorAction SilentlyContinue
    Remove-Variable account
}
```

The bank group uses the site's standard demo account by default. To override it in Jenkins, add a username/password credential named `qaplayground-bank` in the trusted job folder and enable USE_BANK_CREDENTIALS. The bank group signs in only on the fixed QA Playground login page.

The local examples exercise the framework. The deployment check only verifies the landing page title. It cannot establish that sign-in or other workflows work.

## Check a deployment

Replace the sample URL and title with your test environment's values.

```powershell
$env:UI_BASE_URL = 'https://qa.example.com/'
$env:UI_EXPECTED_TITLE = 'Customer portal'
.\mvnw.cmd clean test -Dsuite=deployment
```

Java system properties override environment variables. Use `-Dbrowser=chrome` or `UI_BROWSER`, `-Dheadless=true` or `UI_HEADLESS`, and `-Dtimeout=15` or `UI_TIMEOUT`. The explicit wait is in seconds. Page loads get twice that duration. The deployment properties are `base_url` and `expected_title`. Use `-Dthreads=1` for serial debugging or leave the default of two workers.

## Add application tests

1. Record the case ID, preconditions, steps, expected results and group in Testcases.md. Use dedicated test accounts. Keep secrets in Jenkins Credentials or local environment variables.
2. Create page objects under `src/main/java/automation/pages` extending BasePage. Use stable IDs, explicit waits and business actions. Start at Settings.deploymentUrl() for configurable application pages.
3. Extend UiTest in a class ending in Test under the tests package. Construct page objects with driver() inside each test. Keep assertions in tests and isolate test data per invocation. UiTest opens and quits one browser per method.
4. Add critical post-deployment checks to the deployment group. When adopting the application for smoke and regression, replace the sample tests and supply the application URL in those jobs too. Include critical smoke tests in both groups explicitly.

## Jenkins

Push the repository to your team's Git host and create a Pipeline from SCM using Jenkinsfile. Configure a trusted Windows or Linux agent labeled `ui-tests` with Git, a JDK, and the selected browser. Install Pipeline, Git and JUnit plugins. Configure a repository webhook for CI. Restrict job parameters to trusted users and approved test hosts.

Run the job once to register parameters and 15-minute Git polling. Jenkins defaults to all eight tests in headless Chrome. It publishes JUnit results and archives Extent HTML, XML and `target/logs/tests.jsonl`. Each JSON line records a test start or finish with case ID, browser and thread. Completion events add status, duration in milliseconds and any exception type. Download the HTML artifact to view it. A missing XML report fails the publishing step.

Create a feature branch from main and open a pull request using the repository template. Build only trusted branches on local Jenkins. Include the build number and test counts in the review. Localhost links are accessible only on the Jenkins PC.

After a successful deployment, call the job from the upstream Jenkins pipeline with your job name and environment values.

```groovy
build job: 'ui-automation', wait: true, propagate: true, parameters: [
    string(name: 'SUITE', value: 'deployment'),
    string(name: 'BROWSER', value: 'chrome'),
    string(name: 'BASE_URL', value: env.QA_URL),
    string(name: 'EXPECTED_TITLE', value: env.QA_TITLE)
]
```

The upstream pipeline owns deployment. A failed downstream check propagates to the calling stage.
