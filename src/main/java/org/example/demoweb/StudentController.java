package org.example.demoweb;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;


@RestController
public class StudentController {

    private List<Student> students = new ArrayList<>();

    public   StudentController (){
        students.add(new Student(1,"Abhi",25,"kcabhi@gmail.com"));


        students.add(new Student(2,"hari", 23, "hari@gmail.com" ));

        students.add(new Student(3,"sita", 23, "sita@gmail.com"));

    }

    // get all students
   @GetMapping("/students")
    public List<Student> getStudents(){
        return students;
    }

    @GetMapping("/students/id/{id}")
    public Student getStudentsById(@PathVariable int id) {
        for (Student student : students){
            if (student.getId() == id){
                return  student;
            }
        }
        return  null;
    }
    @GetMapping("/students/mail/{mail}")
    public Student getStudentByMail(@PathVariable String mail){
        for (Student student : students){
            if (student.getEmail().equalsIgnoreCase(mail)){
                return student;
            }
        }   
        return null;
    }

    @GetMapping("/students/count")
    public int getStudentCount(){
        return students.size();

    }

    // add a new student
    @PostMapping("/students")
    public  String addStudent(@RequestBody Student student){
        for (Student s : students){
            if (s.getId() == student.getId()){
                return "Student already exits";
            }
        }
        students.add(student);
        return  "Student Added Successfully";
    }

}
