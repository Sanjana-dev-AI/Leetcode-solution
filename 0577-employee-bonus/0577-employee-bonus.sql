# Write your MySQL query statement below
Select e.name,b.bonus
from Employee e
Left join bonus b
     ON e.empID=b.empId
where b.bonus IS NULL OR b.bonus<1000;
