package gtf.domain;

import java.io.*;
import java.util.*;

/**
 * @author Nader Fayed
 */
public class Customer extends Recipient {

    /**
     * Default constructor
     */
    public Customer() {
    }

    /**
     * 
     */
    private String customerType;

    /**
     * 
     */
    private String reminderChannel;



    /**
     * 
     */
    public List<StandingOrder> standingOrders;

    /**
     * @param channel
     */
    public void setReminderChannel(String channel) {
        reminderChannel = channel;
    }

    /**
     * @return
     */
    public String getReminderChannel() {
        return reminderChannel;
    }


    // ---- implementation (not in the design class diagram: constructors, get/set, helpers) ----

    public String getCustomerType() {
        return customerType;
    }

    public void setCustomerType(String customerType) {
        this.customerType = customerType;
    }

}
