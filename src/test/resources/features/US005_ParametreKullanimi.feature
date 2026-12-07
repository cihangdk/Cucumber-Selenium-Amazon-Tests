Feature: AutomationExercises Sayfasi Login Testi

  Scenario: AC01 AutomationExercises sayfasinda pozitif login testi
    Given Kullanici "automationUrl" sayfasina gider
    But Kullanici login butonuna click yapar
    When Kullanici "email1" ve "pass1" bilgilerini girer
    And Kullanici sayfayi kapatir

  Scenario: AC02 AutomationExercises sayfasinda pozitif login testi
    Given Kullanici "automationUrl" sayfasina gider
    But Kullanici login butonuna click yapar
    When Kullanici "email2" ve "pass2" bilgilerini girer
    And Kullanici sayfayi kapatir

  Scenario: AC03 AutomationExercises sayfasinda pozitif login testi
    Given Kullanici "automationUrl" sayfasina gider
    But Kullanici login butonuna click yapar
    When Kullanici "email3" ve "pass3" bilgilerini girer
    And Kullanici sayfayi kapatir