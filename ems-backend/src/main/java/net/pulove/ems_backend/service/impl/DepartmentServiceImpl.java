package net.pulove.ems_backend.service.impl;

import lombok.AllArgsConstructor;
import net.pulove.ems_backend.dto.DepartmentDto;
import net.pulove.ems_backend.entity.Department;
import net.pulove.ems_backend.exception.ResourceNotFound;
import net.pulove.ems_backend.mapper.DepartmentMapper;
import net.pulove.ems_backend.repository.DepartmentRepository;
import net.pulove.ems_backend.service.DepartmentService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class DepartmentServiceImpl implements DepartmentService {

    private DepartmentRepository departmentRepository;
    @Override
    public DepartmentDto createDepartment(DepartmentDto departmentDto) {
        Department department = DepartmentMapper.mapDtoToDepartment(departmentDto);
        Department savedDepartment=departmentRepository.save(department);
        return DepartmentMapper.mapToDepartmentDto(savedDepartment);
    }

    @Override
    public DepartmentDto getDepartmentById(Long departmentId) {
        Department departmentNameById= departmentRepository.findById(departmentId).
                orElseThrow(()->
                        new ResourceNotFound("Department not found with id "+departmentId));
        return DepartmentMapper.mapToDepartmentDto(departmentNameById);
    }

    @Override
    public List<DepartmentDto> getAllDepartments() {
        List<Department> listOfDepartment=departmentRepository.findAll();
        return listOfDepartment.stream().map(DepartmentMapper::mapToDepartmentDto).collect(Collectors.toList());
    }

    @Override
    public DepartmentDto updateDepartment(Long id, DepartmentDto departmentDto) {
        Department department=departmentRepository.findById(id).orElseThrow(()->
                new ResourceNotFound("Department not found with id "+id));

        department.setDepartmentName(departmentDto.getDepartmentName());
        department.setDepartmentDescription(departmentDto.getDepartmentDescription());
        Department updatedDepartment= departmentRepository.save(department);

        return DepartmentMapper.mapToDepartmentDto(updatedDepartment);
    }

    @Override
    public void deleteDepartment(Long id) {
        departmentRepository.findById(id).orElseThrow(()->
                new  ResourceNotFound("Department not found with id "+id));
        departmentRepository.deleteById(id);
    }
}
