DROP DATABASE IF EXISTS canteen_db;
CREATE DATABASE canteen_db;
USE canteen_db;

CREATE TABLE wallet (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    balance DECIMAL(15,2) NOT NULL DEFAULT 0.00,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

CREATE TABLE transaction_history (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    amount DECIMAL(15,2) NOT NULL,
    wallet_id BIGINT NOT NULL,
    transaction_type VARCHAR(20) DEFAULT 'TRANSFER',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (wallet_id) REFERENCES wallet(id) ON DELETE CASCADE,
    INDEX idx_wallet_id (wallet_id),
    INDEX idx_amount (amount),
    INDEX idx_created_at (created_at)
);

INSERT INTO wallet (balance) VALUES (1000000.00), (500000.00), (2000000.00);

INSERT INTO transaction_history (amount, wallet_id, transaction_type, created_at) VALUES 
(100000.00, 1, 'DEPOSIT', NOW()),
(50000.00, 1, 'TRANSFER', NOW()),
(200000.00, 2, 'DEPOSIT', NOW()),
(150000.00, 3, 'TRANSFER', NOW());


