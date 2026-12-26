-- Sema baze za softverski sistem auto-servisa (MySQL 8+)
-- Pokretanje: mysql -u root -p < baza/auto-servis.sql

CREATE DATABASE IF NOT EXISTS `auto-servis` CHARACTER SET utf8mb4;
USE `auto-servis`;

CREATE TABLE mesto (
  idMesto INT AUTO_INCREMENT PRIMARY KEY,
  nazivMesta VARCHAR(100) NOT NULL
);

CREATE TABLE vlasnikvozila (
  idVlasnik INT AUTO_INCREMENT PRIMARY KEY,
  ime VARCHAR(50) NOT NULL,
  prezime VARCHAR(50) NOT NULL,
  brojTelefona VARCHAR(30) NOT NULL,
  mesto INT NOT NULL,
  FOREIGN KEY (mesto) REFERENCES mesto(idMesto)
);

CREATE TABLE automehanicar (
  idAutomehanicar INT AUTO_INCREMENT PRIMARY KEY,
  ime VARCHAR(50) NOT NULL,
  prezime VARCHAR(50) NOT NULL,
  brojTelefona VARCHAR(30) NOT NULL,
  email VARCHAR(100) NOT NULL UNIQUE,
  datumZaposlenja DATE NOT NULL,
  password VARCHAR(100) NOT NULL
);

CREATE TABLE smena (
  idSmena INT AUTO_INCREMENT PRIMARY KEY,
  nazivSmene VARCHAR(50) NOT NULL,
  satnica DOUBLE NOT NULL
);

CREATE TABLE automehanicarsmena (
  idAS INT AUTO_INCREMENT PRIMARY KEY,
  datumSmene DATE NOT NULL,
  automehanicar INT NOT NULL,
  smena INT NOT NULL,
  FOREIGN KEY (automehanicar) REFERENCES automehanicar(idAutomehanicar),
  FOREIGN KEY (smena) REFERENCES smena(idSmena)
);

CREATE TABLE tipusluge (
  idTipUsluge INT AUTO_INCREMENT PRIMARY KEY,
  nazivUsluge VARCHAR(100) NOT NULL,
  cena DOUBLE NOT NULL
);

CREATE TABLE racun (
  idRacun INT AUTO_INCREMENT PRIMARY KEY,
  datumIzdavanja DATE NOT NULL,
  status VARCHAR(20) NOT NULL,
  automehanicar INT NOT NULL,
  vlasnikVozila INT NOT NULL,
  FOREIGN KEY (automehanicar) REFERENCES automehanicar(idAutomehanicar),
  FOREIGN KEY (vlasnikVozila) REFERENCES vlasnikvozila(idVlasnik)
);

CREATE TABLE stavkaracuna (
  rb INT NOT NULL,
  racun INT NOT NULL,
  kolicina INT NOT NULL,
  cenaUsluge DOUBLE NOT NULL,
  tipUsluge INT NOT NULL,
  PRIMARY KEY (rb, racun),
  FOREIGN KEY (racun) REFERENCES racun(idRacun),
  FOREIGN KEY (tipUsluge) REFERENCES tipusluge(idTipUsluge)
);

-- Izmisljeni probni podaci (prijava: dl@gmail.com / dl)
INSERT INTO mesto (nazivMesta) VALUES ('Beograd'), ('Novi Sad'), ('Niš');
INSERT INTO automehanicar (ime, prezime, brojTelefona, email, datumZaposlenja, password) VALUES
  ('Demo', 'Korisnik', '0600000001', 'dl@gmail.com', '2024-01-15', 'dl'),
  ('Petar', 'Petrović', '0600000002', 'petar@example.com', '2025-03-01', 'demo');
INSERT INTO vlasnikvozila (ime, prezime, brojTelefona, mesto) VALUES
  ('Marko', 'Marković', '0600000003', 1), ('Ana', 'Anić', '0600000004', 2);
INSERT INTO smena (nazivSmene, satnica) VALUES ('Prva', 600), ('Druga', 700);
INSERT INTO automehanicarsmena (datumSmene, automehanicar, smena) VALUES ('2026-01-12', 1, 1), ('2026-01-12', 2, 2);
INSERT INTO tipusluge (nazivUsluge, cena) VALUES ('Zamena ulja', 3500), ('Dijagnostika', 2500), ('Zamena kočionih pločica', 5000);
INSERT INTO racun (datumIzdavanja, status, automehanicar, vlasnikVozila) VALUES ('2026-01-12', 'aktivan', 1, 1);
INSERT INTO stavkaracuna (rb, racun, kolicina, cenaUsluge, tipUsluge) VALUES (1, 1, 1, 3500, 1), (2, 1, 1, 2500, 2);
