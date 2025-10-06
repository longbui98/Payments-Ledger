CREATE TABLE IF NOT EXISTS `payment_ledgers`.`account_balance` (
  `id` INT(11) NOT NULL AUTO_INCREMENT,
  `name` VARCHAR(64) NOT NULL,
  `address` VARCHAR(64) NOT NULL,
  `balance` DECIMAL(18, 2) NOT NULL,
  `status` BOOLEAN NOT NULL,
  `created_time` INT(11) NULL,
  `updated_time` INT(11) NULL,
  PRIMARY KEY (`id`))
ENGINE = InnoDB