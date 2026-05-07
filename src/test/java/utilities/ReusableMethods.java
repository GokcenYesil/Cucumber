package utilities;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class ReusableMethods {

    static WebDriver driver;

    public static void wait(int saniye) {

        try {
            Thread.sleep(saniye * 1000);
        } catch (InterruptedException e) {
            System.out.println("Thread.sleep Komutu Çalışmadı");


        }


    }

    public static List<String> returnStringList(List<WebElement> WebelementList) {

        List<String> stringList = new ArrayList<>();

        for (WebElement eachElement : WebelementList) {

            stringList.add(eachElement.getText());


        }

        return stringList;
    }

    public static void titleBasedWindowSwitch (WebDriver driver,String targetTitle){


        Set<String > allWindowWhv=driver.getWindowHandles();

        for (String eachWhv  :allWindowWhv ) {

            driver.switchTo().window(eachWhv);

            if (driver.getTitle().equals(targetTitle)){

                break;
            }


        }





    }

    public static void urlBasedWindowSwitch (WebDriver driver,String targetUrl){


        Set<String > allWindowsWhv=driver.getWindowHandles();

        for (String eachWdv  :allWindowsWhv ) {

            driver.switchTo().window(eachWdv);

            if (driver.getCurrentUrl().equals(targetUrl)){
                break;
            }

        }

    }

    public static void takeWholepageSS (WebDriver driver){

        TakesScreenshot takesScreenshot = (TakesScreenshot) driver;

        String filePath="target/screenShots/wholePageSS.jpeg";

        File perpetualFile=new File(filePath);

        File temporaryFile=takesScreenshot.getScreenshotAs(OutputType.FILE);

        try {
            FileUtils.copyFile(temporaryFile,perpetualFile);
        } catch (IOException e) {
            System.out.println("Couldn't capture screenshot");
        }


    }

    public static void takeWholepageSS (WebDriver driver,String reportName){
        TakesScreenshot takesScreenshot = (TakesScreenshot) driver;

        String filePath="target/screenShots/"+reportName+".jpeg";

        File perpetualFile=new File(filePath);

        File temporaryFile=takesScreenshot.getScreenshotAs(OutputType.FILE);

        try {
            FileUtils.copyFile(temporaryFile,perpetualFile);
        } catch (IOException e) {
            System.out.println("Couldn't capture screenshot");
        }






    }

    public static void datedTakeWholepageSS (WebDriver driver){


        LocalDateTime dateTime=LocalDateTime.now();
        DateTimeFormatter formatedDate= DateTimeFormatter.ofPattern("_yyMMdd_HHmmss");
        String dateLabel=dateTime.format(formatedDate);



        TakesScreenshot takesScreenshot = (TakesScreenshot) driver;

        String filePath="target/screenShots/wholePageSS"+dateLabel+".jpeg";

        File perpetualFile=new File(filePath);

        File temporaryFile=takesScreenshot.getScreenshotAs(OutputType.FILE);

        try {
            FileUtils.copyFile(temporaryFile,perpetualFile);
        } catch (IOException e) {
            System.out.println("Couldn't capture screenshot");
        }


    }

    public static void datedtakeWholepageSS (WebDriver driver,String reportName){
        LocalDateTime dateTime=LocalDateTime.now();
        DateTimeFormatter formatedDate= DateTimeFormatter.ofPattern("_yyMMdd_HHmmss");
        String dateLabel=dateTime.format(formatedDate);


        TakesScreenshot takesScreenshot = (TakesScreenshot) driver;

        String filePath="target/screenShots/"+reportName+dateLabel+".jpeg";

        File perpetualFile=new File(filePath);

        File temporaryFile=takesScreenshot.getScreenshotAs(OutputType.FILE);

        try {
            FileUtils.copyFile(temporaryFile,perpetualFile);
        } catch (IOException e) {
            System.out.println("Couldn't capture screenshot");
        }

    }

    public static void takeWebelementSS (WebElement webElement){
        String filePath="target/screenShots/WebElementss.jpeg";

        File perpetualFile=new File(filePath);

        File temporaryFile = webElement.getScreenshotAs(OutputType.FILE);

        try {
            FileUtils.copyFile(temporaryFile,perpetualFile);
        } catch (IOException e) {
            System.out.println("Couldn't capture screenshot");
        }


    }

    public static void takeWebelementSS (WebElement webElement,String reportName){
        String filePath="target/screenShots/WebElementss"+reportName+".jpeg";

        File perpetualFile=new File(filePath);

        File temporaryFile = webElement.getScreenshotAs(OutputType.FILE);

        try {
            FileUtils.copyFile(temporaryFile,perpetualFile);
        } catch (IOException e) {
            System.out.println("Couldn't capture screenshot");
        }


    }

    public static void datedtakeWebelementSS (WebElement webElement ){
        LocalDateTime dateTime=LocalDateTime.now();
        DateTimeFormatter formatedDate= DateTimeFormatter.ofPattern("_yyMMdd_HHmmss");
        String dateLabel=dateTime.format(formatedDate);


        String filePath="target/screenShots/WebElementss"+dateLabel+".jpeg";

        File perpetualFile=new File(filePath);

        File temporaryFile = webElement.getScreenshotAs(OutputType.FILE);

        try {
            FileUtils.copyFile(temporaryFile,perpetualFile);
        } catch (IOException e) {
            System.out.println("Couldn't capture screenshot");
        }


    }

    public static void datedtakeWebelementSS (WebElement webElement,String reportName){
        LocalDateTime dateTime=LocalDateTime.now();
        DateTimeFormatter formatedDate= DateTimeFormatter.ofPattern("_yyMMdd_HHmmss");
        String dateLabel=dateTime.format(formatedDate);

        String filePath="target/screenShots/"+reportName+dateLabel+".jpeg";

        File perpetualFile=new File(filePath);

        File temporaryFile = webElement.getScreenshotAs(OutputType.FILE);

        try {
            FileUtils.copyFile(temporaryFile,perpetualFile);
        } catch (IOException e) {
            System.out.println("Couldn't capture screenshot");
        }


    }

    public static String raporaResimEkle(String testIsmi) throws IOException {

        LocalDateTime localDateTime = LocalDateTime.now();
        DateTimeFormatter format = DateTimeFormatter.ofPattern("_yyMMdd_HHmmss");
        String date = localDateTime.format(format); // _241219_080623

        // 1.adim tss objesi olusturalim
        //   ve takesScreenshot objesi ile gecici resmi kaydedelim
        TakesScreenshot takesScreenshot = (TakesScreenshot) Driver.getDriver();
        File geciciDosya = takesScreenshot.getScreenshotAs(OutputType.FILE);

        // Asil resmi kaydedecegimiz dosya yolunu olusturup
        // bu dosya yolu ile resmi kaydedecegimiz asil dosyayi olusturalim
        String dosyaYolu = System.getProperty("user.dir") + "/test-output/Screenshots/" + testIsmi + date + ".jpg";
        File asilResimDosyasi = new File(dosyaYolu);
        // gecici dosyayi asil dosyaya kopyalayalim
        FileUtils.copyFile(geciciDosya, asilResimDosyasi);
        return dosyaYolu;
    }

    public static void clickWhenReady(WebElement element) {

        WebDriverWait wait = new WebDriverWait(Driver.getDriver(), Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(element));
        element.click();
    }

    public static void sendKeysWhenVisible(WebElement element, String text) {

        WebDriverWait wait = new WebDriverWait(Driver.getDriver(), Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(element));
        element.clear();
        element.sendKeys(text);
    }

    public static String getTextWhenVisible(WebElement element) {

        WebDriverWait wait = new WebDriverWait(Driver.getDriver(), Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(element));
        return element.getText();
    }

    public static void waitAndClick(WebElement element) {
        WebDriver driver = Driver.getDriver(); // kendi driver metodunu kullan
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5)); // 5 saniye bekleme süresi
        wait.until(ExpectedConditions.elementToBeClickable(element)).click();
    }

    public static void waitForToastToDisappear(By toastLocator) {

        WebDriverWait wait = new WebDriverWait(Driver.getDriver(), Duration.ofSeconds(10));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(toastLocator));
    }




}