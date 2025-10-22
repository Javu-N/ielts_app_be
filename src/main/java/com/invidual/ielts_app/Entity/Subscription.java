package com.invidual.ielts_app.Entity;


import com.invidual.ielts_app.Enum.Benefit;
import com.invidual.ielts_app.Enum.SubscriptionType;
import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
public class Subscription {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // free, premium
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SubscriptionType type;

    @Column(name = "start_date", nullable = false)
    private LocalDate startDate;

    @Column(name = "end_date")
    private LocalDate endDate;

    // benefits có thể là enum hoặc JSON.
    // Ở đây giả sử enum danh sách các lợi ích.
    @Enumerated(EnumType.STRING)
    @Column(name = "benefits")
    private Benefit benefit;

    // Quan hệ với User
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

}
