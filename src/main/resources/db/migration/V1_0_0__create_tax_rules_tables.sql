CREATE TABLE cities (
    id UUID PRIMARY KEY,
    name TEXT NOT NULL
);

CREATE TABLE tax_rules (
    id UUID PRIMARY KEY,
    city_id UUID NOT NULL,
    single_charge_minutes INTEGER NOT NULL,
    max_daily_tax_amount NUMERIC NOT NULL,
    tax_currency TEXT NOT NULL,
    FOREIGN KEY (city_id) REFERENCES cities(id)
);

CREATE TABLE tax_periods (
    id UUID PRIMARY KEY,
    tax_rule_id UUID NOT NULL,
    start_time TIME NOT NULL,
    end_time TIME NOT NULL,
    price NUMERIC NOT NULL,
    FOREIGN KEY (tax_rule_id) REFERENCES tax_rules(id)
);

CREATE TABLE tax_rule_exceptions (
    id UUID PRIMARY KEY,
    tax_rule_id UUID NOT NULL,
    exception_vehicle_type TEXT NOT NULL,
    FOREIGN KEY (tax_rule_id) REFERENCES tax_rules(id),
    UNIQUE (tax_rule_id, exception_vehicle_type)
);

CREATE INDEX idx_tax_rules_city_id ON tax_rules(city_id);
CREATE INDEX idx_tax_periods_tax_rule_id ON tax_periods(tax_rule_id);
CREATE INDEX idx_tax_rule_exceptions_tax_rule_id ON tax_rule_exceptions(tax_rule_id);