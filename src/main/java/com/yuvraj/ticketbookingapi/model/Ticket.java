package com.yuvraj.ticketbookingapi.model;

public class Ticket {
    private Integer ticketNumber;
    private String status;
    private Double ticketPrice;
    private String pname;
    private String departure;
    private String arrival;
    private String dateofBoarding;

    public Integer getTicketNumber() {
        return ticketNumber;
    }

    public void setTicketNumber(Integer ticketNumber) {
        this.ticketNumber = ticketNumber;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Double getTicketPrice() {
        return ticketPrice;
    }

    public void setTicketPrice(Double ticketPrice) {
        this.ticketPrice = ticketPrice;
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
        return "Ticket{" +
                "ticketNumber=" + ticketNumber +
                ", status='" + status + '\'' +
                ", ticketPrice=" + ticketPrice +
                ", pname='" + pname + '\'' +
                ", departure='" + departure + '\'' +
                ", arrival='" + arrival + '\'' +
                ", dateofBoarding='" + dateofBoarding + '\'' +
                '}';
    }
}
