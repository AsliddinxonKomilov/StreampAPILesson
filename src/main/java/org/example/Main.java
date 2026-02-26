package org.example;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;


public class Main {
    public static void main(String[] args) throws IOException {

        String files = Files.readString(Path.of("data.json"));
        Gson gson = new Gson();

        Type type = new TypeToken<List<Student>>() {
        }.getType();
        List<Student> students = gson.fromJson(files, type);

        Predicate<Student> filterByCountry = (e) -> e.getCountry().equals("Uzbekistan");
        Predicate<Student> filterByAge = (e) -> e.getAge() >= 20;
        Predicate<Student> filter = filterByCountry.and(filterByAge);
        //imperative(students);
        List<Student> studentList = students.stream()
                .filter(filter)
                .limit(100)
                .skip(2)
                .toList();

        studentList.forEach(System.out::println);
    }

    private static void imperative(List<Student> students) {
        List<Student> studentAge = new ArrayList<>();
        for (Student student : students) {
            if (student.getAge() < 20){
                studentAge.add(student);
            }
        }
        studentAge.forEach(System.out::println);
    }
}
