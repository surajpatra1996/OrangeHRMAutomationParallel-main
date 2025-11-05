package org.nt.orangeHRM.utilities;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class TestUtility  {
    public static FileInputStream captureScreenshot(WebDriver driver) throws FileNotFoundException {
        TakesScreenshot srcShot = (TakesScreenshot)driver;
        File srcFile = srcShot.getScreenshotAs(OutputType.FILE);
        return new FileInputStream(srcFile);
    }
}
