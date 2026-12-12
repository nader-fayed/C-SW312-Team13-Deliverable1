package gtf.controller;

import gtf.domain.OrderInquiry;
import java.time.LocalDate;
import gtf.domain.StandingOrder;

import gtf.domain.Crop;
import gtf.domain.Customer;
import gtf.domain.Delivery;
import gtf.domain.Shelf;
import gtf.dataaccess.CropDA;
import gtf.dataaccess.CustomerDA;
import gtf.dataaccess.DeliveryDA;
import gtf.dataaccess.OrderInquiryDA;
import gtf.dataaccess.ShelfDA;
import gtf.dataaccess.StandingOrderDA;
import java.io.*;
import java.util.*;

/**
 * @author Nader Fayed
 */
public class CreateStandingOrderHandler {

    /**
     * Default constructor
     */
    public CreateStandingOrderHandler() {
    }






    /**
     * @param cropName 
     * @param weeklyQty 
     * @param deliveryDay 
     * @param startDate 
     * @return
     */
    public OrderInquiry checkCapacity(String cropName, int weeklyQty, String deliveryDay, LocalDate startDate) {
        if (weeklyQty <= 0) throw new IllegalArgumentException("The weekly quantity must be more than zero.");
        Crop aCrop = new CropDA().findByName(cropName);
        if (aCrop == null) throw new IllegalArgumentException("No crop is named " + cropName + ".");
        ShelfDA shelfDA = new ShelfDA();
        List<Shelf> freeAtStart = shelfDA.findFree(startDate);
        OrderInquiry anInquiry = new OrderInquiry(weeklyQty, deliveryDay, startDate);
        if (!anInquiry.evaluate(aCrop, freeAtStart.size())) {        // counter-offers: the first later week that fits, and less from the start
            LocalDate laterDate = null;           // stays null when no week within MAX_WEEKS_AHEAD has room
            for (int week = 1; laterDate == null && week <= MAX_WEEKS_AHEAD; week++) {
                if (shelfDA.findFree(startDate.plusWeeks(week)).size() >= anInquiry.getShelvesNeeded()) laterDate = startDate.plusWeeks(week);
            }
            anInquiry.offerLaterStart(laterDate);
        }
        new OrderInquiryDA().insert(anInquiry);
        return anInquiry;
    }

    /**
     * @param inquiry 
     * @param offer 
     * @param customerName 
     * @param unitPrice 
     * @param reminderChannel 
     * @return
     */
    public StandingOrder createStandingOrder(OrderInquiry inquiry, String offer, String customerName, double unitPrice, String reminderChannel) {
        if (unitPrice <= 0) throw new IllegalArgumentException("The price must be more than zero.");
        CustomerDA customerDA = new CustomerDA();
        Customer aCustomer = customerDA.findByName(customerName);
        if (aCustomer == null) throw new IllegalArgumentException("No customer is named " + customerName + ".");
        aCustomer.setReminderChannel(reminderChannel);
        LocalDate startDate = inquiry.getStartDate(offer);
        ShelfDA shelfDA = new ShelfDA();
        List<Shelf> shelves = shelfDA.findFree(startDate);
        StandingOrder anOrder = new StandingOrder(aCustomer, inquiry, offer, unitPrice);
        anOrder.reserve(shelves);
        for (Shelf aShelf : anOrder.shelves) shelfDA.update(aShelf);
        List<Delivery> deliveries = anOrder.scheduleDeliveries();
        inquiry.accept(offer, aCustomer);
        customerDA.update(aCustomer);
        new StandingOrderDA().insert(anOrder);
        new DeliveryDA().insert(deliveries);
        new OrderInquiryDA().update(inquiry);
        return anOrder;
    }

    /**
     * @param inquiry 
     * @param customerName 
     * @param reason 
     * @return
     */
    public OrderInquiry closeInquiry(OrderInquiry inquiry, String customerName, String reason) {
        Customer aCustomer = new CustomerDA().findByName(customerName);
        if (aCustomer == null) throw new IllegalArgumentException("No customer is named " + customerName + ".");
        inquiry.decline(reason, aCustomer);
        new OrderInquiryDA().update(inquiry);
        return inquiry;
    }


    // ---- implementation (not in the design class diagram: constructors, get/set, helpers) ----

    /** How far ahead the later-start counter-offer looks. */
    public static final int MAX_WEEKS_AHEAD = 52;

}
