package gtf.domain;

import java.time.LocalDate;

import java.io.*;
import java.util.*;

/**
 * @author Nader Fayed
 */
public class OrderInquiry {

    /**
     * Default constructor
     */
    public OrderInquiry() {
    }

    /**
     * 
     */
    private int inquiryNo;

    /**
     * 
     */
    private LocalDate inquiryDate;

    /**
     * 
     */
    private int requestedQtyPerWeek;

    /**
     * 
     */
    private LocalDate requestedStartDate;

    /**
     * 
     */
    private String outcome;

    /**
     * 
     */
    private String declineReason;

    /**
     * 
     */
    private String requestedDeliveryDay;

    /**
     * 
     */
    private LocalDate laterStartDate;

    /**
     * 
     */
    private int maxQtyFromStart;


    /**
     * 
     */
    public Crop crop;

    /**
     * 
     */
    public Customer customer;


    /**
     * @param crop 
     * @param freeShelves 
     * @return
     */
    public boolean evaluate(Crop crop, int freeShelves) {
        this.crop = crop;
        this.freeAtStart = freeShelves;
        shelvesNeeded = crop.shelvesNeeded(requestedQtyPerWeek);
        boolean fits = shelvesNeeded <= freeShelves;
        outcome = fits ? "Fits" : "Counter-offer";
        return fits;
    }

    /**
     * @param laterDate
     */
    public void offerLaterStart(LocalDate laterDate) {
        laterStartDate = laterDate;
        maxQtyFromStart = crop.maxWeeklyQty(freeAtStart);
    }

    /**
     * @param offer 
     * @return
     */
    public LocalDate getStartDate(String offer) {
        return LATER_START.equals(offer) ? laterStartDate : requestedStartDate;
    }

    /**
     * @param offer 
     * @param customer
     */
    public void accept(String offer, Customer customer) {
        this.customer = customer;
        outcome = "Accepted";
    }

    /**
     * @param reason 
     * @param customer
     */
    public void decline(String reason, Customer customer) {
        this.customer = customer;
        outcome = "Declined";
        declineReason = reason;
    }


    // ---- implementation (not in the design class diagram: constructors, get/set, helpers) ----

    /** The three answers the Sales Officer can take back to the buyer (D4 screens UI-03 and UI-04). */
    public static final String AS_ASKED = "As asked";
    public static final String LATER_START = "Start later";
    public static final String LESS_FROM_START = "Start on time with less";

    /** Free shelves at the requested start and shelves the request needs, kept from evaluate() (not stored in the database). */
    private int freeAtStart;
    private int shelvesNeeded;

    public int getShelvesNeeded() {
        return shelvesNeeded;
    }

    public OrderInquiry(int weeklyQty, String deliveryDay, LocalDate startDate) {
        this.requestedQtyPerWeek = weeklyQty;
        this.requestedDeliveryDay = deliveryDay;
        this.requestedStartDate = startDate;
        this.inquiryDate = LocalDate.now();
        this.outcome = "Open";
    }

    /** Weekly quantity of the order an offer leads to. */
    public int quantityFor(String offer) {
        return LESS_FROM_START.equals(offer) ? maxQtyFromStart : requestedQtyPerWeek;
    }

    public int getInquiryNo() {
        return inquiryNo;
    }

    public void setInquiryNo(int inquiryNo) {
        this.inquiryNo = inquiryNo;
    }

    public LocalDate getInquiryDate() {
        return inquiryDate;
    }

    public void setInquiryDate(LocalDate inquiryDate) {
        this.inquiryDate = inquiryDate;
    }

    public int getRequestedQtyPerWeek() {
        return requestedQtyPerWeek;
    }

    public void setRequestedQtyPerWeek(int requestedQtyPerWeek) {
        this.requestedQtyPerWeek = requestedQtyPerWeek;
    }

    public LocalDate getRequestedStartDate() {
        return requestedStartDate;
    }

    public void setRequestedStartDate(LocalDate requestedStartDate) {
        this.requestedStartDate = requestedStartDate;
    }

    public String getOutcome() {
        return outcome;
    }

    public void setOutcome(String outcome) {
        this.outcome = outcome;
    }

    public String getDeclineReason() {
        return declineReason;
    }

    public void setDeclineReason(String declineReason) {
        this.declineReason = declineReason;
    }

    public String getRequestedDeliveryDay() {
        return requestedDeliveryDay;
    }

    public void setRequestedDeliveryDay(String requestedDeliveryDay) {
        this.requestedDeliveryDay = requestedDeliveryDay;
    }

    public LocalDate getLaterStartDate() {
        return laterStartDate;
    }

    public void setLaterStartDate(LocalDate laterStartDate) {
        this.laterStartDate = laterStartDate;
    }

    public int getMaxQtyFromStart() {
        return maxQtyFromStart;
    }

    public void setMaxQtyFromStart(int maxQtyFromStart) {
        this.maxQtyFromStart = maxQtyFromStart;
    }

}
