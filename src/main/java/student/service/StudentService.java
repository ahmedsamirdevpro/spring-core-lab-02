package student.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import student.model.Student;
import student.repository.StudentRepository;

import java.util.List;

@Service("studentService")
public class StudentService {

    private final StudentRepository studentRepository;

    @Autowired
    public StudentService(@Qualifier("studentRepository") StudentRepository studentRepository) {

            this.studentRepository = studentRepository;
        }

        public List<Student> getAllStudents() {
            return studentRepository.findAll();
        }
    }