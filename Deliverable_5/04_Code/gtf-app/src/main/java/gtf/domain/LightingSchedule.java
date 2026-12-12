package gtf.domain;

import java.time.LocalDate;
import java.time.LocalTime;

import java.io.*;
import java.util.*;

/**
 * @author Nader Fayed
 */
public class LightingSchedule {

    /**
     * Default constructor
     */
    public LightingSchedule() {
    }

    /**
     * 
     */
    private int scheduleNo;

    /**
     * 
     */
    private LocalDate scheduleDate;

    /**
     * 
     */
    private LocalTime lightsOn;

    /**
     * 
     */
    private LocalTime lightsOff;

    /**
     * 
     */
    private int shiftMinutes;

    /**
     * 
     */
    private double expectedSavingEGP;

    /**
     * 
     */
    private String approvalStatus;

    /**
     * 
     */
    private String rejectReason;


    /**
     * 
     */
    public Batch batch;

    /**
     * 
     */
    public Employee employee;

    /**
     * @param approver 
     * @return
     */
    public boolean approve(Employee approver) {
        // TODO implement here
        return false;
    }

    /**
     * @param reason
     */
    public void reject(String reason) {
        // TODO implement here
    }

}