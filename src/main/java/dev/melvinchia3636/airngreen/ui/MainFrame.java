package dev.melvinchia3636.airngreen.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;
import javax.swing.WindowConstants;

/** Main window: four tabs and a shared status line. */
public final class MainFrame extends JFrame {

    private static final String DATA_SOURCES = "Air quality: WAQI  ·  Green spaces: © OpenStreetMap contributors (ODbL)";
    private static final Color MUTED = new Color(0x616161);
    private static final Color RULE = new Color(0xDDDDDD);

    /**
     * Creates the window.
     *
     * @param dashboard air-quality tab
     * @param stations station directory tab
     * @param reports citizen reports tab
     * @param alerts alert settings tab
     * @param status shared status line
     */
    public MainFrame(
        JPanel dashboard,
        JPanel stations,
        JPanel reports,
        JPanel alerts,
        StatusBar status
    ) {
        super("Air & Green | Urban Air Quality Monitor");
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(900, 620));
        setSize(1040, 760);
        setLocationRelativeTo(null);

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Air quality", dashboard);
        tabs.addTab("Stations", stations);
        tabs.addTab("Reports", reports);
        tabs.addTab("Alerts", alerts);

        JPanel footer = new JPanel(new BorderLayout());
        footer.add(status, BorderLayout.NORTH);
        footer.add(sourcesLabel(), BorderLayout.SOUTH);

        add(tabs, BorderLayout.CENTER);
        add(footer, BorderLayout.SOUTH);
    }

    private JLabel sourcesLabel() {
        JLabel sources = new JLabel(DATA_SOURCES);
        sources.setFont(sources.getFont().deriveFont(Font.PLAIN, 10f));
        sources.setForeground(MUTED);
        sources.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, RULE),
                BorderFactory.createEmptyBorder(2, 12, 4, 12)
            )
        );
        sources.setToolTipText(
            "https://waqi.info  ·  https://www.openstreetmap.org/copyright"
        );

        return sources;
    }
}
