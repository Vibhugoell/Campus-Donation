package org.campus.donation_platform.repository;

import org.campus.donation_platform.model.Donation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DonationRepository extends JpaRepository<Donation, Long> {
}
