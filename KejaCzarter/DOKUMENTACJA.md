# Dokumentacja projektu KejaCzarter

## 1. Cel projektu

Celem projektu było stworzenie prostej aplikacji internetowej umożliwiającej rezerwację czarteru jachtów. Projekt został przygotowany jako aplikacja webowa w języku Java z wykorzystaniem Spring Boot.

## 2. Opis działania

Użytkownik po wejściu na stronę może przejść do oferty jachtów. Następnie wybiera konkretną jednostkę, uzupełnia formularz rezerwacji i zapisuje dane. Po poprawnym zapisaniu rezerwacji system wyświetla stronę potwierdzenia. Aplikacja umożliwia również podgląd wszystkich rezerwacji.

## 3. Funkcjonalności

- wyświetlanie strony głównej,
- wyświetlanie listy jachtów,
- prezentacja nazwy, modelu, liczby osób i ceny,
- formularz rezerwacji,
- zapis rezerwacji do bazy danych,
- wyświetlenie potwierdzenia,
- podgląd listy rezerwacji.

## 4. Technologie

- Java 17,
- Spring Boot,
- Maven,
- Spring MVC,
- Thymeleaf,
- Spring Data JPA,
- H2 Database,
- HTML,
- CSS.

## 5. Architektura MVC

Projekt wykorzystuje architekturę MVC.

### Model

Warstwa modelu opisuje dane wykorzystywane w aplikacji:

- `Yacht` - przechowuje dane jachtu,
- `Booking` - przechowuje dane rezerwacji.

### View

Warstwa widoku odpowiada za strony HTML:

- `index.html`,
- `yachts.html`,
- `booking.html`,
- `success.html`,
- `bookings.html`.

### Controller

Kontrolery obsługują żądania użytkownika:

- `HomeController`,
- `YachtController`,
- `BookingController`.

## 6. Baza danych

Aplikacja korzysta z bazy H2 działającej w pamięci. Przy starcie programu automatycznie dodawane są trzy przykładowe jachty.

## 7. Dane przykładowe

- Keja One - Nexus Revo 870 - 6 osób - 650 zł / dzień,
- Keja Two - Antila 27 - 8 osób - 750 zł / dzień,
- Keja Three - Maxus 28 - 8 osób - 850 zł / dzień.

## 8. Instrukcja uruchomienia

1. Otworzyć projekt w IntelliJ IDEA.
2. Poczekać na pobranie zależności Maven.
3. Uruchomić klasę `KejaCzarterApplication`.
4. Wejść na adres `http://localhost:8080`.

## 9. Podsumowanie

Projekt spełnia podstawowe założenia aplikacji webowej. Umożliwia przeglądanie oferty jachtów oraz zapisywanie rezerwacji. Aplikacja posiada prosty i czytelny interfejs użytkownika.
