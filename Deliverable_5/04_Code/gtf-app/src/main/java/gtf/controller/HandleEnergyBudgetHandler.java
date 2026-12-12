package gtf.controller;

import gtf.domain.EnergyBudget;
import java.time.YearMonth;
import gtf.domain.Batch;
import gtf.domain.StandingOrder;

import java.io.*;
import java.util.*;

/**
 * @author Nader Fayed
 */
public class HandleEnergyBudgetHandler {

    /**
     * Default constructor
     */
    public HandleEnergyBudgetHandler() {
    }







    /**
     * @param month 
     * @return
     */
    public EnergyBudget checkThreshold(YearMonth month) {
        // TODO implement here
        return null;
    }

    /**
     * @return
     */
    public List<Batch> getSlowableBatches() {
        // TODO implement here
        return null;
    }

    /**
     * @param extraKWh 
     * @return
     */
    public EnergyBudget approveExtraEnergy(double extraKWh) {
        // TODO implement here
        return null;
    }

    /**
     * @param batchCode
     */
    public void selectBatchToSlow(String batchCode) {
        // TODO implement here
    }

    /**
     * @return
     */
    public List<Batch> confirmSlowDown() {
        // TODO implement here
        return null;
    }

    /**
     * @return
     */
    public List<StandingOrder> getLateOrders() {
        // TODO implement here
        return null;
    }

}