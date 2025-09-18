package org.campus.donation_platform.controller;

import org.campus.donation_platform.dto.DonationRequest;
import org.campus.donation_platform.model.Donation;
import org.campus.donation_platform.model.User;
import org.campus.donation_platform.repository.DonationRepository;
import org.campus.donation_platform.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/donations")
public class DonationController {

    private final DonationRepository donationRepository;
    private final UserRepository userRepository;

    public DonationController(DonationRepository donationRepository, UserRepository userRepository) {
        this.donationRepository = donationRepository;
        this.userRepository = userRepository;
    }

    // ✅ 1. Donor adds a donation
    @PostMapping("/add")
    public ResponseEntity<String> addDonation(@RequestBody DonationRequest donationRequest) {
        User donor = userRepository.findByEmail(donationRequest.getEmail());
        if (donor != null && "DONOR".equals(donor.getRole())) {
            Donation donation = new Donation();
            donation.setItemName(donationRequest.getItemName());
            donation.setQuantity(donationRequest.getQuantity());
            donation.setDescription(donationRequest.getDescription());
            donation.setDonor(donor);
            donation.setStatus("AVAILABLE");

            donationRepository.save(donation);
            return ResponseEntity.ok("Donation added successfully!");
        }
        return ResponseEntity.status(403).body("Only donors can add donations.");
    }


    // ✅ 2. NGOs can view available donations
    @GetMapping("/available")
    public List<Donation> getAvailableDonations() {
        return donationRepository.findAll()
                .stream()
                .filter(d -> "AVAILABLE".equals(d.getStatus()))
                .toList();
    }

    // ✅ 3. Donor can view their own donations
    @GetMapping("/my-donations")
    public List<Donation> getMyDonations(@RequestParam String email) {
        User donor = userRepository.findByEmail(email);
        return donationRepository.findAll()
                .stream()
                .filter(d -> d.getDonor().equals(donor))
                .toList();
    }
}
