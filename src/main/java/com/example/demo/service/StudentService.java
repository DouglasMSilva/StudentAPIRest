package com.example.demo.service;

import com.example.demo.dto.StudentDTO;
import com.example.demo.entity.Student;
import com.example.demo.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    
    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public List<Student> getALLStudents() {
        return repository.findAll();
    }

    public List<Student> searchStudents(String name) {
        return repository.findByNameContainingIgnoreCase(name);
    }

    public Student createStudent(StudentDTO dto) {
        Student student = new Student();
        
        student.setName(dto.getName());
        student.setEmail(dto.getEmail());

        return repository.save(student);
    }

    public Student updateStudent(Long id, StudentDTO dto) {
        // Buscar o aluno existente
        Student existingStudent = getStudentById(id);

        if (existingStudent != null) {
            // Atualizar os dados do objeto que veio do banco com os dados do DTO
            existingStudent.setName(dto.getName());
            existingStudent.setEmail(dto.getEmail());
        
          // O save() aqui fará o UPDATE automaticamente por causa do ID 
          return repository.save(existingStudent);
        }

        return null; // Ou lançar uma exceção se for o caso
    }

    public void deleteStudent(Long id) {
        // O Spring Data JPA usa deleteById por padrão
        repository.deleteById(id); 
    }

    public Student getStudentById(Long id) {
        return repository.findById(id).orElse(null);
    }
}
