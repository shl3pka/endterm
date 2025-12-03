CREATE TABLE t_course(
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255),
    description TEXT
);

CREATE TABLE t_club (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255),
    description TEXT
);

CREATE TABLE t_student (
    id BIGSERIAL PRIMARY KEY,
    first_name VARCHAR(255),
    last_name VARCHAR(255),
    age INT,
    email VARCHAR(255),
    course_id BIGINT
);

CREATE TABLE student_club (
    student_id BIGINT,
    club_id BIGINT,
    PRIMARY KEY(student_id, club_id)
);
