package net.pulove.ems_backend.controller;

import lombok.AllArgsConstructor;
import net.pulove.ems_backend.dto.DepartmentDto;
import net.pulove.ems_backend.service.DepartmentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin("*")
@RestController
@AllArgsConstructor
@RequestMapping("/api/departments")
public class DepartmentController {

    DepartmentService departmentService;

    //Build create or Add department REST API
    @PostMapping
    public ResponseEntity<DepartmentDto> createDepartment(@RequestBody DepartmentDto departmentDto){
        DepartmentDto department=departmentService.createDepartment(departmentDto);
        return new ResponseEntity<>(department,HttpStatus.CREATED);
    }

    //Build get department by id REST API
    @GetMapping("{id}")
    public ResponseEntity<DepartmentDto>getDepartmentById(@PathVariable("id") Long departmentId){
        DepartmentDto departmentDto= departmentService.getDepartmentById(departmentId);
        return new ResponseEntity<>(departmentDto,HttpStatus.OK);
    }
    //Build get department REST API
    @GetMapping
    public ResponseEntity<List<DepartmentDto>> getAllDepartments(){
        List<DepartmentDto> listOfDepartment=departmentService.getAllDepartments();
        return new ResponseEntity<>(listOfDepartment,HttpStatus.OK);
    }

    @PutMapping("{id}")
    public ResponseEntity<DepartmentDto> updateDepartment(@PathVariable("id") Long departmentId,@RequestBody DepartmentDto departmentDto){
        DepartmentDto  updatedDepartment=departmentService.updateDepartment(departmentId,departmentDto);
        return ResponseEntity.ok(updatedDepartment);

    }

    @DeleteMapping("{id}")
    public ResponseEntity<String>deleteDepartment(@PathVariable Long id){
        departmentService.deleteDepartment(id);
        return ResponseEntity.ok("Department deleted");
    }

}
