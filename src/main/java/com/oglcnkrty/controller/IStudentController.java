package com.oglcnkrty.controller;

import com.oglcnkrty.dto.DtoStudent;
import com.oglcnkrty.dto.DtoStudentIU;

import java.util.List;

public interface IStudentController {
    public DtoStudent saveStudent(DtoStudentIU dtoStudentIU);

    public DtoStudent getStudentById(Integer id);

    public List<DtoStudent> getAllStudents();

    public void deleteStudentById(Integer id);

    public DtoStudent updateStudent(DtoStudentIU dtoStudentIU, Integer id);
}
