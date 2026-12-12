package gtf.dataaccess;

import gtf.domain.Batch;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.sql.Timestamp;
import gtf.domain.HarvestedTray;
import gtf.domain.Package;
import gtf.domain.RecipeVersion;
import gtf.domain.Shelf;
import java.io.*;
import java.util.*;

/**
 * @author Nader Fayed
 */
public class BatchDA {

    /**
     * Default constructor
     */
    public BatchDA() {
    }

    /**
     * @param code 
     * @return
     */
    public Batch findByCode(String code) {
        Connection c = DBConnection.getConnection();
        try (PreparedStatement st = c.prepareStatement(
                "SELECT BatchCode, PlantingDate, ExpectedHarvestDate, CurrentStageNo, Status, VersionNo FROM Batch WHERE BatchCode = ?")) {
            st.setString(1, code);
            Batch aBatch = new Batch();
            int versionNo;
            try (ResultSet rs = st.executeQuery()) {
                if (!rs.next()) return null;
                aBatch.setBatchCode(rs.getString(1));
                aBatch.setPlantingDate(rs.getDate(2).toLocalDate());
                aBatch.setExpectedHarvestDate(rs.getDate(3).toLocalDate());
                aBatch.setCurrentStageNo(rs.getInt(4));
                aBatch.setStatus(rs.getString(5));
                versionNo = rs.getInt(6);
            }
            try (PreparedStatement v = c.prepareStatement("SELECT VersionNo, SavedAt, MaxAutoShiftMin, Status FROM RecipeVersion WHERE VersionNo = ?")) {
                v.setInt(1, versionNo);
                try (ResultSet rs = v.executeQuery()) {
                    if (rs.next()) {
                        RecipeVersion rv = new RecipeVersion();
                        rv.setVersionNo(rs.getInt(1));
                        rv.setSavedAt(rs.getTimestamp(2).toLocalDateTime());
                        rv.setMaxAutoShiftMin(rs.getInt(3));
                        rv.setStatus(rs.getString(4));
                        aBatch.recipeVersion = rv;
                    }
                }
            }
            aBatch.shelves = new ArrayList<>();
            try (PreparedStatement s = c.prepareStatement("SELECT ShelfCode, Status FROM Shelf WHERE BatchCode = ? ORDER BY ShelfCode")) {
                s.setString(1, code);
                try (ResultSet rs = s.executeQuery()) {
                    while (rs.next()) {
                        Shelf sh = new Shelf();
                        sh.setShelfCode(rs.getString(1));
                        sh.setStatus(rs.getString(2));
                        sh.batch = aBatch;
                        aBatch.shelves.add(sh);
                    }
                }
            }
            aBatch.harvestedTrays = new ArrayList<>();
            Map<String, Package> packages = new HashMap<>();
            try (PreparedStatement t = c.prepareStatement(
                    "SELECT TrayCode, HarvestedAt, WeightKg, Grade, Allocation, PackageCode FROM HarvestedTray WHERE BatchCode = ? ORDER BY TrayCode")) {
                t.setString(1, code);
                try (ResultSet rs = t.executeQuery()) {
                    while (rs.next()) {
                        HarvestedTray tray = tray(rs);
                        tray.batch = aBatch;
                        String packageCode = rs.getString(6);
                        if (packageCode != null) {
                            tray.aPackage = packages.computeIfAbsent(packageCode, PackageDA::load);
                            if (tray.aPackage.harvestedTrays == null) tray.aPackage.harvestedTrays = new ArrayList<>();
                            tray.aPackage.harvestedTrays.add(tray);
                        }
                        aBatch.harvestedTrays.add(tray);
                    }
                }
            }
            return aBatch;
        } catch (SQLException e) {
            throw new IllegalStateException("Database error: " + e.getMessage(), e);
        }
    }

    /**
     * @param trayCode 
     * @return
     */
    public Batch findByTrayCode(String trayCode) {
        // TODO implement here
        return null;
    }

    /**
     * @param batch
     */
    public void update(Batch batch) {
        // TODO implement here
    }

    /**
     * @return
     */
    public List<Batch> findSlowable() {
        // TODO implement here
        return null;
    }

    /**
     * @return
     */
    public List<Batch> findIsolated() {
        // TODO implement here
        return null;
    }


    // ---- implementation (not in the design class diagram: constructors, get/set, helpers) ----

    /** One HarvestedTray row (columns 1 to 5: TrayCode, HarvestedAt, WeightKg, Grade, Allocation). */
    static HarvestedTray tray(ResultSet rs) throws SQLException {
        HarvestedTray t = new HarvestedTray();
        t.setTrayCode(rs.getString(1));
        Timestamp at = rs.getTimestamp(2);
        t.setHarvestedAt(at == null ? null : at.toLocalDateTime());
        t.setWeightKg(rs.getDouble(3));
        t.setGrade(rs.getString(4));
        t.setAllocation(rs.getString(5));
        return t;
    }

}
