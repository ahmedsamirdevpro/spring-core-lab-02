import config.StudentBeanConfiguration;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import student.controller.OldStudentController;
import student.controller.StudentController;
import student.repository.RegTest;
import student.repository.StudentRepository;
import student.service.StudentService;

public class Main {

    public static void main(String[] args) {

        ApplicationContext context = new AnnotationConfigApplicationContext(StudentBeanConfiguration.class);

        StudentRepository repository = context.getBean("studentRepository", StudentRepository.class);
        System.out.println(repository);

        StudentService service = context.getBean("studentService", StudentService.class);
        System.out.println(service);

        try {
            OldStudentController Oldcontroller = context.getBean("oldStudentController", OldStudentController.class);
            System.out.println(service);
        }catch (Exception e){
            System.out.println("Old Controller Bean Doesn't Exist");
        }

        RegTest regTest=context.getBean("regTest",RegTest.class);
        System.out.println(regTest);

        StudentController controller = context.getBean("studentController", StudentController.class);
        controller.displayStudents();

    }
}