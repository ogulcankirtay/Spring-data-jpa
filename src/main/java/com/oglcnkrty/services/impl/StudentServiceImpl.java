package com.oglcnkrty.services.impl;

import com.oglcnkrty.dto.DtoCourse;
import com.oglcnkrty.dto.DtoStudent;
import com.oglcnkrty.dto.DtoStudentIU;
import com.oglcnkrty.entities.Course;
import com.oglcnkrty.entities.Student;
import com.oglcnkrty.repository.StudentRepository;
import com.oglcnkrty.services.IStudentService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class StudentServiceImpl implements IStudentService {
    @Autowired
    private StudentRepository studentRepository;

    @Override
    public DtoStudent saveStudent(DtoStudentIU dtoStudentIU) {
        Student student = new Student();
        DtoStudent response = new DtoStudent();
        BeanUtils.copyProperties(dtoStudentIU, student);

        Student dbStudent = studentRepository.save(student);
        BeanUtils.copyProperties(dbStudent, response);
        return response;
    }

    @Override
    public DtoStudent getStudentById(Integer id) {
        Optional<Student> optional = studentRepository.findById(id);
        DtoStudent response = new DtoStudent();
        if (optional.isPresent()) {
            Student dbStudent = (Student) optional.get();
            BeanUtils.copyProperties(dbStudent, response);

            if (!dbStudent.getCourses().isEmpty())
                for (Course course : dbStudent.getCourses()) {
                    DtoCourse dtoCourse = new DtoCourse();
                    BeanUtils.copyProperties(course, dtoCourse);

                    response.getCourses().add(course);
                }
            return response;
        }
        return null;
    }

    @Override
    public List<DtoStudent> getAllStudents() {
        List<Student> dbStudent = studentRepository.findAll();
        List<DtoStudent> response = new ArrayList<>();
        dbStudent.forEach(student -> {
            DtoStudent responseDto = new DtoStudent();
            BeanUtils.copyProperties(student, responseDto);
            response.add(responseDto);
        });
        return response;
    }

    @Override
    public void deleteStudentById(Integer id) {
        Optional<Student> optional = studentRepository.findById(id);
        if (optional.isPresent()) {
            studentRepository.deleteById(id);
        }
    }

    @Override
    public DtoStudent updateStudent(DtoStudentIU dtoStudentIU, Integer id) {
        DtoStudent response = new DtoStudent();
        Optional<Student> optional = studentRepository.findById(id);
        if (optional.isPresent()) {
            Student dbStudent = optional.get();

            dbStudent.setFirstName(dtoStudentIU.getFirstName());
            dbStudent.setLastName(dtoStudentIU.getLastName());
            dbStudent.setEmail(dtoStudentIU.getEmail());
            dbStudent.setDateOfBirth(dtoStudentIU.getDateOfBirth());

            Student updatedStudent = studentRepository.save(dbStudent);

            BeanUtils.copyProperties(updatedStudent, response);
        }

        return null;
    }
}
