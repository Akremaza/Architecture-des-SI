-- MariaDB dump 10.19  Distrib 10.4.32-MariaDB, for Win64 (AMD64)
--
-- Host: localhost    Database: autoloc_test
-- ------------------------------------------------------
-- Server version	10.4.32-MariaDB

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `agence`
--

DROP TABLE IF EXISTS `agence`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `agence` (
  `id_agence` bigint(20) NOT NULL AUTO_INCREMENT,
  `adresse` varchar(255) DEFAULT NULL,
  `nom` varchar(255) DEFAULT NULL,
  `telephone` varchar(255) DEFAULT NULL,
  `ville` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id_agence`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `agence`
--

LOCK TABLES `agence` WRITE;
/*!40000 ALTER TABLE `agence` DISABLE KEYS */;
INSERT INTO `agence` VALUES (1,'12 Avenue Habib Bourguiba','AutoLoc Tunis Centre','71000001','Tunis'),(2,'45 Boulevard du 14 Janvier','AutoLoc Sousse','73000002','Sousse'),(3,'8 Route de Tunis','AutoLoc Sfax','74000003','Sfax');
/*!40000 ALTER TABLE `agence` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `client`
--

DROP TABLE IF EXISTS `client`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `client` (
  `date_inscription` date DEFAULT NULL,
  `id_client` bigint(20) NOT NULL AUTO_INCREMENT,
  `email` varchar(255) DEFAULT NULL,
  `nom` varchar(255) DEFAULT NULL,
  `num_permis` varchar(255) DEFAULT NULL,
  `prenom` varchar(255) DEFAULT NULL,
  `telephone` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id_client`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `client`
--

LOCK TABLES `client` WRITE;
/*!40000 ALTER TABLE `client` DISABLE KEYS */;
INSERT INTO `client` VALUES ('2025-03-10',1,'ahmed.haddad@mail.tn','Haddad','P-123456','Ahmed','22111222'),('2025-09-01',2,'salma.jaziri@mail.tn','Jaziri','P-654321','Salma','55333444'),('2026-01-20',3,'karim.bouzid@mail.tn','Bouzid','P-112233','Karim','98555666');
/*!40000 ALTER TABLE `client` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `contrat`
--

DROP TABLE IF EXISTS `contrat`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `contrat` (
  `date_signature` date DEFAULT NULL,
  `montant_total` decimal(38,2) DEFAULT NULL,
  `valide` bit(1) NOT NULL,
  `id_contrat` bigint(20) NOT NULL AUTO_INCREMENT,
  `reservation_id_reservation` bigint(20) DEFAULT NULL,
  PRIMARY KEY (`id_contrat`),
  UNIQUE KEY `UK_qdouyvs97w6hs8oc178hp14fn` (`reservation_id_reservation`),
  CONSTRAINT `FKl3khtw11ygasg6ae0qv1mpfry` FOREIGN KEY (`reservation_id_reservation`) REFERENCES `reservation` (`id_reservation`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `contrat`
--

LOCK TABLES `contrat` WRITE;
/*!40000 ALTER TABLE `contrat` DISABLE KEYS */;
INSERT INTO `contrat` VALUES ('2026-11-16',600.00,'',1,1),('2026-11-17',980.00,'',2,2);
/*!40000 ALTER TABLE `contrat` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `employe`
--

DROP TABLE IF EXISTS `employe`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `employe` (
  `agence_id_agence` bigint(20) DEFAULT NULL,
  `id_employe` bigint(20) NOT NULL AUTO_INCREMENT,
  `nom` varchar(255) DEFAULT NULL,
  `prenom` varchar(255) DEFAULT NULL,
  `role` enum('AGENT','MANAGER') DEFAULT NULL,
  PRIMARY KEY (`id_employe`),
  KEY `FKfydt4bdn1l66w8q1ra8owp953` (`agence_id_agence`),
  CONSTRAINT `FKfydt4bdn1l66w8q1ra8owp953` FOREIGN KEY (`agence_id_agence`) REFERENCES `agence` (`id_agence`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `employe`
--

LOCK TABLES `employe` WRITE;
/*!40000 ALTER TABLE `employe` DISABLE KEYS */;
INSERT INTO `employe` VALUES (1,1,'Ben Ali','Sami','MANAGER'),(1,2,'Trabelsi','Ines','AGENT'),(2,3,'Gharbi','Youssef','MANAGER'),(3,4,'Mansour','Amel','AGENT');
/*!40000 ALTER TABLE `employe` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `equipement`
--

DROP TABLE IF EXISTS `equipement`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `equipement` (
  `id_equipement` bigint(20) NOT NULL AUTO_INCREMENT,
  `libelle` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id_equipement`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `equipement`
--

LOCK TABLES `equipement` WRITE;
/*!40000 ALTER TABLE `equipement` DISABLE KEYS */;
INSERT INTO `equipement` VALUES (1,'GPS'),(2,'Siège bébé'),(3,'Climatisation'),(4,'Galerie de toit');
/*!40000 ALTER TABLE `equipement` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `maintenance`
--

DROP TABLE IF EXISTS `maintenance`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `maintenance` (
  `date_debut` date DEFAULT NULL,
  `date_fin` date DEFAULT NULL,
  `id_maintenance` bigint(20) NOT NULL AUTO_INCREMENT,
  `vehicule_id_vehicule` bigint(20) DEFAULT NULL,
  `description` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id_maintenance`),
  KEY `FK8dnubj93blb22dqhm9irlowe2` (`vehicule_id_vehicule`),
  CONSTRAINT `FK8dnubj93blb22dqhm9irlowe2` FOREIGN KEY (`vehicule_id_vehicule`) REFERENCES `vehicule` (`id_vehicule`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `maintenance`
--

LOCK TABLES `maintenance` WRITE;
/*!40000 ALTER TABLE `maintenance` DISABLE KEYS */;
INSERT INTO `maintenance` VALUES ('2026-11-15','2026-11-22',1,5,'Vidange et changement des plaquettes de frein');
/*!40000 ALTER TABLE `maintenance` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `paiement`
--

DROP TABLE IF EXISTS `paiement`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `paiement` (
  `date_paiement` date DEFAULT NULL,
  `montant` decimal(38,2) DEFAULT NULL,
  `contrat_id_contrat` bigint(20) DEFAULT NULL,
  `id_paiement` bigint(20) NOT NULL AUTO_INCREMENT,
  `mode_paiement` enum('CARTE','ESPECES','VIREMENT') DEFAULT NULL,
  PRIMARY KEY (`id_paiement`),
  KEY `FKmkvgy277gmjwe92vx1r707nq7` (`contrat_id_contrat`),
  CONSTRAINT `FKmkvgy277gmjwe92vx1r707nq7` FOREIGN KEY (`contrat_id_contrat`) REFERENCES `contrat` (`id_contrat`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `paiement`
--

LOCK TABLES `paiement` WRITE;
/*!40000 ALTER TABLE `paiement` DISABLE KEYS */;
INSERT INTO `paiement` VALUES ('2026-11-16',300.00,1,1,'CARTE'),('2026-11-20',300.00,1,2,'ESPECES'),('2026-11-17',980.00,2,3,'VIREMENT');
/*!40000 ALTER TABLE `paiement` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `reservation`
--

DROP TABLE IF EXISTS `reservation`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `reservation` (
  `date_debut` date DEFAULT NULL,
  `date_fin` date DEFAULT NULL,
  `client_id_client` bigint(20) DEFAULT NULL,
  `id_reservation` bigint(20) NOT NULL AUTO_INCREMENT,
  `vehicule_id_vehicule` bigint(20) DEFAULT NULL,
  `statut` enum('EN_ATTENTE','CONFIRMEE','ANNULEE','TERMINEE') DEFAULT NULL,
  PRIMARY KEY (`id_reservation`),
  KEY `FK3n2p75a8yexgnchlxy23v1h1g` (`client_id_client`),
  KEY `FK8j6c6w5yeu8g1fcn6b9q5ctke` (`vehicule_id_vehicule`),
  CONSTRAINT `FK3n2p75a8yexgnchlxy23v1h1g` FOREIGN KEY (`client_id_client`) REFERENCES `client` (`id_client`),
  CONSTRAINT `FK8j6c6w5yeu8g1fcn6b9q5ctke` FOREIGN KEY (`vehicule_id_vehicule`) REFERENCES `vehicule` (`id_vehicule`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `reservation`
--

LOCK TABLES `reservation` WRITE;
/*!40000 ALTER TABLE `reservation` DISABLE KEYS */;
INSERT INTO `reservation` VALUES ('2026-11-16','2026-11-20',1,1,2,'CONFIRMEE'),('2026-11-17','2026-11-24',2,2,7,'CONFIRMEE'),('2026-12-01','2026-12-05',3,3,3,'EN_ATTENTE');
/*!40000 ALTER TABLE `reservation` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `vehicule`
--

DROP TABLE IF EXISTS `vehicule`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `vehicule` (
  `tarif_journalier` decimal(38,2) DEFAULT NULL,
  `agence_id_agence` bigint(20) DEFAULT NULL,
  `id_vehicule` bigint(20) NOT NULL AUTO_INCREMENT,
  `immatriculation` varchar(255) DEFAULT NULL,
  `marque` varchar(255) DEFAULT NULL,
  `modele` varchar(255) DEFAULT NULL,
  `categorie` enum('CITADINE','BERLINE','SUV','UTILITAIRE') DEFAULT NULL,
  `statut` enum('DISPONIBLE','LOUE','MAINTENANCE') DEFAULT NULL,
  PRIMARY KEY (`id_vehicule`),
  KEY `FKgxa8y6ru964oj7omf4f4xee0b` (`agence_id_agence`),
  CONSTRAINT `FKgxa8y6ru964oj7omf4f4xee0b` FOREIGN KEY (`agence_id_agence`) REFERENCES `agence` (`id_agence`)
) ENGINE=InnoDB AUTO_INCREMENT=8 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `vehicule`
--

LOCK TABLES `vehicule` WRITE;
/*!40000 ALTER TABLE `vehicule` DISABLE KEYS */;
INSERT INTO `vehicule` VALUES (80.00,1,1,'210 TU 1234','Renault','Clio','CITADINE','DISPONIBLE'),(150.00,1,2,'215 TU 5678','Peugeot','508','BERLINE','LOUE'),(200.00,1,3,'220 TU 9012','Kia','Sportage','SUV','DISPONIBLE'),(85.00,2,4,'212 TU 3456','Volkswagen','Polo','CITADINE','DISPONIBLE'),(190.00,2,5,'218 TU 7890','Hyundai','Tucson','SUV','MAINTENANCE'),(120.00,3,6,'223 TU 2345','Fiat','Doblo','UTILITAIRE','DISPONIBLE'),(140.00,3,7,'225 TU 6789','Toyota','Corolla','BERLINE','LOUE');
/*!40000 ALTER TABLE `vehicule` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `vehicule_equipements`
--

DROP TABLE IF EXISTS `vehicule_equipements`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `vehicule_equipements` (
  `equipements_id_equipement` bigint(20) NOT NULL,
  `vehicules_id_vehicule` bigint(20) NOT NULL,
  KEY `FK4j1gu1h42r2fdohpthkmyjpid` (`equipements_id_equipement`),
  KEY `FKk0y4hnu0881gs15wsr8m0tmee` (`vehicules_id_vehicule`),
  CONSTRAINT `FK4j1gu1h42r2fdohpthkmyjpid` FOREIGN KEY (`equipements_id_equipement`) REFERENCES `equipement` (`id_equipement`),
  CONSTRAINT `FKk0y4hnu0881gs15wsr8m0tmee` FOREIGN KEY (`vehicules_id_vehicule`) REFERENCES `vehicule` (`id_vehicule`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `vehicule_equipements`
--

LOCK TABLES `vehicule_equipements` WRITE;
/*!40000 ALTER TABLE `vehicule_equipements` DISABLE KEYS */;
INSERT INTO `vehicule_equipements` VALUES (3,1),(1,2),(3,2),(1,3),(2,3),(3,3),(3,4),(1,5),(3,5),(4,6),(1,7),(3,7);
/*!40000 ALTER TABLE `vehicule_equipements` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-11-25 12:08:28
