package gtf.view;

import gtf.domain.OrderInquiry;

import javax.swing.*;
import java.io.*;
import java.util.*;

/**
 * @author Nader Fayed
 */
public class CapacityResultWindow extends JFrame {

    /**
     * Default constructor
     */
    public CapacityResultWindow() {
        super("Capacity result");
    }




    /**
     * @param inquiry
     */
    public void showResult(OrderInquiry inquiry) {
        this.inquiry = inquiry;
        JPanel body;
        JButton accept;
        if ("Fits".equals(inquiry.getOutcome())) {
            body = Ui.message("The order fits", inquiry.getRequestedQtyPerWeek() + " trays of " + inquiry.crop.getCropName() + " every "
                    + inquiry.getRequestedDeliveryDay() + " from " + inquiry.getRequestedStartDate() + ". Shelves to reserve: "
                    + inquiry.getShelvesNeeded() + ".");
            accept = Ui.primary("Buyer accepts");
            accept.addActionListener(e -> acceptOffer(OrderInquiry.AS_ASKED));
        } else {
            boolean canStartLater = inquiry.getLaterStartDate() != null;
            JRadioButton later = new JRadioButton(OrderInquiry.LATER_START + ": " + (canStartLater ? inquiry.getRequestedQtyPerWeek()
                    + " trays every " + inquiry.getRequestedDeliveryDay() + " from " + inquiry.getLaterStartDate() : "no week in the next year has room"), canStartLater);
            later.setEnabled(canStartLater);
            JRadioButton less = new JRadioButton(OrderInquiry.LESS_FROM_START + ": " + inquiry.getMaxQtyFromStart() + " trays every "
                    + inquiry.getRequestedDeliveryDay() + " from " + inquiry.getRequestedStartDate());
            less.setEnabled(inquiry.getMaxQtyFromStart() > 0);
            less.setSelected(!canStartLater && less.isEnabled());
            ButtonGroup g = new ButtonGroup();
            g.add(later);
            g.add(less);
            body = Ui.message("Not enough shelves", "Not enough free shelves for " + inquiry.getRequestedQtyPerWeek() + " trays a week from "
                    + inquiry.getRequestedStartDate() + ". " + (canStartLater && inquiry.getMaxQtyFromStart() > 0 ? "Two offers fit."
                    : canStartLater || inquiry.getMaxQtyFromStart() > 0 ? "One offer fits." : "No offer fits, so the inquiry can only be closed.")
                    + " Inquiry " + inquiry.getInquiryNo() + ".");
            body.add(later);
            body.add(less);
            accept = Ui.primary("Buyer accepts this offer");
            accept.setEnabled(later.isEnabled() || less.isEnabled());
            accept.addActionListener(e -> acceptOffer(later.isSelected() ? OrderInquiry.LATER_START : OrderInquiry.LESS_FROM_START));
        }
        JButton decline = new JButton("Buyer declines");
        decline.addActionListener(e -> declineOffers());
        Ui.show(this, body, accept, decline);
    }

    /**
     * @param offer
     */
    public void acceptOffer(String offer) {
        CreateStandingOrderWindow form = new CreateStandingOrderWindow();
        form.showOrderForm(inquiry, offer);
        dispose();
    }

    /**
     * 
     */
    public void declineOffers() {
        CloseInquiryWindow close = new CloseInquiryWindow();
        close.showCloseInquiry(inquiry);
        dispose();
    }


    // ---- implementation (not in the design class diagram: constructors, get/set, helpers) ----

    /** The inquiry on screen, passed on to the next window. */
    private OrderInquiry inquiry;

}
