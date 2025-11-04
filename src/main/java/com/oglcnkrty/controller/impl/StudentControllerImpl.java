package com.oglcnkrty.controller.impl;

import com.oglcnkrty.controller.IStudentController;
import com.oglcnkrty.dto.DtoStudent;
import com.oglcnkrty.dto.DtoStudentIU;
import com.oglcnkrty.services.IStudentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rest/api/student")
public class StudentControllerImpl implements IStudentController {

    @Autowired
    private IStudentService studentService;

    @PostMapping("/save")
    @Override
    public DtoStudent saveStudent(@Valid @RequestBody DtoStudentIU dtoStudentIU) {
        return studentService.saveStudent(dtoStudentIU);
    }

    @GetMapping("/list/{id}")
    @Override
    public DtoStudent getStudentById(@PathVariable(value = "id") Integer id) {
        return studentService.getStudentById(id);
    }

    @GetMapping("/list")
    @Override
    public List<DtoStudent> getAllStudents() {
        return studentService.getAllStudents();
    }

    @DeleteMapping("delete/{id}")
    @Override
    public void deleteStudentById(@PathVariable(value = "id") Integer id) {
        studentService.deleteStudentById(id);
    }

    @PutMapping("/update/{id}")
    @Override
    public DtoStudent updateStudent(@RequestBody @Valid DtoStudentIU dtoStudentIU, @PathVariable(value = "id") Integer id) {
        return studentService.updateStudent(dtoStudentIU, id);
    }
}
