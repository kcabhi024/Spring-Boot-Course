package org.example.studentinfo;


import org.springframework.web.bind.annotation.*;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

@RestController
public class StudentController {


    private List<Student> students = new   ArrayList<Student>();

    public StudentController(){
        students.add( new Student(1,"hari", 22, "Hari@email.com"));
        students.add( new Student(2,"Abhi", 21, "abhi@email.com"));
        students.add( new Student(3,"Ram", 22, "ram@email.com"));
        students.add( new Student(4,"Nabin", 23, "nabin@email.com"));
    }

    @GetMapping("/students")
    public List<Student> getStudents(){
        return students;
    }
    @GetMapping("/students/{id}")
    public Student getStudentsById(@PathVariable int id){
        for (Student s : students){
            if (s.getId() == id){
                return  s;
            }
        }
        return  null;
    }

    @GetMapping("/students/count")
    public int studentCount(){
        return students.size();
    }

    @PostMapping("/students")
    public String addStudent (@RequestBody Student student){
        for (Student s : students){
            if (s.getId() == student.getId()){
                return "student already exists";
            }
        }

        students.add(student);
        return "student added successfully";

    }
    @PutMapping("/students/{id}")
    public String updateStudent(@PathVariable int id, @RequestBody Student updateStudent){

        for (Student s : students){
            if (s.getId()== id){

                s.setName(updateStudent.getName());
                s.setAge(updateStudent.getAge());
                s.setEmail(updateStudent.getEmail());

                return "Student Updated Successfully";
            }
        }
        return "Student not found";
    }



    // for delete student
    @DeleteMapping("/students/{id}")
    public  String deleteStudent(@PathVariable int id){
            for (Student s : students){
                if (s.getId() == id){
                    students.remove(s);
                    return "student Deleted sucessfully";
                }
            }
            return "student not found";
    }

}
