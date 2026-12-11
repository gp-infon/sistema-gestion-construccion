CREATE DATABASE  IF NOT EXISTS `construccion-bdd` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;
USE `construccion-bdd`;
-- MySQL dump 10.13  Distrib 8.0.18, for Win64 (x86_64)
--
-- Host: localhost    Database: construccion-bdd
-- ------------------------------------------------------
-- Server version	8.0.46

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `cliente`
--

DROP TABLE IF EXISTS `cliente`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `cliente` (
  `id` int NOT NULL AUTO_INCREMENT,
  `numero_documento` varchar(20) DEFAULT NULL,
  `nombres_apellidos` varchar(200) NOT NULL,
  `direccion` varchar(200) DEFAULT NULL,
  `telefono` varchar(20) DEFAULT NULL,
  `email` varchar(100) DEFAULT NULL,
  `contrasena` varchar(255) DEFAULT NULL,
  `rol_id` int DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `numero_documento_UNIQUE` (`numero_documento`)
) ENGINE=InnoDB AUTO_INCREMENT=30 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `cliente`
--

LOCK TABLES `cliente` WRITE;
/*!40000 ALTER TABLE `cliente` DISABLE KEYS */;
INSERT INTO `cliente` VALUES (1,'1010123456','Juan Pérez','Calle 45 #12-34','3001234567','juan.perez@email.com','827ccb0eea8a706c4c34a16891f84e7b',2),(2,'1020654321','María Gómez','Carrera 15 #88-10','3109876543','maria.gomez@email.com','01cfcd4f6b8770febfb40cb906715822',2),(20,'1095483838','Juan Pérez',NULL,'3001234567','juan.perez@email.com',NULL,0),(26,'11223340','Fulanito de tal',NULL,'132412421','fulatino@correo.com','de63748e953a188b383cd7690597ba10',0);
/*!40000 ALTER TABLE `cliente` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `contratista`
--

DROP TABLE IF EXISTS `contratista`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `contratista` (
  `id` int NOT NULL AUTO_INCREMENT,
  `nombresYapellidos` varchar(100) NOT NULL,
  `numero_doc` varchar(20) NOT NULL,
  `telefono` varchar(20) NOT NULL,
  `direccion` varchar(200) NOT NULL,
  `edificio_proyecto_Codigo_proyecto` varchar(20) NOT NULL,
  `email` varchar(100) DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `numero_documento_UNIQUE` (`numero_doc`),
  KEY `fk_contratista_edificio_proyecto_idx` (`edificio_proyecto_Codigo_proyecto`),
  CONSTRAINT `fk_contratista_edificio_proyecto` FOREIGN KEY (`edificio_proyecto_Codigo_proyecto`) REFERENCES `edificio` (`codigo_proyecto`) ON DELETE RESTRICT ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `contratista`
--

LOCK TABLES `contratista` WRITE;
/*!40000 ALTER TABLE `contratista` DISABLE KEYS */;
INSERT INTO `contratista` VALUES (1,'Antonio','10953242432','231312313','32w3-5OC','PROY-001','Antonia@gmail.com'),(2,'Lucia','1095746382','13213','321-4C','PROY-001','Lucia@gmail.com'),(8,'Marco','231311','312313','324d2-4C','PROY-003','Marco@gmail.com');
/*!40000 ALTER TABLE `contratista` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `edificio`
--

DROP TABLE IF EXISTS `edificio`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `edificio` (
  `codigo_proyecto` varchar(20) NOT NULL,
  `direccion_terreno` varchar(200) NOT NULL,
  `tipo_edificio` varchar(50) NOT NULL,
  `numeroPisos` int NOT NULL,
  `fecha_inicio` date NOT NULL,
  `fecha_final` date NOT NULL,
  `cliente_id` int NOT NULL,
  PRIMARY KEY (`codigo_proyecto`),
  KEY `fk_edificio_proyecto_cliente_idx` (`cliente_id`),
  CONSTRAINT `fk_edificio_proyecto_cliente` FOREIGN KEY (`cliente_id`) REFERENCES `cliente` (`id`) ON DELETE RESTRICT ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `edificio`
--

LOCK TABLES `edificio` WRITE;
/*!40000 ALTER TABLE `edificio` DISABLE KEYS */;
INSERT INTO `edificio` VALUES ('PROY-001','Av. Las Palmas #50-20','Residencial',12,'2026-01-15','2026-12-20',1),('PROY-002','Av. Las Palmas #50-25','Residencial',12,'2026-01-12','2026-12-20',2),('PROY-003','32e2ee','Comercial',12,'2026-11-06','2026-11-30',1);
/*!40000 ALTER TABLE `edificio` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `etapas`
--

DROP TABLE IF EXISTS `etapas`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `etapas` (
  `id` int unsigned NOT NULL AUTO_INCREMENT,
  `codigo_proyecto` varchar(20) NOT NULL,
  `nombre_etapa` varchar(100) NOT NULL,
  `estado_etapa` varchar(50) NOT NULL DEFAULT 'Pendiente',
  `fecha_inicio` date NOT NULL,
  `fecha_fin` date DEFAULT NULL,
  `costoManoDeObra` decimal(14,2) unsigned NOT NULL DEFAULT '0.00',
  `materiales_etapa` int DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `fk_etapas_proyecto_edificio_idx` (`codigo_proyecto`),
  CONSTRAINT `fk_etapas_proyecto_edificio` FOREIGN KEY (`codigo_proyecto`) REFERENCES `edificio` (`codigo_proyecto`) ON DELETE RESTRICT ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `etapas`
--

LOCK TABLES `etapas` WRITE;
/*!40000 ALTER TABLE `etapas` DISABLE KEYS */;
INSERT INTO `etapas` VALUES (1,'PROY-002','Cimentación y Estructura','En Proceso','2026-01-15','2026-03-15',15000000.00,2000),(3,'PROY-002','Excavación','Completado','2026-03-01','2026-03-28',5000000.00,5631),(8,'PROY-001','Compactacion','Pendiente','2026-09-01','2027-03-02',14123123.00,234555),(9,'PROY-003','Cimentacion','Pendiente','2026-04-01','2027-03-31',293842.00,123455);
/*!40000 ALTER TABLE `etapas` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `materiales`
--

DROP TABLE IF EXISTS `materiales`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `materiales` (
  `id` int unsigned NOT NULL AUTO_INCREMENT,
  `codigo_material` varchar(50) NOT NULL,
  `nombre_material` varchar(150) NOT NULL,
  `unidad_medida` varchar(30) NOT NULL,
  `tipo_material` varchar(50) NOT NULL,
  `porcentaje_iva` decimal(5,2) unsigned NOT NULL DEFAULT '0.00',
  `precioUnitarioBase` decimal(12,2) unsigned NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `codigo_material_UNIQUE` (`codigo_material`)
) ENGINE=InnoDB AUTO_INCREMENT=8 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `materiales`
--

LOCK TABLES `materiales` WRITE;
/*!40000 ALTER TABLE `materiales` DISABLE KEYS */;
INSERT INTO `materiales` VALUES (1,'MAT-CEM-01','Cemento Gris 50kg','Bul','Nacional',19.00,32000.00),(2,'MAT-VAR-02','Varilla de Acero 1/2\"','Unidad','Importado',19.00,28000.00),(3,'MAT-LAD-03','Ladrillo Limpio 6 Huecos','Millar','Importado',19.00,650000.00),(7,'Ace-00','Acero Galvanizado','Acero 9.5 grosor','Nacional',20.00,14000.00);
/*!40000 ALTER TABLE `materiales` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `materiales_etapa`
--

DROP TABLE IF EXISTS `materiales_etapa`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `materiales_etapa` (
  `id` int unsigned NOT NULL AUTO_INCREMENT,
  `etapa_id` int unsigned NOT NULL,
  `materiales_id` int unsigned NOT NULL,
  `cantidad` int NOT NULL,
  `precio_unitario` int NOT NULL,
  `porcentaje_iva` decimal(5,2) unsigned NOT NULL DEFAULT '0.00',
  `subtotal_sin_iva` decimal(15,2) GENERATED ALWAYS AS ((`cantidad` * `precio_unitario`)) STORED,
  `monto_iva` decimal(15,2) GENERATED ALWAYS AS ((((`cantidad` * `precio_unitario`) * `porcentaje_iva`) / 100)) STORED,
  `total_con_iva` decimal(15,2) GENERATED ALWAYS AS (((`cantidad` * `precio_unitario`) * (1 + (`porcentaje_iva` / 100)))) STORED,
  PRIMARY KEY (`id`),
  KEY `fk_materiales_etapa_materiales_idx` (`materiales_id`),
  KEY `fk_materiales_etapa_etapas_idx` (`etapa_id`),
  CONSTRAINT `fk_materiales_etapa_etapas` FOREIGN KEY (`etapa_id`) REFERENCES `etapas` (`id`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `fk_materiales_etapa_materiales` FOREIGN KEY (`materiales_id`) REFERENCES `materiales` (`id`) ON DELETE RESTRICT ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=13 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `materiales_etapa`
--

LOCK TABLES `materiales_etapa` WRITE;
/*!40000 ALTER TABLE `materiales_etapa` DISABLE KEYS */;
INSERT INTO `materiales_etapa` (`id`, `etapa_id`, `materiales_id`, `cantidad`, `precio_unitario`, `porcentaje_iva`) VALUES (1,1,1,150,32000,19.00),(2,9,2,50,31500,19.00),(3,3,1,50,31500,19.00),(10,9,7,300,14000,20.00),(12,8,1,124564,32000,15.00);
/*!40000 ALTER TABLE `materiales_etapa` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `trabajador`
--

DROP TABLE IF EXISTS `trabajador`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `trabajador` (
  `id` int NOT NULL AUTO_INCREMENT,
  `nombreYapellidos` varchar(100) NOT NULL,
  `numero_doc` varchar(20) NOT NULL,
  `telefono` varchar(20) NOT NULL,
  `contratista_id` int NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `numero_documento_UNIQUE` (`numero_doc`),
  KEY `fk_trabajador_contratista_idx` (`contratista_id`),
  CONSTRAINT `fk_trabajador_contratista` FOREIGN KEY (`contratista_id`) REFERENCES `contratista` (`id`) ON DELETE RESTRICT ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `trabajador`
--

LOCK TABLES `trabajador` WRITE;
/*!40000 ALTER TABLE `trabajador` DISABLE KEYS */;
INSERT INTO `trabajador` VALUES (1,'Pedro Martínez','79888777','3014445566',1),(2,'Luis Hernández','80111222','3025556677',1),(3,'Andrés López','10987654','3036667788',2);
/*!40000 ALTER TABLE `trabajador` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Dumping routines for database 'construccion-bdd'
--
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-12-10 15:36:15
