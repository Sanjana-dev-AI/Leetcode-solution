# Write your MySQL query statement below
SELECT email as Email
from person 
GROUP BY email
HAVING count(*)>1;