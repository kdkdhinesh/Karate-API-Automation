package Utils;


import com.intuit.karate.Results;

import com.intuit.karate.Runner;

import java.io.File;

import java.util.ArrayList;

import java.util.Arrays;

import java.util.Collection;

import java.util.List;

import net.masterthought.cucumber.Configuration;

import net.masterthought.cucumber.ReportBuilder;

import org.apache.commons.io.FileUtils;

import static org.junit.Assert.*;

import org.junit.Test;

public class TestRunner{
	
	static {
		
		System.setProperty("karate.env", "QA");  //---- Use for QA env
//		System.setProperty("karate.env", "UAT");  //---- Use for UAT env
	}

@Test

public void testParallel() {

		List<String> tags = Arrays.asList("@get,@post,@put,@delete");
		
		List<String> features = Arrays.asList("classpath:Features");

		String karateOutputPath = "target/surefire-reports";
		
	    // Run Karate
		Results results = Runner.path(features)

				.tags(tags)

				.outputCucumberJson(true)

				.reportDir(karateOutputPath).parallel(5);
		
		// Generate new report
		TestRunner.generateReport(karateOutputPath);

		assertTrue(results.getErrorMessages(), results.getFailCount() == 0);
}

public static void generateReport(String karateOutputPath) { 

		Collection <File> jsonFiles = FileUtils.listFiles(new File(karateOutputPath), new String[] {"json"},true);

		List<String> jsonPaths = new ArrayList(jsonFiles.size());

		jsonFiles.forEach( file -> jsonPaths.add(file.getAbsolutePath()));

		Configuration config = new Configuration (new File( "target"), "My API Project");
		
		ReportBuilder reportBuilder = new ReportBuilder(jsonPaths, config);

		reportBuilder.generateReports();

}
}
