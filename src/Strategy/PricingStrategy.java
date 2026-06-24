package Strategy;

import Entities.Ticket;

public interface PricingStrategy {
    long calculateFees(Ticket ticket);
}
