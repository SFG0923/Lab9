package org.example;

import java.util.Objects;

public class Student extends Human {
    private String university;
    private String faculty;
    private String specialization;

    public Student() {
        super();
    }

    public Student(String lastName, String firstName, String patronymic,
                   int age, Gender gender, String university,
                   String faculty, String specialization) {
        super(lastName, firstName, patronymic, age, gender);
        if (university == null || faculty == null) {
            throw new IllegalArgumentException("University and faculty cannot be null");
        }
        this.university = university;
        this.faculty = faculty;
        this.specialization = specialization;
    }

    public String getUniversity() {
        return university;
    }

    public void setUniversity(String university) {
        if (university == null) {
            throw new IllegalArgumentException("University cannot be null");
        }
        this.university = university;
    }

    public String getFaculty() {
        return faculty;
    }

    public void setFaculty(String faculty) {
        if (faculty == null) {
            throw new IllegalArgumentException("Faculty cannot be null");
        }
        this.faculty = faculty;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Student student = (Student) o;
        return Objects.equals(university, student.university) &&
                Objects.equals(faculty, student.faculty) &&
                Objects.equals(specialization, student.specialization);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), university, faculty, specialization);
    }

    @Override
    public String toString() {
        return "Student{" +
                "lastName='" + getLastName() + '\'' +
                ", firstName='" + getFirstName() + '\'' +
                ", patronymic='" + getPatronymic() + '\'' +
                ", age=" + getAge() +
                ", gender=" + getGender() +
                ", university='" + university + '\'' +
                ", faculty='" + faculty + '\'' +
                ", specialization='" + specialization + '\'' +
                '}';
    }
}