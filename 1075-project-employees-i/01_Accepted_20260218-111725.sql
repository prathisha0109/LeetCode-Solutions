/* Write your PL/SQL query statement below */
select project_id, round(sum(experience_years)/count(*),2) as average_years --using as keyword for aliasing
from project
join employee using (employee_id) --joining the tables using empID
group by project_id --we need to group otherwise we won't get the number of employees working for that project