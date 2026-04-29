package com.project.framework.report;

import java.text.SimpleDateFormat;
import java.util.Date;

public class RunManager {

    private static final String runId = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss")
            .format(new Date());

    public static String getRunFolder() {
        return "target/reports/run-" + runId;
    }

    public static String getScreenshotFolder() {
        return getRunFolder() + "/screenshots";
    }

    public static String getReportPath() {
        return getRunFolder() + "/report.html";
    }
}