package gtf.dataaccess;

import gtf.domain.Delivery;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.sql.Date;
import java.sql.Timestamp;
import gtf.domain.Customer;
import gtf.domain.Recipient;
import java.io.*;
import java.util.*;

/**
 * @author Nader Fayed
 */
public class DeliveryDA {

    /**
     * Default constructor
     */
    public DeliveryDA() {
    }

    /**
     * @param deliveries
     */
    public void insert(List<Delivery> deliveries) {
        Connection c = DBConnection.getConnection();
        int next;
        try (PreparedStatement st = c.prepareStatement("SELECT COALESCE(MAX(DeliveryNo), 0) + 1 FROM Delivery");
             ResultSet rs = st.executeQuery()) {
            rs.next();
            next = rs.getInt(1);
        } catch (SQLException e) {
            throw new IllegalStateException("Database error: " + e.getMessage(), e);
        }
        String sql = "INSERT INTO Delivery (DeliveryNo, DeliveryDate, PlannedQty, DeliveredQty, DispatchedAt, ChangeReason, Status, OrderNo, RecipientNo) "
                + "VALUES (?, ?, ?, ?, NULL, NULL, ?, ?, ?)";
        try (PreparedStatement st = c.prepareStatement(sql)) {
            for (Delivery d : deliveries) {
                d.setDeliveryNo(next++);
                st.setInt(1, d.getDeliveryNo());
                st.setDate(2, Date.valueOf(d.getDeliveryDate()));
                st.setInt(3, d.getPlannedQty());
                st.setInt(4, d.getDeliveredQty());
                st.setString(5, d.getStatus());
                st.setInt(6, d.standingOrder.getOrderNo());
                st.setInt(7, d.recipient.getRecipientNo());
                st.executeUpdate();
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Database error: " + e.getMessage(), e);
        }
    }

    /**
     * @param delivery
     */
    public void update(Delivery delivery) {
        // TODO implement here
    }


    // ---- implementation (not in the design class diagram: constructors, get/set, helpers) ----

    /** A delivery with its recipient, used by the trace (PackageDA and BatchDA load packages with their delivery). */
    static Delivery load(int deliveryNo) {
        String sql = "SELECT d.DeliveryNo, d.DeliveryDate, d.PlannedQty, d.DeliveredQty, d.DispatchedAt, d.ChangeReason, d.Status, "
                + "r.RecipientNo, r.Name, r.Phone, r.Email, r.Address, c.CustomerType, c.ReminderChannel FROM Delivery d "
                + "INNER JOIN Recipient r ON d.RecipientNo = r.RecipientNo LEFT JOIN Customer c ON r.RecipientNo = c.RecipientNo "
                + "WHERE d.DeliveryNo = ?";
        try (PreparedStatement st = DBConnection.getConnection().prepareStatement(sql)) {
            st.setInt(1, deliveryNo);
            try (ResultSet rs = st.executeQuery()) {
                if (!rs.next()) return null;
                Delivery d = new Delivery();
                d.setDeliveryNo(rs.getInt(1));
                d.setDeliveryDate(rs.getDate(2).toLocalDate());
                d.setPlannedQty(rs.getInt(3));
                d.setDeliveredQty(rs.getInt(4));
                Timestamp at = rs.getTimestamp(5);
                d.setDispatchedAt(at == null ? null : at.toLocalDateTime());
                d.setChangeReason(rs.getString(6));
                d.setStatus(rs.getString(7));
                Recipient r;
                if (rs.getString(13) != null) {
                    Customer c = new Customer();
                    c.setCustomerType(rs.getString(13));
                    c.setReminderChannel(rs.getString(14));
                    r = c;
                } else {
                    r = new Recipient() { };     // a secondary buyer or food bank: those kinds are outside UC-02 and UC-19
                }
                r.setRecipientNo(rs.getInt(8));
                r.setName(rs.getString(9));
                r.setPhone(rs.getString(10));
                r.setEmail(rs.getString(11));
                r.setAddress(rs.getString(12));
                d.recipient = r;
                return d;
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Database error: " + e.getMessage(), e);
        }
    }

}
