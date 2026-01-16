package com.example.Library.Management.repository;

import com.example.Library.Management.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepo extends JpaRepository<Student,Integer> {


}
