package gtf.dataaccess;

import gtf.domain.Customer;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.io.*;
import java.util.*;

/**
 * @author Nader Fayed
 */
public class CustomerDA {

    /**
     * Default constructor
     */
    public CustomerDA() {
    }

    /**
     * @param name 
     * @return
     */
    public Customer findByName(String name) {
        String sql = "SELECT r.RecipientNo, r.Name, r.Phone, r.Email, r.Address, c.CustomerType, c.ReminderChannel "
                + "FROM Customer c INNER JOIN Recipient r ON c.RecipientNo = r.RecipientNo WHERE r.Name = ?";
        try (PreparedStatement st = DBConnection.getConnection().prepareStatement(sql)) {
            st.setString(1, name);
            try (ResultSet rs = st.executeQuery()) {
                if (!rs.next()) return null;
                Customer c = new Customer();
                c.setRecipientNo(rs.getInt(1));
                c.setName(rs.getString(2));
                c.setPhone(rs.getString(3));
                c.setEmail(rs.getString(4));
                c.setAddress(rs.getString(5));
                c.setCustomerType(rs.getString(6));
                c.setReminderChannel(rs.getString(7));
                return c;
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Database error: " + e.getMessage(), e);
        }
    }

    /**
     * @param customer
     */
    public void update(Customer customer) {
        try (PreparedStatement st = DBConnection.getConnection().prepareStatement("UPDATE Customer SET ReminderChannel = ? WHERE RecipientNo = ?")) {
            st.setString(1, customer.getReminderChannel());
            st.setInt(2, customer.getRecipientNo());
            st.executeUpdate();
        } catch (SQLException e) {
            throw new IllegalStateException("Database error: " + e.getMessage(), e);
        }
    }

}