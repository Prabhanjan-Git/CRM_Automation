package report;

import java.text.SimpleDateFormat;
import java.util.Date;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import utils.ConfigReader;

public class ExtentManager {

   public static void setExtentProp() {
	   String env = ConfigReader.getEnvironment();
	    String browser = ConfigReader.get("browser");
	    String mode = ConfigReader.get("mode");
	    String url = ConfigReader.get("url");
	    
	    
	 // ✅ Generate timestamp
	 		String timestamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm").format(new Date());


	    
		// ✅ Set dynamic report name
		System.setProperty(
				"extent.reporter.spark.out", 
				"target/extent-report/extentReport_" + timestamp + ".html"
				);
		
		
	    System.setProperty("systeminfo.Environment", env);
	    System.setProperty("systeminfo.Browser", browser);
	    System.setProperty("systeminfo.ExecutionMode", mode);
	    System.setProperty("systeminfo.ApplicationURL", url);
   }
}
