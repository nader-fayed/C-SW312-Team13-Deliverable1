package gtf.view;

import gtf.controller.CreateStandingOrderHandler;
import gtf.domain.OrderInquiry;

import javax.swing.*;
import gtf.domain.StandingOrder;
import java.io.*;
import java.util.*;

/**
 * @author Nader Fayed
 */
public class CreateStandingOrderWindow extends JFrame {

    /**
     * Default constructor
     */
    public CreateStandingOrderWindow() {
        super("Create standing order");
        handler = new CreateStandingOrderHandler();
    }


    /**
     * 
     */
    public CreateStandingOrderHandler handler;


    /**
     * @param inquiry 
     * @param offer
     */
    public void showOrderForm(OrderInquiry inquiry, String offer) {
        this.inquiry = inquiry;
        this.offer = offer;
        JTextField customer = new JTextField("Chef Tarek Anwar's restaurant");
        JTextField price = new JTextField("18.50");
        JComboBox<String> channel = new JComboBox<>(new String[] {"SMS", "Email"});
        JPanel form = Ui.form("Create standing order", "Offer accepted: " + inquiry.quantityFor(offer) + " trays of "
                + inquiry.crop.getCropName() + " every " + inquiry.getRequestedDeliveryDay() + " from " + inquiry.getStartDate(offer) + ".",
                new String[] {"Customer", "Price per tray (EGP)", "Reminder channel"}, new JComponent[] {customer, price, channel});
        JButton create = Ui.primary("Create standing order");
        create.addActionListener(e -> {
            try {
                createStandingOrder(customer.getText().trim(), Double.parseDouble(price.getText().trim()), (String) channel.getSelectedItem());
            } catch (NumberFormatException ex) {
                Ui.error(this, new IllegalArgumentException("Write the price as a number, for example 30.00."));
            }
        });
        JButton back = new JButton("Cancel");
        back.addActionListener(e -> dispose());
        Ui.show(this, form, create, back);
    }

    /**
     * @param customerName 
     * @param unitPrice 
     * @param reminderChannel
     */
    public void createStandingOrder(String customerName, double unitPrice, String reminderChannel) {
        try {
            StandingOrder order = handler.createStandingOrder(inquiry, offer, customerName, unitPrice, reminderChannel);
            new OrderConfirmationWindow().showConfirmation(order);
            dispose();
        } catch (RuntimeException e) {
            Ui.error(this, e);
        }
    }


    // ---- implementation (not in the design class diagram: constructors, get/set, helpers) ----

    private OrderInquiry inquiry;
    private String offer;

}
