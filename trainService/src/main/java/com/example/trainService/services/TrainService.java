package com.example.trainService.services;

import com.example.trainService.enums.SeatCategory;
import com.example.trainService.enums.SeatType;
import com.example.trainService.models.Train;
import com.example.trainService.repositories.TrainRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;

@Service
@AllArgsConstructor
public class TrainService {


    private final TrainRepository repository;

    public List<Train> getAllTrains() {
        return repository.findAll();
    }

    public Train getTrainById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Train not found"));
    }

    public Train createTrain(Train train) {
        // ensure totalSeats matches sum of all available seats
        int total = train.getAvailableSeats().values().stream()
                .flatMap(m -> m.values().stream())
                .mapToInt(Integer::intValue).sum();
        train.setTotalSeats(total);
        return repository.save(train);
    }

    public Train updateTrain(Long id, Train train) {
        Train existing = getTrainById(id);
        existing.setName(train.getName());
        existing.setSource(train.getSource());
        existing.setDestination(train.getDestination());
        existing.setAvailableSeats(train.getAvailableSeats());
        existing.setTotalSeats(
                train.getAvailableSeats().values().stream()
                        .flatMap(m -> m.values().stream())
                        .mapToInt(Integer::intValue).sum()
        );
        return repository.save(existing);
    }

    public void deleteTrain(Long id) {
        repository.deleteById(id);
    }

    // BOOK SEATS
    public Train bookSeats(Long id, SeatType type, SeatCategory category, int seats) {
        Train train = getTrainById(id);
        Map<SeatCategory, Integer> seatMap = train.getAvailableSeats().get(type);
        if (seatMap == null) throw new RuntimeException("Invalid seat type");
        int available = seatMap.getOrDefault(category, 0);
        if (seats > available) throw new RuntimeException("Not enough seats in " + type + " - " + category);
        seatMap.put(category, available - seats);
        return repository.save(train);
    }

    // CANCEL SEATS
    public Train cancelSeats(Long id, SeatType type, SeatCategory category, int seats) {
        Train train = getTrainById(id);
        Map<SeatCategory, Integer> seatMap = train.getAvailableSeats().get(type);
        if (seatMap == null) throw new RuntimeException("Invalid seat type");
        seatMap.put(category, seatMap.getOrDefault(category, 0) + seats);
        return repository.save(train);
    }

    // Get Reservation Percentage
    public double getReservationPercentage(Long id) {
        Train train = getTrainById(id);
        int totalSeats = train.getTotalSeats();
        int booked = train.getAvailableSeats().values().stream()
                .flatMap(m -> m.values().stream())
                .mapToInt(Integer::intValue)
                .sum();
        return ((double)(totalSeats - booked) / totalSeats) * 100;
    }
}

