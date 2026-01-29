package com.apiexample_sep.service;

import com.apiexample_sep.dto.EmployeeDto;
import com.apiexample_sep.entity.Employee;
import com.apiexample_sep.exception.ResourceNotFoundException;
import com.apiexample_sep.repository.EmployeeRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    public String createEmployee(Employee emp){
      try {
          employeeRepository.save(emp);
          }catch(Exception e) {
          return "Duplicate Email/Mobile";
       }
      return "done";
      }

    public void deleteEmployee(long id) {
        employeeRepository.deleteById(id);
    }

    public EmployeeDto updateRegistration(long id, EmployeeDto employeeDto) {
       Employee employee= employeeRepository.findById(id).orElseThrow(
               ()->new ResourceNotFoundException("Record Not Found")
       );
       employee.setName(employeeDto.getName());
       employee.setEmailId(employeeDto.getEmailId());
       employee.setMobile(employeeDto.getMobile());
       Employee savedEmp = employeeRepository.save(employee);
        BeanUtils.copyProperties(savedEmp,employeeDto);
        return  employeeDto;
    }

    public List<Employee> getAllEmployees() {
        List<Employee> employees = employeeRepository.findAll();

        return employees;

    }

    public Employee getEmployeeById(long eid) {
        Employee employee= employeeRepository.findById(eid).orElseThrow(
                ()->new ResourceNotFoundException("Record Not Found")
        );
        return employee;
    }
}

