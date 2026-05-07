package stepdefinitions;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.*;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import pages.TestOtomasyonuPage;
import utilities.ConfigReader;
import utilities.Driver;
import utilities.ReusableMethods;

import java.security.Key;

public class TestotomasyonuStepdefinitions {

    TestOtomasyonuPage testOtomasyonuPage = new TestOtomasyonuPage();

    @Given("kullanici test otomasyonu anasayfaya gider")
    public void kullanici_test_otomasyonu_anasayfaya_gider() {

        Driver.getDriver().get(ConfigReader.getProperty("toUrl"));

    }

    @When("arama kutusuna phone yazip aratir")
    public void arama_kutusuna_phone_yazip_aratir() {
        testOtomasyonuPage.searchBox.sendKeys("phone" + Keys.ENTER);


    }

    @Then("arama sonucunda urun bulunabildigini test eder")
    public void arama_sonucunda_urun_bulunabildigini_test_eder() {

        String unexpectedTesxt = ConfigReader.getProperty("toSearchResult");

        String actualText = testOtomasyonuPage.productNumSearchResult.getText();

        Assertions.assertNotEquals(unexpectedTesxt, actualText);

    }

    @Then("sayfayi kapatir")
    public void sayfayi_kapatir() {

        Driver.quitDriver();

    }

    @When("arama kutusuna dress yazip aratir")
    public void aramaKutusunaDressYazipAratir() {

        testOtomasyonuPage.searchBox.sendKeys("dress" + Keys.ENTER);
    }

    @When("arama kutusuna travel yazip aratir")
    public void aramaKutusunaTravelYazipAratir() {
        testOtomasyonuPage.searchBox.sendKeys("travel" + Keys.ENTER);

    }

    @Then("ilk urunu tiklar")
    public void ilk_urunu_tiklar() {

        testOtomasyonuPage.foundedProductElementList.get(0).click();

    }

    @Then("acilan sayfadaki urun isminin case sensitive olmadan phone icerdigini test eder")
    public void acilan_sayfadaki_urun_isminin_case_sensitive_olmadan_phone_icerdigini_test_eder() {


        String expectedProductNameContent = "phone";
        String actualProductName = testOtomasyonuPage.firstProductNameElement.getText().toLowerCase();

        Assertions.assertTrue(actualProductName.contains(expectedProductNameContent));

    }

    @When("arama kutusuna {string} yazip aratir")
    public void aramaKutusunaYazipAratir(String aranacakKelime) {

        testOtomasyonuPage.searchBox.sendKeys(aranacakKelime + Keys.ENTER);

    }

    @Then("arama sonucunda urun bulunamadigini test eder")
    public void aramaSonucundaUrunBulunamadiginiTestEder() {

        String expectedAramaSonucu = ConfigReader.getProperty("toSearchResult");
        String actualAramaSonucu = testOtomasyonuPage.productNumSearchResult.getText();

        Assertions.assertEquals(actualAramaSonucu, expectedAramaSonucu);

    }

    @Then("{int} saniye bekler")
    public void saniyeBekler(int saniye) {

        ReusableMethods.wait(saniye);

    }

    @When("account linkine tiklar")
    public void account_linkine_tiklar() {

        testOtomasyonuPage.accountLink.click();

    }

    @When("signIn butonuna tiklar")
    public void signIn_butonuna_tiklar() {

        testOtomasyonuPage.loginPageSubmitButton.click();

    }

    @Then("basarili olarak giris yapabildigini test eder")
    public void basarili_olarak_giris_yapabildigini_test_eder() {

        Assertions.assertTrue(testOtomasyonuPage.logoutButton.isDisplayed());

    }

    @When("logout butonuna tiklar")
    public void toLogout() {
        testOtomasyonuPage.logoutButton.click();
    }

    @And("email kutusuna {string} girer")
    public void emailKutusunaGirer(String configDosyasiEmail) {

        testOtomasyonuPage.loginPageEmailButton.sendKeys(ConfigReader.getProperty(configDosyasiEmail));

    }

    @And("password kutusuna {string} girer")
    public void passwordKutusunaGirer(String configDosyasiPassword) {

        testOtomasyonuPage.loginPagePasswordButton.sendKeys(ConfigReader.getProperty(configDosyasiPassword));

    }

    @Then("basarili olarak giris yapamadigini test eder")
    public void basariliOlarakGirisYapamadiginiTestEder() {

        Assertions.assertTrue(testOtomasyonuPage.loginPageSubmitButton.isDisplayed());

    }

    @When("arama kutusuna belirlenen kelimeyi yazip aratir")
    public void aramaKutusunaBelirlenenKelimeyiYazipAratir() {
        testOtomasyonuPage.searchBox.sendKeys(ConfigReader.getProperty("toSearchKeyword")+Keys.ENTER);

    }

    @And("urun isminde case sensitive olmadan belirlenen kelime oldugunu test eder")
    public void urunIsmindeCaseSensitiveOlmadanBelirlenenKelimeOldugunuTestEder() {
        String expectedDefinedWord= ConfigReader.getProperty("toSearchKeyword");
        String actualProductName = testOtomasyonuPage.firstProductNameElement.getText().toLowerCase();
        Assertions.assertTrue(actualProductName.contains(expectedDefinedWord));
    }

    @Given("kullanici {string} anasayfaya gider")
    public void kullaniciAnasayfayaGider(String configUrl) {
        Driver.getDriver().get(ConfigReader.getProperty(configUrl));
    }

    @When("email kutusuna liste olarak {string} girer")
    public void emailKutusunaListeOlarakGirer(String listedenEmail) {

        testOtomasyonuPage.loginPageEmailButton.sendKeys(listedenEmail);

    }

    @And("password kutusuna liste olarak {string} girer")
    public void passwordKutusunaListeOlarakGirer(String listedenPassword) {
        testOtomasyonuPage.loginPagePasswordButton.sendKeys(listedenPassword);

    }

    @When("sayfayi asagi kaydirir")
    public void sayfayiAsagiKaydirir() {
        Actions actions =new Actions(Driver.getDriver());
        ReusableMethods.wait(1);
        actions.sendKeys(Keys.PAGE_DOWN).perform();
    }
}