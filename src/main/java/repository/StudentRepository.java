package repository;

import org.springframework.stereotype.Repository;

import java.util.List;


public interface StudentRepository {
    void save(Student student);
    List<Student> findAll();
}

