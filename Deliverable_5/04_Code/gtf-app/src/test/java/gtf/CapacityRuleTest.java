package gtf;

import static org.junit.jupiter.api.Assertions.*;

import gtf.domain.Crop;
import gtf.domain.OrderInquiry;
import java.time.LocalDate;
import org.junit.jupiter.api.Test;

/**
 * The shelf capacity rule of UC-01 (domain layer only, no database).
 * Lettuce: 24 trays a shelf, 35 days, so five weekly plantings grow at the same time.
 * @author Nader Fayed
 */
class CapacityRuleTest {

    private static Crop lettuce() {
        Crop c = new Crop();
        c.setCropName("Lettuce");
        c.setCycleDays(35);
        c.setTraysPerShelf(24);
        c.setPackTargetG(150);
        c.setPackToleranceG(10);
        return c;
    }

    @Test
    void shelvesNeededCountsEveryGrowingWeek() {
        assertEquals(10, lettuce().shelvesNeeded(48));   // 2 shelves a week x 5 weeks in flight
        assertEquals(15, lettuce().shelvesNeeded(50));   // a part shelf still takes a whole shelf
    }

    @Test
    void mostTraysAWeekFitTheFreeShelves() {
        assertEquals(96, lettuce().maxWeeklyQty(22));    // 22 / 5 = 4 shelves a week x 24 trays
        assertEquals(0, lettuce().maxWeeklyQty(4));
    }

    @Test
    void orderThatFitsNeedsNoCounterOffer() {
        OrderInquiry q = new OrderInquiry(48, "Tuesday", LocalDate.of(2027, 1, 5));
        assertTrue(q.evaluate(lettuce(), 26));
        assertEquals("Fits", q.getOutcome());
        assertEquals(LocalDate.of(2027, 1, 5), q.getStartDate(OrderInquiry.AS_ASKED));
    }

    @Test
    void shortOrderGetsTwoCounterOffers() {
        OrderInquiry q = new OrderInquiry(150, "Tuesday", LocalDate.of(2027, 1, 5));
        assertFalse(q.evaluate(lettuce(), 26));          // needs 7 x 5 = 35 shelves
        q.offerLaterStart(LocalDate.of(2027, 2, 2));
        assertEquals("Counter-offer", q.getOutcome());
        assertEquals(120, q.getMaxQtyFromStart());       // 26 / 5 = 5 shelves a week x 24
        assertEquals(LocalDate.of(2027, 2, 2), q.getStartDate(OrderInquiry.LATER_START));
        assertEquals(120, q.quantityFor(OrderInquiry.LESS_FROM_START));
        assertEquals(150, q.quantityFor(OrderInquiry.LATER_START));
    }
}
