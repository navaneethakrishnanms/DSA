# Write your MySQL query statement below
select max(salary) as SecondHighestSalary
from employee
where salary<(select max(distinct salary)from employee)
-- order by salary desc limit 1 offset 1