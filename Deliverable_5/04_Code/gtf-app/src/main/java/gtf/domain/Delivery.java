package gtf.domain;

import java.time.LocalDate;
import java.time.LocalDateTime;

import java.io.*;
import java.util.*;

/**
 * @author Nader Fayed
 */
public class Delivery {

    /**
     * Default constructor
     */
    public Delivery() {
    }

    /**
     * 
     */
    private int deliveryNo;

    /**
     * 
     */
    private LocalDate deliveryDate;

    /**
     * 
     */
    private int plannedQty;

    /**
     * 
     */
    private int deliveredQty;

    /**
     * 
     */
    private LocalDateTime dispatchedAt;

    /**
     * 
     */
    private String changeReason;

    /**
     * 
     */
    private String status;



    /**
     * 
     */
    public Recipient recipient;

    /**
     * 
     */
    public StandingOrder standingOrder;


    /**
     * @return
     */
    public Recipient getRecipient() {
        return recipient;
    }

    /**
     * @param changeReason
     */
    public void markChanged(String changeReason) {
        // TODO implement here
    }


    // ---- implementation (not in the design class diagram: constructors, get/set, helpers) ----

    public Delivery(LocalDate deliveryDate, int plannedQty) {
        this.deliveryDate = deliveryDate;
        this.plannedQty = plannedQty;
        this.status = "Planned";
    }

    public int getDeliveryNo() {
        return deliveryNo;
    }

    public void setDeliveryNo(int deliveryNo) {
        this.deliveryNo = deliveryNo;
    }

    public LocalDate getDeliveryDate() {
        return deliveryDate;
    }

    public void setDeliveryDate(LocalDate deliveryDate) {
        this.deliveryDate = deliveryDate;
    }

    public int getPlannedQty() {
        return plannedQty;
    }

    public void setPlannedQty(int plannedQty) {
        this.plannedQty = plannedQty;
    }

    public int getDeliveredQty() {
        return deliveredQty;
    }

    public void setDeliveredQty(int deliveredQty) {
        this.deliveredQty = deliveredQty;
    }

    public LocalDateTime getDispatchedAt() {
        return dispatchedAt;
    }

    public void setDispatchedAt(LocalDateTime dispatchedAt) {
        this.dispatchedAt = dispatchedAt;
    }

    public String getChangeReason() {
        return changeReason;
    }

    public void setChangeReason(String changeReason) {
        this.changeReason = changeReason;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

}
