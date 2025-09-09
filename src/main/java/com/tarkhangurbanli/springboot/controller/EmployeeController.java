package com.tarkhangurbanli.springboot.controller;

import com.tarkhangurbanli.springboot.entity.EmployeeEntity;
import com.tarkhangurbanli.springboot.service.EmployeeService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/employees")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService service;

    @PostMapping
    public String create(@RequestBody EmployeeEntity entity){
        service.saveEmployee(entity);
        return "Employee created successfully";
    }

    @PostMapping("/saveAll")
    public String createAll(@RequestBody List<EmployeeEntity> entities){
        service.saveAll(entities);
        return "Employees created successfully";
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable("id") Long id){
        service.deleteEmployee(id);
        return "Employee deleted successfully";
    }

    @GetMapping("/{id}")
    public EmployeeEntity getById(@PathVariable Long id){
        return service.findEmployeeById(id);
    }

    @GetMapping
    public List<EmployeeEntity> getAll(){
        return service.findAllEmployees();
    }

}
