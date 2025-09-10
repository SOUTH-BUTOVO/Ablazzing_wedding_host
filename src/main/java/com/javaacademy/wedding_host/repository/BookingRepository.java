package com.javaacademy.wedding_host.repository;

import com.javaacademy.wedding_host.entity.Booking;
import com.javaacademy.wedding_host.storage.BookingStorage;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
@RequiredArgsConstructor
public class BookingRepository {
    private final BookingStorage bookingStorage;

    public List<Booking> findAllByMonth(Integer monthNumber) {
//        SortedSet<Booking> bookings = bookingStorage.getData().get(monthNumber);
//        if (bookings == null) {
//            return Collections.emptyList();
//        }
//        return new ArrayList<>(bookings);

        return new ArrayList<>(bookingStorage.getData().getOrDefault(monthNumber, Collections.emptySortedSet()));
        // Тут не нужны проверки на null и .isEmpty() вообще:
        // если месяца нет → вернётся emptySortedSet(),
        // если есть, но пустой → вернётся пустой список,
        // если есть и с данными → создаст список с элементами.
    }

    public void save(Booking entity) {
        // Проблема: всегда делаю put, даже если monthNumber уже есть.
//        Map<Integer, SortedSet<Booking>> data = bookingStorage.getData();
//        int monthNumber = entity.getDate().getMonthValue();
//        SortedSet<Booking> monthData = data.getOrDefault(monthNumber, new TreeSet<>());
//        monthData.add(entity);
//        data.put(monthNumber, monthData);

        // merge чаще используют для суммирования чисел, но и с коллекциями работает.
        // Читаемость чуть хуже, зато «чисто функциональный стиль».
//        bookingStorage.getData().merge(
//                entity.getDate().getMonthValue(), new TreeSet<>(Set.of(entity)),
//                (existing, fresh) -> {
//                    existing.addAll(fresh);
//                    return existing;
//                }
//        );

        // Более «старый» и понятный вариант. Но лишний вызов get, зато всё прозрачно.
//        Map<Integer, SortedSet<Booking>> data = bookingStorage.getData();
//        int monthNumber = entity.getDate().getMonthValue();
//        data.putIfAbsent(monthNumber, new TreeSet<>());
//        data.get(monthNumber).add(entity);

        // computeIfAbsent автоматически создаст TreeSet, если месяца ещё нет.
        // Это читаемо, минималистично и идиоматично.
        bookingStorage.getData().computeIfAbsent(entity.getDate().getMonthValue(), e -> new TreeSet<>(
                //Comparator.comparing(Booking::getDate)
                ))
                .add(entity);
    }
}
