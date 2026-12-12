package gtf.view;

import java.awt.*;
import javax.swing.*;

/**
 * Small Swing helpers shared by the windows: form layout, buttons and error messages. Not a design class: it holds
 * no logic of the use cases.
 * @author Nader Fayed
 */
final class Ui {

    static final String[] DAYS = {"Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"};
    private static final Color GREEN = new Color(0x1F6F43);

    private Ui() {
    }

    /** Heading, one explaining line and labelled fields, labels above the fields as in the D4 screens. */
    static JPanel form(String heading, String line, String[] labels, JComponent[] fields) {
        JPanel p = message(heading, line);
        for (int i = 0; i < labels.length; i++) {
            JLabel l = new JLabel(labels[i]);
            l.setAlignmentX(Component.LEFT_ALIGNMENT);
            fields[i].setAlignmentX(Component.LEFT_ALIGNMENT);
            fields[i].setMaximumSize(new Dimension(420, 30));
            p.add(Box.createVerticalStrut(10));
            p.add(l);
            p.add(fields[i]);
        }
        return p;
    }

    static JPanel message(String heading, String line) {
        JPanel p = new JPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setBorder(BorderFactory.createEmptyBorder(24, 28, 12, 28));
        JLabel h = new JLabel(heading);
        h.setFont(h.getFont().deriveFont(Font.BOLD, 20f));
        JLabel t = new JLabel("<html><div style='width:520px'>" + line + "</div></html>");
        h.setAlignmentX(Component.LEFT_ALIGNMENT);
        t.setAlignmentX(Component.LEFT_ALIGNMENT);
        p.add(h);
        p.add(Box.createVerticalStrut(6));
        p.add(t);
        return p;
    }

    /** A read-only table as tall as its rows, each column as wide as its longest text. */
    static JScrollPane table(javax.swing.table.TableModel rows) {
        JTable t = new JTable(rows) {
            @Override
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };
        int width = 0;
        for (int c = 0; c < t.getColumnCount(); c++) {
            int w = t.getTableHeader().getFontMetrics(t.getTableHeader().getFont()).stringWidth(t.getColumnName(c)) + 24;
            for (int r = 0; r < t.getRowCount(); r++) {
                w = Math.max(w, t.getFontMetrics(t.getFont()).stringWidth(String.valueOf(t.getValueAt(r, c))) + 16);
            }
            t.getColumnModel().getColumn(c).setPreferredWidth(w);
            width += w;
        }
        t.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        t.setPreferredScrollableViewportSize(new Dimension(width, Math.max(1, t.getRowCount()) * t.getRowHeight()));
        JScrollPane pane = new JScrollPane(t);
        pane.setAlignmentX(Component.LEFT_ALIGNMENT);
        return pane;
    }

    static JButton primary(String text) {
        JButton b = new JButton(text);
        b.setBackground(GREEN);
        b.setForeground(Color.WHITE);
        b.setOpaque(true);
        return b;
    }

    static void show(JFrame f, JPanel body, JButton... actions) {
        JPanel bar = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 12));
        for (JButton b : actions) bar.add(b);
        f.getContentPane().removeAll();
        f.getContentPane().add(body, BorderLayout.CENTER);
        f.getContentPane().add(bar, BorderLayout.SOUTH);
        f.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        f.pack();
        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }

    static void error(Component parent, RuntimeException e) {
        JOptionPane.showMessageDialog(parent, e.getMessage(), "Green Tower Farms", JOptionPane.WARNING_MESSAGE);
    }
}
