-- How to create Customer table
CREATE TABLE Customer (
    CustomerID SERIAL PRIMARY KEY,
    CustomerName VARCHAR(255),
    City VARCHAR(255),
    Country VARCHAR(255)
);

-- Set replica
ALTER TABLE public.customer REPLICA IDENTITY FULL;

-- Insert Customer
INSERT INTO Customer (CustomerName, City, Country) VALUES ('Szovát', 'Győr', 'Hungary')

-- Update Customer
UPDATE public.customer SET CustomerName='Szovát Ézsely' WHERE CustomerID = 1;