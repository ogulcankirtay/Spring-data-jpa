package com.oglcnkrty.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DtoStudentIU {

    @NotEmpty(message = "Firstname alanı boş olamaz")
    @Min(value = 3, message = "Firstname min 3 olabilir")
    @Max(value = 20, message = "Firstname Max 20 olabilir")
    private String firstName;

    @Size(min = 3, max = 30, message = "LastName Min 3 Max 30 olabilir")
    private String lastName;

    @Email(message = "E mail formatında giriş yapınız")
    private String email;

    @Size(min = 11, max = 11, message = "Tckn alanı 11 karakter olmalıdır")
    @NotEmpty(message = "Tckn Boş olamaz")
    private String tckn;

    private Date dateOfBirth;
}
