package com.alpha.customerservice.dto;

import java.util.List;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
public class BookSeatDto {

	@Positive(message = "customerId must be a positive number")
	private int customerId;

	@Positive(message = "showId must be a positive number")
	private int showId;

	@Size(min = 1, max = 5, message = "Select between 1 and 5 seats")
	private List<@NotBlank(message = "Seat number must not be blank") String> seatNos;

    public BookSeatDto() { super(); }

    public int getCustomerId() { return customerId; }
    public void setCustomerId(int customerId) { this.customerId = customerId; }

    public int getShowId() { return showId; }
    public void setShowId(int showId) { this.showId = showId; }

    public List<String> getSeatNos() { return seatNos; }
    public void setSeatNos(List<String> seatNos) { this.seatNos = seatNos; }
}