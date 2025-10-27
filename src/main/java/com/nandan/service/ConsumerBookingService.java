package com.nandan.service;

import com.nandan.request.Passanger;
import com.nandan.response.Ticket;

public interface ConsumerBookingService {

	
	public Ticket bookTicket(Passanger passanger);
	
	
	public Ticket getTicket(Integer tickteNum);
	
	
}
