/* Write your PL/SQL query statement below */
/* Write your PL/SQL query statement below */
select teacher_id teacher_id, count(distinct subject_id) cnt
from teacher
group by teacher_id