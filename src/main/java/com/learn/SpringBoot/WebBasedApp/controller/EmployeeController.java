package com.learn.SpringBoot.WebBasedApp.controller;

import com.learn.SpringBoot.WebBasedApp.DTO.EmployeeDTO;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = "/employee")
public class EmployeeController{
        @GetMapping("/hii")//http://localhost:8080/employee/hii
        public String sayHelloToEmployee(){
            return "Hello Raushan Raj This Side "; // response
        }
        @GetMapping("/evening") // http://localhost:8080/employee/evening
        public String sayGoodEvening(){
            return "Good Evening";
        }

        @GetMapping("/age/{myage}") // http://localhost:8080/employee/age/27
        public String sayAge(@PathVariable Integer myage){
           return "Hii My age is "+myage;
        }

    @GetMapping("/dept") // http://localhost:8080/employee/dept?mydept=programming
    public String sayDept(@RequestParam String mydept){
        return "Hii My department is "+mydept;
    }

    @GetMapping("/create/{eid}") // http://localhost:8080/employee/create/27
    public EmployeeDTO createEmp(@PathVariable Integer eid){
        return new EmployeeDTO(eid,"Raushan","Programming");

        }

}
