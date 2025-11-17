# URL Shortener (Java Spring Boot)

A simple URL shortener built with Java and Spring Boot.  
Generates short codes for long URLs and redirects visitors to the original URL. Uses H2 in-memory database for development.

## Features

- Create short URLs (6-character codes)
- Redirect short codes to original URL
- Track click counts
- H2 in-memory database (no setup)

## Tech

Java, Spring Boot, Spring Data JPA, H2, Maven, (Thymeleaf optional)

## Run

1. Clone:
```bash
git clone https://github.com/YOUR_USERNAME/url-shortener.git
cd url-shortener

2. Run:
./mvnw spring-boot:run

3. Shorten a URL (example):
POST http://localhost:8080/shorten?url=https://google.com

4. Visit Short link (example):
http://localhost:8080/abc123

H2 Console

Open:
http://localhost:8080/h2-console

JDBC URL:
jdbc:h2:mem:urlshorternerdb

Author:
Asir