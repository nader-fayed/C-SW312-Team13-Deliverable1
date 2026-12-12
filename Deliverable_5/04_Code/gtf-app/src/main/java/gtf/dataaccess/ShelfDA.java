package gtf.dataaccess;

import gtf.domain.Shelf;
import java.time.LocalDate;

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
public class ShelfDA {

    /**
     * Default constructor
     */
    public ShelfDA() {
    }

    /**
     * @param onDate 
     * @return
     */
    public List<Shelf> findFree(LocalDate onDate) {
        // free on a date: Available now, or Occupied by a batch harvested before that date; never a shelf an order reserves
        String sql = "SELECT s.ShelfCode, s.Status FROM Shelf s LEFT JOIN Batch b ON s.BatchCode = b.BatchCode "
                + "WHERE (s.Status = 'Available' OR (s.Status = 'Occupied' AND b.ExpectedHarvestDate < ?)) "
                + "AND s.ShelfCode NOT IN (SELECT ShelfCode FROM StandingOrderShelf) ORDER BY s.ShelfCode";
        List<Shelf> shelves = new ArrayList<>();
        try (PreparedStatement st = DBConnection.getConnection().prepareStatement(sql)) {
            st.setDate(1, Date.valueOf(onDate));
            try (ResultSet rs = st.executeQuery()) {
                while (rs.next()) shelves.add(shelf(rs.getString(1), rs.getString(2)));
            }
            return shelves;
        } catch (SQLException e) {
            throw new IllegalStateException("Database error: " + e.getMessage(), e);
        }
    }

    /**
     * @param shelf
     */
    public void update(Shelf shelf) {
        try (PreparedStatement st = DBConnection.getConnection().prepareStatement("UPDATE Shelf SET Status = ? WHERE ShelfCode = ?")) {
            st.setString(1, shelf.getStatus());
            st.setString(2, shelf.getShelfCode());
            st.executeUpdate();
        } catch (SQLException e) {
            throw new IllegalStateException("Database error: " + e.getMessage(), e);
        }
    }

    /**
     * @param shelfCode 
     * @return
     */
    public Shelf findByCode(String shelfCode) {
        try (PreparedStatement st = DBConnection.getConnection().prepareStatement("SELECT ShelfCode, Status, BatchCode FROM Shelf WHERE ShelfCode = ?")) {
            st.setString(1, shelfCode);
            try (ResultSet rs = st.executeQuery()) {
                if (!rs.next()) return null;
                Shelf aShelf = shelf(rs.getString(1), rs.getString(2));
                String batchCode = rs.getString(3);
                if (batchCode != null) aShelf.batch = new BatchDA().findByCode(batchCode);
                return aShelf;
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Database error: " + e.getMessage(), e);
        }
    }

    /**
     * @param status 
     * @return
     */
    public List<Shelf> findByStatus(String status) {
        // TODO implement here
        return null;
    }


    // ---- implementation (not in the design class diagram: constructors, get/set, helpers) ----

    private static Shelf shelf(String code, String status) {
        Shelf s = new Shelf();
        s.setShelfCode(code);
        s.setStatus(status);
        return s;
    }

}
