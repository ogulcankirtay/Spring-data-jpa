package com.oglcnkrty.exception;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiError<T> {
    private String id;

    private String message;

    private Date errorTime;

    private T error;
}
