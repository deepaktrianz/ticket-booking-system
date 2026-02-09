package com.example.trainService.controllers;


import com.example.trainService.enums.SeatCategory;
import com.example.trainService.enums.SeatType;
import com.example.trainService.models.Train;
import com.example.trainService.services.TrainService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/trains")
@AllArgsConstructor
public class TrainController {


    private final TrainService service;

    @GetMapping
    public List<Train> getAllTrains() {
        return service.getAllTrains();
    }

    @GetMapping("/{id}")
    public Train getTrain(@PathVariable Long id) {
        return service.getTrainById(id);
    }

    @PostMapping
    public Train createTrain(@RequestBody Train train) {
        return service.createTrain(train);
    }

    @PutMapping("/{id}")
    public Train updateTrain(@PathVariable Long id, @RequestBody Train train) {
        return service.updateTrain(id, train);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTrain(@PathVariable Long id) {
        service.deleteTrain(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/book")
    public Train bookSeats(@PathVariable Long id,
                           @RequestParam SeatType type,
                           @RequestParam SeatCategory category,
                           @RequestParam int seats) {
        return service.bookSeats(id, type, category, seats);
    }

    @PostMapping("/{id}/cancel")
    public Train cancelSeats(@PathVariable Long id,
                             @RequestParam SeatType type,
                             @RequestParam SeatCategory category,
                             @RequestParam int seats) {
        return service.cancelSeats(id, type, category, seats);
    }

    @GetMapping("/{id}/reservation")
    public double getReservationPercentage(@PathVariable Long id) {
        return service.getReservationPercentage(id);
    }
}
