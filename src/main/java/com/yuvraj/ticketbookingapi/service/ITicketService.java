package com.yuvraj.ticketbookingapi.service;

import com.yuvraj.ticketbookingapi.model.Passenger;

public interface ITicketService {
    Passenger registerPassenger(Passenger passenger);
    Passenger fetchPassengerInfo(Integer PassengerId);
}
