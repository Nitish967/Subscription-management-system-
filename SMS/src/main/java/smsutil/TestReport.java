package smsutil;

import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class TestReport {

    public static ExtentReports extent;
    public static ExtentTest test;

    public static void initReport() {
        ExtentSparkReporter spark =
                new ExtentSparkReporter("test-output/SMS_Login_Report.html");

        extent = new ExtentReports();
        extent.attachReporter(spark);
    }

    public static void flushReport() {
        extent.flush();
    }
}
