package ua.edu.ucu.apps.orders.order;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import ua.edu.ucu.apps.orders.delivery.Delivery;
import ua.edu.ucu.apps.orders.payment.Payment;

/**
 * Context for two strategies (payment, delivery) and the subject for observers.
 */
public class Order {
    private static final AtomicLong NEXT_ID = new AtomicLong(1);

    private final long id = NEXT_ID.getAndIncrement();
    private final List<Item> items = new ArrayList<>();
    private final List<OrderObserver> observers = new ArrayList<>();
    private Payment paymentStrategy;
    private Delivery deliveryStrategy;
    private OrderStatus status = OrderStatus.NEW;
    private String trackingNote;

    public long getId() {
        return id;
    }

    public void addItem(Item item) {
        if (item == null) {
            throw new IllegalArgumentException("item must not be null");
        }
        items.add(item);
    }

    public void removeItem(Item item) {
        items.remove(item);
    }

    public List<Item> getItems() {
        return List.copyOf(items);
    }

    public void setPaymentStrategy(Payment payment) {
        this.paymentStrategy = payment;
    }

    public void setDeliveryStrategy(Delivery delivery) {
        this.deliveryStrategy = delivery;
    }

    public double calculateTotalPrice() {
        return items.stream().mapToDouble(Item::price).sum();
    }

    public OrderStatus getStatus() {
        return status;
    }

    public String getTrackingNote() {
        return trackingNote;
    }

    public void subscribe(OrderObserver observer) {
        if (observer != null && !observers.contains(observer)) {
            observers.add(observer);
        }
    }

    public void unsubscribe(OrderObserver observer) {
        observers.remove(observer);
    }

    /** Pays, then delivers, notifying observers of each status. Returns false if the payment is declined. */
    public boolean processOrder() {
        if (paymentStrategy == null || deliveryStrategy == null || items.isEmpty()) {
            throw new IllegalStateException("Order requires items, payment strategy, and delivery strategy");
        }
        if (!paymentStrategy.pay(calculateTotalPrice())) {
            setStatus(OrderStatus.PAYMENT_FAILED);
            return false;
        }
        setStatus(OrderStatus.PAID);
        trackingNote = deliveryStrategy.deliver(getItems());
        setStatus(OrderStatus.SHIPPED);
        return true;
    }

    private void setStatus(OrderStatus newStatus) {
        this.status = newStatus;
        for (OrderObserver observer : List.copyOf(observers)) {
            observer.update(this, newStatus);
        }
    }
}
