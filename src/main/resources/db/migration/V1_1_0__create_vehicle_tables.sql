CREATE TABLE vehicles (
    license_plate TEXT PRIMARY KEY,
    vehicle_type TEXT NOT NULL
);

CREATE TABLE vehicle_entrances (
    license_plate TEXT NOT NULL,
    city_id UUID NOT NULL,
    entrance_time TIMESTAMP NOT NULL,
    vehicle_type TEXT NOT NULL,
    FOREIGN KEY (city_id) REFERENCES cities(id),
    FOREIGN KEY (license_plate) REFERENCES vehicles(license_plate)
);

CREATE TABLE vehicle_tax_invoices (
    id UUID PRIMARY KEY,
    vehicle_license_plate TEXT NOT NULL,
    city_id UUID NOT NULL,
    tax_amount NUMERIC NOT NULL,
    tax_currency TEXT NOT NULL,
    day_of_tax DATE NOT NULL,
    FOREIGN KEY (city_id) REFERENCES cities(id),
    FOREIGN KEY (vehicle_license_plate) REFERENCES vehicles(license_plate)
);

CREATE INDEX idx_vehicle_entrances_license_plate ON vehicle_entrances(license_plate);