package config;

import annotations.MyService;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;
import student.controller.OldStudentController;
import student.repository.RegTest;
import student.repository.StudentRepository;

@ComponentScan(
        basePackages = "student",
        includeFilters = @ComponentScan.Filter(
                type = FilterType.ANNOTATION,
                classes = MyService.class
        ),
        excludeFilters = @ComponentScan.Filter(
                type = FilterType.ANNOTATION,
                classes = Deprecated.class
        )
       // , useDefaultFilters = false
)

@ComponentScan(
        basePackageClasses = StudentRepository.class,
        includeFilters = @ComponentScan.Filter(
                type = FilterType.REGEX,
                pattern = "student\\.repository\\.Reg.*"
        )
)

public class StudentBeanConfiguration {
}