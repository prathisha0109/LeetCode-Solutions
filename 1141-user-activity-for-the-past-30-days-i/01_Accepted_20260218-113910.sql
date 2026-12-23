/* Write your PL/SQL query statement below */
/* Write your PL/SQL query statement below */

select to_char(activity_date,'YYYY-MM-DD') day,count(distinct user_id)  active_users  from activity
where  
activity_date  > date '2019-07-27' - interval '30' DAY   and 
activity_date <= date '2019-07-27'
group by activity_date ;