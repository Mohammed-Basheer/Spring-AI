DROP TABLE IF EXISTS employee;

CREATE TABLE employee (
    id INT PRIMARY KEY,
    name VARCHAR(50),
    experience INT,
    department VARCHAR(50),
    salary INT
);

INSERT INTO employee VALUES (1,'Ravi',10,'IT',50000);
INSERT INTO employee VALUES (2,'Ankit',7,'HR',25000);
INSERT INTO employee VALUES (3,'Sara',20,'Finance',30000);
INSERT INTO employee VALUES (4,'Priya',5,'Marketing',28000);
INSERT INTO employee VALUES (5,'John',15,'IT',60000);
INSERT INTO employee VALUES (6,'Meena',8,'HR',32000);
INSERT INTO employee VALUES (7,'Alex',12,'Finance',45000);
