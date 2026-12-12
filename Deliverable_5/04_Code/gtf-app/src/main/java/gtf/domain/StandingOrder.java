package gtf.domain;

import java.time.LocalDate;

import java.time.DayOfWeek;
import java.time.temporal.TemporalAdjusters;
import java.io.*;
import java.util.*;

/**
 * @author Nader Fayed
 */
public class StandingOrder {

    /**
     * Default constructor
     */
    public StandingOrder() {
    }

    /**
     * 
     */
    private int orderNo;

    /**
     * 
     */
    private int weeklyQuantity;

    /**
     * 
     */
    private String deliveryDay;

    /**
     * 
     */
    private double unitPrice;

    /**
     * 
     */
    private LocalDate startDate;

    /**
     * 
     */
    private String status;




    /**
     * 
     */
    public List<Shelf> shelves;

    /**
     * 
     */
    public Customer customer;

    /**
     * 
     */
    public Crop crop;

    /**
     * 
     */
    public OrderInquiry orderInquiry;

    /**
     * 
     */
    public List<Delivery> deliveries;

    /**
     * @param shelves
     */
    public void reserve(List<Shelf> shelves) {
        int needed = crop.shelvesNeeded(weeklyQuantity);          // the loop guard of Sequence Diagram 2
        if (shelves.size() < needed) {
            throw new IllegalStateException("Only " + shelves.size() + " shelves are free from " + startDate + "; the order needs " + needed + ".");
        }
        for (Shelf aShelf : shelves.subList(0, needed)) {
            aShelf.reserve();
            this.shelves.add(aShelf);
        }
    }

    /**
     * @return
     */
    public List<Delivery> scheduleDeliveries() {
        LocalDate day = startDate.with(TemporalAdjusters.nextOrSame(DayOfWeek.valueOf(deliveryDay.toUpperCase())));
        for (int week = 0; week < WEEKS_SCHEDULED; week++) {
            Delivery aDelivery = new Delivery(day.plusWeeks(week), weeklyQuantity);
            aDelivery.recipient = customer;
            aDelivery.standingOrder = this;
            deliveries.add(aDelivery);
        }
        return deliveries;
    }

    /**
     * @param changeReason 
     * @param fromDate
     */
    public void markAffected(String changeReason, LocalDate fromDate) {
        // TODO implement here
    }

    /**
     * @return
     */
    public List<Delivery> getDeliveries() {
        return deliveries;
    }

    /**
     * @return
     */
    public Customer getCustomer() {
        return customer;
    }


    // ---- implementation (not in the design class diagram: constructors, get/set, helpers) ----

    /** Deliveries scheduled when the order is made: the first four weeks. */
    public static final int WEEKS_SCHEDULED = 4;

    public StandingOrder(Customer customer, OrderInquiry inquiry, String offer, double unitPrice) {
        this.customer = customer;
        this.orderInquiry = inquiry;
        this.crop = inquiry.crop;
        this.unitPrice = unitPrice;
        this.deliveryDay = inquiry.getRequestedDeliveryDay();
        this.startDate = inquiry.getStartDate(offer);
        this.weeklyQuantity = inquiry.quantityFor(offer);
        this.status = "Active";
        this.shelves = new ArrayList<>();
        this.deliveries = new ArrayList<>();
    }

    public int getOrderNo() {
        return orderNo;
    }

    public void setOrderNo(int orderNo) {
        this.orderNo = orderNo;
    }

    public int getWeeklyQuantity() {
        return weeklyQuantity;
    }

    public void setWeeklyQuantity(int weeklyQuantity) {
        this.weeklyQuantity = weeklyQuantity;
    }

    public String getDeliveryDay() {
        return deliveryDay;
    }

    public void setDeliveryDay(String deliveryDay) {
        this.deliveryDay = deliveryDay;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(double unitPrice) {
        this.unitPrice = unitPrice;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

}
