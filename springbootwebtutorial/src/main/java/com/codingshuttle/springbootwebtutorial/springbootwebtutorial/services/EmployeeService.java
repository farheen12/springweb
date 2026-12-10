package com.codingshuttle.springbootwebtutorial.springbootwebtutorial.services;

import com.codingshuttle.springbootwebtutorial.springbootwebtutorial.dto.EmployeeDTO;
import com.codingshuttle.springbootwebtutorial.springbootwebtutorial.entities.EmployeeEntity;
import com.codingshuttle.springbootwebtutorial.springbootwebtutorial.repositories.EmployeeRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.util.ReflectionUtils;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class EmployeeService {
    private EmployeeRepository repository;
    private final ModelMapper modelMapper;
    public EmployeeService(EmployeeRepository repository,ModelMapper modelMapper){
        this.repository=repository;
        this.modelMapper=modelMapper;
    }
    public Optional<EmployeeDTO> getEmployeeById(Long id) {
        Optional<EmployeeEntity> employeeEntity=repository.findById(id);
        return employeeEntity.map(employeeEntity1->modelMapper.map(employeeEntity1,EmployeeDTO.class));

    }

    public List<EmployeeDTO> getAllEmployees() {
        List<EmployeeEntity> employeeEntities=repository.findAll();
        return employeeEntities.stream().map(employeeEntity->modelMapper.map(employeeEntity,EmployeeDTO.class)).collect(Collectors.toList());

    }

    public EmployeeDTO createNewEmployee(EmployeeDTO inputEmployee) {
        EmployeeEntity employeeEntity=modelMapper.map(inputEmployee, EmployeeEntity.class);
     EmployeeEntity emp=repository.save(employeeEntity);
     return modelMapper.map(emp,EmployeeDTO.class);
    }

    public EmployeeDTO updateEmployeeById(EmployeeDTO employeeDTO, Long employeeId) {
    EmployeeEntity employeeEntity=modelMapper.map(employeeDTO,EmployeeEntity.class);
    employeeEntity.setId(employeeId);
    EmployeeEntity savedEmployeeEntity=repository.save(employeeEntity);
    return modelMapper.map(savedEmployeeEntity,EmployeeDTO.class);
    }

    public boolean deleteEmployeeById(Long employeeId) {
        boolean exists=repository.existsById(employeeId);
        if(!exists) return false;
        repository.deleteById(employeeId);
        return true;
    }


}
