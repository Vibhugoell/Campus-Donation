package org.campus.donation_platform.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "donations")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Donation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String itemName;
    private int quantity;
    private String description;

    // Status: "AVAILABLE", "REQUESTED", "APPROVED", "COMPLETED"
    private String status = "AVAILABLE";

    // Donor link
    @ManyToOne
    @JoinColumn(name = "donor_id")
    private User donor;
}
