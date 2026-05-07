Feature: US1009 Kullanici listede verilen gecersiz bilgilerle giris yapamaz
  

  
  Scenario Outline: TC16 kullanici listede verilen gecersiz bilgilerle giris yapamamali
    
    
    Given kullanici "toUrl" anasayfaya gider
    When account linkine tiklar
    And email kutusuna liste olarak "<verilenEmail>" girer
    And password kutusuna liste olarak "<verilenPassword>" girer
    And signIn butonuna tiklar
    Then 2 saniye bekler
    And basarili olarak giris yapamadigini test eder
    And sayfayi kapatir


    Examples:

      |verilenEmail    		|verilenPassword    |
      |esra@fmail.com  		|1234555            |
      |gamze@gmail.com 	    |mesela123          |
      |zehra@zmail.com 	    |asdf4321           |
      |ayca@amail.com  	    |6543241tre65       |
      |gulnur@gmail.com	    |123ert678          |
