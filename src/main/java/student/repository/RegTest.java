package student.repository;

import org.springframework.stereotype.Component;

@Component("regTest")
public class RegTest {

    public RegTest() {
        System.out.println("RegTest Bean Created");
    }

    public void test() {
        System.out.println("Regex Filter Done ");
    }
}