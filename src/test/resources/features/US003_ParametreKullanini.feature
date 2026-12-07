Feature:US001 Amazon sayfası testi
  #Feature file'larda stepleri yazarken step içerisinde sayi ya da çift tırnak içerisinde bir metin kullanırsak
  #stepDefinition classında bu step için oluşturacağımız method parametreli bir method olur method parametreli
  #olunca step dinamik hale gelmiş olur

Scenario: AC01 Arama kutusunda samsung aratir
  Given Kullanici amazon sayfasina gider
  But Kullanici 2 saniye bekler
  When Kullanici amazon sayfasina gittigini test eder
  Then Kullanici arama kutusunda "ipad" aratir
  But Kullanici 1 saniye bekler
  And Kullanici basligin "ipad" icerdigini test eder
  And Kullanici arama sonucunda "ipad" icerdigini test eder
  But Kullanici 3 saniye bekler
  And Kullanici sayfayi kapatir


  Scenario: AC02 Arama kutusunda motorola aratir
    Given Kullanici amazon sayfasina gider
    But Kullanici 2 saniye bekler
    When Kullanici amazon sayfasina gittigini test eder
    Then Kullanici arama kutusunda "motorola" aratir
    But Kullanici 1 saniye bekler
    And Kullanici basligin "motorola" icerdigini test eder
    And Kullanici arama sonucunda "motorola" icerdigini test eder
    But Kullanici 3 saniye bekler
    And Kullanici sayfayi kapatir