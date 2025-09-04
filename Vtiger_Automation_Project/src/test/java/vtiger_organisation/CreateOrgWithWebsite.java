package vtiger_organisation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class CreateOrgWithWebsite {
	public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

        driver.get("http://localhost:8888/index.php?action=Login&module=Users");

        driver.findElement(By.name("user_name")).sendKeys("admin");
        driver.findElement(By.name("user_password")).sendKeys("manager");
        driver.findElement(By.id("submitButton")).click();

        driver.findElement(By.linkText("Organizations")).click();
        driver.findElement(By.xpath("//img[@title='Create Organization...']")).click();

        String inputOrg = "Qspider123";
        driver.findElement(By.name("accountname")).sendKeys(inputOrg);
        driver.findElement(By.name("website")).sendKeys("abcd.com");

        driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();

        String outputOrg = driver.findElement(By.id("dtlview_Organization Name")).getText();

        if (outputOrg.equals(inputOrg)) {
            System.out.println("✅ Organisation created successfully");
        } else {
            System.out.println("❌ Organisation not created");
        }

        driver.quit();
	}}