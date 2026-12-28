package in.strikes.demoDtoCrud.repository;

import in.strikes.demoDtoCrud.entity.Student;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long>{

    // Individual search
    List<Student> findByAge(int age);
    List<Student> findByAgeBetween(int minAge, int maxAge);

    // Combined search with pagination
    Page<Student> findByAge(int age, Pageable pageable);
    Page<Student> findByNameContainingIgnoreCase(String name, Pageable pageable);
    Page<Student> findByAgeBetween(int minAge, int maxAge, Pageable pageable);
    Page<Student> findByRollNo(int rollNo, Pageable pageable);
}
