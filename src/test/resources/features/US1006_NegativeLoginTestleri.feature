

Feature: US1006_Kullanici gecersiz bilgilerle giris yapamaz



  Scenario:TC11 Kullanici gecersiz email gecersiz password ile giris yapamamali

    Given kullanici test otomasyonu anasayfaya gider
    When account linkine tiklar
    And email kutusuna "toInvalidMail" girer
    And password kutusuna "toInvalidPassword" girer
    And signIn butonuna tiklar
    Then basarili olarak giris yapamadigini test eder
    And sayfayi kapatir

  Scenario:TC12 Kullanici gecerli email gecersiz password ile  giris yapamamali

    Given kullanici test otomasyonu anasayfaya gider
    When account linkine tiklar
    And email kutusuna "toValidMail" girer
    And password kutusuna "toInvalidPassword" girer
    And signIn butonuna tiklar
    Then basarili olarak giris yapamadigini test eder
    And sayfayi kapatir

  Scenario:TC13 Kullanici gecersiz email gecerli password ile  giris yapamamali

    Given kullanici test otomasyonu anasayfaya gider
    When account linkine tiklar
    And email kutusuna "toInvalidMail" girer
    And password kutusuna "toValidPassword" girer
    And signIn butonuna tiklar
    Then basarili olarak giris yapamadigini test eder
    And sayfayi kapatir