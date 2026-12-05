package com.alpha.customerservice.service;

import java.math.BigDecimal;
import java.sql.Date;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import com.alpha.customerservice.dto.BookSeatDto;
import com.alpha.customerservice.dto.CancellationDetailsDto;
import com.alpha.customerservice.dto.ConfirmTicketDto;
import com.alpha.customerservice.dto.CustomerDto;
import com.alpha.customerservice.dto.FreezeSeatDto;
import com.alpha.customerservice.dto.LoginDto;
import com.alpha.customerservice.dto.LoginResponseDto;
import com.alpha.customerservice.dto.MovieDTO;
import com.alpha.customerservice.dto.ResponseStructure;
import com.alpha.customerservice.entity.Customer;
import com.alpha.customerservice.entity.Refund;
import com.alpha.customerservice.entity.Ticket;
import com.alpha.customerservice.exception.CustomerAlreadyExistWithContactException;
import com.alpha.customerservice.exception.CustomerNotFoundException;
import com.alpha.customerservice.exception.DeletionNotAllowedException;
import com.alpha.customerservice.exception.InvalidCredentialsException;
import com.alpha.customerservice.exception.RefundNotFoundException;
import com.alpha.customerservice.exception.SeatBookingFailedException;
import com.alpha.customerservice.exception.TicketNotCancellableException;
import com.alpha.customerservice.exception.TicketNotFoundException;
import com.alpha.customerservice.repository.CustomerRepository;
import com.alpha.customerservice.repository.RefundRepository;
import com.alpha.customerservice.repository.TicketRepository;
import com.alpha.customerservice.security.JwtUtil;

import jakarta.transaction.Transactional;

@Service
public class CustomerService {
	 @Autowired
	    private CustomerRepository customerRepository;
	 @Autowired
	 private TicketRepository ticketRepository;
	 @Autowired
	 private RefundRepository refundRepository;
	 //create 
	 public ResponseEntity<ResponseStructure<Customer>> createCustomer(CustomerDto customerDto) {
		 
		 Optional<Customer> customerOptional=customerRepository.findByContact(customerDto.getContact());
		 
		 if (customerOptional.isPresent()) {
			throw new CustomerAlreadyExistWithContactException();
		 }
	        Customer customer = new Customer();

	        customer.setName(customerDto.getName());
	        customer.setMail(customerDto.getMail());
	        customer.setContact(customerDto.getContact());
	        customer.setAge(customerDto.getAge());
	        customer.setGender(customerDto.getGender());
	        customer.setPassword(passwordEncoder.encode(customerDto.getPassword()));

	        Customer savedCustomer = customerRepository.save(customer);

	        ResponseStructure<Customer> rs = new ResponseStructure<>();

	        rs.setStatusCode(HttpStatus.CREATED.value());
	        rs.setMessage("Customer Created Successfully");
	        rs.setData(savedCustomer);

	        return new ResponseEntity<>(rs, HttpStatus.CREATED);
	    }
	 
	 //find
	 public ResponseEntity<ResponseStructure<Customer>> findCustomer(int id) {

	        Customer customer= customerRepository.findById(id).orElseThrow(() -> new CustomerNotFoundException());

	            ResponseStructure<Customer> rs = new ResponseStructure<>();

	            rs.setStatusCode(HttpStatus.OK.value());
	            rs.setMessage("Customer Found Successfully");
	            rs.setData(customer);

	            return new ResponseEntity<ResponseStructure<Customer>>(rs, HttpStatus.OK);
	    }
	 
	 //delete
	 public ResponseEntity<ResponseStructure<Customer>> deleteCustomer(int id) {
		 
		 Customer customer= customerRepository.findById(id).orElseThrow(() -> new CustomerNotFoundException());
		 if (customer.getTickets() != null) {
		        for (Ticket t : customer.getTickets()) {
		            if (t.getStatus() == null || "CONFIRMED".equals(t.getStatus())) {
		                throw new DeletionNotAllowedException(
		                        "Customer has confirmed tickets. Cancel them before deleting the account");
		            }
		        }
		    }
		 customerRepository.delete(customer);
		 
		 ResponseStructure<Customer> rs = new ResponseStructure<>(); 
		 rs.setStatusCode(HttpStatus.OK.value());
		 rs.setMessage("Customer Deleted Successfully");
		 rs.setData(customer);
		 
		 return new ResponseEntity<ResponseStructure<Customer>>(rs, HttpStatus.OK);
	 }
	 
	// update customer profile
	 @Transactional
	 public ResponseEntity<ResponseStructure<Customer>> updateCustomer(int custId, CustomerDto dto) {

	     Customer customer = customerRepository.findById(custId).orElseThrow(() -> new CustomerNotFoundException());
	     // the new contact must not belong to another customer
	     Optional<Customer> sameContact = customerRepository.findByContact(dto.getContact());
	     if (sameContact.isPresent() && sameContact.get().getId() != custId) {
	         throw new CustomerAlreadyExistWithContactException();
	     }
	     customer.setName(dto.getName());
	     customer.setMail(dto.getMail());
	     customer.setContact(dto.getContact());
	     customer.setAge(dto.getAge());
	     customer.setGender(dto.getGender());

	     Customer saved = customerRepository.save(customer);

	     ResponseStructure<Customer> rs = new ResponseStructure<>();
	     rs.setStatusCode(HttpStatus.OK.value());
	     rs.setMessage("Customer Updated Successfully");
	     rs.setData(saved);

	     return new ResponseEntity<>(rs, HttpStatus.OK);
	 }
//	 -------------------------------------------------------------------------------------------
	 @Autowired
	 private RestTemplate restTemplate;
	 
	 public Object findMovieByTitle(String title) {

		    String url = "http://localhost:8080/findMovieByTitle?title="+title;

		    Object obj = restTemplate.getForObject(url, Object.class);

		    return obj;		
	 }
	 
	 //buy ticket from Theater Service
	 public Object buyTickets(String movie, String language, Date date) {
		
		 String url = "http://localhost:8080/buyTicket?movie="+movie+"&language="+language+"&date="+date;

		    Object obj = restTemplate.getForObject(url, Object.class);

		    return obj;	
		
	 }

	 public Object findSeatsByShowId(int showId) {
		
		 String url="http://localhost:8080/selectSeat?showId="+showId;
		 Object object = restTemplate.getForObject(url, Object.class);
		 
		 return object;
	 }
	 
	 public Object findAllMovies() {
		    return restTemplate.getForObject("http://localhost:8080/admin/findAllMovies", Object.class);
		}

		public Object findAllTheaters(String city) {
		    if (city == null || city.isBlank()) {
		        return restTemplate.getForObject("http://localhost:8080/theater/findAllTheaters", Object.class);
		    }
		    return restTemplate.getForObject(
		            "http://localhost:8080/theater/findAllTheaters?city={city}", Object.class, city);
		}

		public Object seatLayout(int showId) {
		    return restTemplate.getForObject(
		            "http://localhost:8080/theater/show/seatLayout?showId=" + showId, Object.class);
		}

		public Object seatStatus(int showId, String status) {
		    if (status == null || status.isBlank()) {
		        return restTemplate.getForObject(
		                "http://localhost:8080/theater/show/seatStatus?showId=" + showId, Object.class);
		    }
		    return restTemplate.getForObject(
		            "http://localhost:8080/theater/show/seatStatus?showId=" + showId + "&status={status}",
		            Object.class, status);
		}
		
	// step 1: select seats (theater service holds them in Redis for 2 minutes)
	 public ResponseEntity<ResponseStructure<ConfirmTicketDto>> bookSeat(BookSeatDto bookSeatDto) {

	     // 1. customer must exist
	     Customer customer = customerRepository.findById(bookSeatDto.getCustomerId())
	             .orElseThrow(() -> new CustomerNotFoundException());

	     // 2. ask theater service to hold the seats
	     FreezeSeatDto request = new FreezeSeatDto();
	     request.setCustomerId(customer.getId());
	     request.setCustomerName(customer.getName());
	     request.setShowId(bookSeatDto.getShowId());
	     request.setSeatNos(bookSeatDto.getSeatNos());

	     String url = "http://localhost:8080/theater/freezeSeats";

	     try {
	         ResponseEntity<ResponseStructure<ConfirmTicketDto>> response = restTemplate.exchange(
	                 url,
	                 HttpMethod.POST,
	                 new HttpEntity<>(request),
	                 new ParameterizedTypeReference<ResponseStructure<ConfirmTicketDto>>() {});

	         // no ticket yet, only the summary
	         return new ResponseEntity<>(response.getBody(), HttpStatus.OK);

	     } catch (HttpClientErrorException e) {
	         // show not found / seat not found / seat booked / seat already selected
	         throw new SeatBookingFailedException(e.getResponseBodyAsString(), e.getStatusCode());
	     }
	 }

	 // step 2: payment (only cust_id) -> theater books the seats -> ticket is created
	 @Transactional
	 public ResponseEntity<ResponseStructure<Ticket>> payTicket(int custId) {

	     // 1. find customer
	     Customer customer = customerRepository.findById(custId)
	             .orElseThrow(() -> new CustomerNotFoundException());

	     // 2. theater service finds the DTO in Redis and books the seats
	     String url = "http://localhost:8080/theater/confirmSeats?cust_id=" + custId;

	     ConfirmTicketDto info;

	     try {
	         ResponseEntity<ResponseStructure<ConfirmTicketDto>> response = restTemplate.exchange(
	                 url,
	                 HttpMethod.POST,
	                 null,
	                 new ParameterizedTypeReference<ResponseStructure<ConfirmTicketDto>>() {});

	         info = response.getBody().getData();

	     } catch (HttpClientErrorException e) {
	         // selection expired / seat booked
	         throw new SeatBookingFailedException(e.getResponseBodyAsString(), e.getStatusCode());
	     }

	     // 3. seats are BOOKED -> create ONE ticket from the DTO
	     Ticket ticket = new Ticket();
	     ticket.setUserName(customer.getName());
	     ticket.setSeatNos(info.getSeatNos());
	     ticket.setShowId(info.getShowId());
	     ticket.setTheaterId(info.getTheaterId());
	     ticket.setTheaterName(info.getTheaterName());
	     ticket.setMovieName(info.getMovieName());
	     ticket.setLanguage(info.getLanguage());
	     ticket.setScreenNo(info.getScreenNo());
	     ticket.setDate(info.getDate());
	     ticket.setShowTime(info.getTime());
	     ticket.setTotalAmount(BigDecimal.valueOf(info.getTotalAmount()));
	     ticket.setBookingDate(LocalDate.now());
	     ticket.setStatus("CONFIRMED");
	     Ticket savedTicket = ticketRepository.save(ticket);

	     // 4. attach the ticket to the customer
	     if (customer.getTickets() == null) {
	         customer.setTickets(new ArrayList<>());
	     }
	     customer.getTickets().add(savedTicket);
	     customerRepository.save(customer);

	     ResponseStructure<Ticket> rs = new ResponseStructure<>();
	     rs.setStatusCode(HttpStatus.CREATED.value());
	     rs.setMessage("Payment Successful. Ticket Generated");
	     rs.setData(savedTicket);

	     return new ResponseEntity<>(rs, HttpStatus.CREATED);
	 }
	 
	// customer went back without payment
	 public ResponseEntity<ResponseStructure<String>> cancelSeat(int custId) {

	     customerRepository.findById(custId).orElseThrow(() -> new CustomerNotFoundException());

	     String url = "http://localhost:8080/theater/releaseSeats?cust_id=" + custId;
	     try {
	         return restTemplate.exchange(
	                 url,
	                 HttpMethod.POST,
	                 null,
	                 new ParameterizedTypeReference<ResponseStructure<String>>() {});

	     } catch (HttpClientErrorException e) {
	         throw new SeatBookingFailedException(e.getResponseBodyAsString(), e.getStatusCode());
	     }
	 }
	 //history
	 public ResponseEntity<ResponseStructure<List<Ticket>>> ticketHistory(int custId) {

		    Customer customer = customerRepository.findById(custId).orElseThrow(() -> new CustomerNotFoundException());

		    List<Ticket> tickets = customer.getTickets();

		    ResponseStructure<List<Ticket>> rs = new ResponseStructure<>();
		    rs.setStatusCode(HttpStatus.OK.value());
		    rs.setMessage("Booking History Found Successfully");
		    rs.setData(tickets);

		    return new ResponseEntity<>(rs, HttpStatus.OK);
		}

	 public ResponseEntity<ResponseStructure<Ticket>> findTicket(int ticketid) {
		
		 Ticket ticket = ticketRepository.findById(ticketid).orElseThrow(() -> new TicketNotFoundException());
		 
		 ResponseStructure<Ticket> rs = new ResponseStructure<>();
		    rs.setStatusCode(HttpStatus.FOUND.value());
		    rs.setMessage("Booking Ticket Found Successfully");
		    rs.setData(ticket);

		    return new ResponseEntity<ResponseStructure<Ticket>>(rs, HttpStatus.FOUND);
	 }

	 public ResponseEntity<ResponseStructure<List<Ticket>>> upcomingBookings(int custid) {
		
		Customer customer = customerRepository.findById(custid).orElseThrow(() -> new CustomerNotFoundException());

		List<Ticket> tickets = customer.getTickets();
		
		List<Ticket> upComing = new ArrayList<>();
		for (Ticket ticket : tickets) {
			if (ticket.getDate().isAfter(LocalDate.now()) || ticket.getDate().isEqual(LocalDate.now())) {
				upComing.add(ticket);
			}
		}	
		ResponseStructure<List<Ticket>> rs = new ResponseStructure<>();
	    rs.setStatusCode(HttpStatus.OK.value());
	    rs.setMessage("UpComing Ticket Found Successfully");
	    rs.setData(upComing);

	    return new ResponseEntity<>(rs, HttpStatus.FOUND);
	 }
	 
	// 1. check cancellation eligibility and details
	 @Transactional
	 public ResponseEntity<ResponseStructure<CancellationDetailsDto>> cancellationDetails(int ticketId, int custId) {

	     Ticket ticket = findOwnTicket(ticketId, custId);

	     ResponseStructure<CancellationDetailsDto> rs = new ResponseStructure<>();
	     rs.setStatusCode(HttpStatus.OK.value());
	     rs.setMessage("Cancellation Details Found");
	     rs.setData(buildDetails(ticket));

	     return new ResponseEntity<>(rs, HttpStatus.OK);
	 }

	// cancel a confirmed booking (full refund)
	 @Transactional
	 public ResponseEntity<ResponseStructure<Refund>> cancelTicket(int ticketId, int custId) {

	     Ticket ticket = findOwnTicket(ticketId, custId);

	     // old tickets have null status, treat as CONFIRMED
	     String status = ticket.getStatus() == null ? "CONFIRMED" : ticket.getStatus();
	     if (!"CONFIRMED".equals(status)) {
	         throw new TicketNotCancellableException("Ticket is already " + status);
	     }

	     // theater service: seats BOOKED -> AVAILABLE
	     FreezeSeatDto request = new FreezeSeatDto();
	     request.setCustomerId(custId);
	     request.setShowId(ticket.getShowId());
	     request.setSeatNos(new ArrayList<>(ticket.getSeatNos()));

	     String url = "http://localhost:8080/theater/cancelSeats";

	     try {
	         restTemplate.exchange(
	                 url,
	                 HttpMethod.POST,
	                 new HttpEntity<>(request),
	                 new ParameterizedTypeReference<ResponseStructure<String>>() {});

	     } catch (HttpClientErrorException e) {
	         throw new SeatBookingFailedException(e.getResponseBodyAsString(), e.getStatusCode());
	     }

	     // mark ticket cancelled (row is kept for history and refund)
	     ticket.setStatus("CANCELLED");
	     ticket.setCancelledAt(LocalDateTime.now());
	     ticketRepository.save(ticket);

	     // full refund
	     Refund refund = new Refund();
	     refund.setTicketId(ticket.getId());
	     refund.setCustomerId(custId);
	     refund.setRefundAmount(ticket.getTotalAmount());
	     refund.setRefundPercent(100);
	     refund.setStatus("INITIATED");
	     refund.setInitiatedAt(LocalDateTime.now());

	     Refund savedRefund = refundRepository.save(refund);

	     ResponseStructure<Refund> rs = new ResponseStructure<>();
	     rs.setStatusCode(HttpStatus.OK.value());
	     rs.setMessage("Ticket Cancelled. Full Refund Initiated");
	     rs.setData(savedRefund);

	     return new ResponseEntity<>(rs, HttpStatus.OK);
	 }

	 // 3. check refund status
	 @Transactional
	 public ResponseEntity<ResponseStructure<Refund>> refundStatus(int ticketId, int custId) {

	     findOwnTicket(ticketId, custId);

	     Refund refund = refundRepository.findByTicketId(ticketId)
	             .orElseThrow(() -> new RefundNotFoundException());

	     // no payment gateway: INITIATED becomes PROCESSED after 5 minutes
	     if ("INITIATED".equals(refund.getStatus())
	             && refund.getInitiatedAt().plusMinutes(5).isBefore(LocalDateTime.now())) {
	         refund.setStatus("PROCESSED");
	         refund.setProcessedAt(LocalDateTime.now());
	         refund = refundRepository.save(refund);
	     }

	     ResponseStructure<Refund> rs = new ResponseStructure<>();
	     rs.setStatusCode(HttpStatus.OK.value());
	     rs.setMessage("Refund Status Found");
	     rs.setData(refund);

	     return new ResponseEntity<>(rs, HttpStatus.OK);
	 }

	 // ---------- helpers ----------

	 // ticket must exist and belong to this customer
	 private Ticket findOwnTicket(int ticketId, int custId) {

	     Customer customer = customerRepository.findById(custId)
	             .orElseThrow(() -> new CustomerNotFoundException());

	     Ticket ticket = ticketRepository.findById(ticketId)
	             .orElseThrow(() -> new TicketNotFoundException());

	     boolean owned = false;
	     if (customer.getTickets() != null) {
	         for (Ticket t : customer.getTickets()) {
	             if (t.getId() == ticketId) {
	                 owned = true;
	                 break;
	             }
	         }
	     }
	     if (!owned) {
	         // same message as "not found", so other customers' tickets are not revealed
	         throw new TicketNotFoundException();
	     }
	     return ticket;
	 }

	// eligibility: only a CONFIRMED ticket can be cancelled, refund is always full
	 private CancellationDetailsDto buildDetails(Ticket ticket) {

	     String status = ticket.getStatus() == null ? "CONFIRMED" : ticket.getStatus();

	     CancellationDetailsDto dto = new CancellationDetailsDto();
	     dto.setTicketId(ticket.getId());
	     dto.setMovieName(ticket.getMovieName());
	     dto.setStatus(status);
	     dto.setShowDateTime(LocalDateTime.of(ticket.getDate(), ticket.getShowTime()));
	     dto.setTotalAmount(ticket.getTotalAmount());

	     if ("CONFIRMED".equals(status)) {
	         dto.setEligible(true);
	         dto.setReason("Eligible for full refund");
	         dto.setRefundPercent(100);
	         dto.setRefundAmount(ticket.getTotalAmount());
	     } else {
	         dto.setEligible(false);
	         dto.setReason("Ticket is already " + status);
	         dto.setRefundPercent(0);
	         dto.setRefundAmount(BigDecimal.ZERO);
	     }
	     return dto;
	 }
//	 ------------------------------security-----------------------
	 @Autowired
	 private JwtUtil jwtUtil;

	 private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
	// login with mobile number and password
	 public ResponseEntity<ResponseStructure<LoginResponseDto>> login(LoginDto loginDto) {

	     // same message for a wrong number and a wrong password
	     Customer customer = customerRepository.findByContact(loginDto.getContact())
	             .orElseThrow(() -> new InvalidCredentialsException("Invalid mobile number or password"));

	     if (customer.getPassword() == null
	             || !passwordEncoder.matches(loginDto.getPassword(), customer.getPassword())) {
	         throw new InvalidCredentialsException("Invalid mobile number or password");
	     }

	     String token = jwtUtil.generateToken(customer.getId(), customer.getName());

	     ResponseStructure<LoginResponseDto> rs = new ResponseStructure<>();
	     rs.setStatusCode(HttpStatus.OK.value());
	     rs.setMessage("Login Successful");
	     rs.setData(new LoginResponseDto(token, customer.getId(), customer.getName()));

	     return new ResponseEntity<>(rs, HttpStatus.OK);
	 }
}
