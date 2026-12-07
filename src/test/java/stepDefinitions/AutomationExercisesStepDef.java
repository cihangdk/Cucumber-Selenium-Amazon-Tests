package stepDefinitions;

import io.cucumber.java.en.But;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import org.openqa.selenium.Keys;
import pages.Locates;
import utilities.ConfigReader;
import utilities.Driver;

public class AutomationExercisesStepDef {
    Locates locates;
    @Given("Kullanici {string} sayfasina gider")
    public void kullaniciSayfasinaGider(String url) {
        Driver.getdriver().get(ConfigReader.getProperty(url));
    }

    @But("Kullanici login butonuna click yapar")
    public void kullaniciLoginButonunaClickYapar() {
        locates = new Locates();
        locates.login.click();
    }


    @When("Kullanici {string} ve {string} bilgilerini girer")
    public void kullaniciVeBilgileriniGirer(String email, String pass) {
        locates = new Locates();
        locates.email.sendKeys(ConfigReader.getProperty(email), Keys.TAB,ConfigReader.getProperty(pass),Keys.ENTER);
    }
}
