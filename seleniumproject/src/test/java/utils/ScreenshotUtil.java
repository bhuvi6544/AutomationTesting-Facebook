package utils;

import java.io.File;
import java.io.IOException;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;

public class ScreenshotUtil {

    public static void takeScreenshot(WebDriver driver, String testName) {
    	
    	  try {
              TakesScreenshot ts = (TakesScreenshot) driver;
              File src = ts.getScreenshotAs(OutputType.FILE);

              File folder = new File("screenshots");
              if (!folder.exists()) {
                  folder.mkdirs(); 
              }

              File dest = new File(folder, testName + ".png");
              FileUtils.copyFile(src, dest);

              System.out.println("Screenshot saved at: " + dest.getAbsolutePath());
              System.out.println("-------------------------------------------------------------");

          } catch (Exception e) {
              e.printStackTrace();
          }
      }
  }
    

