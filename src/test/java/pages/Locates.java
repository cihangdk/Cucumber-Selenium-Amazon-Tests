package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilities.Driver;

public class Locates {
    public Locates() {
        PageFactory.initElements(Driver.getdriver(),this);
    }
    //Amazon
    @FindBy(id = "twotabsearchtextbox")
    public WebElement aramakutusu;
    @FindBy(xpath = "//*[@class='sg-col-inner']")
    public WebElement sonucyazisi;

    //BestBuy
    @FindBy(xpath = "//*[@class='canada-link']")
    public WebElement canadaLink;
    @FindBy(xpath = "//*[@type='search']")
    public WebElement bestBuyAramaKutusu;
    @FindBy(xpath = "(//*[@class='x-crumb'])[2]")
    public WebElement bestBuySonucYazisi;

    //AutomationExercises
    @FindBy(xpath = "//*[text()=' Signup / Login']")
    public WebElement login;
    @FindBy(xpath = "//*[@name='email']")
    public WebElement email;
    @FindBy(xpath = "//*[@name='password']")
    public WebElement pass;

    //Google
    @FindBy(xpath = "//textarea")
    public WebElement googleAramaKutusu;

}
