Tymoteusz Szukała 164343
Maksymilian Kuśnierz 164044

# BoardGameAdvisor

System z baza wiedzy, ktory na podstawie dialogu z uzytkownikiem poleca gre planszowa
wedlug schematu "How to choose the perfect board game" (48 pytan, 49 gier).

## Środowisko

- Eclipse IDE 2021-09 (4.21) z wtyczka JBoss Drools 7.46.0.Final
- Java JDK 11
- Drools Runtime 7.46.0.Final

## Uruchomienie

1. File -> Import -> General -> Existing Projects into Workspace, wskazac folder projektu.
2. Uruchomic klase `com.sample.DroolsTest` (Run As -> Java Application).

## Struktura

- `src/main/resources/com/sample/rules/Sample.drl` - baza wiedzy: typy danych, funkcje `ask` i `recommend`, wszystkie reguly
- `src/main/java/com/sample/Gui.java` - ogolne okienka Swing (pytanie z radio buttonami, komunikat)
- `src/main/java/com/sample/DroolsTest.java` - uruchomienie sesji Drools
