package com.apiexample_sep.controller;

import com.apiexample_sep.dto.APIResponse;
import com.apiexample_sep.dto.EmployeeDto;
import com.apiexample_sep.entity.Employee;
import com.apiexample_sep.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/employee")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    //http://localhost:8080/api/v1/employee/save
    @PostMapping("/save")
    public ResponseEntity<APIResponse> createEmployee(
            @Valid @RequestBody Employee emp,
            BindingResult result


    ){
        APIResponse<String> response = new APIResponse<>();
        if(result.hasErrors()){
            response.setStatus(500);
            response.setMessage("Invalidvalid input");
            response.setData(result.getFieldError().getDefaultMessage());
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        String status = employeeService.createEmployee(emp);

        if(status.equals("done")){
            response.setMessage("transaction is completed");
            response.setData("done");
            response.setStatus(201);
            return new ResponseEntity<>(response, HttpStatus.CREATED);
        }

        response.setMessage("transaction is failed");
        response.setData("duplicate Entry");
        response.setStatus(500);
        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @DeleteMapping("/delete")
    public ResponseEntity<APIResponse> deleteEmployee(
       @RequestParam     long id
    ){
        employeeService.deleteEmployee(id);

        APIResponse<String> response = new APIResponse<>();
            response.setMessage("transaction is completed");
            response.setData("done");
            response.setStatus(200);
            return new ResponseEntity<>(response, HttpStatus.OK);
        }

        @PutMapping("/update/{id}")
        public ResponseEntity<APIResponse<EmployeeDto>> updateEmployeeRecord(
                @RequestBody EmployeeDto employeeDto,
                @PathVariable long id
        ){
           EmployeeDto dto = employeeService.updateRegistration(id, employeeDto);
           APIResponse<EmployeeDto> response = new APIResponse<>();
           response.setMessage("Updated");
           response.setData(employeeDto);
           response.setStatus(200);
              return new ResponseEntity<>(response, HttpStatus.OK);
        }

        //http://localhost:8080/api/v1/employee/all?pageNo=0&pageSize=5
    @GetMapping("/all")
        public ResponseEntity<APIResponse<List<Employee>>> getEmployees(
            @RequestParam(name="pageNo", defaultValue = "0",required=false) int pageNo,
            @RequestParam(name="pageSize", defaultValue ="5", required = false)  int pageSize,
            @RequestParam(name="sortBy", defaultValue ="id", required = false)  String  sortBy,
            @RequestParam(name="sortDir", defaultValue ="id", required = false)  String sortDir
    ){


            List<Employee> employees = employeeService.getAllEmployees(pageNo,pageSize, sortBy,sortDir);
            APIResponse<List<Employee>> response = new APIResponse<>();
            response.setMessage("Done");
            response.setData(employees);
            response.setStatus(200);

            return new ResponseEntity<>(response, HttpStatus.OK);
        }

    //http://localhost:8080/api/v1/employee/id/5
        @GetMapping("/id/{eid}")
        public ResponseEntity<APIResponse<Employee>> getEmployeeBtId(
                @PathVariable long eid
        ){
           Employee employee =  employeeService.getEmployeeById(eid);
            APIResponse<Employee> response = new APIResponse<>();
            response.setMessage("Updated");
            response.setData(employee);
            response.setStatus(200);

            return new ResponseEntity<>(response, HttpStatus.OK);
        }
    }


