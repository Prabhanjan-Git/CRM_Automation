package report;

import org.testng.annotations.AfterSuite;

import utils.LoggerUtils;

public class PdfReportSuiteListener {

    @AfterSuite(alwaysRun = true)
    public void generateManagementReport() {

        try {

            ManagementPdfReport.generate();

        } catch (Exception exception) {

            LoggerUtils.error(
                    "Management PDF generation failed: "
                            + exception.getMessage());

            exception.printStackTrace();
        }
    }
}
