package net.pulove.ems_backend.service.impl;

import lombok.AllArgsConstructor;
import net.pulove.ems_backend.dto.EmployeeDto;
import net.pulove.ems_backend.entity.Department;
import net.pulove.ems_backend.entity.Employee;
import net.pulove.ems_backend.exception.ResourceNotFound;
import net.pulove.ems_backend.mapper.EmployeeMapper;
import net.pulove.ems_backend.repository.DepartmentRepository;
import net.pulove.ems_backend.repository.EmployeeRepository;
import net.pulove.ems_backend.service.EmployeeService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private EmployeeRepository employeeRepository;
    private DepartmentRepository departmentRepository;
    @Override
    public EmployeeDto createEmployee(EmployeeDto employeeDto) {
        Employee employee = EmployeeMapper.employeeDtoToEmployee(employeeDto);

        Department department=departmentRepository.findById(employeeDto.getDepartmentId())
                .orElseThrow(()->
                        new ResourceNotFound("department is not found with id:"+employeeDto.getDepartmentId()));
        employee.setDepartment(department);
        Employee savedEmployee =employeeRepository.save(employee);
        return EmployeeMapper.employeeToEmployeeDto(savedEmployee);
    }

    @Override
    public EmployeeDto getEmployeeById(Long employeeId) {
        Employee employee= employeeRepository.findById(employeeId).
                orElseThrow(()->
                        new ResourceNotFound("Employee not found with id "+employeeId));
        return EmployeeMapper.employeeToEmployeeDto(employee);
    }

    @Override
    public List<EmployeeDto> getAllEmployees() {
        List<Employee> listOfEmployee=employeeRepository.findAll();
        return listOfEmployee.stream().map(EmployeeMapper::employeeToEmployeeDto).collect(Collectors.toList());
        //EmployeeMapper.employeeToEmployeeDto(employee)).collect(Collectors.toList());
    }

    @Override
    public EmployeeDto updateEmployee(Long employeeId, EmployeeDto updatedEmployeeDto) {

        Employee employee= employeeRepository.findById(employeeId).orElseThrow(()->
                new ResourceNotFound("Employee not found with id "+employeeId));

        employee.setFirstName(updatedEmployeeDto.getFirstName());
        employee.setLastName(updatedEmployeeDto.getLastName());
        employee.setEmail(updatedEmployeeDto.getEmail());


        Department department=departmentRepository.findById(updatedEmployeeDto.getDepartmentId())
                .orElseThrow(()->
                        new ResourceNotFound("department is not found with id:"+updatedEmployeeDto.getDepartmentId()));
        employee.setDepartment(department);

        Employee updatedEmployeeObject= employeeRepository.save(employee);

        return EmployeeMapper.employeeToEmployeeDto(updatedEmployeeObject);
    }

    @Override
    public void deleteEmployeeById(Long employeeId) {

        Employee employee= employeeRepository.findById(employeeId).orElseThrow(
                ()->new ResourceNotFound("Employee not found with id "+employeeId) );

        employeeRepository.deleteById(employeeId);

    }


}
