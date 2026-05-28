package com.example.epic.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Random;

@Component
@EnableScheduling
public class AutomationWorker {

    @Autowired
    private TourController tourController;

    @Scheduled(fixedDelay = 10000)
    public void rnAutomationTask(){
        List<Tour> pendingJobs = tourController.getPendingTours();

        if (pendingJobs.isEmpty()){
            return;
        }
        Tour activeJob = pendingJobs.get(0);
        System.out.println("[AUTOMATION WORKER] Found pending request for Tour #" + activeJob.getId());
        System.out.println("[AUTOMATION WORKER] Launching Playwright browser instance... Logging into third-party portal...");

        try {
            // Simulate the browser taking 4 seconds to click buttons and submit forms
            Thread.sleep(4000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        String mockExternalStatus = new Random().nextBoolean() ? "Approved" : "Declined";
        System.out.println("[AUTOMATION WORKER] Form submission completed. External site status: " + mockExternalStatus);
        tourController.updateTourStatus(activeJob.getId(), mockExternalStatus);
        System.out.println("[AUTOMATION WORKER] Database updated successfully for Tour #" + activeJob.getId());
    }
}
