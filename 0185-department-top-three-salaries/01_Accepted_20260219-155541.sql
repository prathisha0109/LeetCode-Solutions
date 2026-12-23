/* Write your PL/SQL query statement below */

select  department,employee,salary from  (
select department,employee,salary , dense_rank () over (partition by department order by salary desc ) as rnk from (
select d.name as department,e.name as employee,salary from 
employee e
inner join 
department d
on e.departmentid = d.id )) where rnk<=3;