package Configs;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration

@ComponentScan(basePackages = {"Controller", "Services", "repository"})
//basePackages = {"Controller", "Services", "repository"},
//useDefaultFilters = false,
//includeFilters = @ComponentScan.Filter(
//        type = FilterType.ASSIGNABLE_TYPE,
//        classes = {StudentService.class, InMemoryStudentRepository.class}))
public class AppConfiguration {
    public AppConfiguration() {
        System.out.println("AppConfiguration created @" + System.identityHashCode(this));


    }
}