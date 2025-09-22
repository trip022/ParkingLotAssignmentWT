CREATE TABLE parking_slot (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    floor INT NOT NULL,
    slot_code VARCHAR(50) NOT NULL,
    type VARCHAR(20) NOT NULL,
    occupied BOOLEAN NOT NULL
);

INSERT INTO parking_slot (floor, slot_code, type, occupied) VALUES (0, 'S1', 'BIKE', false);
INSERT INTO parking_slot (floor, slot_code, type, occupied) VALUES (0, 'S2', 'CAR', false);
INSERT INTO parking_slot (floor, slot_code, type, occupied) VALUES (1, 'T1', 'TRUCK', false);