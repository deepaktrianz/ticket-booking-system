package com.example.trainService.models;



import com.example.trainService.enums.SeatCategory;
import com.example.trainService.enums.SeatType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.EnumMap;
import java.util.Map;

@Entity
@Data
@NoArgsConstructor
@Builder
@AllArgsConstructor
public class Train {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String source;
    private String destination;
    private int totalSeats;

    @ElementCollection
    @CollectionTable(name = "train_seats", joinColumns = @JoinColumn(name = "train_id"))
    @MapKeyEnumerated(EnumType.STRING)
    @Column(name = "available")
    private Map<SeatType, Map<SeatCategory, Integer>> availableSeats = new EnumMap<>(SeatType.class);


}

