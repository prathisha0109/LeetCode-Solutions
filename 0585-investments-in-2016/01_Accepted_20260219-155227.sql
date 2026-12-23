WITH first AS(
    SELECT
        tiv_2015,
        COUNT(pid)
    FROM Insurance
    GROUP BY tiv_2015
    HAVING COUNT(pid) >= 2),
second AS(
    SELECT
        lat,
        lon,
        COUNT(pid)
    FROM Insurance
    GROUP BY lat,lon
    HAVING COUNT(pid) =1
)
SELECT
    ROUND(SUM(tiv_2016), 2) as tiv_2016
FROM Insurance
WHERE tiv_2015 IN (SELECT tiv_2015 FROM first) AND (lat,lon) IN (SELECT lat,lon FROM second)