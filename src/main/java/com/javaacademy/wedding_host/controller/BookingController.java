package com.javaacademy.wedding_host.controller;

import com.javaacademy.wedding_host.dto.BookingDto;
import com.javaacademy.wedding_host.dto.CountBookingDaysDto;
import com.javaacademy.wedding_host.dto.CreateBookingDto;
import com.javaacademy.wedding_host.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.springframework.http.HttpStatus.CREATED;

@CrossOrigin
@RestController
@RequestMapping("/booking")
@RequiredArgsConstructor
public class BookingController {
    private final BookingService bookingService;

    @PostMapping
    @ResponseStatus(CREATED)
    public void create(@RequestBody CreateBookingDto dto) {
        bookingService.createBooking(dto);
    }

    @GetMapping("/month/{monthNumber}")
    public List<BookingDto> getAllByMonth(@PathVariable Integer monthNumber) {
        return bookingService.findAllByMonth(monthNumber);
    }

    @GetMapping("/month/{monthNumber}/free")
    public CountBookingDaysDto getCountBookingDays(@PathVariable Integer monthNumber) {
        return new CountBookingDaysDto(bookingService.getCountBookedDays(monthNumber));
    }
}
