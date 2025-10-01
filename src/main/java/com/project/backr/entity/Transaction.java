package com.project.backr.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "transaction")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @ManyToOne
    @JoinColumn(name = "creator_id")
    private User creator;

    @ManyToOne
    @JoinColumn(name = "supporter_id")
    private User supporter; // Bisa null untuk guest

    @ManyToOne
    @JoinColumn(name = "tier_id")
    private MembershipTier tier; // Bisa null untuk donasi biasa

    @Column(nullable = false)
    private Long amount;

    @Column(nullable = false)
    private String status; // PENDING, SUCCESS, FAILED

    @Column(name = "redirect_url")
    private String redirectUrl;
}
