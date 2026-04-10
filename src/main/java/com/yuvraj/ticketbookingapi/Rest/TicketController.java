package com.yuvraj.ticketbookingapi.Rest;

import com.yuvraj.ticketbookingapi.model.Passenger;
import com.yuvraj.ticketbookingapi.model.Ticket;
import com.yuvraj.ticketbookingapi.service.ITicketService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("BookTicket-API")
@Tag(name="TicBookingAPI",description = "There are 2 apis one will accept passenger info and generate ticket number and other will generate full ticket info ")
public class TicketController {

    @Autowired
    private ITicketService ticketService;

    @PostMapping("/get-Ticketnumber")
    @Operation(summary= "POST Operation",description = "This API will accept passenger data")
    public ResponseEntity<Integer>registerPassenger(@RequestBody Passenger passenger){
        Passenger pass=ticketService.registerPassenger(passenger);
        Integer ticketnumber = pass.getPid();
        return new ResponseEntity<>(ticketnumber, HttpStatus.CREATED);
    }

    @GetMapping("/get-Ticket/{ticketNumber}")
    @Operation(summary="GET Operation",description ="THis Api will accept ticket number and generate full info")
    public ResponseEntity<Ticket>getTicket(@PathVariable("ticketNumber") Integer ticketnumber){
        Passenger passenger = ticketService.fetchPassengerInfo(ticketnumber);
        Ticket ticket=new Ticket();
        ticket.setTicketNumber(passenger.getPid());
        ticket.setPname(passenger.getPname());
        ticket.setDeparture(passenger.getDeparture());
        ticket.setArrival(passenger.getArrival());
        ticket.setDateofBoarding(passenger.getDateofBoarding());
        ticket.setStatus("Confirmed");
        ticket.setTicketPrice(1709.90);
        return new ResponseEntity<Ticket>(ticket, HttpStatus.OK);
    }

}
