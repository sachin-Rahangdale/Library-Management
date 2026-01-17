package com.example.Library.Management.service;

import com.example.Library.Management.Enums.Status;
import com.example.Library.Management.dto.StudentRequestDto;
import com.example.Library.Management.dto.StudentResponseDto;
import com.example.Library.Management.exception.StudentNotFoundException;
import com.example.Library.Management.model.Card;
import com.example.Library.Management.model.Student;
import com.example.Library.Management.repository.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Service
public class StudentServiceImpl {

    @Autowired
    StudentRepo studentRepo;

// converting student data to studentresponsesto
    private StudentResponseDto mapToResponse(Student student){
        StudentResponseDto dto = new StudentResponseDto();
        dto.setStudId(student.getStudId());
        dto.setAge(student.getAge());
        dto.setDepartment(student.getDepartment());
        dto.setMobNo(student.getMobNo());
        dto.setName(student.getName());
        return dto;
    }

    public String addStudent(StudentRequestDto studentData) throws ParseException {
        Student student = new Student();
        student.setAge(studentData.getAge());
        student.setName(studentData.getName());
        student.setDepartment(studentData.getDepartment());
        student.setMobNo(studentData.getMobNo());

        Card card = new Card();
        card.setCardStatus(Status.ACTIVATED);
        SimpleDateFormat format = new SimpleDateFormat("yyyy-mm-dd");
        Date date = format.parse(LocalDateTime.now().plusYears(4).toString());
        card.setStudent(student);
        student.setCard(card);

        studentRepo.save(student);
        return"Student saved succesfuly";
    }

    public StudentResponseDto findStudent(int studId) {
        Student student = studentRepo.findById(studId)
                .orElseThrow(()-> new StudentNotFoundException("student not found "));
        return mapToResponse(student);
    }


    public List<StudentResponseDto> findAll(){

        List<Student> students = studentRepo.findAll();
        List<StudentResponseDto> stud = new ArrayList<>();

        for(Student student: students){// for each loop
            stud.add(mapToResponse(student));
        }
        return stud;
    }

    public StudentResponseDto updateMobile(int studId, String mobNo){
        Student newStud = studentRepo.findById(studId)
                .orElseThrow(()->
                        new StudentNotFoundException
                                (" student not found with id: "+ studId));
        newStud.setMobNo(mobNo);
        Student updatedStup = studentRepo.save(newStud);
        return mapToResponse(updatedStup);
    }

    public String deleteById(int studId){
        Student newStud = studentRepo.findById(studId)
                .orElseThrow(()->
                        new StudentNotFoundException
                                (" student not found with id: "+ studId));
        studentRepo.deleteById(newStud.getStudId());
        return "Student deleted succesfully";
    }
}
