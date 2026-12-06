package Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import repository.Student;
import repository.StudentRepository;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository repository;


//    public StudentService() {
//        System.out.println("A: no-arg constructor");
//    }
//
//    @Autowired
    public StudentService(StudentRepository repository) {
        this.repository = repository;
        System.out.println("B: constructor with repo @" + System.identityHashCode(repository));
    }
    public void register(Student s)     { repository.save(s); }
    public List<Student> listStudents() { return repository.findAll(); }
}