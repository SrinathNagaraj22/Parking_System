package Strategy;

import Entities.Ticket;

public class TruckPricingStrategy implements PricingStrategy{
    private static final long RATE_PER_HOUR = 50;
    @Override
    public long calculateFees(Ticket ticket) {
        long durationMillis = ticket.getExitTime() - ticket.getEntryTime();
        long durationHours = Math.max(1, durationMillis / (1000 * 60 * 60));
        return durationHours * RATE_PER_HOUR;
    }
}
