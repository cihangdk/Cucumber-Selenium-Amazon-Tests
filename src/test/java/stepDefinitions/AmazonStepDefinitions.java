package stepDefinitions;

import io.cucumber.java.en.*;
import org.junit.Assert;
import org.openqa.selenium.Keys;
import pages.Locates;
import utilities.ConfigReader;
import utilities.Driver;
import utilities.ReusableMethods;

public class AmazonStepDefinitions {
    Locates locates;

    @Given("Kullanici amazon sayfasina gider")
    public void kullaniciAmazonSayfasinaGider() {
        Driver.getdriver().get(ConfigReader.getProperty("amazonUrl"));
        Driver.getdriver().navigate().refresh();
        Driver.getdriver().navigate().refresh();
    }

    @When("Kullanici amazon sayfasina gittigini test eder")
    public void kullaniciAmazonSayfasinaGittiginiTestEder() {
        System.out.println("SAYFA BASLIGI: " + Driver.getdriver().getTitle());
        Assert.assertTrue(Driver.getdriver().getCurrentUrl().contains("amazon"));
    }

    @Then("Kullanici arama kutusunda ipad aratir")
    public void kullaniciAramaKutusundaIpadAratir() {
        locates = new Locates();
        locates.aramakutusu.sendKeys("ipad", Keys.ENTER);
    }

    @And("Kullanici basligin ipad icerdigini test eder")
    public void kullaniciBasliginIpadIcerdiginiTestEder() {
        Assert.assertTrue(Driver.getdriver().getTitle().contains("ipad"));
    }

    @And("Kullanici arama sonucunda ipad icerdigini test eder")
    public void kullaniciAramaSonucundaIpadIcerdiginiTestEder() {
        locates = new Locates();
        Assert.assertTrue(locates.sonucyazisi.getText().contains("ipad"));
    }

    @And("Kullanici sayfayi kapatir")
    public void kullaniciSayfayiKapatir() {
        ReusableMethods.bekle(2);
        Driver.quitDriver();
    }


    @Then("Kullanici arama kutusunda samsung aratir")
    public void kullaniciAramaKutusundaSamsungAratir() {
        locates = new Locates();
        locates.aramakutusu.sendKeys("samsung", Keys.ENTER);
    }

    @And("Kullanici basligin samsung icerdigini test eder")
    public void kullaniciBasliginSamsungIcerdiginiTestEder() {
        Assert.assertTrue(Driver.getdriver().getTitle().contains("samsung"));
    }

    @And("Kullanici arama sonucunda samsung icerdigini test eder")
    public void kullaniciAramaSonucundaSamsungIcerdiginiTestEder() {
        locates = new Locates();
        Assert.assertTrue(locates.sonucyazisi.getText().contains("samsung"));

    }

    @But("Kullanici {int} saniye bekler")
    public void kullaniciSaniyeBekler(int saniye) {
        ReusableMethods.bekle(saniye);
    }

    @Then("Kullanici arama kutusunda {string} aratir")
    public void kullaniciAramaKutusundaAratir(String text) {
        locates = new Locates();
        locates.aramakutusu.sendKeys(text, Keys.ENTER);
    }

    @And("Kullanici basligin {string} icerdigini test eder")
    public void kullaniciBasliginIcerdiginiTestEder(String text) {
        locates = new Locates();
        Assert.assertTrue(locates.sonucyazisi.getText().contains(text));
    }

    @And("Kullanici arama sonucunda {string} icerdigini test eder")
    public void kullaniciAramaSonucundaIcerdiginiTestEder(String text) {
        locates = new Locates();
        Assert.assertTrue(locates.sonucyazisi.getText().contains(text));
    }
}
