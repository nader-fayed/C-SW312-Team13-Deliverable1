package gtf.controller;

import gtf.domain.StandingOrder;
import java.time.LocalDate;

import java.io.*;
import java.util.*;

/**
 * @author Nader Fayed
 */
public class NotifyAffectedOrdersHandler {

    /**
     * Default constructor
     */
    public NotifyAffectedOrdersHandler() {
    }






    /**
     * @param batchCode 
     * @return
     */
    public List<StandingOrder> getAffectedOrders(String batchCode) {
        // TODO implement here
        return null;
    }

    /**
     * @param batchCode 
     * @param changeReason 
     * @param fromDate 
     * @return
     */
    public List<StandingOrder> confirmChanges(String batchCode, String changeReason, LocalDate fromDate) {
        // TODO implement here
        return null;
    }

}