package com.javaacademy.wedding_host.service;

import com.javaacademy.wedding_host.dto.BookingDto;
import com.javaacademy.wedding_host.dto.CreateBookingDto;
import com.javaacademy.wedding_host.entity.Booking;
import com.javaacademy.wedding_host.mapper.BookingMapper;
import com.javaacademy.wedding_host.repository.BookingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookingService {
    private final BookingMapper bookingMapper;
    private final BookingRepository bookingRepository;

    public void createBooking(CreateBookingDto dto) {
        Booking entity = bookingMapper.convertToEntity(dto);
        bookingRepository.save(entity);
    }

    public List<BookingDto> findAllByMonth(Integer monthNumber) {
        List<Booking> entities = bookingRepository.findAllByMonth(monthNumber);
        return bookingMapper.convertToListDto(entities);
    }

    public Integer getCountBookedDays(Integer monthNumber) {
        return bookingRepository.findAllByMonth(monthNumber).size();
    }
}
