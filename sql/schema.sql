CREATE TABLE products (
  sku TEXT PRIMARY KEY,
  name TEXT,
  -- dimensions intentionally omitted in trial
  qty INTEGER DEFAULT 0
);

CREATE TABLE orders (
  order_id TEXT PRIMARY KEY,
  created_at TIMESTAMP DEFAULT now()
);
