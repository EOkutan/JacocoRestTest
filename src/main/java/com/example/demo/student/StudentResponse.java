package com.example.demo.student;

public record StudentResponse(Long id, String studentNumber, String firstName, String lastName, String email) {

    public static StudentResponse from(Student s) {
        return new StudentResponse(s.getId(), s.getStudentNumber(), s.getFirstName(), s.getLastName(), s.getEmail());
    }
}
