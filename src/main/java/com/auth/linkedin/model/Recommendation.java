package com.auth.linkedin.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
public class Recommendation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long userId;
    private Long suggestedId;
    private Integer mutualCount;

    public Recommendation(Long userId, Long suggestedId, Integer mutualCount) {
        this.userId = userId;
        this.suggestedId = suggestedId;
        this.mutualCount = mutualCount;
    }
}
