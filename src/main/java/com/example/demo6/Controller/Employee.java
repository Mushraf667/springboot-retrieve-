package com.example.demo6.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Employee{
    @GetMapping("/employee/{id}")
    public String getEmployee(@PathVariable int id, @RequestParam String department)
    {
        return "Employee id"+id+", Department "+department;
    }
}





