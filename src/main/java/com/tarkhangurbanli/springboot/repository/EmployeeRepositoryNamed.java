package com.tarkhangurbanli.springboot.repository;

import com.tarkhangurbanli.springboot.entity.EmployeeEntity;
import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class EmployeeRepositoryNamed {

    private final NamedParameterJdbcTemplate namedParameterJdbcTemplate;

    private final RowMapper<EmployeeEntity> rowMapper = (rs, rowNum) -> {
        EmployeeEntity employee = new EmployeeEntity();
        employee.setId(rs.getLong("id"));
        employee.setName(rs.getString("name"));
        employee.setPosition(rs.getString("position"));
        employee.setSalary(rs.getBigDecimal("salary"));
        return employee;
    };

    public EmployeeEntity findById(Long id) {
        String sql = "SELECT * FROM employee_jdbc.public.employees WHERE id = :id";
        return namedParameterJdbcTemplate.queryForObject(sql, Map.of("id", id), rowMapper);
    }

    public void save(EmployeeEntity employee) {
        String sql = "INSERT INTO employee_jdbc.public.employees (name, position, salary) VALUES (:name, :position, :salary)";
        namedParameterJdbcTemplate.update(sql, Map.of(
                "name", employee.getName(),
                "position", employee.getPosition(),
                "salary", employee.getSalary()
        ));
    }

    public List<EmployeeEntity> findAll() {
        String sql = "SELECT * FROM employee_jdbc.public.employees";
        return namedParameterJdbcTemplate.query(sql, rowMapper);
    }

    public void batchInsert(List<EmployeeEntity> employees) {
        String sql = "INSERT INTO employee_jdbc.public.employees (name, position, salary) VALUES (:name, :position, :salary)";

        namedParameterJdbcTemplate.batchUpdate(sql,
                employees.stream()
                        .map(e -> Map.of(
                                "name", e.getName(),
                                "position", e.getPosition(),
                                "salary", e.getSalary()
                        ))
                        .toArray(Map[]::new)
        );
    }

    public void deleteById(Long id) {
        String sql = "DELETE FROM employee_jdbc.public.employees WHERE id = :id";
        namedParameterJdbcTemplate.update(sql, Map.of("id", id));
    }

}
