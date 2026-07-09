package com.example.demo;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StudentDTO {
       private int id;

       private String name;

       private String email;

       private String course;
}
