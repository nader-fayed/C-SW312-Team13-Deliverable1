package gtf.view;

import gtf.controller.MaintainCropSettingsHandler;
import gtf.domain.Crop;

import java.io.*;
import java.util.*;

/**
 * @author Nader Fayed
 */
public class MaintainCropSettingsWindow {

    /**
     * Default constructor
     */
    public MaintainCropSettingsWindow() {
    }

    /**
     * 
     */
    public MaintainCropSettingsHandler handler;

    /**
     * @param crops
     */
    public void showCrops(List<Crop> crops) {
        // TODO implement here
    }

    /**
     * @param cropName 
     * @param cycleDays 
     * @param packTargetG 
     * @param packToleranceG 
     * @param weeklyShiftCapMin 
     * @param traysPerShelf
     */
    public void addCrop(String cropName, int cycleDays, int packTargetG, int packToleranceG, int weeklyShiftCapMin, int traysPerShelf) {
        // TODO implement here
    }

    /**
     * @param crop
     */
    public void updateCrop(Crop crop) {
        // TODO implement here
    }

}