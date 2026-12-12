package gtf.domain;

import java.io.*;
import java.util.*;

/**
 * @author Nader Fayed
 */
public class Crop {

    /**
     * Default constructor
     */
    public Crop() {
    }

    /**
     * 
     */
    private String cropName;

    /**
     * 
     */
    private int cycleDays;

    /**
     * 
     */
    private int packTargetG;

    /**
     * 
     */
    private int packToleranceG;

    /**
     * 
     */
    private int weeklyShiftCapMin;

    /**
     * 
     */
    private int traysPerShelf;






    /**
     * @param weeklyQty 
     * @return
     */
    public int shelvesNeeded(int weeklyQty) {
        return (int) Math.ceil((double) weeklyQty / traysPerShelf) * cyclesInFlight();
    }

    /**
     * @param freeShelves 
     * @return
     */
    public int maxWeeklyQty(int freeShelves) {
        return freeShelves / cyclesInFlight() * traysPerShelf;
    }

    /**
     * @param weightKg 
     * @return
     */
    public boolean isWithinTolerance(double weightKg) {
        // TODO implement here
        return false;
    }

    /**
     * @return
     */
    public int getWeeklyShiftCapMin() {
        return weeklyShiftCapMin;
    }

    /**
     * @return
     */
    public boolean isValid() {
        return cycleDays > 0 && traysPerShelf > 0 && packToleranceG < packTargetG;
    }


    // ---- implementation (not in the design class diagram: constructors, get/set, helpers) ----

    /** Weekly plantings growing at the same time: an order needs a new set of shelves every week for cycleDays. */
    private int cyclesInFlight() {
        return (cycleDays + 6) / 7;
    }

    public String getCropName() {
        return cropName;
    }

    public void setCropName(String cropName) {
        this.cropName = cropName;
    }

    public int getCycleDays() {
        return cycleDays;
    }

    public void setCycleDays(int cycleDays) {
        this.cycleDays = cycleDays;
    }

    public int getPackTargetG() {
        return packTargetG;
    }

    public void setPackTargetG(int packTargetG) {
        this.packTargetG = packTargetG;
    }

    public int getPackToleranceG() {
        return packToleranceG;
    }

    public void setPackToleranceG(int packToleranceG) {
        this.packToleranceG = packToleranceG;
    }

    public void setWeeklyShiftCapMin(int weeklyShiftCapMin) {
        this.weeklyShiftCapMin = weeklyShiftCapMin;
    }

    public int getTraysPerShelf() {
        return traysPerShelf;
    }

    public void setTraysPerShelf(int traysPerShelf) {
        this.traysPerShelf = traysPerShelf;
    }

}
