# Aranyhab Cukrászda – Java Spring Boot Beadandó (FIY9TP)

Készítette: **Kovács Ákos** (`FIY9TP`)

## Alkalmazás felépítése
- **Keretrendszer:** Java 21 / Spring Boot 3.3.5 (WAR csomagolás külső Tomcathez)
- **Adatbázis:** MySQL (`1-14-Cukrászda`: `suti`, `ar`, `tartalom` táblák + `users`, `uzenetek`)
- **Biztonság:** Spring Security (BCrypt jelszótitkosítás, Látogató / `USER` / `ADMIN` szerepkörök)
- **Nézetek és Téma:** Thymeleaf + Bootstrap 5 + egyedi reszponzív Cukrászda CSS (`style.css`)
- **Diagramok:** Chart.js (`tipus` és `mentes` megoszlás)
- **RESTful API:** `/api/sutik` (`GET`, `POST`, `PUT`, `DELETE`)

## Teszt belépési adatok
- **Admin:** `admin` / `admin123` (`ADMIN` szerepkör – CRUD menü is elérhető)
- **Felhasználó:** `user` / `user123` (`USER` szerepkör – Üzenetek menü elérhető)

## WAR csomagolás
```bash
mvn clean package -DskipTests
```
A generált csomag: `target/fiy9tp.war`
