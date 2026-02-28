package com.liya.student_service.controller;

import com.liya.student_service.dto.StudentDTO;
import com.liya.student_service.dto.StudentMapper;
import com.liya.student_service.entity.Student;
import com.liya.student_service.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    // GET all students
    @GetMapping
    public ResponseEntity<List<StudentDTO>> getAllStudents() {
        List<Student> students = studentService.getAllStudents();
        return ResponseEntity.ok(StudentMapper.toDTOList(students));
    }

    // GET student by ID
    @GetMapping("/{id}")
    public ResponseEntity<StudentDTO> getStudentById(@PathVariable Long id) {
        Student student = studentService.getStudentById(id);
        if (student == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(StudentMapper.toDTO(student));
    }

    // POST create new student
    @PostMapping
    public ResponseEntity<StudentDTO> createStudent(@Valid @RequestBody StudentDTO studentDTO) {
        Student student = StudentMapper.toEntity(studentDTO);
        Student savedStudent = studentService.createStudent(student);
        return new ResponseEntity<>(StudentMapper.toDTO(savedStudent), HttpStatus.CREATED);
    }

    // PUT update student
    @PutMapping("/{id}")
    public ResponseEntity<StudentDTO> updateStudent(@PathVariable Long id, @Valid @RequestBody StudentDTO studentDTO) {
        Student student = StudentMapper.toEntity(studentDTO);
        Student updatedStudent = studentService.updateStudent(id, student);
        if (updatedStudent == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(StudentMapper.toDTO(updatedStudent));
    }

    // DELETE student
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }

    // GET search by email
    @GetMapping("/search/email")
    public ResponseEntity<StudentDTO> findByEmail(@RequestParam String email) {
        Student student = studentService.findByEmail(email);
        if (student == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(StudentMapper.toDTO(student));
    }

    // GET students born before date (JPQL example from requirements)
    @GetMapping("/search/jpql/dob-before")
    public ResponseEntity<List<StudentDTO>> findStudentsBornBefore(@RequestParam String date) {
        LocalDate dob = LocalDate.parse(date);
        List<Student> students = studentService.findStudentsBornBefore(dob);
        return ResponseEntity.ok(StudentMapper.toDTOList(students));
    }
}