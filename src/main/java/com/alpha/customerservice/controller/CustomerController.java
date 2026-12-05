package com.alpha.customerservice.controller;
import java.sql.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.alpha.customerservice.dto.BookSeatDto;
import com.alpha.customerservice.dto.CancellationDetailsDto;
import com.alpha.customerservice.dto.ConfirmTicketDto;
import com.alpha.customerservice.dto.CustomerDto;
import com.alpha.customerservice.dto.LoginDto;
import com.alpha.customerservice.dto.LoginResponseDto;
import com.alpha.customerservice.dto.MovieDTO;
import com.alpha.customerservice.dto.ResponseStructure;
import com.alpha.customerservice.entity.Customer;
import com.alpha.customerservice.entity.Refund;
import com.alpha.customerservice.entity.Ticket;
import com.alpha.customerservice.service.CustomerService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;

@CrossOrigin(origins = {
	    "http://127.0.0.1:3000",
	    "http://localhost:3000"
	})
@RestController
public class CustomerController {
	@Autowired
	private CustomerService customerService ;
	
	@PostMapping("/customer/createCustomer")
    public ResponseEntity<ResponseStructure<Customer>> createCustomer(@Valid @RequestBody CustomerDto customerDto) {

        return customerService.createCustomer(customerDto);
    }
	@GetMapping("/customer/findCustomer")
	public ResponseEntity<ResponseStructure<Customer>> findCustomer(@RequestParam int id) {
		
		return customerService.findCustomer(id);
	}
	@DeleteMapping("/customer/deleteCustomer")
	public ResponseEntity<ResponseStructure<Customer>> deleteCustomer(@RequestParam int id) {
		
		return customerService.deleteCustomer(id);
	}
	
	@GetMapping("/customer/findMovieByTitle")
	public Object  findMovieByTitle(@RequestParam String title) {

	    return customerService.findMovieByTitle(title);
	}
	
	@GetMapping("/customer/buyTickets")
	public Object buyTickets(
	        @RequestParam String movie,
	        @RequestParam String language,
	        @RequestParam Date date) {

	  return customerService.buyTickets(movie, language, date);
	}
	
	@GetMapping("/customer/selectSeat")
	public Object selectSeat(@RequestParam int showId) {
	    return customerService.findSeatsByShowId(showId);
	}
	
	@PostMapping("/customer/bookSeat")
	public ResponseEntity<ResponseStructure<ConfirmTicketDto>> bookSeat(@Valid @RequestBody BookSeatDto bookSeatDto) {
	    return customerService.bookSeat(bookSeatDto);
	}

	@PostMapping("/customer/confirmTicket/pay")
	public ResponseEntity<ResponseStructure<Ticket>> payTicket(
	        @RequestParam("cust_id") @Positive(message = "cust_id must be positive") int custId) {
	    return customerService.payTicket(custId);
	}
	
	@PostMapping("/customer/cancelSeat")
	public ResponseEntity<ResponseStructure<String>> cancelSeat(
	        @RequestParam("cust_id") @Positive(message = "cust_id must be positive") int custId) {
	    return customerService.cancelSeat(custId);
	}
	
	// Booking History
	@GetMapping("/customer/ticketpurchase/history")
	public ResponseEntity<ResponseStructure<List<Ticket>>> ticketHistory(@RequestParam int custid) {

	    return customerService.ticketHistory(custid);
	}
	// find Booking Ticket by id
	@GetMapping("/customer/ticketpurchase/find")
	public ResponseEntity<ResponseStructure<Ticket>> findTicket(@RequestParam int ticketid) {

	    return customerService.findTicket(ticketid);
	}
	
	// Upcoming Bookings
	@GetMapping("/customer/ticketpurchase/upcoming")
	public ResponseEntity<ResponseStructure<List<Ticket>>> upcomingBookings(@RequestParam int custid) {

	    return customerService.upcomingBookings(custid);
	}
	
	@GetMapping("/customer/ticket/cancellation/details")
	public ResponseEntity<ResponseStructure<CancellationDetailsDto>> cancellationDetails(
	        @RequestParam int ticketId,
	        @RequestParam("cust_id") int custId) {
	    return customerService.cancellationDetails(ticketId, custId);
	}

	@DeleteMapping("/customer/ticket/cancel")
	public ResponseEntity<ResponseStructure<Refund>> cancelTicket(
	        @RequestParam int ticketId,
	        @RequestParam("cust_id") int custId) {
	    return customerService.cancelTicket(ticketId, custId);
	}

	@GetMapping("/customer/ticket/refund/status")
	public ResponseEntity<ResponseStructure<Refund>> refundStatus(
	        @RequestParam int ticketId,
	        @RequestParam("cust_id") int custId) {
	    return customerService.refundStatus(ticketId, custId);
	}
	
	@PatchMapping("/customer/updateCustomer")
	public ResponseEntity<ResponseStructure<Customer>> updateCustomer(
	        @RequestParam("cust_id") int custId,
	        @Valid @RequestBody CustomerDto customerDto) {
	    return customerService.updateCustomer(custId, customerDto);
	}
	
	@GetMapping("/customer/movies/all")
	public Object findAllMovies() {
	    return customerService.findAllMovies();
	}

	@GetMapping("/customer/theaters")
	public Object findAllTheaters(@RequestParam(required = false) String city) {
	    return customerService.findAllTheaters(city);
	}

	@GetMapping("/customer/show/seatLayout")
	public Object seatLayout(@RequestParam int showId) {
	    return customerService.seatLayout(showId);
	}

	@GetMapping("/customer/show/seatStatus")
	public Object seatStatus(@RequestParam int showId, @RequestParam(required = false) String status) {
	    return customerService.seatStatus(showId, status);
	}
	//for login
	@PostMapping("/customer/login")
	public ResponseEntity<ResponseStructure<LoginResponseDto>> login(@Valid @RequestBody LoginDto loginDto) {
	    return customerService.login(loginDto);
	}
}
