package com.examly.springapp.service;

import com.examly.springapp.model.Ticket;
import com.examly.springapp.repository.TicketRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TicketService {

    @Autowired
    private TicketRepo ticketRepo;

    public Ticket addTicket(Ticket ticket) {
        return ticketRepo.save(ticket);
    }

    public List<Ticket> getAllTickets() {
        return ticketRepo.findAll();
    }

    public Ticket getTicketById(int id) {
        return ticketRepo.findById(id).orElse(null);
    }

    public Ticket updateTicket(int id, Ticket ticket) {
        return ticketRepo.save(ticket);
    }
}