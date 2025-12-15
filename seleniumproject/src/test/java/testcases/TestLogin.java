package testcases;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

import base.BaseTest;
import paged.LoginPage;
import utils.ScreenshotUtil;

public class TestLogin extends BaseTest {

	@Test
	public void verifyLogin() throws EncryptedDocumentException, IOException {

		driver.get("https://www.facebook.com");

		LoginPage login = new LoginPage(driver, wait);

		// DDT
		String path = "C:\\Users\\bhuva\\OneDrive\\Desktop\\FacebookData.xlsx";
		FileInputStream fis = new FileInputStream(path);

		Workbook book = WorkbookFactory.create(fis);
		Sheet s = book.getSheet("Sheet1");

		int rowCount = s.getPhysicalNumberOfRows();

		DataFormatter df = new DataFormatter();

		for (int i = 1; i < rowCount; i++) {

			try {

				Row row = s.getRow(i);

				String firstname = df.formatCellValue(row.getCell(0));
				String lastname = df.formatCellValue(row.getCell(1));
				String day = df.formatCellValue(row.getCell(2));
				int month = Integer.parseInt(df.formatCellValue(row.getCell(3)));
				String year = df.formatCellValue(row.getCell(4));
				String gender = df.formatCellValue(row.getCell(5));
				String phone = df.formatCellValue(row.getCell(6));
				String password = df.formatCellValue(row.getCell(7));

				if (i == 1) {
					login.clickLogin();
				}

				login.firstname(firstname);
				login.secondname(lastname);
				login.day(day);
				login.month(month);
				login.year(year);
				login.gender(gender);
				login.phoneorgmail(phone);
				login.password(password);

				System.out.println("Row PASSED: " + i);
				driver.navigate().refresh();

			} catch (Exception e) {

				System.out.println("Row FAILED: " + i);

				ScreenshotUtil.takeScreenshot(driver, "Row_" + i);

				continue;
			}
			System.out.println("Login Test Completed!");
		}
	}
}
