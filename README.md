# Implementacja zadania rekrutacyjnego — FileCabinet

## Opis projektu
Repozytorium zawiera rozwiązanie zadania rekrutacyjnego na stanowisko **Junior Java Developer** w firmie **Horus**. Głównym celem było zaimplementowanie metod klasy `FileCabinet`, zarządzającej hierarchiczną strukturą folderów.

## Zaimplementowane funkcjonalności
Zgodnie z interfejsem `Cabinet`, zaimplementowano następujące metody:
* `findFolderByName(String name)` — wyszukiwanie folderu po nazwie (zwraca `Optional`).
* `findFoldersBySize(String size)` — zwracanie listy folderów o określonym rozmiarze (SMALL, MEDIUM, LARGE).
* `count()` — zliczanie wszystkich obiektów w strukturze, w tym elementów zagnieżdżonych (MultiFolder).

## Podejście techniczne
* **Algorytmy**: Wykorzystano rekurencję do głębokiego przeszukiwania struktur zagnieżdżonych (wzorzec projektowy Kompozyt).
* **Bezpieczeństwo**: Kod jest odporny na parametry `null` oraz puste ciągi znaków. Konstruktor zapewnia bezpieczną inicjalizację listy.
* **Optymalizacja**: Logika została zaimplementowana w sposób zwięzły, z zachowaniem zasady DRY.

## Testy Jednostkowe
Do projektu dołączono zestaw testów JUnit 5, weryfikujących:
* Poprawność przeszukiwania struktur wielopoziomowych.
* Obsługę przypadków brzegowych.
* **Odporność na cykliczne referencje** (circular references).

## Struktura projektu
- `src/main/java` — klasy źródłowe i interfejsy.
- `src/test/java` — testy jednostkowe oraz helpery testowe.
- `pom.xml` — konfiguracja projektu Maven.

## Instrukcja uruchomienia
Aby uruchomić testy, należy wykonać komendę:
```bash
mvn test