package com.yuvraj.ticketbookingapi.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Passenger {

    @Id
    private Integer pid;
    private String pname;
    private String departure;
    private String arrival;
    private String dateofBoarding;

    public Integer getPid() {
        return pid;
    }

    public void setPid(Integer pid) {
        this.pid = pid;
    }

    public String getPname() {
        return pname;
    }

    public void setPname(String pname) {
        this.pname = pname;
    }

    public String getDeparture() {
        return departure;
    }

    public void setDeparture(String departure) {
        this.departure = departure;
    }

    public String getArrival() {
        return arrival;
    }

    public void setArrival(String arrival) {
        this.arrival = arrival;
    }

    public String getDateofBoarding() {
        return dateofBoarding;
    }

    public void setDateofBoarding(String dateofBoarding) {
        this.dateofBoarding = dateofBoarding;
    }

    @Override
    public String toString() {
        return "Passenger{" +
                "pid=" + pid +
                ", pname='" + pname + '\'' +
                ", departure='" + departure + '\'' +
                ", arrival='" + arrival + '\'' +
                ", dateofBoarding='" + dateofBoarding + '\'' +
                '}';
    }
}
