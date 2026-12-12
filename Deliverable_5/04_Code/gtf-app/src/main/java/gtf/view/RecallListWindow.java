package gtf.view;

import gtf.domain.Delivery;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.io.*;
import java.util.*;

/**
 * @author Nader Fayed
 */
public class RecallListWindow extends JFrame {

    /**
     * Default constructor
     */
    public RecallListWindow() {
        super("Recall list");
    }


    /**
     * @param deliveries
     */
    public void showRecallList(List<Delivery> deliveries) {
        DefaultTableModel rows = new DefaultTableModel(new String[] {"Recipient", "Contact", "Delivery", "Quantity", "Delivered"}, 0);
        for (Delivery d : deliveries) {
            rows.addRow(new Object[] {d.getRecipient().getName(), d.getRecipient().getPhone() + "  " + d.getRecipient().getEmail(),
                    d.getDeliveryNo(), d.getDeliveredQty() + " trays", d.getDeliveryDate()});
        }
        JPanel body = Ui.message(code, "Recall list: contact all " + deliveries.size() + " recipient(s) within 2 hours (GTF FS 02, rule 1.2).");
        body.add(Ui.table(rows));
        JButton print = Ui.primary("Print recall list");
        JTable table = (JTable) ((JScrollPane) body.getComponent(body.getComponentCount() - 1)).getViewport().getView();
        print.addActionListener(e -> {
            try { table.print(); } catch (java.awt.print.PrinterException ex) { Ui.error(this, new IllegalStateException(ex.getMessage())); }
        });
        JButton back = new JButton("Back to trace result");
        back.addActionListener(e -> dispose());
        Ui.show(this, body, print, back);
    }


    // ---- implementation (not in the design class diagram: constructors, get/set, helpers) ----

    /** The code the recall list was built from. */
    String code;

}
