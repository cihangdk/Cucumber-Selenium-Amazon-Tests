Feature: Google Sayfasi Arama Testi

  Scenario: AC01 Google sayfasinda urun aratma
    Given Kullanici "googleUrl" sayfasina gider
    When Kullanici google arama kutusunda "laptop" aratir
    And Kullanici sayfayi kapatir