package com.tarkhangurbanli.springboot.repository;

import com.tarkhangurbanli.springboot.entity.EmployeeEntity;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class EmployeeRepository {

    private final JdbcTemplate jdbcTemplate;

    public RowMapper<EmployeeEntity> rowMapper = (rs, rowNum) -> {
        EmployeeEntity employee = new EmployeeEntity();
        employee.setId(rs.getLong("id"));
        employee.setName(rs.getString("name"));
        employee.setPosition(rs.getString("position"));
        employee.setSalary(rs.getBigDecimal("salary"));
        return employee;
    };

    public void save(EmployeeEntity employee){
        var sql = "INSERT INTO employee_jdbc.public.employees (name, position, salary) VALUES (?, ?, ?)";
        jdbcTemplate.update(sql, employee.getName(), employee.getPosition(), employee.getSalary());
    }

    public List<EmployeeEntity> findAll() {
        var sql = "SELECT * FROM employee_jdbc.public.employees";
        return jdbcTemplate.query(sql, rowMapper);
    }

    public EmployeeEntity findById(Long id) {
        var sql = "SELECT * FROM employee_jdbc.public.employees WHERE employee_jdbc.public.employees.id = ?";
        return jdbcTemplate.queryForObject(sql, rowMapper, id);
    }

    public void batchInsert(List<EmployeeEntity> employees) {
        var sql = "INSERT INTO employee_jdbc.public.employees (name, position, salary) VALUES (?, ?, ?)";

        jdbcTemplate.batchUpdate(sql, employees, employees.size(), (ps, employee) -> {
            ps.setString(1, employee.getName());
            ps.setString(2, employee.getPosition());
            ps.setBigDecimal(3, employee.getSalary());
        });
    }

    public void deleteById(Long id){
        var sql = "DELETE FROM employee_jdbc.public.employees WHERE id = ?";
        jdbcTemplate.update(sql, id);
    }

}
