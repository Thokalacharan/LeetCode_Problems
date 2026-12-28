SELECT e1.unique_id, e.name
FROM Employees e left join EmployeeUNI e1
ON e.id = e1.id;