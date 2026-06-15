package com.learn.SpringBoot.WebBasedApp.DTO;

public class EmployeeDTO {
    // DTO---> Data To Object(Java object)
    private Integer eid;
    private String name;
    private String dept;

    public EmployeeDTO() {
    }

    public EmployeeDTO(Integer eid, String name, String dept) {
        this.eid = eid;
        this.name = name;
        this.dept = dept;
    }

    public Integer getEid() {
        return eid;
    }

    public void setEid(Integer eid) {
        this.eid = eid;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDept() {
        return dept;
    }

    public void setDept(String dept) {
        this.dept = dept;
    }
}
