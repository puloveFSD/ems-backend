package net.pulove.ems_backend.mapper;

import net.pulove.ems_backend.dto.DepartmentDto;
import net.pulove.ems_backend.entity.Department;

public class DepartmentMapper {

    //convert department jpa into department dto
    public static DepartmentDto mapToDepartmentDto(Department department){
        return new DepartmentDto(
                department.getDepartmentId(),
                department.getDepartmentName(),
                department.getDepartmentDescription()
        );
    }

    //convert dto into jpa
    public static Department mapDtoToDepartment(DepartmentDto departmentDto){
        return new Department(
                departmentDto.getId(),
                departmentDto.getDepartmentName(),
                departmentDto.getDepartmentDescription()
        );
    }

}
