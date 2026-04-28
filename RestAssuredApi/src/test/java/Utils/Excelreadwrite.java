package Utils;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.File;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;


public class Excelreadwrite {
	
	public void getCellData() throws IOException {
		String windowFileLocation ="D:\\SeleniumAutomation\\DataFiles\\GlobalVariablesNewUI.xlsx";

		FileInputStream file = new FileInputStream(new File(windowFileLocation));
		XSSFWorkbook wb = new XSSFWorkbook(file);
		XSSFSheet sheet = wb.getSheet("GlobalVariablesNewUI");
		for(Row row : sheet) {
			for(Cell cell :row) {
				System.out.print(getCellValue(cell)+" ");

			}
			System.out.println();
		}
			
	}
	
	public static String getCellValue(Cell cell) {
		if(cell ==null) {
			return "";
		}
		switch (cell.getCellType()) {
		case STRING :
			return cell.getStringCellValue();
		case NUMERIC:
			if(DateUtil.isCellDateFormatted(cell)) {
				return cell.getDateCellValue().toString();
			}
			else {
				return String.valueOf(cell.getNumericCellValue());
			}
		case BOOLEAN:
			return String.valueOf(cell.getBooleanCellValue());
		case FORMULA:
			return String.valueOf(cell.getCellFormula());
		case BLANK:
		return "";
		default:
			return "";
		
		
		}
	}
	
	public void setCellData() throws FileNotFoundException {
		FileOutputStream fis = new FileOutputStream(new File("GlobalVariablesNewUI.xlsx"));
		XSSFWorkbook wb = new XSSFWorkbook();
		XSSFSheet sheet = wb.createSheet("GlobalVariablesNewUI");
	}

	public static String getCellData(String filePath, String sheetName, int rowNum, int colNum) throws IOException {

	    FileInputStream file = new FileInputStream(filePath);
	    XSSFWorkbook wb = new XSSFWorkbook(file);
	    XSSFSheet sheet = wb.getSheet(sheetName);

	    Row row = sheet.getRow(rowNum);
	    Cell cell = row.getCell(colNum);

	    String value = getCellValue(cell);

	    wb.close();
	    file.close();

	    return value;
	}
}

/*
 * BirchStreet Systems is a cloud-based procure-to-pay application used mainly in
 * hospitality and food service industries. It helps organizations manage the
 * complete purchasing cycle, including creating purchase orders, receiving
 * goods, processing invoices, and handling payments.It also supports features
 * like supplier management, inventory tracking, and 3- way matching to ensure
 * accuracy between PO,receipt, and invoice .
 */
/*
 * I am a Senior QA Automation Engineer with over 6 years of experience in
 * software testing, including 3 years of hands-on experience in automation. My
 * expertise lies in building and executing automated test scripts using
 * Selenium with Java for web applications and Appium with Java for mobile
 * applications.
 * 
 * I have strong experience working with TestNG and implementing the Page Object
 * Model (POM) framework to create scalable and maintainable automation
 * solutions. I also use Git for version control to manage code changes and
 * collaborate effectively with the team.
 * 
 * In my current role, I work on the BirchStreet application, where I am
 * responsible for designing, developing, and maintaining automation frameworks,
 * as well as executing test scripts to ensure application quality and
 * stability. I use Maven for build management and Jira for defect tracking and
 * reporting.
 * 
 * I have hands-on experience working in Agile environments, collaborating
 * closely with developers, product owners, and other stakeholders to deliver
 * high-quality releases within tight timelines.
 * 
 * I am passionate about improving test efficiency through automation,
 * identifying critical defects early, and continuously enhancing the overall
 * testing process.
 */



/*
 * I am currently working as a Senior QA Automation Engineer, where my primary
 * responsibility is to understand business requirements and convert them into
 * effective test scenarios and automated test scripts.
 * 
 * I design, develop, and execute automation scripts for both web and mobile
 * applications. For web automation, I use Selenium with Java, and for mobile
 * testing, I use Appium with Java. I have implemented a hybrid framework using
 * TestNG, along with the Page Object Model to maintain a clear separation
 * between test logic and object repository, which improves maintainability and
 * scalability.
 * 
 * Along with automation, I actively perform different types of testing such as
 * smoke testing, sanity testing, regression testing, retesting, and API testing
 * to ensure overall application quality. For API automation, I use Rest Assured
 * and follow a data-driven approach to handle multiple test scenarios
 * efficiently.
 * 
 * I am also responsible for identifying defects, logging them in the defect
 * tracking tool, and working closely with developers to get them resolved. I
 * ensure proper validation after fixes through retesting and regression cycles.
 * 
 * From a DevOps perspective, I use Maven for build management, Git for version
 * control, and Jenkins for continuous integration and continuous deployment,
 * which helps in running automated test suites regularly.
 * 
 * I work in an Agile environment with 4-week sprints, where I actively
 * participate in sprint planning, daily stand-ups, sprint reviews, and
 * retrospectives. I collaborate closely with cross-functional teams to ensure
 * timely delivery of high-quality software.
 */