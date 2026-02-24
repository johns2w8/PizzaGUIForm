import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class PizzaGUIFrame extends JFrame
{
    JPanel titlePanel, crustPanel, sizePanel, toppingsPanel, orderPanel, finishPanel;
    JRadioButton thinCrustButton, thickCrustButton, deepDishCrustButton;
    JComboBox sizeComboBox;
    JCheckBox[] toppingCheckBox;
    JTextArea orderTA;
    JScrollPane orderScroll;
    JButton quitButton, orderButton, clearButton;
    String[] sizes;
    Double price = 0.0;
    Double taxPrice = 0.0;
    Double totalPrice = 0.0;

    public  PizzaGUIFrame()
    {
        setTitle("Pizza Order");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());


        createTitlePanel();
        createCrustPanel();
        createSizePanel();
        createToppingsPanel();
        createOrderPanel();
        createFinishPanel();

        add(titlePanel, BorderLayout.NORTH);
        //making a new jpanel to hold the crust, size, and toppings in the center of the frame
        JPanel center = new JPanel(new BorderLayout());
        add(center, BorderLayout.CENTER);
        //making a new jpanel to have crust and size be next to each other
        JPanel crustSizePanel = new JPanel(new GridLayout(1, 2));
        center.add(crustSizePanel, BorderLayout.NORTH);
        crustSizePanel.add(crustPanel);
        crustSizePanel.add(sizePanel);
        center.add(toppingsPanel, BorderLayout.CENTER);
        //making a new jpanel to have the order and finish both be on the bottom of the frame
        JPanel orderFinishPanel = new JPanel(new BorderLayout());
        add(orderFinishPanel, BorderLayout.SOUTH);

        orderFinishPanel.add(orderPanel, BorderLayout.CENTER);
        orderFinishPanel.add(finishPanel, BorderLayout.SOUTH);
        setVisible(true);
    }

    private void createTitlePanel()
    {
        titlePanel = new JPanel(new  GridLayout(2, 1));
        JLabel titleLabel = new JLabel("Welcome to Wes's Pizza!", SwingConstants.CENTER);
        JLabel subtitleLabel = new JLabel("Please Select Your Pizza Options:", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Times New Roman", Font.BOLD, 20));
        subtitleLabel.setFont(new Font("Times New Roman", Font.BOLD, 15));
        titlePanel.add(titleLabel);
        titlePanel.add(subtitleLabel);
        titlePanel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
    }
    private void  createCrustPanel()
    {
        crustPanel = new JPanel(new GridLayout(1, 2));
        JLabel crustLabel = new JLabel("Choose Crust:", SwingConstants.CENTER);
        crustLabel.setFont(new Font("Times New Roman", Font.BOLD, 20));
        thinCrustButton = new JRadioButton("Thin");
        thickCrustButton = new JRadioButton("Regular");
        deepDishCrustButton = new JRadioButton("Deep Dish");
        ButtonGroup crustGroup = new ButtonGroup();
        crustGroup.add(thinCrustButton);
        crustGroup.add(thickCrustButton);
        crustGroup.add(deepDishCrustButton);
        thinCrustButton.setSelected(true);
        crustPanel.add(crustLabel, BorderLayout.NORTH);
        JPanel crustButtonsPanel = new JPanel(new GridLayout(3, 1));
        crustButtonsPanel.add(thinCrustButton);
        crustButtonsPanel.add(thickCrustButton);
        crustButtonsPanel.add(deepDishCrustButton);
        crustPanel.add(crustButtonsPanel, BorderLayout.CENTER);
        crustPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
    }

    private void createSizePanel()
    {
        sizePanel = new JPanel(new GridLayout(2, 1));
        JLabel sizeLabel = new JLabel("Choose Size:", SwingConstants.CENTER);
        sizeLabel.setFont(new Font("Times New Roman", Font.BOLD, 20));
        sizes = new String[]{"Small", "Medium", "Large", "Super"};
        sizeComboBox = new JComboBox(sizes);
        sizePanel.add(sizeLabel);
        sizePanel.add(sizeComboBox);
        sizePanel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
    }

    private void createToppingsPanel()
    {
        toppingsPanel = new JPanel(new BorderLayout());
        JLabel toppingLabel = new JLabel("Choose Topping:", SwingConstants.CENTER);
        toppingLabel.setFont(new Font("Times New Roman", Font.BOLD, 20));
        toppingsPanel.add(toppingLabel, BorderLayout.NORTH);

        JPanel toppingsCheckBoxPanel = new JPanel(new GridLayout(5, 2,5,5));
        toppingCheckBox = new JCheckBox[10];
        String[] toppings = {"Pepperoni", "Sausage", "Mushrooms", "Onions", "Green Peppers", "Black Olives", "Pineapple", "Bacon", "Tomatoes", "Extra Cheese"};
        for (int i = 0; i < toppingCheckBox.length; i++)
        {
            toppingCheckBox[i] = new JCheckBox(toppings[i]);
            toppingsCheckBoxPanel.add(toppingCheckBox[i]);
        }
        toppingsPanel.add(toppingsCheckBoxPanel, BorderLayout.CENTER);
        toppingsPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK));

    }
    void createOrderPanel()
    {
        orderPanel = new JPanel(new BorderLayout());
        orderTA = new JTextArea(9,40);
        orderTA.setEditable(false);
        orderTA.setLineWrap(true);
        orderTA.setWrapStyleWord(true);
        orderScroll = new JScrollPane(orderTA);
        orderPanel.add(orderScroll, BorderLayout.CENTER);
        orderPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
    }
    void createFinishPanel()
    {
        finishPanel = new JPanel(new GridLayout(1,3));
        orderButton = new JButton("Order");
        clearButton = new JButton("Clear");
        quitButton = new JButton("Quit");
        finishPanel.add(orderButton);
        finishPanel.add(clearButton);
        finishPanel.add(quitButton);
        finishPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK));

        quitButton.addActionListener((ActionEvent ae) -> {
            int response = JOptionPane.showConfirmDialog(null, "Are you sure you want to quit?", "Confirm Exit", JOptionPane.YES_NO_OPTION);
            if (response == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });

        clearButton.addActionListener((ActionEvent ae) -> {
            int response = JOptionPane.showConfirmDialog(null, "Are you sure you want to clear your order?", "Confirm Clear", JOptionPane.YES_NO_OPTION);
            if (response == JOptionPane.YES_OPTION) {
                // Clear all selections
                thinCrustButton.setSelected(true);
                sizeComboBox.setSelectedIndex(0);
                for (JCheckBox checkBox : toppingCheckBox)
                {
                    checkBox.setSelected(false);
                }
                orderTA.setText("");
                price = 0.0;
                taxPrice = 0.0;
                totalPrice = 0.0;
                JOptionPane.showMessageDialog(this, "Order Cleared", "Cleared", JOptionPane.INFORMATION_MESSAGE);
            }

        });

        orderButton.addActionListener((ActionEvent ae) -> { // Reset price before calculating
             price = 0.0;
             taxPrice = 0.0;
             totalPrice = 0.0;
             if (!hasToppingSelected())
             {
                 JOptionPane.showMessageDialog(this, "Please select at least one topping.", "Missing Selection", JOptionPane.WARNING_MESSAGE); return;
                 // STOP processing the order
             }
             int response = JOptionPane.showConfirmDialog(null, "Are you sure this is your order?", "Confirm Order", JOptionPane.YES_NO_OPTION);
             if (response == JOptionPane.YES_OPTION)
             {
                 StringBuilder orderSummary = new StringBuilder("======================================\n");
                 // crust and size
                 if (thinCrustButton.isSelected() && sizeComboBox.getSelectedItem().equals("Small"))
                 {
                     orderSummary.append(String.format("%-20s $%20.2f\n", "Thin & Small", 8.00));
                     price += 8.0;
                 } else if (thinCrustButton.isSelected() && sizeComboBox.getSelectedItem().equals("Medium"))
                 {
                     orderSummary.append(String.format("%-20s $%20.2f\n", "Thin & Medium", 12.00));
                     price += 12.0;
                 } else if (thinCrustButton.isSelected() && sizeComboBox.getSelectedItem().equals("Large"))
                 {
                     orderSummary.append(String.format("%-20s $%20.2f\n", "Thin & Large", 16.00));
                     price += 16.0;
                 } else if (thinCrustButton.isSelected() && sizeComboBox.getSelectedItem().equals("Super"))
                 {
                     orderSummary.append(String.format("%-20s $%20.2f\n", "Thin & Super", 20.00));
                     price += 20.0;
                 } else if (thickCrustButton.isSelected() && sizeComboBox.getSelectedItem().equals("Small"))
                 {
                     orderSummary.append(String.format("%-20s $%20.2f\n", "Regular & Small", 8.00));
                     price += 8.0;
                 } else if (thickCrustButton.isSelected() && sizeComboBox.getSelectedItem().equals("Medium"))
                 {
                     orderSummary.append(String.format("%-20s $%20.2f\n", "Regular & Medium", 12.00));
                     price += 12.0;
                 } else if (thickCrustButton.isSelected() && sizeComboBox.getSelectedItem().equals("Large"))
                 {
                     orderSummary.append(String.format("%-20s $%20.2f\n", "Regular & Large", 16.00));
                     price += 16.0;
                 } else if (thickCrustButton.isSelected() && sizeComboBox.getSelectedItem().equals("Super"))
                 {
                     orderSummary.append(String.format("%-20s $%20.2f\n", "Regular & Super", 20.00));
                     price += 20.0;
                 } else if (deepDishCrustButton.isSelected() && sizeComboBox.getSelectedItem().equals("Small"))
                 {
                     orderSummary.append(String.format("%-20s $%20.2f\n", "Deep Dish & Small", 8.00));
                     price += 8.0;
                 } else if (deepDishCrustButton.isSelected() && sizeComboBox.getSelectedItem().equals("Medium"))
                 {
                     orderSummary.append(String.format("%-20s $%20.2f\n", "Deep Dish & Medium", 12.00));
                     price += 12.0;
                 } else if (deepDishCrustButton.isSelected() && sizeComboBox.getSelectedItem().equals("Large"))
                 {
                     orderSummary.append(String.format("%-20s $%20.2f\n", "Deep Dish & Large", 16.00));
                     price += 16.0;
                 } else if (deepDishCrustButton.isSelected() && sizeComboBox.getSelectedItem().equals("Super"))
                 {
                     orderSummary.append(String.format("%-20s $%20.2f\n", "Deep Dish & Super", 20.00));
                     price += 20.0;
                 } // toppings
                 orderSummary.append("Toppings:\n"); for (JCheckBox checkBox : toppingCheckBox)
                 {
                     if (checkBox.isSelected())
                     {
                         orderSummary.append(String.format("%-20s $%20.2f\n", checkBox.getText(), 1.00));
                         price += 1.0;
                     }
                 }
             orderSummary.append("\n"); orderSummary.append("\n");
             // price, tax, and total
                 getTax();
                 getTotal();
                 orderSummary.append(String.format("SubTotal: $%.2f\n", price));
                 orderSummary.append(String.format("Tax: $%.2f\n", taxPrice));
                 orderSummary.append(String.format("-------------------------------\n"));
                 orderSummary.append(String.format("Total: $%.2f\n", totalPrice));
                 orderSummary.append("======================================");
                 orderTA.setText(orderSummary.toString());
             }
        });
    }

    private boolean hasToppingSelected()
    {
        for (JCheckBox checkBox : toppingCheckBox)
        {
            if (checkBox.isSelected())
            {
                return true;
            }
        }
        return false;
    }

    private void getTax()
    {
        taxPrice = price * 0.07;
    }
    private void getTotal()
    {
        totalPrice = price + taxPrice;
    }
}
