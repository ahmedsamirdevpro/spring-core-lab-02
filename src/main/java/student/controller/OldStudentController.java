package student.controller;

import org.springframework.stereotype.Controller;

@Deprecated
@Controller("oldStudentController")
public class OldStudentController {

    public OldStudentController() {
        System.out.println("Old Controller Bean Created");
    }
}