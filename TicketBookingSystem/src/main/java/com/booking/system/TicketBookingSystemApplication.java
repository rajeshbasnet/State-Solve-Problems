package com.booking.system;

import com.booking.system.entity.Booking;
import com.booking.system.entity.Ticket;
import com.booking.system.entity.User;
import com.booking.system.enums.BookingStatus;
import com.booking.system.repository.EventRepository;
import com.booking.system.repository.TicketRepository;
import com.booking.system.repository.UserRepository;
import com.booking.system.service.BookingService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.UUID;
import java.util.stream.Collectors;

@SpringBootApplication
public class TicketBookingSystemApplication {

    public static void main(String[] args) {
        var context = SpringApplication.run(TicketBookingSystemApplication.class, args);

        UserRepository userRepository = context.getBean(UserRepository.class);
        var users = userRepository.findAll();

        EventRepository eventRepository = context.getBean(EventRepository.class);
        var event = eventRepository.findAll().stream().findFirst().get();

        var ticketRepository = context.getBean(TicketRepository.class);
        var tickets = new HashSet<Ticket>();
        tickets.add(ticketRepository.findAll().stream().findFirst().get());

        var bookingService = context.getBean(BookingService.class);

        for (User user : users) {
            var username = user.getUsername();

            var booking = new Booking(); //todo create builder pattern
            booking.setStatus(BookingStatus.PENDING);
            booking.setCreatedAt(LocalDateTime.now());
            booking.setUpdatedAt(LocalDateTime.now());
            booking.setUser(user);
            booking.setEvent(event);
            try {
                var affectedRows = bookingService.addBooking(booking);
                System.out.println("Rows affected: " + affectedRows);
            } catch (Exception exception) {
                System.out.println("Exception: " + exception.getMessage());
            }
        }
    }

}
