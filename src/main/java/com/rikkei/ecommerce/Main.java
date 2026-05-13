package com.rikkei.ecommerce;

import com.rikkei.ecommerce.service.PaymentService;

public class Main {
    public static void main(String[] args) {
        new PaymentService().processPayment(1L, 1L, 500_000);
    }
}
