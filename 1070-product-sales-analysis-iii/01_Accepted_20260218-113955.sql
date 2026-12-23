/* Write your PL/SQL query statement below */
WITH min_year AS(
SELECT 
    product_id,
    MIN(year) as miny
FROM Sales
GROUP BY product_id
)

SELECT 
    m.product_id,
    m.miny as first_year,
    s.quantity,
    s.price
FROM Sales s
JOIN min_year m ON s.year = m.miny AND s.product_id = m.product_id  