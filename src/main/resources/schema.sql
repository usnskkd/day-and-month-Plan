DROP TABLE IF EXISTS plan_result;
DROP TABLE IF EXISTS work_plan;
DROP TABLE IF EXISTS sys_user;

CREATE TABLE sys_user (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(64) NOT NULL UNIQUE,
    password_hash VARCHAR(128) NOT NULL,
    real_name VARCHAR(64) NOT NULL,
    role VARCHAR(20) NOT NULL,
    enabled BOOLEAN NOT NULL DEFAULT TRUE,
    create_time TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    update_time TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE work_plan (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    employee_id BIGINT NOT NULL,
    plan_type VARCHAR(20) NOT NULL,
    title VARCHAR(100) NOT NULL,
    content TEXT NOT NULL,
    plan_date DATE NULL,
    plan_month VARCHAR(7) NULL,
    status VARCHAR(20) NOT NULL,
    approval_comment VARCHAR(500) NULL,
    approved_by BIGINT NULL,
    approved_time TIMESTAMP NULL,
    create_time TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    update_time TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_work_plan_employee ON work_plan(employee_id);
CREATE INDEX idx_work_plan_status ON work_plan(status);
CREATE INDEX idx_work_plan_type ON work_plan(plan_type);

CREATE TABLE plan_result (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    plan_id BIGINT NOT NULL,
    employee_id BIGINT NOT NULL,
    result_summary TEXT NOT NULL,
    evidence_url VARCHAR(500) NULL,
    status VARCHAR(20) NOT NULL,
    acceptance_comment VARCHAR(500) NULL,
    accepted_by BIGINT NULL,
    accepted_time TIMESTAMP NULL,
    create_time TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    update_time TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_plan_result_plan ON plan_result(plan_id);
CREATE INDEX idx_plan_result_employee ON plan_result(employee_id);
CREATE INDEX idx_plan_result_status ON plan_result(status);
