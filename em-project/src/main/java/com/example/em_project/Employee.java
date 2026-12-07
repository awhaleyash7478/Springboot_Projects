package com.example.em_project;

import lombok.Data;
import org.springframework.stereotype.Component;

@Data
@Component
public class Employee {
    private Long id;
    private String name;
    private String mobno;
    private String email;

}
