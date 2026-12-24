# Write your MySQL query statement below

Select  unique_id,name
from Employees 
Left Join EmployeeUNI
ON Employees.id = EmployeeUNI.id;