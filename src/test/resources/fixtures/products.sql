-- Three products for ProductQueryTest. Prices match the dev-profile demo data:
-- 4990 (>= 2000), 1990 and 790 (both < 2000), so countByPriceCentsLessThan(2000) == 2.
insert into product (id, sku, name, price_cents, stock, created_at) values
  (101, 'KB-01', 'Mechanical Keyboard', 4990, 5, null),
  (102, 'MS-01', 'Mouse', 1990, 0, null),
  (103, 'CB-01', 'USB-C cable', 790, 25, null);
