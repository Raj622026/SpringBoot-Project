package in.raj.CrudOperation.controller;


import in.raj.CrudOperation.entity.Employee;
import in.raj.CrudOperation.repository.EmployeeRepository;
import in.raj.CrudOperation.response.ApiResponse;
import in.raj.CrudOperation.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/employee")

public class EmployeeController {
    private EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    //Create Employee
//    @PostMapping("/create")
//    public ResponseEntity<Employee> createEmployee(@RequestBody Employee employee){
//        Employee employeeCreate=employeeService.createEmployee(employee);
//        return ResponseEntity.status(HttpStatus.CREATED).body(employeeCreate);
//    }
//
//    //Read employee
//    @GetMapping("/get/{id}")
//    public ResponseEntity<Employee> getEmployee(@PathVariable Integer id){
//        Employee employeeRes=employeeService.getEmployee(id);
//        if(employeeRes==null){
//            return ResponseEntity.notFound().build();
//        }
//        return ResponseEntity.ok(employeeRes);
//    }
//    @GetMapping("/getAll")
//    public ResponseEntity<List<Employee>> getAllEmployee(){
//        List<Employee>employeeList=employeeService.getAllEmployee();
//        if(employeeList.isEmpty()){
//            return ResponseEntity.notFound().build();
//        }
//        return ResponseEntity.ok(employeeList);
//    }
//    @PutMapping("/update")
//    public ResponseEntity<Employee> updateEmployee(@PathVariable Integer id,@RequestBody Employee employee){
//        Employee employeeResp=employeeService.updateEmployee(id,employee);
//        if(employeeResp==null){
//            return ResponseEntity.notFound().build();
//        }
//
//    }
    @Autowired
    private EmployeeRepository employeeRepository;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<Employee> saveEmployee(@RequestBody Employee employee){
        Employee employeeRes=employeeRepository.save(employee);
        ApiResponse<Employee>responseBody=new ApiResponse<Employee>(HttpStatus.CREATED.value(), Instant.now(),"Employee Inserted",employeeRes);

        return responseBody;
    }
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/all")
    public ApiResponse<List<Employee>> saveAllEmployee(@RequestBody List<Employee> employeeList){
        List<Employee>employees=employeeRepository.saveAll(employeeList);
        return new ApiResponse<List<Employee>>(HttpStatus.CREATED.value(),Instant.now(),"List of employee is Inserted",employees);
    }
    @ResponseStatus(HttpStatus.FOUND)
    @GetMapping("/all")
    public ApiResponse<List<Employee>> findAllEmployee(){
        List<Employee>employees= employeeRepository.findAll();
        return new ApiResponse<List<Employee>>(HttpStatus.FOUND.value(),Instant.now(),"List of Employee are getting",employees);
    }
    @ResponseStatus(HttpStatus.FOUND)
    @GetMapping("/{empId}")
    public ApiResponse<Employee> findEmployeeById(@PathVariable(name="empId") Integer id){
        Optional<Employee> o=employeeRepository.findById(id);
        if(o.isPresent()){
            return new ApiResponse<Employee>(HttpStatus.FOUND.value(),Instant.now(),"Employee get",o.get() );
        }else{
            throw new IllegalArgumentException("Id is not Exist"+id);
        }
    }
    @ResponseStatus(HttpStatus.ACCEPTED)
    @PutMapping("/employee")
    public Employee updateEmployee(@RequestBody Employee employee){
        if(employee.getId()==null){
            throw new IllegalArgumentException("need to pass id ");
        }
        Optional<Employee> o=employeeRepository.findById(employee.getId());
        if(o.isPresent()){
            return employeeRepository.save(employee);
        }
        else{
            throw new IllegalStateException("Employee not fount by id: "+employee.getId());
        }
    }
    @ResponseStatus(HttpStatus.OK)
    @DeleteMapping("/employee/{id}")
    public String deleteEmployee(@PathVariable Integer id){
        Optional<Employee>o=employeeRepository.findById(id);
        if(o.isPresent()){
            employeeRepository.delete(o.get());
            return "record is deleted with"+id;
        }
        else{
            throw new IllegalStateException("Employee not found with id:"+id);
        }
    }
}
