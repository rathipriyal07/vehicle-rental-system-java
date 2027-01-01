package com.rental.gui;

import com.rental.model.Bike;
import com.rental.model.Car;
import com.rental.model.Vehicle;
import com.rental.service.VehicleDBService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class MainFrame extends JFrame {

    private VehicleDBService dbService = new VehicleDBService();

    private JTable vehicleTable;
    private DefaultTableModel tableModel;

    private JTextField idField, nameField, rentField;
    private JComboBox<String> typeCombo;

    private JButton rentBtn, returnBtn, deleteBtn, refreshBtn;
    private JLabel statusLabel;

    public MainFrame() {
        setTitle("Vehicle Rental System");
        setSize(900, 620);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        add(createTopPanel(), BorderLayout.NORTH);
        add(createTablePanel(), BorderLayout.CENTER);
        add(createButtonPanel(), BorderLayout.SOUTH);

        loadTableData();
        setVisible(true);
    }

    private JPanel createTopPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        panel.setBackground(new Color(45, 45, 48));
        panel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(70, 130, 180), 1),
                "Add Vehicle",
                0, 0,
                new Font("Arial", Font.BOLD, 13),
                new Color(70, 130, 180)
        ));

        idField   = new JTextField(5);
        nameField = new JTextField(10);
        rentField = new JTextField(7);
        typeCombo = new JComboBox<>(new String[]{"Car", "Bike"});

        // Style input fields
        for (JTextField tf : new JTextField[]{idField, nameField, rentField}) {
            tf.setFont(new Font("Arial", Font.PLAIN, 13));
            tf.setPreferredSize(new Dimension(tf.getPreferredSize().width, 30));
        }
        typeCombo.setFont(new Font("Arial", Font.PLAIN, 13));
        typeCombo.setPreferredSize(new Dimension(80, 30));

        JLabel idLbl   = styledLabel("ID:");
        JLabel nameLbl = styledLabel("Name:");
        JLabel rentLbl = styledLabel("Rent/Day:");
        JLabel typeLbl = styledLabel("Type:");

        panel.add(idLbl);   panel.add(idField);
        panel.add(nameLbl); panel.add(nameField);
        panel.add(rentLbl); panel.add(rentField);
        panel.add(typeLbl); panel.add(typeCombo);

        JButton addBtn = new JButton("+ Add Vehicle");
        addBtn.setFont(new Font("Arial", Font.BOLD, 13));
        addBtn.setBackground(new Color(34, 139, 34));
        addBtn.setForeground(Color.WHITE);
        addBtn.setPreferredSize(new Dimension(130, 32));
        addBtn.setFocusPainted(false);
        addBtn.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        addBtn.addActionListener(e -> addVehicle());
        panel.add(addBtn);

        return panel;
    }

    private JPanel createTablePanel() {
        JPanel panel = new JPanel(new BorderLayout(0, 5));
        panel.setBackground(new Color(45, 45, 48));
        panel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(70, 130, 180), 1),
                "Vehicle List",
                0, 0,
                new Font("Arial", Font.BOLD, 13),
                new Color(70, 130, 180)
        ));

        String[] columns = {"ID", "Name", "Type", "Rent/Day", "Available"};
        tableModel = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };

        vehicleTable = new JTable(tableModel);
        vehicleTable.setRowHeight(28);
        vehicleTable.setFont(new Font("Arial", Font.PLAIN, 13));
        vehicleTable.setForeground(Color.BLACK);
        vehicleTable.setBackground(Color.WHITE);
        vehicleTable.setGridColor(new Color(200, 200, 200));
        vehicleTable.setShowGrid(true);

        // Header styling
        vehicleTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 13));
        vehicleTable.getTableHeader().setBackground(new Color(70, 130, 180));
        vehicleTable.getTableHeader().setForeground(Color.WHITE);
        vehicleTable.getTableHeader().setPreferredSize(new Dimension(0, 32));

        vehicleTable.setSelectionBackground(new Color(173, 216, 230));
        vehicleTable.setSelectionForeground(Color.BLACK);

        // Column widths
        vehicleTable.getColumnModel().getColumn(0).setPreferredWidth(50);
        vehicleTable.getColumnModel().getColumn(1).setPreferredWidth(200);
        vehicleTable.getColumnModel().getColumn(2).setPreferredWidth(100);
        vehicleTable.getColumnModel().getColumn(3).setPreferredWidth(100);
        vehicleTable.getColumnModel().getColumn(4).setPreferredWidth(100);

        panel.add(new JScrollPane(vehicleTable), BorderLayout.CENTER);

        statusLabel = new JLabel("  Ready");
        statusLabel.setFont(new Font("Arial", Font.ITALIC, 12));
        statusLabel.setForeground(new Color(70, 130, 180));
        statusLabel.setPreferredSize(new Dimension(0, 25));
        panel.add(statusLabel, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 15));
        panel.setBackground(new Color(37, 37, 38));
        panel.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(70, 130, 180)));

        // Create buttons with big text and emoji icons
        rentBtn    = createStyledButton("  RENT VEHICLE",   new Color(230, 140, 0));
        returnBtn  = createStyledButton("  RETURN VEHICLE", new Color(70, 130, 180));
        deleteBtn  = createStyledButton("  DELETE VEHICLE", new Color(200, 30, 30));
        refreshBtn = createStyledButton("  REFRESH",        new Color(80, 80, 80));

        rentBtn.addActionListener(e -> rentVehicleInBackground());
        returnBtn.addActionListener(e -> returnVehicleInBackground());
        deleteBtn.addActionListener(e -> deleteVehicle());
        refreshBtn.addActionListener(e -> loadTableData());

        panel.add(rentBtn);
        panel.add(returnBtn);
        panel.add(deleteBtn);
        panel.add(refreshBtn);

        return panel;
    }

    // Helper to create big clear buttons
    private JButton createStyledButton(String text, Color bgColor) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Arial", Font.BOLD, 14));
        btn.setForeground(Color.WHITE);
        btn.setBackground(bgColor);
        btn.setFocusPainted(false);
        btn.setPreferredSize(new Dimension(190, 45));
        btn.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(bgColor.darker(), 1),
                BorderFactory.createEmptyBorder(8, 15, 8, 15)
        ));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Hover effect
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) {
                btn.setBackground(bgColor.brighter());
            }
            public void mouseExited(java.awt.event.MouseEvent e) {
                btn.setBackground(bgColor);
            }
        });

        return btn;
    }

    // Helper to create styled labels
    private JLabel styledLabel(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(new Font("Arial", Font.BOLD, 13));
        lbl.setForeground(Color.WHITE);
        return lbl;
    }

    // ─────────────────────────────────────────
    // MULTITHREADING — Rent in background thread
    // ─────────────────────────────────────────
    private void rentVehicleInBackground() {
        int id = getSelectedId();
        if (id == -1) return;

        setButtonsEnabled(false);
        setStatus("⏳  Renting vehicle, please wait...");

        Runnable rentTask = new Runnable() {
            @Override
            public void run() {
                boolean success = dbService.rentVehicle(id);
                SwingUtilities.invokeLater(new Runnable() {
                    @Override
                    public void run() {
                        if (success) {
                            showMessage(" Vehicle rented successfully!");
                        } else {
                            showError(" Vehicle not available or not found.");
                        }
                        loadTableData();
                        setButtonsEnabled(true);
                        setStatus("  Ready");
                    }
                });
            }
        };

        Thread rentThread = new Thread(rentTask);
        rentThread.setName("RentThread");
        rentThread.start();
    }

    // ───────────────────────────────────────────
    // MULTITHREADING — Return in background thread
    // ───────────────────────────────────────────
    private void returnVehicleInBackground() {
        int id = getSelectedId();
        if (id == -1) return;

        setButtonsEnabled(false);
        setStatus("⏳  Returning vehicle, please wait...");

        Runnable returnTask = new Runnable() {
            @Override
            public void run() {
                boolean success = dbService.returnVehicle(id);
                SwingUtilities.invokeLater(new Runnable() {
                    @Override
                    public void run() {
                        if (success) {
                            showMessage(" Vehicle returned successfully!");
                        } else {
                            showError(" Vehicle was not rented or not found.");
                        }
                        loadTableData();
                        setButtonsEnabled(true);
                        setStatus("  Ready");
                    }
                });
            }
        };

        Thread returnThread = new Thread(returnTask);
        returnThread.setName("ReturnThread");
        returnThread.start();
    }

    private void setButtonsEnabled(boolean enabled) {
        rentBtn.setEnabled(enabled);
        returnBtn.setEnabled(enabled);
        deleteBtn.setEnabled(enabled);
        refreshBtn.setEnabled(enabled);
    }

    private void setStatus(String message) {
        statusLabel.setText(message);
    }

    private void addVehicle() {
        try {
            int id      = Integer.parseInt(idField.getText().trim());
            String name = nameField.getText().trim();
            double rent = Double.parseDouble(rentField.getText().trim());
            String type = (String) typeCombo.getSelectedItem();

            if (name.isEmpty()) { showError("Name cannot be empty."); return; }

            Vehicle v = type.equals("Car") ? new Car(id, name, rent) : new Bike(id, name, rent);

            if (dbService.addVehicle(v)) {
                showMessage("Vehicle added successfully!");
                clearFields();
                loadTableData();
            } else {
                showError("Failed to add vehicle. ID may already exist.");
            }

        } catch (NumberFormatException e) {
            showError("Please enter valid ID and Rent values.");
        }
    }

    private void deleteVehicle() {
        int id = getSelectedId();
        if (id == -1) return;

        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete vehicle ID " + id + "?",
                "Confirm Delete", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            if (dbService.deleteVehicle(id)) {
                showMessage("Vehicle deleted.");
                loadTableData();
            } else {
                showError("Failed to delete vehicle.");
            }
        }
    }

    private void loadTableData() {
        tableModel.setRowCount(0);
        List<Vehicle> list = dbService.getAllVehicles();
        for (Vehicle v : list) {
            tableModel.addRow(new Object[]{
                    v.getId(), v.getName(), v.getType(),
                    v.getRentPerDay(), v.isAvailable() ? " Yes" : " No"
            });
        }
    }

    private int getSelectedId() {
        int row = vehicleTable.getSelectedRow();
        if (row == -1) {
            showError("Please select a vehicle from the table.");
            return -1;
        }
        return (int) tableModel.getValueAt(row, 0);
    }

    private void clearFields() {
        idField.setText("");
        nameField.setText("");
        rentField.setText("");
    }

    private void showMessage(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Success", JOptionPane.INFORMATION_MESSAGE);
    }

    private void showError(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Error", JOptionPane.ERROR_MESSAGE);
    }
}