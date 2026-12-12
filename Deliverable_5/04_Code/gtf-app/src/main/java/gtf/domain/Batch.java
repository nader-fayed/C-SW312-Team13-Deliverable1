package gtf.domain;

import java.time.LocalDate;

import java.io.*;
import java.util.*;

/**
 * @author Nader Fayed
 */
public class Batch {

    /**
     * Default constructor
     */
    public Batch() {
    }

    /**
     * 
     */
    private String batchCode;

    /**
     * 
     */
    private LocalDate plantingDate;

    /**
     * 
     */
    private LocalDate expectedHarvestDate;

    /**
     * 
     */
    private int currentStageNo;

    /**
     * 
     */
    private String status;







    /**
     * 
     */
    public List<HarvestedTray> harvestedTrays;

    /**
     * 
     */
    public List<LightingSchedule> lightingSchedules;

    /**
     * 
     */
    public List<PestIncident> pestIncidents;

    /**
     * 
     */
    public RecipeVersion recipeVersion;

    /**
     * 
     */
    public List<Shelf> shelves;

    /**
     * @return
     */
    public List<Package> getPackages() {
        Set<Package> packages = new LinkedHashSet<>();
        for (HarvestedTray tray : harvestedTrays) {
            Package p = tray.getPackage();
            if (p != null) packages.add(p);
        }
        return new ArrayList<>(packages);
    }

    /**
     * @return
     */
    public List<Shelf> getShelves() {
        return shelves;
    }

    /**
     * @return
     */
    public RecipeVersion getRecipeVersion() {
        return recipeVersion;
    }

    /**
     * @return
     */
    public boolean isIsolated() {
        // TODO implement here
        return false;
    }

    /**
     * @return
     */
    public Crop getCrop() {
        // TODO implement here
        return null;
    }

    /**
     * @param tray
     */
    public void addTray(HarvestedTray tray) {
        // TODO implement here
    }

    /**
     * @return
     */
    public boolean isFullyHarvested() {
        // TODO implement here
        return false;
    }

    /**
     * 
     */
    public void markHarvested() {
        // TODO implement here
    }

    /**
     * @return
     */
    public LocalDate slowDown() {
        // TODO implement here
        return null;
    }

    /**
     * @return
     */
    public PestIncident getOpenIncident() {
        // TODO implement here
        return null;
    }

    /**
     * @param treatmentUsed
     */
    public void treat(String treatmentUsed) {
        // TODO implement here
    }

    /**
     * 
     */
    public void destroy() {
        // TODO implement here
    }

    /**
     * @return
     */
    public List<StandingOrder> getReservingOrders() {
        // TODO implement here
        return null;
    }

    /**
     * @return
     */
    public int getApprovedMinutesThisWeek() {
        // TODO implement here
        return 0;
    }

    /**
     * @return
     */
    public int getWeeklyShiftCap() {
        // TODO implement here
        return 0;
    }

    /**
     * @param source 
     * @param finding 
     * @return
     */
    public PestIncident isolate(String source, String finding) {
        // TODO implement here
        return null;
    }


    // ---- implementation (not in the design class diagram: constructors, get/set, helpers) ----

    public String getBatchCode() {
        return batchCode;
    }

    public void setBatchCode(String batchCode) {
        this.batchCode = batchCode;
    }

    public LocalDate getPlantingDate() {
        return plantingDate;
    }

    public void setPlantingDate(LocalDate plantingDate) {
        this.plantingDate = plantingDate;
    }

    public LocalDate getExpectedHarvestDate() {
        return expectedHarvestDate;
    }

    public void setExpectedHarvestDate(LocalDate expectedHarvestDate) {
        this.expectedHarvestDate = expectedHarvestDate;
    }

    public int getCurrentStageNo() {
        return currentStageNo;
    }

    public void setCurrentStageNo(int currentStageNo) {
        this.currentStageNo = currentStageNo;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

}
