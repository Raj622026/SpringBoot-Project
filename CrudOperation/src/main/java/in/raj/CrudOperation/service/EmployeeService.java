package in.raj.CrudOperation.service;

import in.raj.CrudOperation.entity.Employee;
import in.raj.CrudOperation.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {
    private EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public Employee createEmployee(Employee employeeReq) {
        Employee employeeRes=employeeRepository.save(employeeReq);
        return employeeRes;
    }

    public Employee getEmployee(Integer id) {
       Optional<Employee> employeeRes =employeeRepository.findById(id);
       if(employeeRes.isPresent()){
           return employeeRes.get();
       }
       return null;
    }


    public List<Employee> getAllEmployee() {
        List<Employee>employeeList=employeeRepository.findAll();
        return employeeList;
    }
}
