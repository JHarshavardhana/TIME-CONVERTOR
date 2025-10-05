package com.training.DataFlair;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;
import java.util.TimeZone;
import java.util.Timer;
import java.util.TimerTask;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class TimeConverter extends JFrame implements ActionListener {

    private static final long serialVersionUID = 1L; // ✅ serialVersionUID added

    // Declaring the required variables
    private JComboBox<String> citySelector;
    private Map<String, String> cityTimeLabels;
    private JTable timeTable;
    private DefaultTableModel tableModel;
    private Timer timer;
    private DateTimeFormatter timeFormat;
    private DateTimeFormatter dateFormat;

    // Constructor
    public TimeConverter() {
        setTitle("Time Converter by DataFlair");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setLayout(new BorderLayout());
        setLocationRelativeTo(null);

        JPanel topPanel = new JPanel(new FlowLayout());

        // ✅ Fixed raw type warning
        citySelector = new JComboBox<>(TimeZone.getAvailableIDs());

        JButton addButton = new JButton("Add City");
        addButton.addActionListener(this);
        topPanel.add(citySelector);
        topPanel.add(addButton);
        getContentPane().add(topPanel, BorderLayout.NORTH);

        tableModel = new DefaultTableModel();
        tableModel.addColumn("City");
        tableModel.addColumn("Time");
        tableModel.addColumn("Date");

        timeTable = new JTable(tableModel);
        timeTable.setShowVerticalLines(false);
        timeTable.setEnabled(false);

        JScrollPane scrollPane = new JScrollPane(timeTable);
        getContentPane().add(scrollPane, BorderLayout.CENTER);

        cityTimeLabels = new HashMap<>();
        timeFormat = DateTimeFormatter.ofPattern("hh:mm:ss a");
        dateFormat = DateTimeFormatter.ofPattern("EEE MMM d");

        timer = new Timer();
        timer.schedule(new TimerTask() {
            public void run() {
                for (int i = 0; i < tableModel.getRowCount(); i++) {
                    String city = (String) tableModel.getValueAt(i, 0);
                    LocalDateTime currentTime = LocalDateTime.now(ZoneId.of(city));
                    tableModel.setValueAt(currentTime.format(timeFormat), i, 1);
                    tableModel.setValueAt(currentTime.format(dateFormat), i, 2);
                }
            }
        }, 0, 1000);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String selectedCity = (String) citySelector.getSelectedItem();

        if (!cityTimeLabels.containsKey(selectedCity)) {
            LocalDateTime currentTime = LocalDateTime.now(ZoneId.of(selectedCity));
            cityTimeLabels.put(selectedCity, currentTime.format(timeFormat));
            tableModel.addRow(new Object[] {
                selectedCity,
                currentTime.format(timeFormat),
                currentTime.format(dateFormat)
            });
        }
    }

    public static void main(String[] args) {
        TimeConverter converter = new TimeConverter();
        converter.setVisible(true);
    }
}
