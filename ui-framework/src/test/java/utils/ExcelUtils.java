package utils;

import org.apache.poi.ss.usermodel.*;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

public class ExcelUtils {

	/*
	 * ====================== CONFIG DATA=========================
	 */
	public static Map<String, String> getConfigData() {

		Map<String, String> config = new HashMap<>();

		try (InputStream is = ExcelUtils.class.getClassLoader().getResourceAsStream(Constants.CONFIG_FILE);
				Workbook workbook = WorkbookFactory.create(is)) {

			if (is == null) {
				throw new RuntimeException("Config.xlsx not found in testdata folder");
			}

			Sheet sheet = findSheet(workbook, "Config");

			if (sheet == null) {
				throw new RuntimeException("Sheet 'Config' not found. Check Excel tab name.");
			}

			for (Row row : sheet) {
				if (row == null)
					continue;

				String key = getCellValue(row.getCell(0));
				String value = getCellValue(row.getCell(1));

				if (!key.isEmpty()) {
					config.put(key, value);
				}
			}

		} catch (Exception e) {
			throw new RuntimeException("Failed to read Config sheet", e);
		}

		return config;
	}

	/*
	 * ===================================================== TEST DATA
	 * =====================================================
	 */
//    public static Map<String, String> getTestData(String testCaseId) {
//
//        Map<String, String> data = new HashMap<>();
//
//        try (InputStream is = ExcelUtils.class
//                .getClassLoader()
//                .getResourceAsStream(Constants.TESTDATA_FILE);
//             Workbook workbook = WorkbookFactory.create(is)) {
//
//            if (is == null) {
//                throw new RuntimeException("TestData.xlsx not found in testdata folder");
//            }
//
//            Sheet sheet = findSheet(workbook, "TestData");
//
//            if (sheet == null) {
//                throw new RuntimeException(
//                        "Sheet 'TestData' not found. Check Excel tab name."
//                );
//            }
//
//            Row headerRow = sheet.getRow(0);
//            if (headerRow == null) {
//                throw new RuntimeException("Header row missing in TestData sheet");
//            }
//
//            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
//                Row row = sheet.getRow(i);
//                if (row == null) continue;
//
//                String tcId = getCellValue(row.getCell(0));
//
//                if (tcId.equalsIgnoreCase(testCaseId)) {
//                    for (int j = 0; j < headerRow.getLastCellNum(); j++) {
//                        String key = getCellValue(headerRow.getCell(j));
//                        String value = getCellValue(row.getCell(j));
//                        data.put(key, value);
//                    }
//                    break;
//                }
//            }
//
//        } catch (Exception e) {
//            throw new RuntimeException(
//                    "Failed to read test data for TestCase: " + testCaseId, e
//            );
//        }
//
//        return data;
//    }

	/*
	 * ===================================================== CONFIG DATA
	 * =====================================================
	 */
	public static Map<String, String> getTestData(String filePath, String fileName, int pkey, int pvalue) {

		Map<String, String> config = new HashMap<>();

		try (InputStream is = ExcelUtils.class.getClassLoader().getResourceAsStream(filePath);
				Workbook workbook = WorkbookFactory.create(is)) {

			if (is == null) {
				throw new RuntimeException(filePath + "not found in testdata folder");
			}

			Sheet sheet = findSheet(workbook, fileName);

			if (sheet == null) {
				throw new RuntimeException(filePath + "not found. Check Excel tab name.");
			}

			for (Row row : sheet) {
				if (row == null)
					continue;

				String key = getCellValue(row.getCell(pkey));
				String value = getCellValue(row.getCell(pvalue));

				if (!key.isEmpty()) {
					config.put(key, value);
				}
			}

		} catch (Exception e) {
			throw new RuntimeException("Failed to read sheet", e);
		}

		return config;
	}

	/*
	 * ===================================================== HELPERS
	 * =====================================================
	 */
	private static Sheet findSheet(Workbook workbook, String sheetName) {
		for (int i = 0; i < workbook.getNumberOfSheets(); i++) {
			String existingName = workbook.getSheetName(i).trim();
			if (existingName.equalsIgnoreCase(sheetName)) {
				return workbook.getSheetAt(i);
			}
		}
		return null;
	}

	private static String getCellValue(Cell cell) {
		if (cell == null)
			return "";
		DataFormatter formatter = new DataFormatter();
		return formatter.formatCellValue(cell).trim();
	}
}
