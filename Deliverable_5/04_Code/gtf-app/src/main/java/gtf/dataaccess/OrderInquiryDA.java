package gtf.dataaccess;

import gtf.domain.OrderInquiry;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.sql.Date;
import java.io.*;
import java.util.*;

/**
 * @author Nader Fayed
 */
public class OrderInquiryDA {

    /**
     * Default constructor
     */
    public OrderInquiryDA() {
    }

    /**
     * @param inquiry
     */
    public void insert(OrderInquiry inquiry) {
        Connection c = DBConnection.getConnection();
        try (PreparedStatement next = c.prepareStatement("SELECT COALESCE(MAX(InquiryNo), 0) + 1 FROM OrderInquiry");
             ResultSet rs = next.executeQuery()) {
            rs.next();
            inquiry.setInquiryNo(rs.getInt(1));
        } catch (SQLException e) {
            throw new IllegalStateException("Database error: " + e.getMessage(), e);
        }
        String sql = "INSERT INTO OrderInquiry (InquiryNo, InquiryDate, RequestedQtyPerWeek, RequestedStartDate, Outcome, DeclineReason, "
                + "RequestedDeliveryDay, LaterStartDate, MaxQtyFromStart, CropName, RecipientNo) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement st = c.prepareStatement(sql)) {
            st.setInt(1, inquiry.getInquiryNo());
            st.setDate(2, Date.valueOf(inquiry.getInquiryDate()));
            st.setInt(3, inquiry.getRequestedQtyPerWeek());
            st.setDate(4, Date.valueOf(inquiry.getRequestedStartDate()));
            st.setString(5, inquiry.getOutcome());
            st.setString(6, inquiry.getDeclineReason());
            st.setString(7, inquiry.getRequestedDeliveryDay());
            if (inquiry.getLaterStartDate() == null) st.setNull(8, Types.DATE); else st.setDate(8, Date.valueOf(inquiry.getLaterStartDate()));
            if ("Counter-offer".equals(inquiry.getOutcome())) st.setInt(9, inquiry.getMaxQtyFromStart()); else st.setNull(9, Types.INTEGER);
            st.setString(10, inquiry.crop.getCropName());
            if (inquiry.customer == null) st.setNull(11, Types.INTEGER); else st.setInt(11, inquiry.customer.getRecipientNo());
            st.executeUpdate();
        } catch (SQLException e) {
            throw new IllegalStateException("Database error: " + e.getMessage(), e);
        }
    }

    /**
     * @param inquiry
     */
    public void update(OrderInquiry inquiry) {
        String sql = "UPDATE OrderInquiry SET Outcome = ?, DeclineReason = ?, RecipientNo = ? WHERE InquiryNo = ?";
        try (PreparedStatement st = DBConnection.getConnection().prepareStatement(sql)) {
            st.setString(1, inquiry.getOutcome());
            st.setString(2, inquiry.getDeclineReason());
            if (inquiry.customer == null) st.setNull(3, Types.INTEGER); else st.setInt(3, inquiry.customer.getRecipientNo());
            st.setInt(4, inquiry.getInquiryNo());
            st.executeUpdate();
        } catch (SQLException e) {
            throw new IllegalStateException("Database error: " + e.getMessage(), e);
        }
    }

}