package student.crud.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import student.crud.demo.model.Student;
import student.crud.demo.repository.StudentRepository;

@Service
public class StudentService {

    private final StudentRepository repo;

    public StudentService(StudentRepository repo) {
        this.repo = repo;
    }

    // CREATE
    public Student saveStudent(Student student) {
        return repo.save(student);
    }

    // READ ALL
    public List<Student> getAllStudents() {
        return repo.findAll();
    }

    // READ ONE
    public Optional<Student> getStudentById(Long id) {
        return repo.findById(id);
    }

    // UPDATE
    public Student updateStudent(Long id, Student newData) {
        // Step 1: Find the existing student by ID
        Student existingStudent = repo.findById(id).orElse(null);

        // Step 2: Check if student exists
        if (existingStudent == null) {
            System.out.println("Student not found with id: " + id);
            return null; // or throw an exception if you want
        }

        // Step 3: Update details
        existingStudent.setName(newData.getName());
        existingStudent.setEmail(newData.getEmail());
        existingStudent.setAge(newData.getAge());

        // Step 4: Save updated student back to database
        return repo.save(existingStudent);
    }

    // DELETE
    public String deleteStudent(Long id) {
        repo.deleteById(id);
        return "Student deleted successfully!";
    }
}
