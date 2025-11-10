package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class Main extends JFrame {

     JTextArea TextReport;
     JLabel LabelYears;
     ProductSales ProductSales;

    public Main() {
        super("Product Sales Application");
        ProductSales = new ProductSales();


        JButton ButtonLoad = new JButton("Load Product Data");
        JButton ButtonSave = new JButton("Save Product Data");


        TextReport = new JTextArea(6, 25);
        TextReport.setEditable(false);
        JScrollPane scroll = new JScrollPane(TextReport);


        LabelYears = new JLabel("Years Processed: ");


        setLayout(new FlowLayout());
        add(ButtonLoad);
        add(ButtonSave);
        add(scroll);
        add(LabelYears);


        ButtonLoad.addActionListener(e -> loadData());
        ButtonSave.addActionListener(e -> saveData());


        JMenuBar menuBar = new JMenuBar();
        JMenu menuFile = new JMenu("File");
        JMenuItem mExit = new JMenuItem("Exit");

        JMenu menuTools = new JMenu("Tools");
        JMenuItem mLoad = new JMenuItem("Load Product Data");
        JMenuItem mSave = new JMenuItem("Save Product Data");
        JMenuItem mClear = new JMenuItem("Clear");

        menuFile.add(mExit);
        menuTools.add(mLoad);
        menuTools.add(mSave);
        menuTools.add(mClear);

        menuBar.add(menuFile);
        menuBar.add(menuTools);
        setJMenuBar(menuBar);


        mExit.addActionListener(e -> System.exit(0));
        mLoad.addActionListener(e -> loadData());
        mSave.addActionListener(e -> saveData());
        mClear.addActionListener(e -> clearData());


        setSize(340, 280);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void loadData() {
        int total = ProductSales.GetTotalSales();
        double avg =  ProductSales.GetAverageSales();
        int over = ProductSales.GetSalesOverLimit();
        int under = ProductSales.GetSalesUnderLimit();
        int years = ProductSales.GetProductsProcessed();
        int[][] data = ProductSales.GetProductSales();

        TextReport.setText("");
        TextReport.append("Total Sales: " + total + "\n");
        TextReport.append("Average Sales: " + (int) avg + "\n");
        TextReport.append("Sales over limit: " + over + "\n");
        TextReport.append("Sales under limit: " + under + "\n");

        LabelYears.setText("Years Processed: " + years);
    }

    private void saveData() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("data.txt"))) {
            writer.write(TextReport.getText());
            writer.write("\n" + LabelYears.getText());
            JOptionPane.showMessageDialog(this, "Data saved to data.txt");
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error saving data.");
        }
    }

    private void clearData() {
        TextReport.setText("");
        LabelYears.setText("Years Processed: ");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Main::new);
    }
}
