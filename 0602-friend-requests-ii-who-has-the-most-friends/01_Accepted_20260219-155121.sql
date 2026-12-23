/* Write your PL/SQL query statement below */
SELECT id,num
FROM (
       SELECT friend id,count(friend) num
       FROM (SELECT requester_id friend FROM RequestAccepted 
             UNION ALL
             SELECT accepter_id friend FROM RequestAccepted
            )
       GROUP BY friend
       ORDER BY num DESC
       )
WHERE ROWNUM=1;
