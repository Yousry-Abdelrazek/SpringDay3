package Controller;

import Services.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import repository.Student;

@Controller
public class StudentController {
    //private final StudentService service;



    private StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
        System.out.println("Controller created  @" + System.identityHashCode(this)
                + "  holds service @" + System.identityHashCode(service));
    }
    public void register(int id, String name) { service.register(new Student(id, name)); }
    public void show()                        { System.out.println(service.listStudents()); }
}