-- Basic test data
INSERT INTO students(id, student_id, name, major, grade, email, created_at) VALUES
('11111111-1111-1111-1111-111111111111','S2024001','Alice','Computer Science',2024,'alice@example.com', NOW());
INSERT INTO students(id, student_id, name, major, grade, email, created_at) VALUES
('22222222-2222-2222-2222-222222222222','S2024002','Bob','Software Engineering',2024,'bob@example.com', NOW());

INSERT INTO courses(id, code, title, capacity, enrolled, created_at) VALUES
('33333333-3333-3333-3333-333333333333','CS101','Intro to CS',60,0, NOW());
