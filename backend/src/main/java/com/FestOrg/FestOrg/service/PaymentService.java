package com.FestOrg.FestOrg.service;

import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import java.util.Map;

@Service
public class PaymentService {

    private RazorpayClient razorpayClient;

    @Autowired
    private Map<String, String> razorpayCredentials;

    @PostConstruct
    public void init() {
        try {
            String razorpayKey = razorpayCredentials.get("key");
            String razorpaySecret = razorpayCredentials.get("secret");
            this.razorpayClient = new RazorpayClient(razorpayKey, razorpaySecret);
        } catch (RazorpayException e) {
            throw new RuntimeException("Failed to initialize Razorpay client", e);
        }
    }

    public String createOrder(double amount, String receipt) throws Exception {
        JSONObject orderRequest = new JSONObject();
        orderRequest.put("amount", (int) (amount * 100)); // amount in paise
        orderRequest.put("currency", "INR");
        orderRequest.put("receipt", receipt);

        Order order = razorpayClient.orders.create(orderRequest);
        return order.get("id");
    }
}
