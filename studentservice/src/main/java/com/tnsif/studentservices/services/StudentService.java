package com.tnsif.studentservices.services;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.tnsif.studentservices.entities.Student;
import com.tnsif.studentservices.repository.StudentRepository;

@Service
public class StudentService {

    @Autowired
    private StudentRepository repo;

    // 1️⃣ Create student
    public Student addStudent(Student student) {
        return repo.save(student);
    }

    // 2️⃣ Get all students
    public List<Student> getAllStudents() {
        return repo.findAll();
    }

    // 3️⃣ Get student by ID
    public Student getStudentById(int id) {
        return repo.findById(id).orElse(null);
    }

    // 4️⃣ Update student
    public Student updateStudent(Student student) {
        Student existing = repo.findById(student.getId()).orElse(null);
        if (existing != null) {
            existing.setName(student.getName());
            existing.setDepartment(student.getDepartment());
            existing.setEmail(student.getEmail());
            existing.setPhone(student.getPhone());
            existing.setQualification(student.getQualification());
            existing.setCgpa(student.getCgpa());
            return repo.save(existing);
        }
        return null;
    }

    // 5️⃣ Delete student
    public String deleteStudent(int id) {
        repo.deleteById(id);
        return "Student removed with ID " + id;
    }
}

