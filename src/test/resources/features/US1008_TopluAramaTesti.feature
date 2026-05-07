Feature: US_1008 Kullanici toplu olarak verilen listedeki ürünleri aratir



  Scenario Outline: TC15 kullanici verilen her bir kelimenin bulunabildigini test etmelidir
    
    Given kullanici "toUrl" anasayfaya gider
    When arama kutusuna "<aranacakKelimeler>" yazip aratir
    Then arama sonucunda urun bulunabildigini test eder
    And 1 saniye bekler
    And sayfayi kapatir

    Examples:
    |aranacakKelimeler|
    |phone            |
    |samsung          |
    |apple            |
    |java             |
    |bag              |
    |travel           |
