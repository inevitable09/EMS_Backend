package com.rudra.EmployeeManagement;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@CrossOrigin(origins="*")

public class EmployeeManagementController {
    @Autowired
    EmployeeManagementService service;

    @PostMapping("/se")
    public String se(@RequestBody EmployeeManagement emp) {
        return service.se(emp);
    }

    @GetMapping("/ge")
    public List<EmployeeManagement> ge() {
        return service.ge();
    }

    @PutMapping("/ue")
    public String ue(@RequestBody EmployeeManagement emp) {
        return service.ue(emp);
    }

    @DeleteMapping("/de/{id}")
    public String de(@PathVariable int id) {
        return service.de(id);
    } 
}