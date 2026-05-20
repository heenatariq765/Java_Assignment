
import java.awt.*;
import java.awt.event.*;
import java.io.FileWriter;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class LibraryGUI extends JFrame implements ActionListener, MouseListener {

    JLabel lblId, lblTitle, lblAuthor, lblSearch;
    JTextField txtId, txtTitle, txtAuthor, txtSearch;

    JButton btnAdd, btnUpdate, btnDelete, btnClear, btnSearch, btnSave;

    JTable table;
    DefaultTableModel model;

    public LibraryGUI() {

        // FRAME
        setTitle("Library Management System");
        setSize(750, 520);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(new Color(245, 248, 255));

        // LABELS
        lblId = new JLabel("Book ID:");
        lblTitle = new JLabel("Book Title:");
        lblAuthor = new JLabel("Author:");
        lblSearch = new JLabel("Search ID:");

        lblId.setBounds(40, 30, 100, 30);
        lblTitle.setBounds(40, 80, 100, 30);
        lblAuthor.setBounds(40, 130, 100, 30);
        lblSearch.setBounds(420, 200, 100, 30);

        // TEXTFIELDS
        txtId = new JTextField();
        txtTitle = new JTextField();
        txtAuthor = new JTextField();
        txtSearch = new JTextField();

        txtId.setBounds(140, 30, 200, 30);
        txtTitle.setBounds(140, 80, 200, 30);
        txtAuthor.setBounds(140, 130, 200, 30);
        txtSearch.setBounds(500, 200, 120, 30);

        // BUTTONS
        btnAdd = new JButton("Add");
        btnUpdate = new JButton("Update");
        btnDelete = new JButton("Delete");
        btnClear = new JButton("Clear");
        btnSearch = new JButton("Search");
        btnSave = new JButton("Save");

        btnAdd.setBounds(380, 30, 100, 30);
        btnUpdate.setBounds(500, 30, 100, 30);
        btnDelete.setBounds(380, 80, 100, 30);
        btnClear.setBounds(500, 80, 100, 30);
        btnSave.setBounds(630, 80, 90, 30);
        btnSearch.setBounds(630, 200, 90, 30);

        // COLORS
        btnAdd.setBackground(new Color(200, 230, 255));
        btnUpdate.setBackground(new Color(200, 255, 210));
        btnDelete.setBackground(new Color(255, 200, 200));
        btnClear.setBackground(new Color(255, 240, 180));
        btnSearch.setBackground(new Color(220, 220, 255));
        btnSave.setBackground(new Color(180, 220, 255));

        // TABLE
        model = new DefaultTableModel();
        model.addColumn("Book ID");
        model.addColumn("Title");
        model.addColumn("Author");

        table = new JTable(model);
        table.addMouseListener(this);

        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(40, 260, 680, 200);

        // ADD TO FRAME
        add(lblId); add(lblTitle); add(lblAuthor); add(lblSearch);
        add(txtId); add(txtTitle); add(txtAuthor); add(txtSearch);

        add(btnAdd); add(btnUpdate); add(btnDelete);
        add(btnClear); add(btnSearch); add(btnSave);

        add(sp);

        // EVENTS
        btnAdd.addActionListener(this);
        btnUpdate.addActionListener(this);
        btnDelete.addActionListener(this);
        btnClear.addActionListener(this);
        btnSearch.addActionListener(this);
        btnSave.addActionListener(this);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        // ADD
        if (e.getSource() == btnAdd) {
            model.addRow(new Object[]{
                    txtId.getText(),
                    txtTitle.getText(),
                    txtAuthor.getText()
            });
        }

        // UPDATE
        if (e.getSource() == btnUpdate) {

            String id = txtId.getText();
            boolean found = false;

            for (int i = 0; i < model.getRowCount(); i++) {

                if (model.getValueAt(i, 0).toString().equals(id)) {

                    model.setValueAt(txtTitle.getText(), i, 1);
                    model.setValueAt(txtAuthor.getText(), i, 2);

                    found = true;
                    JOptionPane.showMessageDialog(this, "Book Updated Successfully!");
                    break;
                }
            }

            if (!found) {
                JOptionPane.showMessageDialog(this, "Book ID not found!");
            }
        }

        // DELETE
        if (e.getSource() == btnDelete) {

            String id = txtId.getText();
            boolean found = false;

            for (int i = 0; i < model.getRowCount(); i++) {

                if (model.getValueAt(i, 0).toString().equals(id)) {

                    model.removeRow(i);

                    found = true;
                    JOptionPane.showMessageDialog(this, "Book Deleted Successfully!");
                    break;
                }
            }

            if (!found) {
                JOptionPane.showMessageDialog(this, "Book ID not found!");
            }
        }

        // CLEAR
        if (e.getSource() == btnClear) {
            txtId.setText("");
            txtTitle.setText("");
            txtAuthor.setText("");
            txtSearch.setText("");
        }

        // SEARCH
        if (e.getSource() == btnSearch) {

            String id = txtSearch.getText();
            boolean found = false;

            for (int i = 0; i < model.getRowCount(); i++) {

                if (model.getValueAt(i, 0).toString().equals(id)) {

                    table.setRowSelectionInterval(i, i);
                    JOptionPane.showMessageDialog(this, "Book Found!");
                    found = true;
                    break;
                }
            }

            if (!found) {
                JOptionPane.showMessageDialog(this, "Book Not Found!");
            }
        }

        // SAVE TO FILE
        if (e.getSource() == btnSave) {

            try {
                FileWriter fw = new FileWriter("library_data.txt");

                for (int i = 0; i < model.getRowCount(); i++) {

                    fw.write(
                            model.getValueAt(i, 0) + "," +
                            model.getValueAt(i, 1) + "," +
                            model.getValueAt(i, 2)
                    );

                    fw.write("\n");
                }

                fw.close();

                JOptionPane.showMessageDialog(this, "Data Saved Successfully!");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error saving file!");
            }
        }
    }

    // TABLE CLICK
    @Override
    public void mouseClicked(MouseEvent e) {

        int row = table.getSelectedRow();

        txtId.setText(model.getValueAt(row, 0).toString());
        txtTitle.setText(model.getValueAt(row, 1).toString());
        txtAuthor.setText(model.getValueAt(row, 2).toString());
    }

    public void mousePressed(MouseEvent e) {}
    public void mouseReleased(MouseEvent e) {}
    public void mouseEntered(MouseEvent e) {}
    public void mouseExited(MouseEvent e) {}

    public static void main(String[] args) {
        new LibraryGUI();
    }
}