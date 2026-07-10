package com.example.app.student.controller;

import com.example.app.student.dto.StudentRequest;
import com.example.app.student.dto.StudentResponse;
import com.example.app.student.model.Student;
import com.example.app.student.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/students")
public class StudentController {
    private final StudentService studentService;
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }
    @GetMapping
    public ResponseEntity<List<StudentResponse>> getStudents(){
        return ResponseEntity.ok(studentService.getAllStudent());
    }

    @PostMapping
    public ResponseEntity<String> addStudent(@RequestBody Student s){
        return ResponseEntity.status(HttpStatus.CREATED).body(studentService.addStudent(s));
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentResponse> getStudent(@PathVariable Long id){
        //return studentService.getStudent(id);
        StudentResponse response = studentService.getStudent(id);
        if(response==null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<StudentResponse> updateStudent(
            @PathVariable Long id,
            @RequestBody StudentRequest s) {

        StudentResponse response = studentService.updateStudent(id,s);

        if (response == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(
                studentService.updateStudent(id, s)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Long id) {
        return ResponseEntity.ok(
                studentService.deleteStudent(id)
        );
    }

//     @PostMapping("/students")
//     public String addStudent(@RequestBody Student s){
//         students.add(s);
//         return "Students Added Successfully";
//     }
}
