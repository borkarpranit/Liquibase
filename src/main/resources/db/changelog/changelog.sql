-- liquibase formatted sql

-- changeset PRANIT_BORKAR:1798027844829-1 splitStatements:false
-- preconditions onFail:MARK_RAN onError:MARK_RAN
-- precondition-sql-check expectedResult:0 select count(*) from information_schema.tables where table_name='employee'
CREATE TABLE "employee" ("emp_id" INTEGER NOT NULL, "emp_company" VARCHAR(255), "emp_email" VARCHAR(255), "emp_name" VARCHAR(255), CONSTRAINT "employee_pkey" PRIMARY KEY ("emp_id"));
-- rollback DROP TABLE employee

-- changeset PRANIT_BORKAR:1798028346363-1 splitStatements:false
-- precondition-sql-check expectedResult:0 select count(*) from employee
INSERT INTO "employee" ("emp_id", "emp_company", "emp_email", "emp_name") VALUES (1, 'Google', 'chandan.tiwari@google.com', 'Chandan Tiwari');
INSERT INTO "employee" ("emp_id", "emp_company", "emp_email", "emp_name") VALUES (2, 'TCS', 'manish.patil@tcs.com', 'Manish Patil');
-- rollback TRUNCATE TABLE employee

-- changeset PRANIT_BORKAR:1798026384676-1 splitStatements:false
CREATE TABLE "student" ("stu_id" INTEGER NOT NULL, "stu_school" VARCHAR(255), "stu_email" VARCHAR(255), "stu_name" VARCHAR(255), CONSTRAINT "student_pkey" PRIMARY KEY ("stu_id"));
-- rollback DROP TABLE student

--changeset PRANIT_BORKAR:1798097385324-1 splitStatements:false
ALTER TABLE "student" ADD COLUMN stu_marks INTEGER;

--changeset PRANIT_BORKAR:1798069214590-1 splitStatements:false
ALTER TABLE "student" ADD COLUMN stu_address INTEGER;