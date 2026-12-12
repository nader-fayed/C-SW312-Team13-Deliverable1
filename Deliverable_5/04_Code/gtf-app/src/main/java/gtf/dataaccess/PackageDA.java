package gtf.dataaccess;

import gtf.domain.Package;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.sql.Timestamp;
import gtf.domain.HarvestedTray;
import gtf.domain.Batch;
import java.io.*;
import java.util.*;

/**
 * @author Nader Fayed
 */
public class PackageDA {

    /**
     * Default constructor
     */
    public PackageDA() {
    }

    /**
     * @param code 
     * @return
     */
    public Package findByCode(String code) {
        Package aPackage = load(code);
        if (aPackage == null) return null;
        aPackage.harvestedTrays = new ArrayList<>();
        Map<String, Batch> batches = new HashMap<>();
        String sql = "SELECT TrayCode, HarvestedAt, WeightKg, Grade, Allocation, BatchCode FROM HarvestedTray WHERE PackageCode = ? ORDER BY TrayCode";
        try (PreparedStatement st = DBConnection.getConnection().prepareStatement(sql)) {
            st.setString(1, code);
            try (ResultSet rs = st.executeQuery()) {
                while (rs.next()) {
                    HarvestedTray t = BatchDA.tray(rs);
                    t.aPackage = aPackage;
                    t.batch = batches.computeIfAbsent(rs.getString(6), b -> new BatchDA().findByCode(b));
                    aPackage.harvestedTrays.add(t);
                }
            }
            return aPackage;
        } catch (SQLException e) {
            throw new IllegalStateException("Database error: " + e.getMessage(), e);
        }
    }


    // ---- implementation (not in the design class diagram: constructors, get/set, helpers) ----

    /** The package row with its delivery and recipient, without its trays. */
    static Package load(String code) {
        try (PreparedStatement st = DBConnection.getConnection().prepareStatement(
                "SELECT PackageCode, PackedAt, ColdRoomTempC, DeliveryNo FROM Package WHERE PackageCode = ?")) {
            st.setString(1, code);
            try (ResultSet rs = st.executeQuery()) {
                if (!rs.next()) return null;
                Package p = new Package();
                p.setPackageCode(rs.getString(1));
                Timestamp at = rs.getTimestamp(2);
                p.setPackedAt(at == null ? null : at.toLocalDateTime());
                p.setColdRoomTempC(rs.getDouble(3));
                int deliveryNo = rs.getInt(4);
                if (!rs.wasNull()) p.delivery = DeliveryDA.load(deliveryNo);
                return p;
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Database error: " + e.getMessage(), e);
        }
    }

}
