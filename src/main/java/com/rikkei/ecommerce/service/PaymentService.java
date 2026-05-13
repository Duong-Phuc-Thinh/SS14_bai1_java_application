package com.rikkei.ecommerce.service;

import com.rikkei.ecommerce.entity.Order;
import com.rikkei.ecommerce.entity.Wallet;
import com.rikkei.ecommerce.util.HibernateUtils;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class PaymentService {
    public void processPayment(Long orderId, Long walletId, double totalAmount) {
        Transaction tx = null;

        try (Session session = HibernateUtils.getSessionFactory().openSession()) {
            tx = session.beginTransaction();

            Order order = session.get(Order.class, orderId);
            if (order == null) {
                throw new IllegalArgumentException("Don hang khong ton tai!");
            }

            Wallet wallet = session.get(Wallet.class, walletId);
            if (wallet == null) {
                throw new IllegalArgumentException("Vi dien tu khong ton tai!");
            }

            if (wallet.getBalance() < totalAmount) {
                throw new IllegalStateException("So du vi khong du de thanh toan!");
            }

            order.setStatus("PAID");
            wallet.setBalance(wallet.getBalance() - totalAmount);

            session.merge(order);
            session.merge(wallet);
            tx.commit();
        } catch (Exception e) {
            rollbackQuietly(tx);
            System.out.println("Thanh toan that bai: " + e.getMessage());
        }
    }

    private void rollbackQuietly(Transaction tx) {
        try {
            if (tx != null && tx.isActive()) {
                tx.rollback();
            }
        } catch (Exception ignored) {
        }
    }
}
