package com.nandan.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.nandan.request.Passanger;
import com.nandan.response.Ticket;
import com.nandan.service.ConsumerBookingService;

@Controller
public class ConsumerController {

	@Autowired
	private ConsumerBookingService service;
	
	@GetMapping("/ticket")
	public String getTicketForm() {
		return "ticket-form";
	}
	
	
	@GetMapping("/")
	public String loadForm(Model model) {
		model.addAttribute("passanger", new Passanger());
		return "index";
		
	}
	@PostMapping("/book-ticket")
	public String bookTicket(@ModelAttribute ("passanger") Passanger passanger, Model model) {
		System.out.println(passanger);
		Ticket bookTicket = service.bookTicket(passanger);
		model.addAttribute("msg", "your Ticket number is:: " + bookTicket.getTicketNumber());
		return "index";
	}
}
