package com.tarkhangurbanli.springboot.service.impl;

import com.tarkhangurbanli.springboot.entity.EmployeeEntity;
import com.tarkhangurbanli.springboot.repository.EmployeeRepository;
import com.tarkhangurbanli.springboot.service.EmployeeService;
import jakarta.annotation.PostConstruct;
import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;

    @Override
    public void saveEmployee(EmployeeEntity employee) {
        log.info("ActionLog.saveEmployee.start with name: {}", employee.getName());
        employeeRepository.save(employee);
        log.info("ActionLog.saveEmployee.end with name: {}", employee.getName());
    }

    @Override
    public void saveAll(List<EmployeeEntity> employees) {
        String names = employees.stream()
                .map(emp -> String.valueOf(emp.getName()))
                .collect(Collectors.joining(", "));

        log.info("ActionLog.updateEmployee.start with names: {}", names);

        employeeRepository.batchInsert(employees);

        log.info("ActionLog.updateEmployee.end with total count: {}", employees.size());
    }

    @Override
    public void deleteEmployee(Long id) {
        log.info("ActionLog.deleteEmployee.start with id: {}", id);
        employeeRepository.deleteById(id);
        log.info("ActionLog.deleteEmployee.end with id: {}", id);
    }

    @Override
    public EmployeeEntity findEmployeeById(Long id) {
        log.info("ActionLog.findEmployeeById.start with id: {}", id);
        var employee = employeeRepository.findById(id);
        log.error("ActionLog.findEmployeeById.end with id: {}", id);
        return employee;

    }

    @Override
    public List<EmployeeEntity> findAllEmployees() {
        return employeeRepository.findAll();
    }

    @PostConstruct
    public void init(){
        var employeeEntity = EmployeeEntity.builder()
                .name("John")
                .position("Senior Developer")
                .salary(BigDecimal.valueOf(1000.0))
                .build();
        saveEmployee(employeeEntity);
    }

}
