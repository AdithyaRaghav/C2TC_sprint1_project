package com.tnsif.studentservices.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.tnsif.studentservices.entities.Student;
import com.tnsif.studentservices.services.StudentService;

@RestController
@RequestMapping("/api") // ✅ Added '/api' prefix here
public class StudentController {

    @Autowired
    private StudentService service;
    @RequestMapping("/hello")
     public String show()
     {
    	 return "hello";
     }
    
     // 1️⃣ Add Student
    
    @PostMapping("/add")
    public Student addStudent(@RequestBody Student student) {
        return service.addStudent(student);
    }

    // 2️⃣ Get All Students
    @GetMapping("/all")
    public List<Student> getAllStudents() {
        return service.getAllStudents();
    }

    // 3️⃣ Get Student by ID
    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable int id) {
        return service.getStudentById(id);
    }

    // 4️⃣ Update Student
    @PutMapping("/update")
    public Student updateStudent(@RequestBody Student student) {
        return service.updateStudent(student);
    }

    // 5️⃣ Delete Student
    @DeleteMapping("/delete/{id}")
    public String deleteStudent(@PathVariable int id) {
        return service.deleteStudent(id);
    }
}
