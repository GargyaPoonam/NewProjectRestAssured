package Utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.*;
import java.util.*;

public class ExcelUtils {

    private Workbook workbook;
    private Sheet sheet;
    private String filePath;

    // -------------------- CONSTRUCTOR --------------------
    public ExcelUtils(String filePath, String sheetName) throws IOException {
        this.filePath = filePath;
        FileInputStream file = new FileInputStream(new File(filePath));
        workbook = new XSSFWorkbook(file);
        sheet = workbook.getSheet(sheetName);
        if (sheet == null) {
            throw new IllegalArgumentException("Sheet '" + sheetName + "' not found in file: " + filePath);
        }
    }

    // -------------------- READ DATA --------------------

    /** Get value of a cell by row index (0-based) and column index (0-based) */
    public String getCellData(int rowNum, int colNum) {
        Row row = sheet.getRow(rowNum);
        if (row == null) return "";
        Cell cell = row.getCell(colNum);
        return getCellValue(cell);
    }

    /** Get value of a cell by row number and column name (header in first row) */
    public String getCellData(int rowNum, String colName) {
        int colIndex = getColumnIndex(colName);
        return getCellData(rowNum, colIndex);
    }

    /** Get total number of rows */
    public int getRowCount() {
        return sheet.getPhysicalNumberOfRows();
    }

    /** Get total number of columns (based on first row) */
    public int getColumnCount() {
        Row firstRow = sheet.getRow(0);
        return firstRow != null ? firstRow.getPhysicalNumberOfCells() : 0;
    }

    /** Get all data from the sheet as List of Maps (header as key) */
    public List<Map<String, String>> getSheetDataAsList() {
        List<Map<String, String>> sheetData = new ArrayList<>();
        Row headerRow = sheet.getRow(0);
        if (headerRow == null) return sheetData;

        for (int i = 1; i < sheet.getPhysicalNumberOfRows(); i++) {
            Row row = sheet.getRow(i);
            if (row == null) continue;
            Map<String, String> rowData = new LinkedHashMap<>();
            for (int j = 0; j < headerRow.getPhysicalNumberOfCells(); j++) {
                String key = getCellValue(headerRow.getCell(j));
                String value = getCellValue(row.getCell(j));
                rowData.put(key, value);
            }
            sheetData.add(rowData);
        }
        return sheetData;
    }

    // -------------------- WRITE DATA --------------------

    /** Write value to a cell (rowNum and colNum) and save workbook */
    public void setCellData(int rowNum, int colNum, String value) throws IOException {
        Row row = sheet.getRow(rowNum);
        if (row == null) row = sheet.createRow(rowNum);

        Cell cell = row.getCell(colNum);
        if (cell == null) cell = row.createCell(colNum);

        cell.setCellValue(value);
        saveWorkbook();
    }

    /** Write value to a cell by column name */
    public void setCellData(int rowNum, String colName, String value) throws IOException {
        int colIndex = getColumnIndex(colName);
        setCellData(rowNum, colIndex, value);
    }

    /** Save workbook back to file */
    private void saveWorkbook() throws IOException {
        try (FileOutputStream fos = new FileOutputStream(filePath)) {
            workbook.write(fos);
        }
    }

    // -------------------- UTILITY METHODS --------------------

    /** Get column index by header name (first row) */
    private int getColumnIndex(String colName) {
        Row headerRow = sheet.getRow(0);
        for (Cell cell : headerRow) {
            if (getCellValue(cell).equalsIgnoreCase(colName)) {
                return cell.getColumnIndex();
            }
        }
        throw new IllegalArgumentException("Column '" + colName + "' not found in sheet: " + sheet.getSheetName());
    }

    /** Get cell value as String (handles different types) */
    private String getCellValue(Cell cell) {
        if (cell == null) return "";
        switch (cell.getCellType()) {
            case STRING:
                return cell.getStringCellValue();
            case NUMERIC:
                if (DateUtil.isCellDateFormatted(cell)) {
                    return cell.getDateCellValue().toString();
                } else {
                    return String.valueOf(cell.getNumericCellValue());
                }
            case BOOLEAN:
                return String.valueOf(cell.getBooleanCellValue());
            case FORMULA:
                return cell.getCellFormula();
            case BLANK:
                return "";
            default:
                return "";
        }
    }

    /** Close workbook */
    public void closeWorkbook() throws IOException {
        workbook.close();
    
    

    // -------------------- Initialize ExcelUtils --------------------
    String excelPath = "src/test/resources/TestData.xlsx";
    ExcelUtils excel = new ExcelUtils(excelPath, "Sheet1");

    // -------------------- getRowCount --------------------
    int totalRows = excel.getRowCount();
    System.out.println("Total Rows: " + totalRows);

    // -------------------- getColumnCount --------------------
    int totalCols = excel.getColumnCount();
    System.out.println("Total Columns: " + totalCols);

    // -------------------- getCellData(row, col) --------------------
    String firstName = excel.getCellData(1, 1); // Row 1, Col 1 (0-based index)
    System.out.println("Cell [1,1] Value: " + firstName);

    // -------------------- getCellData(row, colName) --------------------
    String role1 = excel.getCellData(1, "Role1");
    System.out.println("Role1: " + role1);

    // -------------------- getSheetDataAsList --------------------
    List<Map<String, String>> allData = excel.getSheetDataAsList();
    System.out.println("All Sheet Data as List of Maps:");
    for (Map<String, String> row : allData) {
        System.out.println(row);
    }

    // -------------------- setCellData(row, col, value) --------------------
    excel.setCellData(1, 4, "false"); // Row 1, Col 4
    System.out.println("Updated cell [1,4] to false");

    // -------------------- setCellData(row, colName, value) --------------------
    excel.setCellData(2, "Active", "true"); // Row 2
    System.out.println("Updated cell [2,Active] to true");

    // -------------------- closeWorkbook --------------------
    excel.closeWorkbook();
    System.out.println("Excel workbook closed successfully.");
}
}