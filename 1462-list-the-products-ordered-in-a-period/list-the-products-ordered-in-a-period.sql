# Write your MySQL query statement below
select p.product_name , sum(o.unit) unit
from products p 
join orders o
on p.product_id=o.product_id
and MONTH(o.order_date) = 2 and year(o.order_date)=2020
-- between 2020-02-01 and 2020-02-29;
group by o.product_id 
having sum(o.unit)>=100;