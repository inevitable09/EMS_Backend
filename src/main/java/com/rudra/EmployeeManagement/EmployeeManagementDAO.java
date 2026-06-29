package com.rudra.EmployeeManagement;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import java.util.List;
import org.springframework.jdbc.core.BeanPropertyRowMapper;

@Repository
public class EmployeeManagementDAO {
    @Autowired
    JdbcTemplate jt;

    public int se(EmployeeManagement emp) {
        String sql = "insert into employee values(?,?,?)";
        return jt.update(sql, emp.getId(), emp.getName(), emp.getDes());
    }

    public List<EmployeeManagement> ge() {
        String sql = "select id, name, des from employee";
        return jt.query(sql, new BeanPropertyRowMapper<>(EmployeeManagement.class));
    }

    public int ue(EmployeeManagement emp) {
        String sql = "update employee set name=?, des=? where id=?";
        return jt.update(sql, emp.getName(), emp.getDes(), emp.getId());
    }

    public int de(int id) {
        String sql = "delete from employee where id=?";
        return jt.update(sql, id);
    }
}
