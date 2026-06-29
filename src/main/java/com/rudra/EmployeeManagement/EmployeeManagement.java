package com.rudra.EmployeeManagement;

public class EmployeeManagement {
    private Integer id;
    private String name;
    private String des;

    public EmployeeManagement() {
    }

    public EmployeeManagement(Integer id, String name, String des) {
        this.id = id;
        this.name = name;
        this.des = des;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDes(String des) {
        this.des = des;
    }

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDes() {
        return des;
    }
}
