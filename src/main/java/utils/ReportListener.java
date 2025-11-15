package utils;

	import org.testng.ITestListener;
	import org.testng.ITestResult;

	public class ReportListener implements ITestListener {

	    @Override
	    public void onTestSuccess(ITestResult result) {
	        ReportUtil.info(result.getName() + " PASSED");
	    }

	    @Override
	    public void onTestFailure(ITestResult result) {
	        ReportUtil.error(result.getName() + " FAILED");
	    }

	    @Override
	    public void onTestSkipped(ITestResult result) {
	        ReportUtil.warn(result.getName() + " SKIPPED");
	    }
	}
	
	
	
	
	
	
	
	
	
	
	
	
	

