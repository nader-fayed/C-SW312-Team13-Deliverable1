package gtf.domain;

import java.io.*;
import java.util.*;

/**
 * @author Nader Fayed
 */
public class Shelf {

    /**
     * Default constructor
     */
    public Shelf() {
    }

    /**
     * 
     */
    private String shelfCode;

    /**
     * 
     */
    private String status;




    /**
     * 
     */
    public List<StandingOrder> standingOrders;

    /**
     * 
     */
    public Batch batch;

    /**
     * 
     */
    public void reserve() {
        if ("Available".equals(status)) status = "Reserved";
    }

    /**
     * @return
     */
    public Batch getBatch() {
        return batch;
    }

    /**
     * 
     */
    public void setForSanitizing() {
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
     * 
     */
    public void isolate() {
        // TODO implement here
    }

    /**
     * 
     */
    public void markSanitized() {
        // TODO implement here
    }


    // ---- implementation (not in the design class diagram: constructors, get/set, helpers) ----

    public String getShelfCode() {
        return shelfCode;
    }

    public void setShelfCode(String shelfCode) {
        this.shelfCode = shelfCode;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

}
