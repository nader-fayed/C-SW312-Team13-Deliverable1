package gtf.domain;

import java.time.LocalDateTime;

import java.io.*;
import java.util.*;

/**
 * @author Nader Fayed
 */
public class RecipeVersion {

    /**
     * Default constructor
     */
    public RecipeVersion() {
    }

    /**
     * 
     */
    private int versionNo;

    /**
     * 
     */
    private LocalDateTime savedAt;

    /**
     * 
     */
    private int maxAutoShiftMin;

    /**
     * 
     */
    private String status;


    /**
     * 
     */
    public GrowRecipe growRecipe;

    /**
     * @return
     */
    public Crop getCrop() {
        // TODO implement here
        return null;
    }

    /**
     * @return
     */
    public int getWeeklyShiftCap() {
        // TODO implement here
        return 0;
    }


    // ---- implementation (not in the design class diagram: constructors, get/set, helpers) ----

    public int getVersionNo() {
        return versionNo;
    }

    public void setVersionNo(int versionNo) {
        this.versionNo = versionNo;
    }

    public LocalDateTime getSavedAt() {
        return savedAt;
    }

    public void setSavedAt(LocalDateTime savedAt) {
        this.savedAt = savedAt;
    }

    public int getMaxAutoShiftMin() {
        return maxAutoShiftMin;
    }

    public void setMaxAutoShiftMin(int maxAutoShiftMin) {
        this.maxAutoShiftMin = maxAutoShiftMin;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

}
