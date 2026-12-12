package gtf.dataaccess;

import gtf.domain.Crop;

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
public class CropDA {

    /**
     * Default constructor
     */
    public CropDA() {
    }

    /**
     * @param cropName 
     * @return
     */
    public Crop findByName(String cropName) {
        String sql = "SELECT CropName, CycleDays, PackTargetG, PackToleranceG, WeeklyShiftCapMin, TraysPerShelf FROM Crop WHERE CropName = ?";
        try (PreparedStatement st = DBConnection.getConnection().prepareStatement(sql)) {
            st.setString(1, cropName);
            try (ResultSet rs = st.executeQuery()) {
                if (!rs.next()) return null;
                Crop crop = new Crop();
                crop.setCropName(rs.getString(1));
                crop.setCycleDays(rs.getInt(2));
                crop.setPackTargetG(rs.getInt(3));
                crop.setPackToleranceG(rs.getInt(4));
                crop.setWeeklyShiftCapMin(rs.getInt(5));
                crop.setTraysPerShelf(rs.getInt(6));
                return crop;
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Database error: " + e.getMessage(), e);
        }
    }

    /**
     * @return
     */
    public List<Crop> findAll() {
        // TODO implement here
        return null;
    }

    /**
     * @param crop
     */
    public void insert(Crop crop) {
        // TODO implement here
    }

    /**
     * @param crop
     */
    public void update(Crop crop) {
        // TODO implement here
    }

}