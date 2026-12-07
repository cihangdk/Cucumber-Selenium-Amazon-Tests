package stepDefinitions;

import io.cucumber.java.en.When;
import org.openqa.selenium.Keys;
import pages.Locates;

public class GoogleStepDef {
    Locates locates;
    @When("Kullanici google arama kutusunda {string} aratir")
    public void kullaniciGoogleAramaKutusundaAratir(String text) {
    locates = new Locates();
    locates.googleAramaKutusu.sendKeys("laptop", Keys.ENTER);
    }
}
