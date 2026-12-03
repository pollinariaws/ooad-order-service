package ua.edu.ucu.apps.orders.delivery;

import java.util.List;
import ua.edu.ucu.apps.orders.order.Item;

/** Returns a tracking note starting with "DHL". */
public class DhlDeliveryStrategy implements Delivery {
    @Override
    public String deliver(List<Item> items) {
        return "DHL: delivering " + items.size() + " item(s)";
    }
}
