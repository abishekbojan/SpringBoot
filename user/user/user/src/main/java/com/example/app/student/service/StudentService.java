package com.example.app.student.service;

import com.example.app.student.dto.AddressDTO;
import com.example.app.student.dto.StudentRequest;
import com.example.app.student.dto.StudentResponse;
import com.example.app.student.model.Address;
import com.example.app.student.model.Student;
import com.example.app.student.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;

    public List<StudentResponse> getAllStudent() {
        return studentRepository.findAll().stream().map(this::mapToStudentResponse)
                .collect(Collectors.toList());
    }

    public String addStudent(Student s) {
        studentRepository.save(s);
        return "Student Added Successfully";
    }

    public StudentResponse getStudent(Long id) {
        return studentRepository.findById(id)
                .map(this::mapToStudentResponse) // map the original object to the response
                .orElse(null);
    }

    public StudentResponse updateStudent(Long id, StudentRequest s) {
        Student student = studentRepository.findById(id).orElse(null);
        if (student == null){
            return null;
        }

        student.setFirstName(s.getFirstName());
        student.setLastName(s.getLastName());
        student.setPhone(s.getPhone());
        student.setEmail(s.getEmail());
        if (s.getAddress()!=null){
            Address address = student.getAddress();
            if (address == null){
                address = new Address();
            }
            address.setStreet(s.getAddress().getStreet());
        }

        Student updatedStudent = studentRepository.save(student);
        return mapToStudentResponse(updatedStudent);
    }

    public String deleteStudent(Long id) {
        if (studentRepository.existsById(id)) {
            studentRepository.deleteById(id);
            return "Student Deleted Successfully";
        }

        return "Student Not Found";
    }

    private StudentResponse mapToStudentResponse(Student student){

        StudentResponse response = new StudentResponse();

        response.setId(student.getId());
        response.setFirstName(student.getFirstName());
        response.setLastName(student.getLastName());
        response.setPhone(student.getPhone());
        response.setEmail(student.getEmail());
        response.setRole(student.getUserRole());

        if(student.getAddress() != null){
            AddressDTO addressDTO = new AddressDTO();

            addressDTO.setStreet(student.getAddress().getStreet());
            addressDTO.setCity(student.getAddress().getCity());
            addressDTO.setState(student.getAddress().getState());
            addressDTO.setCountry(student.getAddress().getCountry());
            addressDTO.setZipCode(student.getAddress().getZipCode());

            response.setAddress(addressDTO);
        }

        return response;
    }

    }
