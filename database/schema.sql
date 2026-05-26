CREATE TABLE IF NOT EXISTS students (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    course VARCHAR(50) NOT NULL,
    year_level VARCHAR(20) NOT NULL
);

INSERT INTO students (name, course, year_level)
VALUES
    ('Juan Dela Cruz', 'BSIT', '1st Year'),
    ('Maria Santos', 'BSCS', '2nd Year')
ON CONFLICT DO NOTHING;
