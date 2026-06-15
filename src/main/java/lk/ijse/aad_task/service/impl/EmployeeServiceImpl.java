package lk.ijse.aad_task.service.impl;

import lk.ijse.aad_task.dto.EmployeeDTO;
import lk.ijse.aad_task.entity.Employee;
import lk.ijse.aad_task.repository.EmployeeRepository;
import lk.ijse.aad_task.service.EmployeeService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class EmployeeServiceImpl implements EmployeeService {
    private final EmployeeRepository employeeRepository;
    public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }
    @Override
    public void saveEmployee(EmployeeDTO employeeDTO) {
        try {
            Employee employee = new Employee();
            employee.setEmpName(employeeDTO.getEmpName());
            employee.setEmpAddress(employeeDTO.getEmpAddress());
            employee.setEmpRole(employeeDTO.getEmpRole());
            employee.setEmpPhone(employeeDTO.getEmpPhone());
            employeeRepository.save(employee);
        } catch (Exception e) {
            log.info("Error while saving employee: {}", e.getMessage());
            throw new RuntimeException(e);
        }
    }

    @Override
    public void updateEmployee(EmployeeDTO employeeDTO) {
        try {
            Employee employee = new Employee();
            Optional<Employee> optionalEmployee = employeeRepository.findById(employeeDTO.getEmpId());
            if (optionalEmployee.isEmpty()) {
                throw new RuntimeException("Employee not found with id: " + employeeDTO.getEmpId());
            }
            employee.setEmpName(employeeDTO.getEmpName());
            employee.setEmpAddress(employeeDTO.getEmpAddress());
            employee.setEmpRole(employeeDTO.getEmpRole());
            employee.setEmpPhone(employeeDTO.getEmpPhone());
            employeeRepository.save(employee);
        } catch (Exception e) {
            log.info("Error while updating employee: {}", e.getMessage());
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<EmployeeDTO> getAllEmployees() {
        try {
            List<Employee> employees = employeeRepository.findAll();
            List<EmployeeDTO> employeeDTOList = new ArrayList<>();
            for (Employee employee : employees) {
                EmployeeDTO employeeDTO = new EmployeeDTO();
                employeeDTO.setEmpId(employee.getEmpId());
                employeeDTO.setEmpName(employee.getEmpName());
                employeeDTO.setEmpAddress(employee.getEmpAddress());
                employeeDTO.setEmpRole(employee.getEmpRole());
                employeeDTO.setEmpPhone(employee.getEmpPhone());
                employeeDTOList.add(employeeDTO);
            }
            return employeeDTOList;
        } catch (Exception e) {
            log.info("Error while getting all employees: {}", e.getMessage());
            throw new RuntimeException(e);
        }
    }

    @Override
    public EmployeeDTO getEmployee(long id) {
        try {
            Optional<Employee> optionalEmployee = employeeRepository.findById(id);
            if (optionalEmployee.isPresent()) {
                Employee employee = optionalEmployee.get();
                EmployeeDTO employeeDTO = new EmployeeDTO();
                employeeDTO.setEmpId(employee.getEmpId());
                employeeDTO.setEmpName(employee.getEmpName());
                employeeDTO.setEmpAddress(employee.getEmpAddress());
                employeeDTO.setEmpRole(employee.getEmpRole());
                employeeDTO.setEmpPhone(employee.getEmpPhone());
                return employeeDTO;
            }
            throw new RuntimeException("Employee not found with id: " + id);
        } catch (Exception e) {
            log.info("Error while getting employee: {}", e.getMessage());
            throw new RuntimeException(e);
        }
    }
}
