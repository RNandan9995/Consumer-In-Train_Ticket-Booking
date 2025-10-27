package com.nandan.service;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.nandan.request.Passanger;
import com.nandan.response.Ticket;

@Service
public class ConsumerServiceIMPL implements ConsumerBookingService {

	// Here we will define Producer URL to book the ticket
	private String BOOK_TICKET_URL = "www.irctc.com/ticket";

	// Here we will define Producer URL to get the ticket
	private String GET_TICKET_URL = "www.irctc.com/ticket/{ticketNum}";

	public Ticket bookTicket(Passanger passanger) {
		WebClient create = WebClient.create();
		Ticket postTicket = create.post()
						.uri(BOOK_TICKET_URL)
						.bodyValue(passanger)
						.retrieve()
						.bodyToMono(Ticket.class)
						.block();
		return postTicket;
	}

	public Ticket getTicket(Integer ticketNum) {
		// Get the instance of the web client interface
		WebClient webclient = WebClient.create();
		
		// Send get request and response to ticket object
		Ticket ticket = webclient.get()
								.uri(GET_TICKET_URL)
								.retrieve()
								.bodyToMono(Ticket.class)
								.block();		// sync call
								
			return ticket;
	}
	/*
	public Ticket bookTicket(Passanger passanger) {
		RestTemplate rt = new RestTemplate();
		ResponseEntity<Ticket> responseEntity = rt.postForEntity(BOOK_TICKET_URL, passanger, Ticket.class);
		// (URL that we want to access,
		// What data you want to access in Body
		// , Response type)
		Ticket resTicket = responseEntity.getBody();
		return resTicket;
	}
	public Ticket getTicket(Integer ticketNum) {

		RestTemplate rt = new RestTemplate();
		ResponseEntity<Ticket> getEntity = rt.getForEntity(GET_TICKET_URL, Ticket.class, ticketNum);
		
		Ticket reqTicket = getEntity.getBody();
		
		return reqTicket;
	}
	*/
}
