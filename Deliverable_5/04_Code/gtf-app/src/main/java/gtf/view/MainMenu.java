package gtf.view;

import javax.swing.*;

/**
 * Start screen of the walking skeleton: opens the two implemented use cases. It stands in for the Sales home and
 * Food safety home screens of Deliverable 4 (UI-01, UI-14), which are not part of the design of the 12 use cases.
 * @author Nader Fayed
 */
public class MainMenu {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame f = new JFrame("Green Tower Farms");
            JPanel body = Ui.message("Green Tower Farms", "Choose a task.");
            JButton capacity = Ui.primary("Check shelf capacity and create a standing order (UC-01, UC-02)");
            capacity.addActionListener(e -> new CheckShelfCapacityWindow());
            JButton trace = Ui.primary("Trace a package, batch or shelf (UC-19)");
            trace.addActionListener(e -> new TracePackageWindow());
            f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            Ui.show(f, body, capacity, trace);
        });
    }
}
