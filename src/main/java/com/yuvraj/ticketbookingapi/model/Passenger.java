package com.yuvraj.ticketbookingapi.model;

import jakarta.persistence.Entity;

@Entity
public class Passenger {

    private Integer pid;
    private String pname;
    private String Departure;
    private String arrival;
}
