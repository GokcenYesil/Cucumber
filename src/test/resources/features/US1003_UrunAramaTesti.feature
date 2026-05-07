Feature: Kullanici aradigi kelime icin uygun sonuc bulur

  Scenario: TC07 Kullanici bulunan urunlerin içinde aranan kelimenin gectigini test edebilmeli

    Given kullanici test otomasyonu anasayfaya gider
    When arama kutusuna phone yazip aratir
    Then arama sonucunda urun bulunabildigini test eder
    Then ilk urunu tiklar
    And acilan sayfadaki urun isminin case sensitive olmadan phone icerdigini test eder
    And sayfayi kapatir

