package com.tarkhangurbanli.springboot.service;

import com.tarkhangurbanli.springboot.entity.EmployeeEntity;
import java.util.List;

public interface EmployeeService {

    void saveEmployee(EmployeeEntity employee);

    void saveAll(List<EmployeeEntity> employees);

    void deleteEmployee(Long id);

    EmployeeEntity findEmployeeById(Long id);

    List<EmployeeEntity> findAllEmployees();

}
