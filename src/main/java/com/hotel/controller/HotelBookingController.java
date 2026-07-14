package com.hotel.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.hotel.entity.HotelBookingEntity;
import com.hotel.request.HotelBookingRequest;
import com.hotel.response.BookingStatusResponse;
import com.hotel.response.HotelBookingResponse;
import com.hotel.service.HotelBookingService;

@RestController
@RequestMapping("/hotel/")
public class HotelBookingController {
	
	@Autowired
	HotelBookingService service;
	
	@PostMapping("/booking")
	public HotelBookingResponse dobooking(@RequestBody HotelBookingRequest request) {
		
		return service.doBooking(request);
	}
	
	
	//getstatus
	@GetMapping("/getstatus/{bookingNumber}")
	
	public BookingStatusResponse getStatus(@PathVariable("bookingNumber") String bookingNumber) {
		
		return service.getStatus(bookingNumber) ;
	}
	
	//findAllBooking
	@GetMapping("/getallbooking")
	public List<HotelBookingEntity> finaAllBooking(){
		
		return service.findAllBooking();
	}
	
	//cancel booking
	
	@GetMapping("/cancle/{bookingNumber}")
	public HotelBookingEntity cancleBooking(@PathVariable("bookingNumber")  String bookingNumber) {
		
		return service.cancleBooking(bookingNumber);
	}
	
	//update
	@PutMapping("/update/{bookingNumber}")
	public HotelBookingEntity udpateBooking(@PathVariable("bookingNumber")  String bookingNumber, @RequestBody HotelBookingRequest request) {
		
		return service.updateBooking(bookingNumber, request);
	}
	
	//findByUserId
	
	@GetMapping("/findbyuserid/{userId}")
	public List<HotelBookingResponse> findByUserId(@PathVariable("userId") String userId, @RequestParam int pageSize, @RequestParam int pageNumber){
		
		return service.findByUserId(userId, pageNumber, pageSize);
	}
	
}
