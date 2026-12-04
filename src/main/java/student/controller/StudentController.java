package student.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import student.model.Student;
import student.service.StudentService;

import java.util.List;

@Controller("studentController")
public class StudentController {

    private final StudentService studentService;

    @Autowired
    public StudentController(StudentService studentService) {

        this.studentService = studentService;
    }

    public void displayStudents() {
        List<Student> students = studentService.getAllStudents();

        students.forEach(System.out::println);
    }
}