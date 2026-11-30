CREATE DATABASE IF NOT EXISTS club_organizer;
USE club_organizer;

CREATE TABLE clubs (
    club_id VARCHAR(20) PRIMARY KEY,
    club_name VARCHAR(100) NOT NULL,
    category VARCHAR(50),
    coordinator VARCHAR(100),
    max_members INT NOT NULL
);

CREATE TABLE students (
    student_id VARCHAR(20) PRIMARY KEY,
    full_name VARCHAR(100) NOT NULL,
    department VARCHAR(60)
);

CREATE TABLE memberships (
    id INT PRIMARY KEY AUTO_INCREMENT,
    student_id VARCHAR(20),
    club_id VARCHAR(20),
    join_date DATE,
    status VARCHAR(15),
    UNIQUE(student_id, club_id),
    FOREIGN KEY(student_id) REFERENCES students(student_id),
    FOREIGN KEY(club_id) REFERENCES clubs(club_id)
);

CREATE TABLE activities (
    activity_id VARCHAR(20) PRIMARY KEY,
    club_id VARCHAR(20),
    title VARCHAR(100) NOT NULL,
    schedule_date DATE,
    venue VARCHAR(60),
    max_capacity INT NOT NULL,
    status VARCHAR(15) DEFAULT 'SCHEDULED',
    FOREIGN KEY(club_id) REFERENCES clubs(club_id)
);

CREATE TABLE participation (
    id INT PRIMARY KEY AUTO_INCREMENT,
    activity_id VARCHAR(20),
    student_id VARCHAR(20),
    attended BOOLEAN DEFAULT FALSE,
    UNIQUE(activity_id, student_id),
    FOREIGN KEY(activity_id) REFERENCES activities(activity_id),
    FOREIGN KEY(student_id) REFERENCES students(student_id)
);
