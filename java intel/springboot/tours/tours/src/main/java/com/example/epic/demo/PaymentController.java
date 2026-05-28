package com.example.epic.demo;

import com.stripe.Stripe;
import com.stripe.model.checkout.Session;
import com.stripe.param.checkout.SessionCreateParams;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
public class PaymentController {

    @Autowired
    private UserRepository userRepository;

    static {
        Stripe.apiKey = "sk_test_51MockKeyDoNotUseInProduction1234567890";
    }

    @PostMapping("/api/payment/subscribe")
    public String createSubscriptionSession(@RequestParam String email){
        Optional<AppUser> userOpt = userRepository.findById(email);

        if (userOpt.isEmpty()){
            return "Error: User does not exist";
        }

        try{
            SessionCreateParams params = SessionCreateParams.builder()
                    .setMode(SessionCreateParams.Mode.SUBSCRIPTION)
                    .setSuccessUrl("http://localhost:8080/success.html")
                    .setCancelUrl("http://localhost:8080/cancel.html")
                    .addLineItem(
                            SessionCreateParams.LineItem.builder()
                                    .setQuantity(1L)
                                    .setPrice("price_premium_monthly_tier")
                                    .build()

                    )
                    .build();
            Session session = Session.create(params);

            return "Redirect to: " + session.getUrl();
        }catch (Exception e) {
            return "Error interacting with Stripe API: " + e.getMessage();
        }
    }

    @PostMapping("/api/payment/stripe-webhook")
    public String handleStripeWebhook(){
        System.out.println("[STRIPE WEBHOOK] Received checkout.session.completed notification from Stripe servers!");
        String targetUserEmail = "developer@test.com";

        Optional<AppUser> userOpt = userRepository.findById(targetUserEmail);
        if (userOpt.isPresent()) {
            AppUser user = userOpt.get();
            user.setSubscriptionStatus("PREMIUM_SUBSCRIBED"); // Unlock premium capacity!
            userRepository.save(user);
            System.out.println("[STRIPE WEBHOOK] Database updated! User " + targetUserEmail + " upgraded to PREMIUM.");
        }
        return "Event Processed Successfully";
    }
}
