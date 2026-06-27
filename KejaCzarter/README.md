# KejaCzarter

Prosty projekt zaliczeniowy w Javie: system rezerwacji czarteru jachtów.

## Technologie

- Java 17
- Spring Boot
- Maven
- Thymeleaf
- Spring Data JPA
- H2 Database
- HTML + CSS

## Funkcje

- strona główna,
- lista trzech jachtów,
- formularz rezerwacji,
- zapis rezerwacji do bazy H2,
- podgląd listy rezerwacji.

## Jak uruchomić

1. Otwórz projekt w IntelliJ IDEA.
2. Poczekaj, aż Maven pobierze zależności.
3. Uruchom klasę `KejaCzarterApplication`.
4. Wejdź w przeglądarce na adres:

```text
http://localhost:8080
```

## H2 Console

Adres:

```text
http://localhost:8080/h2-console
```

Dane logowania:

```text
JDBC URL: jdbc:h2:mem:kejadb
User: sa
Password: puste
```
