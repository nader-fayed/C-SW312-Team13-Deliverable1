package gtf.view;

import gtf.controller.TracePackageHandler;
import gtf.domain.Package;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import gtf.domain.Delivery;
import gtf.domain.HarvestedTray;
import gtf.domain.Batch;
import gtf.domain.Shelf;
import java.io.*;
import java.util.*;

/**
 * @author Nader Fayed
 */
public class TraceResultWindow extends JFrame {

    /**
     * Default constructor
     */
    public TraceResultWindow() {
        super("Trace result");
        handler = new TracePackageHandler();
    }


    /**
     * 
     */
    public TracePackageHandler handler;


    /**
     * @param packages
     */
    public void showTrace(List<Package> packages) {
        this.packages = packages;
        DefaultTableModel rows = new DefaultTableModel(new String[] {"Package", "Shelf", "Batch", "Recipe version", "Harvested",
                "Tray, weight, grade", "Recipient", "Delivered"}, 0);
        for (Package p : packages) {
            Delivery d = p.getDelivery();
            for (HarvestedTray t : p.getOrigin()) {
                Batch b = t.getBatch();
                StringBuilder shelves = new StringBuilder();
                for (Shelf s : b.getShelves()) shelves.append(shelves.length() == 0 ? "" : ", ").append(s.getShelfCode());
                rows.addRow(new Object[] {p.getPackageCode(), shelves, b.getBatchCode(), b.getRecipeVersion().getVersionNo(),
                        t.getHarvestedAt() == null ? "" : t.getHarvestedAt().toLocalDate(),
                        t.getTrayCode() + ", " + t.getWeightKg() + " kg, grade " + t.getGrade(),
                        d == null ? "Not shipped" : d.getRecipient().getName(), d == null ? "" : d.getDeliveryDate()});
            }
        }
        JPanel body = Ui.message(code, packages.size() + " package(s) traced. Records are read only (GTF FS 02, 3.1).");
        body.add(Ui.table(rows));
        JButton recall = Ui.primary("Build recall list");
        recall.addActionListener(e -> buildRecallList(code));
        JButton again = new JButton("Trace another code");
        again.addActionListener(e -> dispose());
        Ui.show(this, body, recall, again);
    }

    /**
     * @param code
     */
    public void buildRecallList(String code) {
        try {
            List<Delivery> deliveries = handler.buildRecallList(packages);
            RecallListWindow list = new RecallListWindow();
            list.code = code;
            list.showRecallList(deliveries);
        } catch (RuntimeException e) {
            Ui.error(this, e);
        }
    }


    // ---- implementation (not in the design class diagram: constructors, get/set, helpers) ----

    /** The code the user traced and the packages found for it. */
    String code;
    private List<Package> packages;

}
