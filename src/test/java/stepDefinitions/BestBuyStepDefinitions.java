package stepDefinitions;

import io.cucumber.java.en.But;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.Keys;
import pages.Locates;
import utilities.ConfigReader;
import utilities.Driver;

public class BestBuyStepDefinitions {
    Locates locates;
    @Given("Kullanici Bestbuy sayfasina gider")
    public void kullaniciBestbuySayfasinaGider() {
        Driver.getdriver().get(ConfigReader.getProperty("BestbuyUrl"));
    }

    @But("Kullanici cıkan ulkelerden Kanadayı secer")
    public void kullaniciCıkanUlkelerdenKanadayıSecer() {
        locates = new Locates();
        locates.canadaLink.click();
    }


    @When("Kullanici arama kutusunda iphone aratir")
    public void kullaniciAramaKutusundaIphoneAratir() {
        locates = new Locates();
        locates.bestBuyAramaKutusu.sendKeys("iphone", Keys.ENTER);
    }


    @Then("Kullanici sonuc yazisinda iphone icerdigini test eder")
    public void kullaniciSonucYazisindaIphoneIcerdiginiTestEder() {
        locates = new Locates();
        Assert.assertTrue(locates.bestBuySonucYazisi.getText().contains("iphone"));
    }
}
