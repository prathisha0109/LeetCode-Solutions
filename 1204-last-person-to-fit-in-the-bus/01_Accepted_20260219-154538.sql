with CTE_CS as (
select A.*
    ,sum(weight) over (order by turn) as cumulative_weight
from Queue A)
select person_name 
from  CTE_CS
where cumulative_weight = 
    (select max(cumulative_weight)
    from CTE_CS
    where cumulative_weight <= 1000 );