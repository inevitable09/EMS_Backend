package com.rudra.EmployeeManagement;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.dao.DuplicateKeyException;
import java.util.List;

@Service
public class EmployeeManagementService {
    
    @Autowired
    EmployeeManagementDAO dao;

    public String se(EmployeeManagement emp) {
        try{
            dao.se(emp);
            return "record created";
        } catch(DuplicateKeyException e) {
            return "id already exists";
        } catch(Exception e) {
            return "Issue " + e;
        }
    }

    public List<EmployeeManagement>ge() {
        return dao.ge();
    }

    public String ue(EmployeeManagement emp) {
        try {
            dao.ue(emp);
            return "record updated";
        } catch(Exception e) {
            return "Issue " + e;
        }
    }

    public String de(int id) {
        try {
            dao.de(id);
            return "record deleted";
        } catch(Exception e) {
            return "Issue " + e;
        }
    }
}
