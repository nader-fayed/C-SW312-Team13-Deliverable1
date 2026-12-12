package gtf.view;

import gtf.controller.HandleEnergyBudgetHandler;
import gtf.domain.EnergyBudget;
import gtf.domain.Batch;

import java.io.*;
import java.util.*;

/**
 * @author Nader Fayed
 */
public class EnergyBudgetRequestWindow {

    /**
     * Default constructor
     */
    public EnergyBudgetRequestWindow() {
    }


    /**
     * 
     */
    public HandleEnergyBudgetHandler handler;


    /**
     * @param budget 
     * @param batchesToSlow
     */
    public void showBudgetRequest(EnergyBudget budget, List<Batch> batchesToSlow) {
        // TODO implement here
    }

    /**
     * @param extraKWh
     */
    public void approveExtraEnergy(double extraKWh) {
        // TODO implement here
    }

    /**
     * 
     */
    public void slowBatches() {
        // TODO implement here
    }

}