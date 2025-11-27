package com.dev;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class StudentController {

    @Autowired
    private StudentRespository studentRespository;

    @RequestMapping("/getStudents")
    List<Student> getAllStudents(){

//        return List.of(
//                new Student(1, "Atmaram", 20),
//                new Student(2, "Sushant", 22),
//                new Student(3, "Prashant", 23)
//        );
        return studentRespository.findAll();

    }

    @RequestMapping("/addStudent")
    public void addStudent(){
        Student student = new Student();
        student.setName("Ramesh");
        student.setAge(25);
        studentRespository.save(student);


    }


}
