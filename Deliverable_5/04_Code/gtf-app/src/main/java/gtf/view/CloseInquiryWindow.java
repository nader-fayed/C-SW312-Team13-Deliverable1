package gtf.view;

import gtf.controller.CreateStandingOrderHandler;
import gtf.domain.OrderInquiry;

import javax.swing.*;
import java.io.*;
import java.util.*;

/**
 * @author Nader Fayed
 */
public class CloseInquiryWindow extends JFrame {

    /**
     * Default constructor
     */
    public CloseInquiryWindow() {
        super("Close inquiry");
        handler = new CreateStandingOrderHandler();
    }


    /**
     * 
     */
    public CreateStandingOrderHandler handler;

    /**
     * @param inquiry
     */
    public void showCloseInquiry(OrderInquiry inquiry) {
        this.inquiry = inquiry;
        JTextField customer = new JTextField("Chef Tarek Anwar's restaurant");
        JTextField reason = new JTextField("no shelf space");
        JPanel form = Ui.form("Close this inquiry?", "The buyer declined the offers. Inquiry " + inquiry.getInquiryNo()
                + " is saved as declined and appears in the Missed Orders Report.",
                new String[] {"Customer", "Reason"}, new JComponent[] {customer, reason});
        JButton close = Ui.primary("Close inquiry");
        close.addActionListener(e -> closeInquiry(customer.getText().trim(), reason.getText().trim()));
        JButton back = new JButton("Go back");
        back.addActionListener(e -> dispose());
        Ui.show(this, form, close, back);
    }

    /**
     * @param customerName 
     * @param reason
     */
    public void closeInquiry(String customerName, String reason) {
        try {
            OrderInquiry closed = handler.closeInquiry(inquiry, customerName, reason);
            JOptionPane.showMessageDialog(this, "Inquiry " + closed.getInquiryNo() + " saved as declined.");
            dispose();
        } catch (RuntimeException e) {
            Ui.error(this, e);
        }
    }


    // ---- implementation (not in the design class diagram: constructors, get/set, helpers) ----

    private OrderInquiry inquiry;

}
