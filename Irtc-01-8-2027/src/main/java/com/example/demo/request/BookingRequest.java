package com.example.demo.request;

import java.time.LocalDate;

public class BookingRequest {

    private Long busId;

    private String passengerName;

    private int seatCount;

    private LocalDate  journeyDate;

	public Long getBusId() {
		return busId;
	}

	public void setBusId(Long busId) {
		this.busId = busId;
	}

	public String getPassengerName() {
		return passengerName;
	}

	public void setPassengerName(String passengerName) {
		this.passengerName = passengerName;
	}

	public int getSeatCount() {
		return seatCount;
	}

	public void setSeatCount(int seatCount) {
		this.seatCount = seatCount;
	}

	public LocalDate getJourneyDate() {
		return journeyDate;
	}

	public void setJourneyDate(LocalDate journeyDate) {
		this.journeyDate = journeyDate;
	}

	@Override
	public String toString() {
		return "BookingRequest [busId=" + busId + ", passengerName=" + passengerName + ", seatCount=" + seatCount
				+ ", journeyDate=" + journeyDate + "]";
	}
    
    

}