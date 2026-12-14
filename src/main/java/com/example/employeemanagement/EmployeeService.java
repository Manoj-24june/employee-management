package com.example.employeemanagement;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    private final EmployeeRepository repository;

    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    // CREATE
    public Employee create(EmployeeRequest request) {

        Employee employee = new Employee(
                request.name(),
                request.email(),
                request.department()
        );

        return repository.save(employee);
    }

    // READ ALL
    public List<Employee> findAll() {
        return repository.findAll();
    }

    // READ BY ID
    public Optional<Employee> findById(Long id) {
        return repository.findById(id);
    }

    // UPDATE
    public Optional<Employee> update(
            Long id, EmployeeRequest request) {

        return repository.findById(id).map(employee -> {

            employee.setName(request.name());
            employee.setEmail(request.email());
            employee.setDepartment(request.department());

            return repository.save(employee);
        });
    }

    // DELETE
    public boolean delete(Long id) {

        if (!repository.existsById(id)) {
            return false;
        }

        repository.deleteById(id);
        return true;
    }
}