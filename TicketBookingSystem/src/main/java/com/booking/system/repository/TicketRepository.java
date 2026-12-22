package com.booking.system.repository;

import com.booking.system.entity.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface TicketRepository extends JpaRepository<Ticket, UUID> {

    @Modifying
    @Query(value = """
            update tickets set booking_id = :bookingId where seat_number = :seatNumber and booking_id is null
            """, nativeQuery = true)
    int setBookingId(@Param("bookingId") UUID bookingId, @Param("seatNumber") String seatNumber);
}