package com.veyora.veyora_api;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/bookings")
public class BookingController {

    private final BookingRepository repo;

    public BookingController(BookingRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Booking> list() {
        return repo.findAll();
    }

    @PostMapping
    public Booking create(@RequestBody Booking b) {
        return repo.save(b);
    }

    @DeleteMapping("/{ref}")
    public Map<String, String> cancel(@PathVariable String ref) {
        repo.deleteById(ref);
        return Map.of("ref", ref);
    }
}