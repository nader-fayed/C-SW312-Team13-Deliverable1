package gtf.domain;

import java.time.YearMonth;
import java.time.LocalDateTime;

import java.io.*;
import java.util.*;

/**
 * @author Nader Fayed
 */
public class EnergyBudget {

    /**
     * Default constructor
     */
    public EnergyBudget() {
    }

    /**
     * 
     */
    private YearMonth month;

    /**
     * 
     */
    private double budgetKWh;

    /**
     * 
     */
    private double extraApprovedKWh;

    /**
     * 
     */
    private LocalDateTime thresholdReachedAt;

    /**
     * 
     */
    private String decision;



    /**
     * 
     */
    public List<EnergyUse> energyUses;

    /**
     * @return
     */
    public boolean isThresholdReached() {
        // TODO implement here
        return false;
    }

    /**
     * @return
     */
    public double forecastKWh() {
        // TODO implement here
        return 0.0d;
    }

    /**
     * @param extraKWh
     */
    public void approveExtra(double extraKWh) {
        // TODO implement here
    }

    /**
     * @param decision
     */
    public void recordDecision(String decision) {
        // TODO implement here
    }

    /**
     * @return
     */
    public boolean isValid() {
        // TODO implement here
        return false;
    }

}