/* Write your PL/SQL query statement below */
select contest_id
    ,round(count(*)/(select count(distinct user_id) from users) *100,2)
        as percentage
from register
group by contest_id
order by 2 desc, 1;