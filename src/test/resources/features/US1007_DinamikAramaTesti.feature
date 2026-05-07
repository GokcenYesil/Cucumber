Feature: US1007_Kullanici belirlenen kelimeyle arama yapip urunun bulundugunu test eder


  Scenario: TC14 Kullanici belirlenen kelimeyle arama yaptigi urunun bulundugunu test edebilmeli

    Given kullanici "toUrl" anasayfaya gider
    When arama kutusuna belirlenen kelimeyi yazip aratir
    Then ilk urunu tiklar
    And urun isminde case sensitive olmadan belirlenen kelime oldugunu test eder
    And sayfayi kapatir
