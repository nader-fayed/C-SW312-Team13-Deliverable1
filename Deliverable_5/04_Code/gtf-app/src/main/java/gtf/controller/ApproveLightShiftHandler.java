package gtf.controller;

import gtf.domain.LightingSchedule;
import gtf.domain.Employee;

import java.io.*;
import java.util.*;

/**
 * @author Nader Fayed
 */
public class ApproveLightShiftHandler {

    /**
     * Default constructor
     */
    public ApproveLightShiftHandler() {
    }



    /**
     * @return
     */
    public List<LightingSchedule> getPendingShifts() {
        // TODO implement here
        return null;
    }

    /**
     * @param scheduleNo 
     * @param approver 
     * @return
     */
    public boolean approveShift(int scheduleNo, Employee approver) {
        // TODO implement here
        return false;
    }

    /**
     * @param scheduleNo 
     * @param reason
     */
    public void rejectShift(int scheduleNo, String reason) {
        // TODO implement here
    }

}