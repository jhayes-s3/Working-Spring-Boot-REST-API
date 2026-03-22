package com.jms.mavendemo2.repository;
import com.jms.mavendemo2.model.Employee;
import org.springframework.data.repository.CrudRepository;

public interface EmployeeRepository extends CrudRepository<Employee, Integer> {
    Employee findEmployeeById(Integer id);
}
