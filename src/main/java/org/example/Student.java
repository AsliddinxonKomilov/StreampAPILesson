package org.example;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Student {
    private String full_name;
    private String user_name;
    private int age;
    private String title;
    private String country;
    private String phone_number;
}
