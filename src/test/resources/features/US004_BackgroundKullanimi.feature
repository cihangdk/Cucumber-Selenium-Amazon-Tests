Feature:US001 Amazon sayfası testi
  #Feature file'lardaki senaryolarda kullanacagımız ortak adımları Background Keywordu altında toplayabiliriz
  #Her senaryodan önce devreye girer.

  Background: Amazon sayfasına gidilir
    Given Kullanici amazon sayfasina gider
    But Kullanici 2 saniye bekler
    When Kullanici amazon sayfasina gittigini test eder

  Scenario: AC01 Arama kutusunda samsung aratir
    Then Kullanici arama kutusunda "ipad" aratir
    But Kullanici 1 saniye bekler
    And Kullanici basligin "ipad" icerdigini test eder
    And Kullanici arama sonucunda "ipad" icerdigini test eder
    But Kullanici 3 saniye bekler
    And Kullanici sayfayi kapatir


  Scenario: AC02 Arama kutusunda motorola aratir
    Then Kullanici arama kutusunda "motorola" aratir
    But Kullanici 1 saniye bekler
    And Kullanici basligin "motorola" icerdigini test eder
    And Kullanici arama sonucunda "motorola" icerdigini test eder
    But Kullanici 3 saniye bekler
    And Kullanici sayfayi kapatir


  Scenario: AC03 Arama kutusunda nokia aratir
    Then Kullanici arama kutusunda "nokia" aratir
    But Kullanici 1 saniye bekler
    And Kullanici basligin "nokia" icerdigini test eder
    And Kullanici arama sonucunda "nokia" icerdigini test eder
    But Kullanici 3 saniye bekler
    And Kullanici sayfayi kapatir