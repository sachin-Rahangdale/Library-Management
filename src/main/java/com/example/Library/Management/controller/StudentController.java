package com.example.Library.Management.controller;
import com.example.Library.Management.dto.StudentRequestDto;
import com.example.Library.Management.dto.StudentResponseDto;

import com.example.Library.Management.exception.StudentNotFoundException;
import com.example.Library.Management.service.StudentServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.text.ParseException;
import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {
    @Autowired
    private StudentServiceImpl studentServiceimpl;

    @PostMapping("/add")
    public ResponseEntity<String> addStudent(@RequestBody StudentRequestDto studentRequestDto) throws ParseException {
        studentServiceimpl.addStudent(studentRequestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body("new Student added");
    }

    @GetMapping("/{studId}")
    public ResponseEntity<StudentResponseDto> getStudentById(@PathVariable int studId) {
        try{
            return ResponseEntity.ok(studentServiceimpl.findStudent(studId));
        }catch (StudentNotFoundException e){
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/getAll")
    public ResponseEntity<List<StudentResponseDto>> findAll(){
        return ResponseEntity.ok(studentServiceimpl.findAll());
    }

    @PutMapping("/{studId}")
    public ResponseEntity<StudentResponseDto> updateMobNoById(@PathVariable int studId, @RequestParam String mobNo){
        return ResponseEntity.ok(studentServiceimpl.updateMobile(studId,mobNo));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudById(@PathVariable int studId){
        return ResponseEntity.ok(studentServiceimpl.deleteById(studId));
    }
}
