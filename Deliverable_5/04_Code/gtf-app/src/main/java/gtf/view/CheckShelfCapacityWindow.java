package gtf.view;

import gtf.controller.CreateStandingOrderHandler;
import java.time.LocalDate;

import javax.swing.*;
import gtf.domain.OrderInquiry;
import java.io.*;
import java.util.*;

/**
 * @author Nader Fayed
 */
public class CheckShelfCapacityWindow extends JFrame {

    /**
     * Default constructor
     */
    public CheckShelfCapacityWindow() {
        super("Check shelf capacity");
        handler = new CreateStandingOrderHandler();
        JComboBox<String> crop = new JComboBox<>(new String[] {"Lettuce", "Basil", "Strawberry"});
        JSpinner qty = new JSpinner(new SpinnerNumberModel(150, 1, 5000, 1));
        JComboBox<String> day = new JComboBox<>(Ui.DAYS);
        day.setSelectedItem("Tuesday");
        JTextField start = new JTextField("2026-12-15");
        JPanel form = Ui.form("Check shelf capacity", "Enter what the buyer asks for. Shelves already reserved are left out.",
                new String[] {"Crop", "Weekly quantity (trays)", "Delivery day", "Start date (yyyy-mm-dd)"},
                new JComponent[] {crop, qty, day, start});
        JButton check = Ui.primary("Check capacity");
        check.addActionListener(e -> {
            try {
                checkCapacity((String) crop.getSelectedItem(), (Integer) qty.getValue(), (String) day.getSelectedItem(),
                        LocalDate.parse(start.getText().trim()));
            } catch (java.time.format.DateTimeParseException ex) {
                Ui.error(this, new IllegalArgumentException("Write the start date as yyyy-mm-dd, for example 2027-01-05."));
            }
        });
        JButton cancel = new JButton("Cancel");
        cancel.addActionListener(e -> dispose());
        Ui.show(this, form, check, cancel);
    }

    /**
     * 
     */
    public CreateStandingOrderHandler handler;


    /**
     * @param cropName 
     * @param weeklyQty 
     * @param deliveryDay 
     * @param startDate
     */
    public void checkCapacity(String cropName, int weeklyQty, String deliveryDay, LocalDate startDate) {
        try {
            OrderInquiry inquiry = handler.checkCapacity(cropName, weeklyQty, deliveryDay, startDate);
            CapacityResultWindow result = new CapacityResultWindow();
            result.showResult(inquiry);
            dispose();
        } catch (RuntimeException e) {
            Ui.error(this, e);
        }
    }

}