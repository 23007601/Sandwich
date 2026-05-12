package jsandwich;

import javax.swing.*;
import javax.swing.event.*;
import java.awt.*;

public class JSandwich extends JFrame implements ListSelectionListener {

    // Sandwich Main Ingredients and Prices
    private final String[] meats = {"Chicken", "Beef", "Veggie"};
    private final int[] meatPrices = {100, 120, 80}; // Prices in R

    // Bread Types
    private final String[] breads = {"White", "Whole Grain", "Rye"};

    // GUI Components
    private JList<String> meatList = new JList<>(meats);
    private JList<String> breadList = new JList<>(breads);
    private JLabel mainLabel = new JLabel("Sublime Sandwich Shop");
    private JLabel meatLabel = new JLabel("Select Filling:");
    private JLabel breadLabel = new JLabel("Select Bread:");
    private JLabel priceLabel = new JLabel("Total Price:");
    private JTextField totPrice = new JTextField(10);

    public JSandwich() {
        super("Sublime Sandwich Shop");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        // Configure Lists
        meatList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        meatList.setSelectedIndex(0); // Default to Chicken
        breadList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        breadList.setSelectedIndex(0); // Default to White

        // Style the text field
        totPrice.setEditable(false);
        totPrice.setText("R" + meatPrices[0]);

        // Add components to frame
        add(mainLabel);
        add(meatLabel);
        add(new JScrollPane(meatList)); // Scroll pane helps display lists
        add(breadLabel);
        add(new JScrollPane(breadList));
        add(priceLabel);
        add(totPrice);

        // Add Listeners
        meatList.addListSelectionListener(this);
        breadList.addListSelectionListener(this);

        setSize(250, 400);
        setVisible(true);
    }

    @Override
    public void valueChanged(ListSelectionEvent event) {
        // Only update when the user is done clicking
        if (!event.getValueIsAdjusting()) {
            int meatIndex = meatList.getSelectedIndex();
            
            if (meatIndex != -1) {
                int total = meatPrices[meatIndex];
                totPrice.setText("R" + total);
            }
        }
    }

    public static void main(String[] args) {
        new JSandwich();
    }
}