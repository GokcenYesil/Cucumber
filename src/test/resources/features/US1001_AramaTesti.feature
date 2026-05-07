
  Feature: US1001 Kullanici test otomasyonu sayfasinda arama yapar

    Scenario: TC01 kullanici test otomasyonu sayfasinda phone bulabilmeli

      Given kullanici test otomasyonu anasayfaya gider
      When arama kutusuna phone yazip aratir
      Then arama sonucunda urun bulunabildigini test eder
      And sayfayi kapatir



    Scenario: TC02 kullanici test otomasyonu sayfasinda dress bulabilmeli
      Given kullanici test otomasyonu anasayfaya gider
      When arama kutusuna dress yazip aratir
      Then arama sonucunda urun bulunabildigini test eder
      And sayfayi kapatir




    Scenario: TC03 kullanici test otomasyonu sayfasinda travel kelimesi aratinca urun bulabilmeli
      Given kullanici test otomasyonu anasayfaya gider
      When arama kutusuna travel yazip aratir
      Then arama sonucunda urun bulunabildigini test eder
      And sayfayi kapatir

