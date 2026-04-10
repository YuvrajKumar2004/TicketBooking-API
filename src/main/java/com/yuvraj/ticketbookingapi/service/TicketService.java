package com.yuvraj.ticketbookingapi.service;

import com.yuvraj.ticketbookingapi.model.Passenger;
import com.yuvraj.ticketbookingapi.repo.ITicketRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class TicketService implements ITicketService{

    @Autowired
    private ITicketRepo repo;

    @Override
    public Passenger registerPassenger(Passenger passenger) {
        return repo.save(passenger);
    }

    @Override
    public Passenger fetchPassengerInfo(Integer PassengerId) {
        Optional<Passenger> optional = repo.findById(PassengerId);
        return optional.orElse(null);
    }
}
