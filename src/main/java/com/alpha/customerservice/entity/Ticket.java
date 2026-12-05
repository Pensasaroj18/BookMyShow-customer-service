package com.alpha.customerservice.entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Ticket {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;

    private String userName;

    @ElementCollection(fetch = FetchType.EAGER)
    private List<String> seatNos;

    private LocalTime showTime;
    private String movieName;
    private int screenNo;
    private BigDecimal totalAmount;
    private LocalDate date;
    private String language;
    private LocalDate bookingDate;
    private String status;              // CONFIRMED, CANCELLED
    private LocalDateTime cancelledAt;

    // theater service references
    private int theaterId;
    private String theaterName;
    private int showId;

	public Ticket() {
		super();
	}

	public Ticket(String userName, List<String> seatNos, LocalTime showTime, String movieName, int screenNo,
			BigDecimal totalAmount, LocalDate date, String language, LocalDate bookingDate, int theaterId,
			String theaterName, int showId) {
		super();
		this.userName = userName;
		this.seatNos = seatNos;
		this.showTime = showTime;
		this.movieName = movieName;
		this.screenNo = screenNo;
		this.totalAmount = totalAmount;
		this.date = date;
		this.language = language;
		this.bookingDate = bookingDate;
		this.theaterId = theaterId;
		this.theaterName = theaterName;
		this.showId = showId;
	}

	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public List<String> getSeatNos() {
		return seatNos;
	}

	public void setSeatNos(List<String> seatNos) {
		this.seatNos = seatNos;
	}

	public LocalTime getShowTime() {
		return showTime;
	}

	public void setShowTime(LocalTime showTime) {
		this.showTime = showTime;
	}

	public String getMovieName() {
		return movieName;
	}

	public void setMovieName(String movieName) {
		this.movieName = movieName;
	}

	public int getScreenNo() {
		return screenNo;
	}

	public void setScreenNo(int screenNo) {
		this.screenNo = screenNo;
	}

	public BigDecimal getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(BigDecimal totalAmount) {
		this.totalAmount = totalAmount;
	}

	public LocalDate getDate() {
		return date;
	}

	public void setDate(LocalDate date) {
		this.date = date;
	}

	public String getLanguage() {
		return language;
	}

	public void setLanguage(String language) {
		this.language = language;
	}

	public LocalDate getBookingDate() {
		return bookingDate;
	}

	public void setBookingDate(LocalDate bookingDate) {
		this.bookingDate = bookingDate;
	}

	public int getTheaterId() {
		return theaterId;
	}

	public void setTheaterId(int theaterId) {
		this.theaterId = theaterId;
	}

	public String getTheaterName() {
		return theaterName;
	}

	public void setTheaterName(String theaterName) {
		this.theaterName = theaterName;
	}

	public int getShowId() {
		return showId;
	}

	public void setShowId(int showId) {
		this.showId = showId;
	}
	public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDateTime getCancelledAt() { return cancelledAt; }
    public void setCancelledAt(LocalDateTime cancelledAt) { this.cancelledAt = cancelledAt; }

}