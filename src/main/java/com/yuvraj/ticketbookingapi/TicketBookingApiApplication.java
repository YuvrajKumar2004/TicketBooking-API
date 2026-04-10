package com.yuvraj.ticketbookingapi;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@OpenAPIDefinition(
        info=@Info(
               title="TicketBooking API",
               version="v1.0",
                description="this API will Book and Generate Ticket"
        ),
        servers=@Server(
                url="http://localhost:8085/TicketBookingAPI",
                description = "this API is deployed in the following url"
        )
)
public class TicketBookingApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(TicketBookingApiApplication.class, args);
    }

}
