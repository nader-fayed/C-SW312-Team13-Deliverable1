package gtf.view;

import gtf.domain.StandingOrder;

import javax.swing.*;
import gtf.domain.Delivery;
import gtf.domain.Shelf;
import java.io.*;
import java.util.*;

/**
 * @author Nader Fayed
 */
public class OrderConfirmationWindow extends JFrame {

    /**
     * Default constructor
     */
    public OrderConfirmationWindow() {
        super("Order confirmation");
    }


    /**
     * @param order
     */
    public void showConfirmation(StandingOrder order) {
        StringBuilder dates = new StringBuilder();
        for (Delivery d : order.getDeliveries()) dates.append(dates.length() == 0 ? "" : ", ").append(d.getDeliveryDate());
        StringBuilder shelves = new StringBuilder();
        for (Shelf s : order.shelves) shelves.append(shelves.length() == 0 ? "" : ", ").append(s.getShelfCode());
        JPanel body = Ui.message("Standing order " + order.getOrderNo() + " created",
                order.getWeeklyQuantity() + " trays of " + order.crop.getCropName() + " every " + order.getDeliveryDay() + " for "
                + order.getCustomer().getName() + ". First deliveries: " + dates + ". Reserved shelves: " + shelves + ".");
        JButton done = Ui.primary("Done");
        done.addActionListener(e -> dispose());
        Ui.show(this, body, done);
    }

}