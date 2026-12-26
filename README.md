# Softverski sistem za upravljanje auto-servisom

Klijent-server desktop aplikacija u Javi za vođenje poslovanja auto-servisa: računi i njihove stavke,
vlasnici vozila, automehaničari, smene, tipovi usluga i mesta.

![Glavna forma](docs/glavna-forma.png)

## Tehnologije

Java 17, Swing, TCP soketi (serijalizacija objekata), JDBC, MySQL, NetBeans (Ant)

## Struktura

| Projekat | Uloga |
|---|---|
| `SEMINARSKI_COMMON` | domenske klase i klase za komunikaciju (`Zahtev`, `Odgovor`, `Operacija`) |
| `SEMINARSKI_SERVER` | server, sistemske operacije (po jedna klasa za svaku) i pristup bazi |
| `SEMINARSKI_KLIJENT` | Swing forme, kontroleri i komunikacija sa serverom |
| `baza/auto-servis.sql` | šema baze i probni podaci |

Klijent šalje serveru `Zahtev` preko soketa (port 9999). Server za svakog klijenta pokreće posebnu nit,
izvršava sistemsku operaciju u okviru transakcije i vraća `Odgovor`.

## Pokretanje

Potrebni su JDK 17+, MySQL 8+ i NetBeans.

1. Napraviti bazu: `mysql -u root -p < baza/auto-servis.sql`
2. Preuzeti [MySQL Connector/J 9.5.0](https://dev.mysql.com/downloads/connector/j/) i staviti
   `mysql-connector-j-9.5.0.jar` u folder `lib/`.
3. Po potrebi izmeniti korisnika i lozinku za bazu u `SEMINARSKI_SERVER/config/config.properties`.
4. U NetBeans-u otvoriti sva tri projekta i uraditi *Clean and Build*, prvo za `SEMINARSKI_COMMON`.
5. Pokrenuti `SEMINARSKI_SERVER` i kliknuti „Pokreni server“.
6. Pokrenuti `SEMINARSKI_KLIJENT` i prijaviti se probnim nalogom `dl@gmail.com` / `dl`.
