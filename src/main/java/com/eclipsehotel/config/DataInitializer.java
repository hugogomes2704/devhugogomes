package com.eclipsehotel.config;

import com.eclipsehotel.entity.Address;
import com.eclipsehotel.entity.Customer;
import com.eclipsehotel.entity.Reservation;
import com.eclipsehotel.entity.Room;
import com.eclipsehotel.enums.ReservationStatus;
import com.eclipsehotel.repository.CustomerRepository;
import com.eclipsehotel.repository.ReservationRepository;
import com.eclipsehotel.repository.RoomRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.time.LocalDate;

@Configuration
public class DataInitializer {

    private final Logger logger = LoggerFactory.getLogger(DataInitializer.class);

    @Bean
    CommandLineRunner init(RoomRepository roomRepository, CustomerRepository customerRepository, ReservationRepository reservationRepository) {
        return args -> {
            Room r1 = new Room();
            r1.setNumber("101");
            r1.setDescription("Quarto Single");
            r1.setPrice(new BigDecimal("120.00"));
            roomRepository.save(r1);

            Room r2 = new Room();
            r2.setNumber("102");
            r2.setDescription("Quarto Double");
            r2.setPrice(new BigDecimal("200.00"));
            roomRepository.save(r2);

            Address a = new Address();
            a.setZipCode("01001-000");
            a.setStreet("Praça da Sé");
            a.setNeighborhood("Sé");
            a.setState("SP");

            Customer c = new Customer();
            c.setName("João Silva");
            c.setEmail("joao@example.com");
            c.setAddress(a);
            customerRepository.save(c);

            Reservation res = new Reservation();
            res.setCustomer(c);
            res.setRoom(r1);
            res.setCheckIn(LocalDate.now().minusDays(1));
            res.setCheckOut(LocalDate.now().plusDays(1));
            res.setStatus(ReservationStatus.IN_USE);
            reservationRepository.save(res);

            logger.info("Sample data created");
        };
    }
}
