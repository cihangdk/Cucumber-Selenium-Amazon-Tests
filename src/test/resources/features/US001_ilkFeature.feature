Feature: US001 Amazon Sayfasi Testi
  Scenario: AC01 Arama kutusunda ipad aratilir
Given Kullanici amazon sayfasina gider
When Kullanici amazon sayfasina gittigini test eder
Then Kullanici arama kutusunda ipad aratir
And Kullanici basligin ipad icerdigini test eder
And Kullanici arama sonucunda ipad icerdigini test eder
And Kullanici sayfayi kapatir

Scenario: AC02 Arama kutusunda samsung aratir
Given Kullanici amazon sayfasina gider
When Kullanici amazon sayfasina gittigini test eder
Then Kullanici arama kutusunda samsung aratir
And Kullanici basligin samsung icerdigini test eder
And Kullanici arama sonucunda samsung icerdigini test eder
And Kullanici sayfayi kapatir