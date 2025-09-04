package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SearchPage {

    WebDriver driver;

    private By duckduckgomenu = By.xpath("//button[contains(@class, 'header_menuButton__yMOSr') and contains(@class, 'header_headerButton__InWgw')]");
    private By homepagelink = By.xpath("//a[text() ='Homepage' and @class ='sideMenu_sectionLink__2zUPb']");
    private By themeslink = By.xpath("//a[text() ='Themes' and @class ='sideMenu_sectionLink__2zUPb']");
    private By settingslink= By.xpath("//a[text() ='Settings' and @class ='sideMenu_sectionLink__2zUPb']");

    private By searchfield = By.xpath("//input[@id ='searchbox_input']");

    public SearchPage(WebDriver driver) {
        this.driver = driver;
    }

    public String clickHomepageLink() {
        driver.findElement(duckduckgomenu).click();
        driver.findElement(homepagelink).click();
        return driver.getTitle();
    }

    public String clickThemesLink() {
        driver.findElement(themeslink).click();
        return driver.getTitle();
    }
    public String clickSettingsLink() {
        return driver.findElement(settingslink).getText();
    }

    public String searchBoxText() {
        driver.findElement(searchfield).sendKeys("Selenium");
        driver.findElement(searchfield).submit();
        return driver.getTitle();
    }

}
