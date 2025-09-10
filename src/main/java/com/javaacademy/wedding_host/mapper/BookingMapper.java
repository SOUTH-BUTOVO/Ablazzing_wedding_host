package com.javaacademy.wedding_host.mapper;

import com.javaacademy.wedding_host.dto.BookingDto;
import com.javaacademy.wedding_host.dto.CreateBookingDto;
import com.javaacademy.wedding_host.entity.Booking;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
public class BookingMapper {
    @Value("${app.booking.year}")
    private Integer year;

    public BookingDto convertToDto(Booking booking) {
        LocalDate date = booking.getDate();
        return new BookingDto(date.getMonthValue(), date.getDayOfMonth(), true);
    }

    public List<BookingDto> convertToListDto(List<Booking> bookings) {
        return bookings.stream().map(this::convertToDto).toList();
    }

    public Booking convertToEntity(CreateBookingDto dto) {
        return new Booking(LocalDate.of(year, dto.getMonth(), dto.getDay()));
    }
}
