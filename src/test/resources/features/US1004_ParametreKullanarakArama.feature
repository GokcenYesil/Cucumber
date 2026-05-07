Feature: US1004 Kullanici parametre kullanarak arama yapar



  Scenario: TC08 Kullanici parametre kullanarak istedigi kelimeyi aratabilmeli

    Given kullanici test otomasyonu anasayfaya gider
    When arama kutusuna "baby" yazip aratir
    Then arama sonucunda urun bulunabildigini test eder
    And sayfayi kapatir


    Scenario: TC09 Kullanici sistemde olmayan kelimeleri bulamamali

      Given kullanici test otomasyonu anasayfaya gider
      When arama kutusuna "Cokoprens" yazip aratir
      Then arama sonucunda urun bulunamadigini test eder
      Then 1 saniye bekler
      And sayfayi kapatir




