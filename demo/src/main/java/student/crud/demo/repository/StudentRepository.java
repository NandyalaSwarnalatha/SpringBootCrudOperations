package student.crud.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import student.crud.demo.model.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {
	
}
