package com.hotel.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.hotel.entity.HotelBookingEntity;
import com.hotel.repository.HotelBookingRepository;
import com.hotel.request.HotelBookingRequest;
import com.hotel.response.BookingStatusResponse;
import com.hotel.response.HotelBookingResponse;

@Service
public class HotelBookingService {
	
	@Autowired
	HotelBookingRepository bookingRepository;
	
	public static String generatebookingNum() {
		Random random = new Random();
		long pnr = 1000000000L + (long) (random.nextDouble() * 9000000000L);
		return String.valueOf(pnr);
	}
	
	
	//save
	public HotelBookingResponse doBooking(HotelBookingRequest request) {
		
		HotelBookingEntity entity = new HotelBookingEntity();
		
		entity.setCustomerName(request.getCustomerName());
		entity.setRoomType(request.getRoomType());
		entity.setCheckInDate(request.getCheckInDate());
		entity.setCheckOutDate(request.getCheckOutDate());
		entity.setNumberOfGuests(request.getNumberOfGuests());
		entity.setBookingStatus("CONFIRMED");
		entity.setBookingNumber(generatebookingNum());
		entity.setUserId(request.getUserId());
		
		entity = bookingRepository.save(entity);
		
		HotelBookingResponse bookingResponse = new HotelBookingResponse();
		
		bookingResponse.setBookingId(entity.getBookingId());
		bookingResponse.setBookingNumber(entity.getBookingNumber());
		bookingResponse.setBookingStatus(entity.getBookingStatus());
		bookingResponse.setMessage("Room booked successfully");
		
		return bookingResponse;
		
	
	}
	
	//get status by bookingNumber
	
	
	public BookingStatusResponse getStatus( String bookingNumber) {
		Optional<HotelBookingEntity> optional = bookingRepository.getByBookingNumber(bookingNumber);
		
		if(optional.isPresent()) {
			HotelBookingEntity entity = optional.get();
			
			BookingStatusResponse response = new BookingStatusResponse();
			
			response.setCustomerName(entity.getCustomerName());
			response.setBookingStatus(entity.getBookingStatus());
			response.setRoomType(entity.getRoomType());
			
			return response;
		}
		
		return null;
	}
	
	// findALLBooking
	public List<HotelBookingEntity> findAllBooking(){
		
		List<HotelBookingEntity> response = bookingRepository.findAll();
		
		return response;
	}
	
	//delete
	public HotelBookingEntity cancleBooking(String bookingNumber) {
		
		Optional<HotelBookingEntity> optional = bookingRepository.getByBookingNumber(bookingNumber);
		
		if(optional.isPresent()) {
			HotelBookingEntity entity = optional.get();
			
			entity.setBookingStatus("CANCELED");
			
			return bookingRepository.save(entity);
		}
		
		return null;
	}
	
	//update
	public HotelBookingEntity updateBooking(String bookingNumber, HotelBookingRequest request) {
		
		Optional<HotelBookingEntity> optional = bookingRepository.getByBookingNumber(bookingNumber);
		
		if(optional.isPresent()) {
			HotelBookingEntity entity = optional.get();
			
			entity.setCheckInDate(request.getCheckInDate());
			entity.setCheckOutDate(request.getCheckOutDate());
			entity.setCustomerName(request.getCustomerName());
			entity.setNumberOfGuests(request.getNumberOfGuests());
			entity.setRoomType(request.getRoomType());
			
			return bookingRepository.save(entity);
			
		}
		return null;
	}
	
	//findByUserId
	
	public List<HotelBookingResponse> findByUserId(String userId, int pageNumber, int pageSize){
		
		Pageable pageable = PageRequest.of(pageNumber, pageSize);
		
		Page<HotelBookingEntity> page = bookingRepository.findByUserId(userId, pageable);
		
		List<HotelBookingResponse> list = new ArrayList<HotelBookingResponse>();
		
		for(HotelBookingEntity bookingEntity : page.getContent()) {
			
			HotelBookingResponse bookingResponse = new HotelBookingResponse();
			
			bookingResponse.setBookingId(bookingEntity.getBookingId());
			bookingResponse.setBookingNumber(bookingEntity.getBookingNumber());
			bookingResponse.setBookingStatus(bookingEntity.getBookingStatus());
			
			list.add(bookingResponse);
			
		}
		return list;
	}
	
	
}
