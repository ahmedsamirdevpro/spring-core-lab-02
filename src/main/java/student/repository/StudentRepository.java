package student.repository;

import org.springframework.stereotype.Repository;
import student.model.Student;

import java.util.List;

@Repository("studentRepository")
public class StudentRepository {

    public List<Student> findAll() {
        return List.of(
                new Student(1L, "Ahmed"),
                new Student(2L, "Ali"),
                new Student(3L, "Omar")
        );
    }
}