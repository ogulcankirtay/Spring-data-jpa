package com.oglcnkrty.dto;

import com.oglcnkrty.entities.Course;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DtoStudent {

    private String firstName;

    private String lastName;

    private String email;

    private String tckn;

    private List<Course> courses = new ArrayList<>();
}
