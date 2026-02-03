package com.apiexample_sep.service;

import com.apiexample_sep.dto.EmployeeDto;
import com.apiexample_sep.entity.Employee;
import com.apiexample_sep.exception.ResourceNotFoundException;
import com.apiexample_sep.repository.EmployeeRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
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

    public List<Employee> getAllEmployees(int pageNo, int pageSize, String sortBy, String sortDir) {

        Sort sort = sortDir.equalsIgnoreCase("asc")?Sort.by(Sort.Direction.ASC,sortBy):Sort.by(Sort.Direction.DESC,sortBy);
        Pageable pageable = PageRequest.of(pageNo,pageSize, sort);

        Page<Employee> employees = employeeRepository.findAll(pageable);
        List<Employee> contents = employees.getContent();
        return contents;

    }

    public Employee getEmployeeById(long eid) {
        Employee employee= employeeRepository.findById(eid).orElseThrow(
                ()->new ResourceNotFoundException("Record Not Found")
        );
        return employee;
    }
}

