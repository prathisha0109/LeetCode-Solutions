/* Write your PL/SQL query statement below */


select to_char(c1.visited_on,'YYYY-MM-DD') as visited_on, (select sum(amount) from customer c2 where c2.visited_on<=c1.visited_on and c2.visited_on>=c1.visited_on-6) as amount,
(select round(sum(amount)/7,2) from customer c2 where c2.visited_on<=c1.visited_on and c2.visited_on>=c1.visited_on-6) as average_amount
from customer c1 where c1.visited_on>=((select min(visited_on) from customer)+6) group by c1.visited_on order by c1.visited_on;
