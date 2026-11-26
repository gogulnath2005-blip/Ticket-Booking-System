CREATE DATABASE IF NOT EXISTS seatlock_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE seatlock_db;
-- Tables are also managed by Hibernate (ddl-auto=update); this script creates seed records.
-- Run after the backend has started once so the JPA entities have created the tables.
INSERT INTO events(title,description,category,venue,city,event_date,poster_url,vip_price,premium_price,regular_price,active)
SELECT 'Neon Nights Live','An immersive live music experience.','CONCERT','Open Air Arena','Puducherry','2026-12-20 19:00:00','',500,350,200,1
WHERE NOT EXISTS (SELECT 1 FROM events WHERE title='Neon Nights Live');
INSERT INTO events(title,description,category,venue,city,event_date,poster_url,vip_price,premium_price,regular_price,active)
SELECT 'The Final Over','A high-energy cricket showdown.','SPORTS','Coastal Stadium','Puducherry','2026-12-27 18:30:00','',500,350,200,1
WHERE NOT EXISTS (SELECT 1 FROM events WHERE title='The Final Over');
