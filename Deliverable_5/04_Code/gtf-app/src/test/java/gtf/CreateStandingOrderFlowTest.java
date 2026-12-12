package gtf;

import static org.junit.jupiter.api.Assertions.*;

import gtf.controller.CreateStandingOrderHandler;
import gtf.dataaccess.DBConnection;
import gtf.domain.OrderInquiry;
import gtf.domain.StandingOrder;
import java.io.File;
import java.sql.ResultSet;
import java.sql.Statement;
import java.time.LocalDate;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * UC-01 and UC-02 end to end against SQL Server: the demo data is reloaded before each test, then each path is checked by
 * counting rows. Room 3 has 26 shelves Available and 10 Occupied until 25 December 2026.
 * @author Nader Fayed
 */
class CreateStandingOrderFlowTest {

    private final CreateStandingOrderHandler handler = new CreateStandingOrderHandler();

    @BeforeEach
    void reloadDemoData() throws Exception {
        Process p = new ProcessBuilder("cmd.exe", "/c", "setup_db.bat").directory(new File(".")).inheritIO().start();
        assertEquals(0, p.waitFor(), "setup_db.bat failed");
    }

    private static int count(String sql) throws Exception {
        try (Statement st = DBConnection.getConnection().createStatement(); ResultSet rs = st.executeQuery(sql)) {
            rs.next();
            return rs.getInt(1);
        }
    }

    @Test
    void orderThatFitsIsCreatedWithShelvesAndDeliveries() throws Exception {
        int orders = count("SELECT COUNT(*) FROM StandingOrder");
        OrderInquiry q = handler.checkCapacity("Lettuce", 48, "Tuesday", LocalDate.of(2027, 1, 5));
        assertEquals("Fits", q.getOutcome());
        StandingOrder o = handler.createStandingOrder(q, OrderInquiry.AS_ASKED, "Nile Fresh Market", 30.0, "Email");
        assertEquals(orders + 1, count("SELECT COUNT(*) FROM StandingOrder"));
        assertEquals(10, count("SELECT COUNT(*) FROM StandingOrderShelf WHERE OrderNo = " + o.getOrderNo()));
        assertEquals(StandingOrder.WEEKS_SCHEDULED, count("SELECT COUNT(*) FROM Delivery WHERE OrderNo = " + o.getOrderNo()));
        assertEquals(1, count("SELECT COUNT(*) FROM OrderInquiry WHERE Outcome = 'Accepted' AND InquiryNo = " + q.getInquiryNo()));
        assertEquals(1, count("SELECT COUNT(*) FROM Customer WHERE ReminderChannel = 'Email' AND RecipientNo = 1"));
    }

    @Test
    void shortOrderGetsCounterOffersAndCanBeClosed() throws Exception {
        OrderInquiry q = handler.checkCapacity("Lettuce", 150, "Tuesday", LocalDate.of(2026, 12, 15));
        assertEquals("Counter-offer", q.getOutcome());
        assertTrue(q.getLaterStartDate().isAfter(LocalDate.of(2026, 12, 25)));    // after the 10 occupied shelves free up
        assertTrue(q.getMaxQtyFromStart() > 0 && q.getMaxQtyFromStart() < 150);
        handler.closeInquiry(q, "Chef Tarek Anwar's restaurant", "no shelf space");
        assertEquals(1, count("SELECT COUNT(*) FROM OrderInquiry WHERE Outcome = 'Declined' AND DeclineReason = 'no shelf space' "
                + "AND RecipientNo = 2 AND InquiryNo = " + q.getInquiryNo()));
    }

    @Test
    void occupiedShelvesKeepTheirBatchWhenReserved() throws Exception {
        // 120 trays a week = 5 shelves x 5 weeks = 25 shelves; from January the 10 Occupied shelves (harvest 25 Dec) count as free
        OrderInquiry q = handler.checkCapacity("Lettuce", 120, "Tuesday", LocalDate.of(2027, 1, 5));
        StandingOrder o = handler.createStandingOrder(q, OrderInquiry.AS_ASKED, "Nile Fresh Market", 30.0, "SMS");
        assertEquals(25, count("SELECT COUNT(*) FROM StandingOrderShelf WHERE OrderNo = " + o.getOrderNo()));
        assertTrue(count("SELECT COUNT(*) FROM StandingOrderShelf l INNER JOIN Shelf s ON l.ShelfCode = s.ShelfCode "
                + "WHERE s.Status = 'Occupied' AND l.OrderNo = " + o.getOrderNo()) > 0);
        assertEquals(10, count("SELECT COUNT(*) FROM Shelf WHERE Status = 'Occupied' AND BatchCode = 'L-1120'"));
    }

    @Test
    void unknownCropIsRefused() {
        assertThrows(IllegalArgumentException.class, () -> handler.checkCapacity("Mango", 10, "Monday", LocalDate.of(2027, 1, 4)));
    }
}
