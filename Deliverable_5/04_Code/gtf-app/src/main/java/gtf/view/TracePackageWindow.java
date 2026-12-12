package gtf.view;

import gtf.controller.TracePackageHandler;

import javax.swing.*;
import java.awt.Color;
import gtf.domain.Package;
import java.io.*;
import java.util.*;

/**
 * @author Nader Fayed
 */
public class TracePackageWindow extends JFrame {

    /**
     * Default constructor
     */
    public TracePackageWindow() {
        super("Trace package");
        handler = new TracePackageHandler();
        JTextField code = new JTextField("P-0815-031", 24);
        JPanel form = Ui.form("Trace package", "Enter any package, batch or shelf code, for example P-0815-031, L-0815 or R3-S12.",
                new String[] {"Code"}, new JComponent[] {code});
        message.setForeground(new Color(0xB00020));
        form.add(message);
        JButton trace = Ui.primary("Trace");
        trace.addActionListener(e -> trace(code.getText().trim()));
        JButton clear = new JButton("Clear");
        clear.addActionListener(e -> { code.setText(""); message.setText(" "); });
        Ui.show(this, form, trace, clear);
    }

    /**
     * 
     */
    public TracePackageHandler handler;


    /**
     * @param code
     */
    public void trace(String code) {
        try {
            List<Package> packages = handler.trace(code);
            if (packages.isEmpty()) {          // the not-found rule: say so plainly, show nothing partial
                message.setText("No package, batch or shelf has the code " + code + ". Check the label and try again. Nothing partial is shown.");
                return;
            }
            message.setText(" ");
            TraceResultWindow result = new TraceResultWindow();
            result.code = code;
            result.showTrace(packages);
        } catch (RuntimeException e) {
            Ui.error(this, e);
        }
    }


    // ---- implementation (not in the design class diagram: constructors, get/set, helpers) ----

    /** Where the window tells the user that a code is unknown. */
    private final JLabel message = new JLabel(" ");

}
