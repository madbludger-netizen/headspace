-- MySQL Workbench Forward Engineering

SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0;
SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0;
SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION';

-- -----------------------------------------------------
-- Schema HeadSpace
-- -----------------------------------------------------
DROP SCHEMA IF EXISTS `HeadSpace` ;

-- -----------------------------------------------------
-- Schema HeadSpace
-- -----------------------------------------------------
CREATE SCHEMA IF NOT EXISTS `HeadSpace` DEFAULT CHARACTER SET utf8 ;
USE `HeadSpace` ;

-- -----------------------------------------------------
-- Table `HeadSpace`.`Book`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `HeadSpace`.`Book` (
  `book_id` INT NOT NULL AUTO_INCREMENT,
  `title` VARCHAR(45) NOT NULL,
  `aurthor` VARCHAR(45) NOT NULL,
  `genre` VARCHAR(45) NOT NULL,
  `page_count` VARCHAR(45) NOT NULL,
  `status` VARCHAR(45) NOT NULL,
  `rating` VARCHAR(45) NOT NULL,
  `date_added` VARCHAR(45) NOT NULL,
  PRIMARY KEY (`book_id`))
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `HeadSpace`.`Annotation`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `HeadSpace`.`Annotation` (
  `note_id` INT NOT NULL AUTO_INCREMENT,
  `book_id` INT NOT NULL,
  `note_text` VARCHAR(45) NOT NULL,
  `page_number` VARCHAR(45) NOT NULL,
  `date_logged` VARCHAR(45) NOT NULL,
  PRIMARY KEY (`note_id`),
  INDEX `book_id_idx` (`book_id` ASC) VISIBLE,
  CONSTRAINT `book_id`
    FOREIGN KEY (`book_id`)
    REFERENCES `HeadSpace`.`Book` (`book_id`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION)
ENGINE = InnoDB;


SET SQL_MODE=@OLD_SQL_MODE;
SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS;
SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS;
