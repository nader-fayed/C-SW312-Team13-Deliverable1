package gtf.dataaccess;

import gtf.domain.StandingOrder;
import gtf.domain.Batch;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.sql.Date;
import gtf.domain.Shelf;
import java.io.*;
import java.util.*;

/**
 * @author Nader Fayed
 */
public class StandingOrderDA {

    /**
     * Default constructor
     */
    public StandingOrderDA() {
    }

    /**
     * @param order
     */
    public void insert(StandingOrder order) {
        Connection c = DBConnection.getConnection();
        try (PreparedStatement next = c.prepareStatement("SELECT COALESCE(MAX(OrderNo), 0) + 1 FROM StandingOrder");
             ResultSet rs = next.executeQuery()) {
            rs.next();
            order.setOrderNo(rs.getInt(1));
        } catch (SQLException e) {
            throw new IllegalStateException("Database error: " + e.getMessage(), e);
        }
        String sql = "INSERT INTO StandingOrder (OrderNo, WeeklyQuantity, DeliveryDay, UnitPrice, StartDate, Status, RecipientNo, CropName, InquiryNo) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement st = c.prepareStatement(sql);
             PreparedStatement link = c.prepareStatement("INSERT INTO StandingOrderShelf (OrderNo, ShelfCode) VALUES (?, ?)")) {
            st.setInt(1, order.getOrderNo());
            st.setInt(2, order.getWeeklyQuantity());
            st.setString(3, order.getDeliveryDay());
            st.setDouble(4, order.getUnitPrice());
            st.setDate(5, Date.valueOf(order.getStartDate()));
            st.setString(6, order.getStatus());
            st.setInt(7, order.customer.getRecipientNo());
            st.setString(8, order.crop.getCropName());
            if (order.orderInquiry == null) st.setNull(9, Types.INTEGER); else st.setInt(9, order.orderInquiry.getInquiryNo());
            st.executeUpdate();
            for (Shelf s : order.shelves) {          // the shelves the order reserves (StandingOrder 0..* reserves Shelf 0..*)
                link.setInt(1, order.getOrderNo());
                link.setString(2, s.getShelfCode());
                link.executeUpdate();
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Database error: " + e.getMessage(), e);
        }
    }

    /**
     * @param batches 
     * @return
     */
    public List<StandingOrder> findLateOrders(List<Batch> batches) {
        // TODO implement here
        return null;
    }

}