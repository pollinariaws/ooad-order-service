package ua.edu.ucu.apps.orders.payment;

/** Accepts any account that looks like an e-mail address and tracks what was charged. */
public class PayPalPaymentStrategy implements Payment {
    private final String email;
    private double charged;

    public PayPalPaymentStrategy(String email) {
        this.email = email;
    }

    @Override
    public boolean pay(double amount) {
        if (amount <= 0 || !isValidEmail(email)) {
            return false;
        }
        charged += amount;
        return true;
    }

    public double getCharged() {
        return charged;
    }

    private static boolean isValidEmail(String email) {
        return email != null && email.matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$");
    }
}
