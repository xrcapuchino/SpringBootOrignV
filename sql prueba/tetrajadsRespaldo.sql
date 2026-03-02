-- MySQL Workbench Forward Engineering

SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0;
SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0;
SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION';

-- -----------------------------------------------------
-- Schema mydb
-- -----------------------------------------------------
-- -----------------------------------------------------
-- Schema tetrajads
-- -----------------------------------------------------

-- -----------------------------------------------------
-- Schema tetrajads
-- -----------------------------------------------------
CREATE SCHEMA IF NOT EXISTS `tetrajads` DEFAULT CHARACTER SET utf8mb3 ;
USE `tetrajads` ;

-- -----------------------------------------------------
-- Table `tetrajads`.`rol`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `tetrajads`.`rol` (
  `idRol` INT NOT NULL AUTO_INCREMENT,
  `nombre` VARCHAR(45) NOT NULL,
  `descripcion` VARCHAR(200) NULL DEFAULT NULL,
  PRIMARY KEY (`idRol`))
ENGINE = InnoDB
AUTO_INCREMENT = 4
DEFAULT CHARACTER SET = utf8mb3;


-- -----------------------------------------------------
-- Table `tetrajads`.`usuario`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `tetrajads`.`usuario` (
  `idUsuario` INT NOT NULL AUTO_INCREMENT,
  `Usu_usu` VARCHAR(45) NOT NULL,
  `Nom_usu` VARCHAR(45) NOT NULL,
  `Ape_usu` VARCHAR(45) NOT NULL,
  `Correo_usu` VARCHAR(45) NOT NULL,
  `Contra_usu` VARCHAR(45) NOT NULL,
  `Fot_usu` LONGBLOB NULL DEFAULT NULL,
  `Inte_usu` VARCHAR(400) NULL DEFAULT NULL,
  `Tel_usu` VARCHAR(45) NOT NULL,
  `Rol_idRol` INT NOT NULL DEFAULT '1',
  PRIMARY KEY (`idUsuario`),
  INDEX `fk_Usuario_Rol_idx` (`Rol_idRol` ASC) VISIBLE,
  CONSTRAINT `fk_Usuario_Rol`
    FOREIGN KEY (`Rol_idRol`)
    REFERENCES `tetrajads`.`rol` (`idRol`))
ENGINE = InnoDB
AUTO_INCREMENT = 6
DEFAULT CHARACTER SET = utf8mb3;


-- -----------------------------------------------------
-- Table `tetrajads`.`servicio`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `tetrajads`.`servicio` (
  `idServicios` INT NOT NULL AUTO_INCREMENT,
  `tit_ser` VARCHAR(45) NOT NULL,
  `descripcion` VARCHAR(350) NOT NULL,
  `img_ser` LONGBLOB NULL DEFAULT NULL,
  `precio_ser` DOUBLE NOT NULL,
  `fecha_ser` DATE NOT NULL,
  `hora` TIME NOT NULL,
  `req_ser` VARCHAR(500) NOT NULL,
  `Usuario_idUsuario` INT NOT NULL,
  PRIMARY KEY (`idServicios`),
  INDEX `fk_Servicio_Usuario1_idx` (`Usuario_idUsuario` ASC) VISIBLE,
  CONSTRAINT `fk_Servicio_Usuario1`
    FOREIGN KEY (`Usuario_idUsuario`)
    REFERENCES `tetrajads`.`usuario` (`idUsuario`))
ENGINE = InnoDB
AUTO_INCREMENT = 10
DEFAULT CHARACTER SET = utf8mb3;


-- -----------------------------------------------------
-- Table `tetrajads`.`agenda`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `tetrajads`.`agenda` (
  `idAgenda` INT NOT NULL AUTO_INCREMENT,
  `fecha` DATE NOT NULL,
  `hora` TIME NOT NULL,
  `estado` VARCHAR(20) NOT NULL DEFAULT 'DISPONIBLE',
  `Servicio_idServicios` INT NOT NULL,
  `Profesor_idUsuario` INT NOT NULL,
  `Alumno_idUsuario` INT NULL DEFAULT NULL,
  PRIMARY KEY (`idAgenda`),
  INDEX `fk_Agenda_Alumno` (`Alumno_idUsuario` ASC) VISIBLE,
  INDEX `fk_Agenda_Servicio_idx` (`Servicio_idServicios` ASC) VISIBLE,
  INDEX `fk_Agenda_Profesor_idx` (`Profesor_idUsuario` ASC) VISIBLE,
  CONSTRAINT `fk_Agenda_Alumno`
    FOREIGN KEY (`Alumno_idUsuario`)
    REFERENCES `tetrajads`.`usuario` (`idUsuario`),
  CONSTRAINT `fk_Agenda_Profesor`
    FOREIGN KEY (`Profesor_idUsuario`)
    REFERENCES `tetrajads`.`usuario` (`idUsuario`),
  CONSTRAINT `fk_Agenda_Servicio`
    FOREIGN KEY (`Servicio_idServicios`)
    REFERENCES `tetrajads`.`servicio` (`idServicios`)
    ON DELETE CASCADE
    ON UPDATE CASCADE)
ENGINE = InnoDB
AUTO_INCREMENT = 14
DEFAULT CHARACTER SET = utf8mb3;


-- -----------------------------------------------------
-- Table `tetrajads`.`bitacora`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `tetrajads`.`bitacora` (
  `idBitacora` INT NOT NULL AUTO_INCREMENT,
  `usuario_afectado` VARCHAR(45) NULL DEFAULT NULL,
  `accion` VARCHAR(45) NOT NULL,
  `tabla` VARCHAR(45) NOT NULL,
  `fecha` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`idBitacora`))
ENGINE = InnoDB
AUTO_INCREMENT = 6
DEFAULT CHARACTER SET = utf8mb3;


-- -----------------------------------------------------
-- Table `tetrajads`.`curso`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `tetrajads`.`curso` (
  `idCurso` INT NOT NULL AUTO_INCREMENT,
  `tit_cur` VARCHAR(45) NOT NULL,
  `desc_cur` VARCHAR(350) NOT NULL,
  `pre_cur` DOUBLE NOT NULL,
  `calf_cur` VARCHAR(45) NOT NULL,
  `Foto` VARCHAR(500) NULL DEFAULT NULL,
  `Usuario_idUsuario` INT NOT NULL,
  PRIMARY KEY (`idCurso`),
  INDEX `fk_Curso_Usuario1_idx` (`Usuario_idUsuario` ASC) VISIBLE,
  CONSTRAINT `fk_Curso_Usuario1`
    FOREIGN KEY (`Usuario_idUsuario`)
    REFERENCES `tetrajads`.`usuario` (`idUsuario`))
ENGINE = InnoDB
AUTO_INCREMENT = 6
DEFAULT CHARACTER SET = utf8mb3;


-- -----------------------------------------------------
-- Table `tetrajads`.`historial`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `tetrajads`.`historial` (
  `idHistorial` INT NOT NULL AUTO_INCREMENT,
  `fechapago` DATE NOT NULL,
  `pago` DOUBLE NOT NULL,
  `Usuario_idUsuario` INT NOT NULL,
  `Servicio_idServicios` INT NULL DEFAULT NULL,
  `Curso_idCurso` INT NULL DEFAULT NULL,
  PRIMARY KEY (`idHistorial`),
  INDEX `fk_Historial_Usuario_idx` (`Usuario_idUsuario` ASC) VISIBLE,
  INDEX `fk_Historial_Servicio1_idx` (`Servicio_idServicios` ASC) VISIBLE,
  INDEX `fk_Historial_Curso1_idx` (`Curso_idCurso` ASC) VISIBLE,
  CONSTRAINT `fk_Historial_Curso1`
    FOREIGN KEY (`Curso_idCurso`)
    REFERENCES `tetrajads`.`curso` (`idCurso`),
  CONSTRAINT `fk_Historial_Servicio1`
    FOREIGN KEY (`Servicio_idServicios`)
    REFERENCES `tetrajads`.`servicio` (`idServicios`),
  CONSTRAINT `fk_Historial_Usuario`
    FOREIGN KEY (`Usuario_idUsuario`)
    REFERENCES `tetrajads`.`usuario` (`idUsuario`))
ENGINE = InnoDB
AUTO_INCREMENT = 22
DEFAULT CHARACTER SET = utf8mb3;


-- -----------------------------------------------------
-- Table `tetrajads`.`mensaje`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `tetrajads`.`mensaje` (
  `idMensaje` INT NOT NULL AUTO_INCREMENT,
  `contenido` TEXT NOT NULL,
  `fecha` DATETIME NOT NULL,
  `remitente_id` INT NOT NULL,
  `destinatario_id` INT NOT NULL,
  PRIMARY KEY (`idMensaje`),
  INDEX `fk_Mensaje_Remitente` (`remitente_id` ASC) VISIBLE,
  INDEX `fk_Mensaje_Destinatario` (`destinatario_id` ASC) VISIBLE,
  CONSTRAINT `fk_Mensaje_Destinatario`
    FOREIGN KEY (`destinatario_id`)
    REFERENCES `tetrajads`.`usuario` (`idUsuario`),
  CONSTRAINT `fk_Mensaje_Remitente`
    FOREIGN KEY (`remitente_id`)
    REFERENCES `tetrajads`.`usuario` (`idUsuario`))
ENGINE = InnoDB
DEFAULT CHARACTER SET = utf8mb3;


-- -----------------------------------------------------
-- Table `tetrajads`.`metodo_de_pago`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `tetrajads`.`metodo_de_pago` (
  `idMetodo_de_Pago` INT NOT NULL AUTO_INCREMENT,
  `compañia` VARCHAR(45) NOT NULL,
  `numtar` VARCHAR(25) NOT NULL,
  `CVV` VARCHAR(15) NOT NULL,
  `venci` DATE NOT NULL,
  `titular` VARCHAR(100) NOT NULL,
  `Usuario_idUsuario` INT NOT NULL,
  PRIMARY KEY (`idMetodo_de_Pago`),
  INDEX `fk_Metodo_de_Pago_Usuario1_idx` (`Usuario_idUsuario` ASC) VISIBLE,
  CONSTRAINT `fk_Metodo_de_Pago_Usuario1`
    FOREIGN KEY (`Usuario_idUsuario`)
    REFERENCES `tetrajads`.`usuario` (`idUsuario`))
ENGINE = InnoDB
DEFAULT CHARACTER SET = utf8mb3;


-- -----------------------------------------------------
-- Table `tetrajads`.`opinionescurso`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `tetrajads`.`opinionescurso` (
  `idOpiniones` INT NOT NULL AUTO_INCREMENT,
  `coment_ops` VARCHAR(45) NOT NULL,
  `cal_ops` INT NOT NULL,
  `Curso_idCurso` INT NOT NULL,
  `Usuario_idUsuario` INT NOT NULL,
  PRIMARY KEY (`idOpiniones`),
  INDEX `fk_OpinionesCurso_Curso1_idx` (`Curso_idCurso` ASC) VISIBLE,
  INDEX `fk_OpinionesCurso_Usuario1_idx` (`Usuario_idUsuario` ASC) VISIBLE,
  CONSTRAINT `fk_OpinionesCurso_Curso1`
    FOREIGN KEY (`Curso_idCurso`)
    REFERENCES `tetrajads`.`curso` (`idCurso`),
  CONSTRAINT `fk_OpinionesCurso_Usuario1`
    FOREIGN KEY (`Usuario_idUsuario`)
    REFERENCES `tetrajads`.`usuario` (`idUsuario`))
ENGINE = InnoDB
AUTO_INCREMENT = 4
DEFAULT CHARACTER SET = utf8mb3;


-- -----------------------------------------------------
-- Table `tetrajads`.`opinionservicio`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `tetrajads`.`opinionservicio` (
  `idOpiniones` INT NOT NULL AUTO_INCREMENT,
  `coment_ops` VARCHAR(45) NOT NULL,
  `cal_ops` INT NOT NULL,
  `Usuario_idUsuario` INT NOT NULL,
  `Servicio_Servicios` INT NOT NULL,
  PRIMARY KEY (`idOpiniones`),
  INDEX `fk_OpinioneServicio_Usuario1_idx` (`Usuario_idUsuario` ASC) VISIBLE,
  INDEX `fk_OpinioneServicio_Servicio1_idx` (`Servicio_Servicios` ASC) VISIBLE,
  CONSTRAINT `fk_OpinioneServicio_Servicio1`
    FOREIGN KEY (`Servicio_Servicios`)
    REFERENCES `tetrajads`.`servicio` (`idServicios`)
    ON DELETE RESTRICT
    ON UPDATE CASCADE,
  CONSTRAINT `fk_OpinioneServicio_Usuario1`
    FOREIGN KEY (`Usuario_idUsuario`)
    REFERENCES `tetrajads`.`usuario` (`idUsuario`))
ENGINE = InnoDB
DEFAULT CHARACTER SET = utf8mb3;

USE `tetrajads`;

DELIMITER $$
USE `tetrajads`$$
CREATE
DEFINER=`root`@`localhost`
TRIGGER `tetrajads`.`audit_usuario_insert`
AFTER INSERT ON `tetrajads`.`usuario`
FOR EACH ROW
BEGIN
    INSERT INTO `Bitacora` (`usuario_afectado`, `accion`, `tabla`, `fecha`) 
    VALUES (NEW.Correo_usu, 'INSERTO', 'Usuario', NOW());
END$$


DELIMITER ;

SET SQL_MODE=@OLD_SQL_MODE;
SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS;
SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS;
