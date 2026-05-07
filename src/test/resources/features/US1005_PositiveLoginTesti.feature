
  Feature: US1005 Kullanici gecerli bilgilerle sisteme giris yapar



    Scenario: TC 10 kullanici gecerli bilgilerle sisteme giris yapabilmeli

      Given kullanici test otomasyonu anasayfaya gider
      When account linkine tiklar
      And email kutusuna "toValidMail" girer
      And password kutusuna "toValidPassword" girer
      And signIn butonuna tiklar
      Then basarili olarak giris yapabildigini test eder
      And 2 saniye bekler
      When sayfayi asagi kaydirir
      And logout butonuna tiklar
      And sayfayi kapatir
