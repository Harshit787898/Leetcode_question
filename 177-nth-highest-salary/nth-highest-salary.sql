CREATE FUNCTION getNthHighestSalary(N INT) RETURNS INT
BEGIN
    DECLARE M INT;
    SET M=N-1;
    if m<0 then 
        return null;
    end if;
  RETURN (
      # Write your MySQL query statement below.
        select distinct salary from Employee order by salary desc limit M,1
  );
END