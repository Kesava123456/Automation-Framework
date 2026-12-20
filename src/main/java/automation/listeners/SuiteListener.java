package automation.listeners;

import automation.reports.Report;
import org.testng.IConfigurationListener;
import org.testng.IExecutionListener;
import org.testng.ITestResult;

public final class SuiteListener implements IExecutionListener, IConfigurationListener {
    @Override public void onExecutionStart() { Report.start(); }
    @Override public void onConfigurationFailure(ITestResult result) { Report.configurationFailure(result); }
    @Override public void onExecutionFinish() { Report.finish(); }
}
