package gtf.domain;

import java.time.LocalDate;

import java.io.*;
import java.util.*;

/**
 * @author Nader Fayed
 */
public class GrowRecipe {

    /**
     * Default constructor
     */
    public GrowRecipe() {
    }

    /**
     * 
     */
    private String recipeName;

    /**
     * 
     */
    private LocalDate createdDate;


    /**
     * 
     */
    public Crop crop;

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

}