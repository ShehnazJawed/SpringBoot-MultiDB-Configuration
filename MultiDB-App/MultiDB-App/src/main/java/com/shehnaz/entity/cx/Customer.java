package com.shehnaz.entity.cx;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Customer {

    @Id
    private Long Cid;
    private String Cname;
    private String Ccity;

    public Long getCid() {
        return Cid;
    }

    public void setCid(Long cid) {
        Cid = cid;
    }

    public String getCname() {
        return Cname;
    }

    public void setCname(String cname) {
        Cname = cname;
    }

    public String getCcity() {
        return Ccity;
    }

    public void setCcity(String ccity) {
        Ccity = ccity;
    }

    public Customer(Long cid, String cname, String ccity) {
        Cid = cid;
        Cname = cname;
        Ccity = ccity;
    }

    public Customer() {
    }

    @Override
    public String toString() {
        return "Customer{" +
                "Cid=" + Cid +
                ", Cname='" + Cname + '\'' +
                ", Ccity='" + Ccity + '\'' +
                '}';
    }
}
