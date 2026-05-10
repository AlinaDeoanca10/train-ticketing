-- Stations
INSERT INTO station (id, name) VALUES (1, 'Cluj');
INSERT INTO station (id, name) VALUES (2, 'Sibiu');
INSERT INTO station (id, name) VALUES (3, 'Brasov');
INSERT INTO station (id, name) VALUES (4, 'Bucuresti');
INSERT INTO station (id, name) VALUES (5, 'Timisoara');

-- Routes
INSERT INTO route (id, name) VALUES (1, 'Cluj - Sibiu - Brasov');
INSERT INTO route (id, name) VALUES (2, 'Brasov - Bucuresti');
INSERT INTO route (id, name) VALUES (3, 'Timisoara - Cluj');

-- Route stations
INSERT INTO route_station (id, station_order, route_id, station_id) VALUES (1, 1, 1, 1);
INSERT INTO route_station (id, station_order, route_id, station_id) VALUES (2, 2, 1, 2);
INSERT INTO route_station (id, station_order, route_id, station_id) VALUES (3, 3, 1, 3);

INSERT INTO route_station (id, station_order, route_id, station_id) VALUES (4, 1, 2, 3);
INSERT INTO route_station (id, station_order, route_id, station_id) VALUES (5, 2, 2, 4);

INSERT INTO route_station (id, station_order, route_id, station_id) VALUES (6, 1, 3, 5);
INSERT INTO route_station (id, station_order, route_id, station_id) VALUES (7, 2, 3, 1);

-- Trains
INSERT INTO train (id, train_number, capacity, route_id, departure_time, arrival_time, delayed, delay_minutes)
VALUES (1, 'IR-123', 100, 1, '08:00:00', '13:30:00', false, 0);

INSERT INTO train (id, train_number, capacity, route_id, departure_time, arrival_time, delayed, delay_minutes)
VALUES (2, 'R-456', 80, 2, '14:00:00', '17:00:00', false, 0);

INSERT INTO train (id, train_number, capacity, route_id, departure_time, arrival_time, delayed, delay_minutes)
VALUES (3, 'IR-789', 120, 3, '06:30:00', '10:30:00', false, 0);

ALTER TABLE station ALTER COLUMN id RESTART WITH 6;
ALTER TABLE route ALTER COLUMN id RESTART WITH 4;
ALTER TABLE route_station ALTER COLUMN id RESTART WITH 8;
ALTER TABLE train ALTER COLUMN id RESTART WITH 4;
