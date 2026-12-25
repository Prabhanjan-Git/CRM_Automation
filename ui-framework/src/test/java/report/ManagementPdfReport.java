package report;

import java.io.File;
import java.io.FileOutputStream;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;

import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Document;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.Rectangle;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;

import utils.ConfigReader;
import utils.LoggerUtils;

public final class ManagementPdfReport {

	private ManagementPdfReport() {
		// Utility class
	}

	private static final String REPORT_DIRECTORY = "target/reports";

	private static final BaseColor PRIMARY_BLUE = new BaseColor(15, 60, 110);

	private static final BaseColor SECONDARY_BLUE = new BaseColor(28, 92, 148);

	private static final BaseColor LIGHT_BLUE = new BaseColor(232, 241, 250);

	private static final BaseColor LIGHT_GREY = new BaseColor(245, 247, 250);

	private static final BaseColor BORDER_GREY = new BaseColor(210, 216, 224);

	private static final BaseColor SUCCESS_GREEN = new BaseColor(39, 128, 71);

	private static final BaseColor FAILURE_RED = new BaseColor(194, 48, 48);

	private static final BaseColor WARNING_AMBER = new BaseColor(214, 137, 16);

	private static final Font REPORT_TITLE_FONT = new Font(Font.FontFamily.HELVETICA, 19, Font.BOLD, BaseColor.WHITE);

	private static final Font REPORT_SUBTITLE_FONT = new Font(Font.FontFamily.HELVETICA, 9, Font.NORMAL,
			new BaseColor(220, 233, 246));

	private static final Font SECTION_FONT = new Font(Font.FontFamily.HELVETICA, 12, Font.BOLD, PRIMARY_BLUE);

	private static final Font TABLE_HEADER_FONT = new Font(Font.FontFamily.HELVETICA, 9, Font.BOLD, BaseColor.WHITE);

	private static final Font LABEL_FONT = new Font(Font.FontFamily.HELVETICA, 9, Font.BOLD, new BaseColor(55, 65, 75));

	private static final Font BODY_FONT = new Font(Font.FontFamily.HELVETICA, 9, Font.NORMAL,
			new BaseColor(40, 45, 50));

	private static final Font STATUS_FONT = new Font(Font.FontFamily.HELVETICA, 8, Font.BOLD, BaseColor.WHITE);

	public static void generate() throws Exception {

		LoggerUtils.info("Management PDF generation started");

		File reportDirectory = new File(REPORT_DIRECTORY);

		if (!reportDirectory.exists() && !reportDirectory.mkdirs()) {

			throw new IllegalStateException(
					"Unable to create PDF report directory: " + reportDirectory.getAbsolutePath());
		}

		String environment = safeValue(ConfigReader.getEnvironment(), "Not Configured");

		String browser = safeValue(ConfigReader.get("browser"), "Not Configured");

		String generatedTime = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MMM-yyyy HH:mm:ss"));

		String reportFileName = String.format("ManagementReport_%s_%s.pdf", sanitizeFileName(environment.toUpperCase()),
				LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm")));

		File reportFile = new File(reportDirectory, reportFileName);

		Document document = new Document(PageSize.A4.rotate(), 28, 28, 25, 28);

		PdfWriter writer = PdfWriter.getInstance(document, new FileOutputStream(reportFile));

		writer.setPageEvent(new PdfReportPageEvent());

		document.open();

		addReportHeader(document, environment, generatedTime);

		addExecutionDetails(document, environment, browser, generatedTime);

		addAutomationSummary(document);

		addManualCoverageSummary(document);

		addModuleSummary(document);

//        addFeatureExecutionSummary(document);

		addFailedScenarioSummary(document);

		document.close();

		LoggerUtils.info("Management PDF generated successfully: " + reportFile.getAbsolutePath());
	}

	private static void addReportHeader(Document document, String environment, String generatedTime) throws Exception {

		PdfPTable headerTable = new PdfPTable(1);

		headerTable.setWidthPercentage(100);

		PdfPCell headerCell = new PdfPCell();

		headerCell.setBackgroundColor(PRIMARY_BLUE);

		headerCell.setBorder(Rectangle.NO_BORDER);

		headerCell.setPaddingTop(14);
		headerCell.setPaddingBottom(14);
		headerCell.setPaddingLeft(18);
		headerCell.setPaddingRight(18);

		Paragraph title = new Paragraph("CRM AUTOMATION EXECUTION REPORT", REPORT_TITLE_FONT);

		title.setAlignment(Element.ALIGN_LEFT);

		Paragraph subtitle = new Paragraph("Enterprise Quality Engineering Dashboard" + " | Environment: "
				+ environment.toUpperCase() + " | Generated: " + generatedTime, REPORT_SUBTITLE_FONT);

		subtitle.setSpacingBefore(4);

		headerCell.addElement(title);
		headerCell.addElement(subtitle);

		headerTable.addCell(headerCell);

		document.add(headerTable);

		addVerticalSpace(document, 10);
	}

	private static void addExecutionDetails(Document document, String environment, String browser, String generatedTime)
			throws Exception {

		addSectionTitle(document, "EXECUTION DETAILS");

		PdfPTable table = new PdfPTable(4);

		table.setWidthPercentage(100);

		table.setWidths(new float[] { 1.4f, 2.3f, 1.4f, 2.3f });

		addLabelCell(table, "Environment");

		addValueCell(table, environment.toUpperCase());

		addLabelCell(table, "Browser");

		addValueCell(table, browser);

		addLabelCell(table, "Execution Time");

		addValueCell(table, formatDuration(System.currentTimeMillis() - ExecutionSummary.START_TIME));

		addLabelCell(table, "Generated On");

		addValueCell(table, generatedTime);

		document.add(table);

		addVerticalSpace(document, 12);
	}

	private static void addAutomationSummary(Document document) throws Exception {

		addSectionTitle(document, "AUTOMATION RESULTS");

		PdfPTable table = new PdfPTable(5);

		table.setWidthPercentage(100);

		addHeaderCell(table, "Total");
		addHeaderCell(table, "Passed");
		addHeaderCell(table, "Failed");
		addHeaderCell(table, "Skipped");
		addHeaderCell(table, "Pass %");

		addCenteredBodyCell(table, String.valueOf(ExecutionSummary.getTotalAutomation()));

		addColoredMetricCell(table, String.valueOf(ExecutionSummary.getPassed()), SUCCESS_GREEN);

		addColoredMetricCell(table, String.valueOf(ExecutionSummary.getFailed()), FAILURE_RED);

		addColoredMetricCell(table, String.valueOf(ExecutionSummary.getSkipped()), WARNING_AMBER);

		addCenteredBodyCell(table, formatPercentage(ExecutionSummary.getAutomationPassPercentage()));

		document.add(table);

		addVerticalSpace(document, 12);
	}

	private static void addManualCoverageSummary(Document document) throws Exception {

		addSectionTitle(document, "MANUAL TEST COVERAGE");

		PdfPTable table = new PdfPTable(5);

		table.setWidthPercentage(100);

		addHeaderCell(table, "Manual Passed");
		addHeaderCell(table, "Manual Failed");
		addHeaderCell(table, "Covered TCs");
		addHeaderCell(table, "Total TCs");
		addHeaderCell(table, "Coverage %");

		addColoredMetricCell(table, String.valueOf(ExecutionSummary.getManualPassed()), SUCCESS_GREEN);

		addColoredMetricCell(table, String.valueOf(ExecutionSummary.getManualFailed()), FAILURE_RED);

		addCenteredBodyCell(table, String.valueOf(ExecutionSummary.getCoveredManualTCs()));

		addCenteredBodyCell(table, String.valueOf(ExecutionSummary.getTotalManualTCs()));

		addCenteredBodyCell(table, formatPercentage(ExecutionSummary.getCoveragePercentage()));

		document.add(table);

		addVerticalSpace(document, 12);
	}

	private static void addModuleSummary(Document document) throws Exception {

		addSectionTitle(document, "MODULE EXECUTION SUMMARY");

		PdfPTable table = new PdfPTable(8);

		table.setWidthPercentage(100);

		addHeaderCell(table, "#");
		addHeaderCell(table, "Module");
		addHeaderCell(table, "Passed");
		addHeaderCell(table, "Failed");
		addHeaderCell(table, "Skipped");
		addHeaderCell(table, "Total");
		addHeaderCell(table, "Pass %");
		addHeaderCell(table, "Status");

		int index = 1;

		for (Map.Entry<String, ModuleSummary.ModuleStats> entry : ModuleSummary.getModuleResults().entrySet()) {

			ModuleSummary.ModuleStats stats = entry.getValue();

			addCenteredBodyCell(table, String.valueOf(index++));

			addBodyCell(table, entry.getKey());

			addNumberCell(table, stats.getPassed(), SUCCESS_GREEN);

			addNumberCell(table, stats.getFailed(), FAILURE_RED);

			addNumberCell(table, stats.getSkipped(), WARNING_AMBER);

			addCenteredBodyCell(table, String.valueOf(stats.getTotal()));

			addCenteredBodyCell(table, String.format("%.2f%%", stats.getPassPercentage()));

			addStatusCell(table, stats.getStatus());
		}

		document.add(table);
	}

	private static void addFailedScenarioSummary(Document document) throws Exception {

		addSectionTitle(document, "FAILED SCENARIOS");

		PdfPTable table = new PdfPTable(2);

		table.setWidthPercentage(100);

		table.setWidths(new float[] { 0.7f, 9.3f });

		addHeaderCell(table, "#");
		addHeaderCell(table, "Scenario Name");

		if (ExecutionSummary.getFailedScenarios().isEmpty()) {

			addCenteredBodyCell(table, "1");

			PdfPCell successCell = new PdfPCell(new Phrase("No failed scenarios", BODY_FONT));

			successCell.setBackgroundColor(new BaseColor(230, 245, 235));

			successCell.setBorderColor(BORDER_GREY);

			successCell.setPadding(8);

			table.addCell(successCell);

		} else {

			int index = 1;

			for (String scenarioName : ExecutionSummary.getFailedScenarios()) {

				addCenteredBodyCell(table, String.valueOf(index++));

				PdfPCell failureCell = new PdfPCell(new Phrase(scenarioName, BODY_FONT));

				failureCell.setBackgroundColor(new BaseColor(253, 235, 235));

				failureCell.setBorderColor(BORDER_GREY);

				failureCell.setPadding(7);

				table.addCell(failureCell);
			}
		}

		document.add(table);
	}

	private static void addSectionTitle(Document document, String title) throws Exception {

		PdfPTable sectionTable = new PdfPTable(1);

		sectionTable.setWidthPercentage(100);

		PdfPCell sectionCell = new PdfPCell(new Phrase(title, SECTION_FONT));

		sectionCell.setBackgroundColor(LIGHT_BLUE);

		sectionCell.setBorderColor(BORDER_GREY);

		sectionCell.setBorderWidth(0.6f);

		sectionCell.setPaddingTop(7);
		sectionCell.setPaddingBottom(7);
		sectionCell.setPaddingLeft(9);

		sectionTable.addCell(sectionCell);

		document.add(sectionTable);

		addVerticalSpace(document, 5);
	}

	private static void addHeaderCell(PdfPTable table, String text) {

		PdfPCell cell = new PdfPCell(new Phrase(text, TABLE_HEADER_FONT));

		cell.setBackgroundColor(SECONDARY_BLUE);

		cell.setHorizontalAlignment(Element.ALIGN_CENTER);

		cell.setVerticalAlignment(Element.ALIGN_MIDDLE);

		cell.setBorderColor(BaseColor.WHITE);

		cell.setPaddingTop(7);
		cell.setPaddingBottom(7);

		table.addCell(cell);
	}

	private static void addLabelCell(PdfPTable table, String text) {

		PdfPCell cell = new PdfPCell(new Phrase(text, LABEL_FONT));

		cell.setBackgroundColor(LIGHT_GREY);

		cell.setBorderColor(BORDER_GREY);

		cell.setPadding(7);

		table.addCell(cell);
	}

	private static void addValueCell(PdfPTable table, String text) {

		PdfPCell cell = createBodyCell(text);

		table.addCell(cell);
	}

	private static void addBodyCell(PdfPTable table, String text) {

		table.addCell(createBodyCell(text));
	}

	private static PdfPCell createBodyCell(String text) {

		PdfPCell cell = new PdfPCell(new Phrase(safeValue(text, "-"), BODY_FONT));

		cell.setBorderColor(BORDER_GREY);

		cell.setPadding(7);

		cell.setVerticalAlignment(Element.ALIGN_MIDDLE);

		return cell;
	}

	private static void addCenteredBodyCell(PdfPTable table, String text) {

		PdfPCell cell = createBodyCell(text);

		cell.setHorizontalAlignment(Element.ALIGN_CENTER);

		table.addCell(cell);
	}

	private static void addColoredMetricCell(PdfPTable table, String text, BaseColor color) {

		Font font = new Font(Font.FontFamily.HELVETICA, 10, Font.BOLD, color);

		PdfPCell cell = new PdfPCell(new Phrase(text, font));

		cell.setBackgroundColor(LIGHT_GREY);

		cell.setBorderColor(BORDER_GREY);

		cell.setHorizontalAlignment(Element.ALIGN_CENTER);

		cell.setVerticalAlignment(Element.ALIGN_MIDDLE);

		cell.setPadding(8);

		table.addCell(cell);
	}

	private static void addNumberCell(PdfPTable table, int number, BaseColor color) {

		Font font = new Font(Font.FontFamily.HELVETICA, 9, Font.BOLD, number == 0 ? new BaseColor(85, 90, 95) : color);

		PdfPCell cell = new PdfPCell(new Phrase(String.valueOf(number), font));

		cell.setHorizontalAlignment(Element.ALIGN_CENTER);

		cell.setVerticalAlignment(Element.ALIGN_MIDDLE);

		cell.setBorderColor(BORDER_GREY);

		cell.setPadding(7);

		table.addCell(cell);
	}

	private static void addStatusCell(PdfPTable table, String status) {

		BaseColor backgroundColor;

		if ("PASS".equalsIgnoreCase(status)) {

			backgroundColor = SUCCESS_GREEN;

		} else if ("FAIL".equalsIgnoreCase(status)) {

			backgroundColor = FAILURE_RED;

		} else {

			backgroundColor = WARNING_AMBER;
		}

		PdfPCell cell = new PdfPCell(new Phrase(status, STATUS_FONT));

		cell.setBackgroundColor(backgroundColor);

		cell.setHorizontalAlignment(Element.ALIGN_CENTER);

		cell.setVerticalAlignment(Element.ALIGN_MIDDLE);

		cell.setBorderColor(BaseColor.WHITE);

		cell.setPadding(7);

		table.addCell(cell);
	}

	private static String formatDuration(long durationMillis) {

		long totalSeconds = Math.max(durationMillis / 1000, 0);

		long hours = totalSeconds / 3600;

		long minutes = (totalSeconds % 3600) / 60;

		long seconds = totalSeconds % 60;

		return String.format("%02d:%02d:%02d", hours, minutes, seconds);
	}

	private static String formatPercentage(double percentage) {

		return String.format("%.2f%%", percentage);
	}

	private static String safeValue(String value, String fallback) {

		return value == null || value.isBlank() ? fallback : value.trim();
	}

	private static String sanitizeFileName(String value) {

		return safeValue(value, "UNKNOWN").replaceAll("[^a-zA-Z0-9._-]", "_");
	}

	private static void addVerticalSpace(Document document, float spacing) throws Exception {

		Paragraph spacer = new Paragraph(" ");

		spacer.setSpacingAfter(spacing);

		document.add(spacer);
	}
}
