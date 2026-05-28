package com.example.epic.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import java.util.Optional;

@RestController
public class TourController {

    @Autowired
    private TourRepository tourRepository;

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/api/tours")
    public String createTour(
            @RequestParam String email,
            @RequestParam double mileage,
            @RequestParam String routeOrder) {

        Optional<AppUser> userOpt = userRepository.findById(email);
        if (userOpt.isEmpty()) {
            return "Error: Cannot create tour. User account does not exist.";
        }

        AppUser user = userOpt.get();

        Tour newTour = new Tour(mileage, routeOrder, "Requested", user);
        tourRepository.save(newTour);

        return "Success! Tour #" + newTour.getId() + " created with " + mileage + " miles.";
    }
    @GetMapping("/api/internal/pending")
    public List<Tour> getPendingTours(){
        return tourRepository.findAll().stream()
                .filter(tour -> "Requested".equals(tour.getStatus()))
                .toList();
    }

    @PostMapping("/api/internal/update-status")
    public String updateTourStatus(@RequestParam Long tourId, @RequestParam String newStatus){
        Optional<Tour> tourOpt = tourRepository.findById(tourId);

        if (tourOpt.isEmpty()){
            return "Error: Tour not found.";
        }
        Tour tour = tourOpt.get();
        tour.setStatus(newStatus);
        tourRepository.save(tour);

        return "Success! Tour #" + tourId + " status updated to: " + newStatus;
    }

    @GetMapping("/api/tours")
    public List<Tour> getUserTours(@RequestParam String email) {
        return tourRepository.findByUserEmail(email);
    }
}
