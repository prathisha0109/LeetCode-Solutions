/* Write your PL/SQL query statement below */
SELECT *
FROM (
    -- user who has rated movies the most 
  SELECT NAME as results
  FROM (
        SELECT U.NAME 
            , COUNT(*) AS CNT 
        FROM MovieRating R 
        INNER JOIN Users U
        ON R.USER_ID = U.USER_ID 
        GROUP BY U.NAME
        ORDER BY CNT desc , U.NAME
     )
    WHERE ROWNUM = 1
    -- UNION ALL does not remove duplicates  when user name and movie title are the same 
    UNION ALL

    -- highest average rate 
    SELECT TITLE as results
     FROM (
         SELECT M.TITLE 
              , AVG(R.RATING) as avg_rating
        FROM Movies M
        INNER JOIN MovieRating R
        ON M.MOVIE_ID = R.MOVIE_ID
        WHERE TO_CHAR(R.CREATED_AT,'YYYYMM')  = '202002'  
        GROUP BY M.TITLE 
        ORDER BY avg_rating DESC, M.TITLE
      )
    WHERE ROWNUM = 1
)



