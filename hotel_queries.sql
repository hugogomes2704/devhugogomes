
-- 1. Quantos clientes temos na base?
SELECT COUNT(*) AS total_customers FROM customers;

-- 2. Quantos quartos temos cadastrados?
SELECT COUNT(*) AS total_rooms FROM rooms;

-- 3. Quantas reservas em aberto o hotel possui no momento?
SELECT COUNT(*) AS open_reservations 
FROM reservations 
WHERE status = 'SCHEDULED';

-- 4. Quantos quartos temos vagos no momento?
SELECT COUNT(*) AS available_rooms 
FROM rooms 
WHERE available = TRUE;

-- 5. Quantos quartos temos ocupados no momento?
SELECT COUNT(DISTINCT room_id) AS occupied_rooms
FROM reservations
WHERE status = 'IN_USE';

-- 6. Quantas reservas futuras o hotel possui?
SELECT COUNT(*) AS future_reservations
FROM reservations
WHERE check_in > CURRENT_DATE;

-- 7. Qual o quarto mais caro do hotel?
SELECT *
FROM rooms
ORDER BY price DESC
LIMIT 1;

-- 8. Qual o quarto com maior histórico de cancelamentos?
SELECT room_id, COUNT(*) AS total_canceled
FROM reservations
WHERE status = 'CANCELED'
GROUP BY room_id
ORDER BY total_canceled DESC
LIMIT 1;

-- 9. Liste todos os quartos e a quantidade de clientes que já ocuparam cada um.
SELECT r.id AS room_id,
       COUNT(DISTINCT res.customer_id) AS total_customers
FROM rooms r
LEFT JOIN reservations res 
       ON res.room_id = r.id 
      AND res.status IN ('IN_USE', 'FINISHED')
GROUP BY r.id
ORDER BY r.id;

-- 10. Os 3 quartos com maior histórico de ocupações
SELECT room_id, COUNT(*) AS total_uses
FROM reservations
WHERE status IN ('IN_USE', 'FINISHED')
GROUP BY room_id
ORDER BY total_uses DESC
LIMIT 3;

-- 11. Os 10 clientes com maior histórico de reservas
SELECT c.id, c.name, COUNT(*) AS total_reservations
FROM customers c
JOIN reservations r ON r.customer_id = c.id
GROUP BY c.id, c.name
ORDER BY total_reservations DESC
LIMIT 10;

-- 12. Receita média total (somente FINISHED e IN_USE)
SELECT AVG(room.price) AS average_revenue
FROM reservations res
JOIN rooms room ON room.id = res.room_id
WHERE res.status IN ('FINISHED', 'IN_USE');
