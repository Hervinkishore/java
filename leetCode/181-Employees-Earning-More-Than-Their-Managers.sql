# Write your MySQL query statement below
select c1.name Employee from employee c1 join employee c2 on c1.managerid=c2.id where c1.salary>c2.salary;