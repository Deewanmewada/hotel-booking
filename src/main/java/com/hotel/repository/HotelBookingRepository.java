package com.hotel.repository;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hotel.entity.HotelBookingEntity;




@Repository
public interface HotelBookingRepository extends JpaRepository<HotelBookingEntity, Integer> {
	Optional<HotelBookingEntity> getByBookingNumber(String bookingNumber);
	
	Page<HotelBookingEntity> findByUserId(String userId, Pageable pageable);
}
