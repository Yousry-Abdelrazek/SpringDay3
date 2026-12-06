package repository;

import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class InMemoryStudentRepository implements StudentRepository {
    private final List<Student> students = new ArrayList<>();


    public InMemoryStudentRepository() {
        System.out.println("Repo created        @" + System.identityHashCode(this));
        students.add(new Student(1,"Yousry"));
    }
    public void save(Student s)      { students.add(s); }
    public List<Student> findAll()   { return students; }
}

