package com.javaacademy.wedding_host.storage;

import com.javaacademy.wedding_host.entity.Booking;
import jakarta.annotation.PostConstruct;
import lombok.Getter;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Getter
@Component
public class BookingStorage {
    private final Map<Integer, SortedSet<Booking>> data = new ConcurrentHashMap<>();

    @PostConstruct
    public void init() {
        data.put(1, new TreeSet<>(Set.of(
                new Booking(LocalDate.of(2025, 1, 1)),
                new Booking(LocalDate.of(2025, 1, 10))
        )));

//        data.put(1, new TreeSet<>(Comparator.comparing(Booking::getDate)));
//        data.get(1).addAll(Set.of(
//                new Booking(LocalDate.of(2025, 1, 1)),
//                new Booking(LocalDate.of(2025, 1, 10))
//        ));
    }
}
