package org.example;

import Controller.StudentController;
import Services.StudentService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import repository.InMemoryStudentRepository;
import Configs.AppConfiguration;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
//
//@Configuration
//@ComponentScan(basePackages = {"Controller", "Services", "repository"})
public class Main {

    static void main() {


//        AnnotationConfigApplicationContext ctx =
//                new AnnotationConfigApplicationContext(Main.class);
//
//        StudentController controller = ctx.getBean(StudentController.class);
//        controller.register(1, "Ali");
//        controller.register(2, "Mona");
//        controller.show();
//
//        ctx.close();




        AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext();

        ctx.register(AppConfiguration.class);

        System.out.println("After Registeration ");
        ctx.refresh();

        StudentController c = ctx.getBean(StudentController.class);
        c.register(1, "Ali");
        c.show();

        ctx.close();
    }
}
