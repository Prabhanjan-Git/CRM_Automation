package reports;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public final class CucumberReportCustomizer {

    private static final Path REPORT_PATH =
            Paths.get(
                    "target",
                    "cucumber-report.html"
            );

    private static final Path CSS_PATH =
            Paths.get(
                    "src",
                    "test",
                    "resources",
                    "report",
                    "cucumber-report.css"
            );

    private CucumberReportCustomizer() {
    }

    public static void customizeReport() {

        try {
            if (!Files.exists(REPORT_PATH)) {

                System.out.println(
                        "Cucumber report not found: "
                                + REPORT_PATH.toAbsolutePath()
                );

                return;
            }

            if (!Files.exists(CSS_PATH)) {

                System.out.println(
                        "Cucumber CSS not found: "
                                + CSS_PATH.toAbsolutePath()
                );

                return;
            }

            String reportHtml =
                    Files.readString(
                            REPORT_PATH,
                            StandardCharsets.UTF_8
                    );

            String customCss =
                    Files.readString(
                            CSS_PATH,
                            StandardCharsets.UTF_8
                    );

            /*
             * Prevent injecting the CSS multiple times.
             */
            if (reportHtml.contains(
                    "id=\"crm-custom-report-style\"")) {

                System.out.println(
                        "Custom Cucumber CSS is already applied"
                );

                return;
            }

            String styleBlock =
                    "\n<style "
                            + "id=\"crm-custom-report-style\">\n"
                            + customCss
                            + "\n</style>\n";

            if (!reportHtml.contains("</head>")) {

                throw new IllegalStateException(
                        "The generated Cucumber report "
                                + "does not contain a closing head tag"
                );
            }

            String customizedHtml =
                    reportHtml.replace(
                            "</head>",
                            styleBlock + "</head>"
                    );

            Files.writeString(
                    REPORT_PATH,
                    customizedHtml,
                    StandardCharsets.UTF_8
            );

            System.out.println(
                    "Styled Cucumber report generated at:"
            );

            System.out.println(
                    REPORT_PATH
                            .toAbsolutePath()
            );

        } catch (Exception exception) {

            throw new IllegalStateException(
                    "Unable to customize Cucumber report",
                    exception
            );
        }
    }
}
