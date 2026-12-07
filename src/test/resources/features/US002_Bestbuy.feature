Feature: BestBuy Sayfasi Testi
  Scenario: AC01 Bestbuy sayfasinda ürün aratma testi
    Given Kullanici Bestbuy sayfasina gider
    But Kullanici cıkan ulkelerden Kanadayı secer
    When Kullanici arama kutusunda iphone aratir
    Then Kullanici sonuc yazisinda iphone icerdigini test eder
    And Kullanici sayfayi kapatir

