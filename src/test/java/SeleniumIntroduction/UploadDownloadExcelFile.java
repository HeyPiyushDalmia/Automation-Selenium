package SeleniumIntroduction;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Iterator;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class UploadDownloadExcelFile {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(7));
		driver.get("https://rahulshettyacademy.com/upload-download-test/");
		String fileName = "/home/piyush/Downloads/download.xlsx";
		String fruitName = "Apple";
		String updatedValue = "595";
		
		driver.findElement(By.id("downloadButton")).click();
		WebElement upload = driver.findElement(By.id("fileinput"));
		upload.sendKeys("/home/piyush/Downloads/download.xlsx");
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("4")));
		String actualPrice = driver
				.findElement(By.xpath(
						"//div[text()='" + fruitName + "']/parent::div/parent::div/div[@id=\"cell-4-undefined\"]"))
				.getText();
		
		int col = getColumnNumber(fileName, "Price");
		int row = getRowNumber(fileName, "Apple");
		Assert.assertTrue(updateCell(fileName, row, col, updatedValue));
		

	}

	private static boolean updateCell(String fileName, int row, int col, String updatedValue) throws IOException {
		
		FileInputStream fis=new FileInputStream(fileName);
		XSSFWorkbook workbook=new XSSFWorkbook(fis);
		XSSFSheet sheet=workbook.getSheet("Sheet1");
		Row rowField = sheet.getRow(row-1);
		Cell cellField = rowField.getCell(col-1);
		cellField.setCellValue(updatedValue);
		FileOutputStream fos= new FileOutputStream(fileName);
		workbook.write(fos);
		workbook.close();
		fis.close();
		return true;

	}

	private static int getColumnNumber(String fileName, String colName) throws IOException {
		ArrayList<String> a = new ArrayList<String>();
		FileInputStream fis = new FileInputStream(fileName);
		XSSFWorkbook workbook = new XSSFWorkbook(fis);
		XSSFSheet sheet = workbook.getSheet("Sheet1");

//				// Identify Testcase column by scanning the entire 1st row
		Iterator<Row> rows = sheet.iterator();
		Row first_row = rows.next();
		Iterator<Cell> cell = first_row.cellIterator();
		int k = 1;
		int column = 0;

		while (cell.hasNext()) {
			Cell value = cell.next();
			if (value.getStringCellValue().equalsIgnoreCase(colName)) {
				// System.out.println(column);
				column = k;
			}
			k++;
		}
		System.out.println(column);
		return column;
	}

	private static int getRowNumber(String fileName, String text) throws IOException {
		ArrayList<String> a = new ArrayList<String>();
		FileInputStream fis = new FileInputStream(fileName);
		XSSFWorkbook workbook = new XSSFWorkbook(fis);
		XSSFSheet sheet = workbook.getSheet("Sheet1");
		Iterator<Row> rows = sheet.iterator();
		int k = 1;
		int rowIndex = -1;
		while(rows.hasNext()) {
			Row row = rows.next();
			Iterator<Cell> cells = row.iterator();
			while(cells.hasNext()) {
				Cell cell = cells.next();
				if(cell.getCellType()== CellType.STRING &&  cell.getStringCellValue().equalsIgnoreCase(text)) {
					rowIndex = k;
					
				}
				
			}
			k++;
		}
		
		return rowIndex;

	}

}
