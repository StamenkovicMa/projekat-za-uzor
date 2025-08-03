/*
SQLyog Community v13.3.0 (64 bit)
MySQL - 10.4.32-MariaDB : Database - iznajmljivanjevozila
*********************************************************************
*/

/*!40101 SET NAMES utf8 */;

/*!40101 SET SQL_MODE=''*/;

/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;
CREATE DATABASE /*!32312 IF NOT EXISTS*/`iznajmljivanjevozila` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci */;

USE `iznajmljivanjevozila`;

/*Table structure for table `automobil` */

DROP TABLE IF EXISTS `automobil`;

CREATE TABLE `automobil` (
  `idAutomobila` int(11) NOT NULL AUTO_INCREMENT,
  `marka` varchar(50) NOT NULL,
  `model` varchar(50) NOT NULL,
  `predjeniKm` int(11) NOT NULL,
  PRIMARY KEY (`idAutomobila`)
) ENGINE=InnoDB AUTO_INCREMENT=20 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

/*Data for the table `automobil` */

insert  into `automobil`(`idAutomobila`,`marka`,`model`,`predjeniKm`) values 
(1,'Renault','Clio',123520),
(2,'Skoda','Fabia',99600),
(3,'Skoda','Kodiaq',83450),
(4,'Fiat','500',56230),
(5,'Mercedes','Vito',140500),
(6,'Audi','A3',162540),
(7,'Audi','A6',63333),
(8,'BMW','1',180525),
(9,'BMW','X5',196587),
(10,'BMW','X1',64544),
(11,'Audi','Q5',210444),
(12,'Honda','CRV',99956),
(13,'Skoda','Octavia',77752),
(14,'Skoda','Superb',96355),
(15,'Nissan','Juke',65412),
(16,'Nissan','Micra',23654),
(17,'Fiat','Tipo',66887),
(18,'Audi','A4',84200),
(19,'Renault','Megan',21005);

/*Table structure for table `dispecer` */

DROP TABLE IF EXISTS `dispecer`;

CREATE TABLE `dispecer` (
  `idDispecera` int(11) NOT NULL AUTO_INCREMENT,
  `ime` varchar(50) NOT NULL,
  `prezime` varchar(50) NOT NULL,
  `email` varchar(50) NOT NULL,
  `sifra` varchar(50) NOT NULL,
  PRIMARY KEY (`idDispecera`)
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

/*Data for the table `dispecer` */

insert  into `dispecer`(`idDispecera`,`ime`,`prezime`,`email`,`sifra`) values 
(1,'Marko','Milosevic','marko.rentacar@gmail.com','Marko.rc'),
(2,'Ana','Samardzic','ana.rentacar@gmail.com','Ana.rc'),
(3,'Milos','Ilic','milos.rentacar@gmail.com','Milos.rc'),
(4,'Stefan','Kovacevic','stefan.rentacar@gmail.com','Stefan.rc'),
(5,'Kosta','Stefanovic','kosta.rentacar@gmail.com','Kosta.rc'),
(6,'Elena','Krstic','elena.rentacar@gmail.com','Elena.rc');

/*Table structure for table `klijent` */

DROP TABLE IF EXISTS `klijent`;

CREATE TABLE `klijent` (
  `idKlijenta` int(11) NOT NULL AUTO_INCREMENT,
  `ime` varchar(50) NOT NULL,
  `prezime` varchar(50) NOT NULL,
  `brojTelefona` varchar(50) NOT NULL,
  `licniDokument` int(11) NOT NULL,
  PRIMARY KEY (`idKlijenta`),
  KEY `licniDokument` (`licniDokument`),
  CONSTRAINT `klijent_ibfk_1` FOREIGN KEY (`licniDokument`) REFERENCES `licnidokument` (`idDokumenta`)
) ENGINE=InnoDB AUTO_INCREMENT=24 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

/*Data for the table `klijent` */

insert  into `klijent`(`idKlijenta`,`ime`,`prezime`,`brojTelefona`,`licniDokument`) values 
(1,'Una','Ilic','+38163258963',1),
(2,'Marko','Zivanovic','+38164528741',2),
(3,'Sinisa','Knezevic','+38163254136',3),
(4,'Vladimir','Jeremic','+38169002583',4),
(5,'Tiodor','Pavicevic','+38162145666',5),
(6,'Lazar','Stojakovic','+38163255414',6),
(7,'Nenad','Bukumirovic','+38162001448',7),
(8,'Danijela','Ljujic','+381637709256',8),
(17,'Ana','Markovic','+38163852369',14),
(18,'Milos','Crnomarkovic','+38165258741',15),
(19,'Uros','Savic','+38162314528',16),
(20,'Sasa','Milic','+381647896321',17),
(21,'Stasa','Perisic','+38169874521',18),
(23,'Anastasija','Dimic','+3816585697',21);

/*Table structure for table `licnidokument` */

DROP TABLE IF EXISTS `licnidokument`;

CREATE TABLE `licnidokument` (
  `idDokumenta` int(11) NOT NULL AUTO_INCREMENT,
  `tipDokumenta` varchar(50) NOT NULL,
  `brojDokumenta` int(50) NOT NULL,
  PRIMARY KEY (`idDokumenta`)
) ENGINE=InnoDB AUTO_INCREMENT=23 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

/*Data for the table `licnidokument` */

insert  into `licnidokument`(`idDokumenta`,`tipDokumenta`,`brojDokumenta`) values 
(1,'Licna karta',55965412),
(2,'Pasos',55478268),
(3,'Pasos',85546284),
(4,'Pasos',18645231),
(5,'Licna karta',66332515),
(6,'Licna karta',87623140),
(7,'Pasos',56321407),
(8,'Pasos',78961236),
(9,'Licna karta',32166489),
(10,'Licna karta',85217212),
(11,'Licna karta',41220368),
(12,'Licna karta',99874562),
(13,'Pasos',458962),
(14,'Licna karta',485693),
(15,'Pasos',856974),
(16,'Licna karta',87469),
(17,'Pasos',321456),
(18,'Pasos',2233654),
(19,'Licna karta',1123360),
(20,'Pasos',-1),
(21,'Licna karta',7785214),
(22,'Pasos',8745236);

/*Table structure for table `stavkaugovora` */

DROP TABLE IF EXISTS `stavkaugovora`;

CREATE TABLE `stavkaugovora` (
  `ugovoronajmu` int(11) NOT NULL,
  `rbStavke` int(11) NOT NULL,
  `cenaNajma` int(11) NOT NULL,
  `pocetniKm` int(11) NOT NULL,
  PRIMARY KEY (`ugovoronajmu`,`rbStavke`),
  CONSTRAINT `stavkaugovora_ibfk_1` FOREIGN KEY (`ugovoronajmu`) REFERENCES `ugovoronajmu` (`idUgovora`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

/*Data for the table `stavkaugovora` */

insert  into `stavkaugovora`(`ugovoronajmu`,`rbStavke`,`cenaNajma`,`pocetniKm`) values 
(1,1,25,1025554),
(2,1,30,99852),
(2,2,60,21544),
(3,1,20,210005),
(4,1,35,652221);

/*Table structure for table `termindezurstva` */

DROP TABLE IF EXISTS `termindezurstva`;

CREATE TABLE `termindezurstva` (
  `idTerminDezurstva` int(11) NOT NULL AUTO_INCREMENT,
  `tipDezursva` varchar(50) NOT NULL,
  `trajanjeDezurstva` int(11) NOT NULL,
  PRIMARY KEY (`idTerminDezurstva`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

/*Data for the table `termindezurstva` */

insert  into `termindezurstva`(`idTerminDezurstva`,`tipDezursva`,`trajanjeDezurstva`) values 
(1,'prva smena',8),
(2,'druga smena',8),
(3,'treca smena',8),
(4,'medjusmena',8);

/*Table structure for table `ugovoronajmu` */

DROP TABLE IF EXISTS `ugovoronajmu`;

CREATE TABLE `ugovoronajmu` (
  `idUgovora` int(11) NOT NULL AUTO_INCREMENT,
  `datumNajma` date NOT NULL,
  `duzinaNajma` int(11) NOT NULL,
  `dispecer` int(11) DEFAULT NULL,
  `klijent` int(11) DEFAULT NULL,
  `automobil` int(11) DEFAULT NULL,
  PRIMARY KEY (`idUgovora`),
  KEY `dispecer` (`dispecer`),
  KEY `klijent` (`klijent`),
  KEY `automobil` (`automobil`),
  CONSTRAINT `ugovoronajmu_ibfk_1` FOREIGN KEY (`dispecer`) REFERENCES `dispecer` (`idDispecera`),
  CONSTRAINT `ugovoronajmu_ibfk_2` FOREIGN KEY (`klijent`) REFERENCES `klijent` (`idKlijenta`),
  CONSTRAINT `ugovoronajmu_ibfk_3` FOREIGN KEY (`automobil`) REFERENCES `automobil` (`idAutomobila`)
) ENGINE=InnoDB AUTO_INCREMENT=19 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

/*Data for the table `ugovoronajmu` */

insert  into `ugovoronajmu`(`idUgovora`,`datumNajma`,`duzinaNajma`,`dispecer`,`klijent`,`automobil`) values 
(1,'2024-06-13',6,1,2,14),
(2,'2024-08-23',12,1,6,2),
(3,'2024-09-17',10,3,7,6),
(4,'2024-09-11',30,5,4,8),
(5,'2024-05-15',2,4,3,5),
(10,'2024-09-04',5,6,8,1),
(12,'2023-01-28',10,6,3,6),
(13,'2024-09-20',25,5,21,4),
(14,'2025-01-28',15,2,5,4),
(15,'2025-01-24',10,5,19,13),
(17,'2024-09-11',3,3,2,7),
(18,'2024-05-27',25,2,19,12);

/*Table structure for table `zaposlenitermin` */

DROP TABLE IF EXISTS `zaposlenitermin`;

CREATE TABLE `zaposlenitermin` (
  `datumDezurstva` date NOT NULL,
  `dispecer` int(11) NOT NULL,
  `terminDezurstva` int(11) NOT NULL,
  PRIMARY KEY (`datumDezurstva`,`dispecer`,`terminDezurstva`),
  KEY `dispecer` (`dispecer`),
  KEY `terminDezurstva` (`terminDezurstva`),
  CONSTRAINT `zaposlenitermin_ibfk_1` FOREIGN KEY (`dispecer`) REFERENCES `dispecer` (`idDispecera`),
  CONSTRAINT `zaposlenitermin_ibfk_2` FOREIGN KEY (`terminDezurstva`) REFERENCES `termindezurstva` (`idTerminDezurstva`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

/*Data for the table `zaposlenitermin` */

insert  into `zaposlenitermin`(`datumDezurstva`,`dispecer`,`terminDezurstva`) values 
('0000-00-00',5,1),
('2025-01-06',1,1),
('2025-01-06',2,3),
('2025-01-06',3,1),
('2025-01-06',4,2),
('2025-01-07',1,2),
('2025-01-07',2,3);

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;
