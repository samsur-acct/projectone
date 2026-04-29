package com.project.tests.report;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.project.framework.report.RunManager;

import java.io.File;

public class ReportManager {

    public static ExtentReports getInstance() {

        String reportPath = RunManager.getReportPath();

        // create run folder
        File dir = new File(RunManager.getRunFolder());
        if (!dir.exists()) {
            dir.mkdirs();
        }

        ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);

        spark.config().setReportName("Automation Test Report");
        spark.config().setDocumentTitle("Execution Results");

        ExtentReports extent = new ExtentReports();
        extent.attachReporter(spark);

        return extent;
    }
}