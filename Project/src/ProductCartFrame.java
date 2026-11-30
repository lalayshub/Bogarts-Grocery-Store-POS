/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package main;

import java.awt.*;
import java.awt.event.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.swing.*;
import java.awt.Color;

/**
 *
 * @author ACER
 */
public class ProductCartFrame extends javax.swing.JFrame {

    /**
     * Creates new form ProductCartFrame
     */
        private final Color BLUE = new Color(105, 175, 215);
    private final Color GRAY = new Color(215, 215, 215);

    // Only these products get a discount (change the IDs or rate here)
    private final List<String> DISCOUNTED_IDS = Arrays.asList("ITM02", "ITM04");
    private final double DISCOUNT_RATE = 0.10;

    private ArrayList<Product> products = new ArrayList<>();
    private ArrayList<CartItem> cartItems = new ArrayList<>();

    public ProductCartFrame() {
        initComponents();
        setLocationRelativeTo(null);

        getContentPane().setBackground(Color.WHITE);
        productPanel.setLayout(new BoxLayout(productPanel, BoxLayout.Y_AXIS));
        productPanel.setBackground(Color.WHITE);
        cartPanel.setLayout(new BoxLayout(cartPanel, BoxLayout.Y_AXIS));
        cartPanel.setBackground(GRAY);

        txtSearch.setForeground(Color.GRAY);
        txtSearch.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (txtSearch.getText().equals("Enter Item ID")) {
                    txtSearch.setText("");
                    txtSearch.setForeground(Color.BLACK);
                }
            }
            @Override
            public void focusLost(FocusEvent e) {
                if (txtSearch.getText().trim().isEmpty()) {
                    txtSearch.setText("Enter Item ID");
                    txtSearch.setForeground(Color.GRAY);
                }
            }
        });
        txtSearch.addActionListener(e -> searchProduct());

        // Cursor only blinks in the search bar after the user clicks it
        ((JComponent) getContentPane()).setFocusable(true);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowOpened(WindowEvent e) {
                getContentPane().requestFocusInWindow();
            }
        });

        btnCheckout.addActionListener(e -> checkout());

        updateClock();
        new javax.swing.Timer(1000, e -> updateClock()).start();

        ProductFileHandler.initializeFile();
        products = ProductFileHandler.loadProducts();
        if (products.isEmpty()) {
            initializeProducts();
            ProductFileHandler.saveProducts(products);
        }

        renderProducts(products);
    }
    
        private void updateClock() {
        LocalDateTime now = LocalDateTime.now();
        lblDateTime.setText("<html>" + now.format(DateTimeFormatter.ofPattern("hh:mm a"))
                + "<br>" + now.format(DateTimeFormatter.ofPattern("MM/dd/yyyy")) + "</html>");
    }

    private void initializeProducts() {
        products.add(new Product("ITM01", "Fresh Milk", 145.25));
        products.add(new Product("ITM02", "Coffee", 37.00));
        products.add(new Product("ITM03", "Sugar", 55.00));
        products.add(new Product("ITM04", "Biscuits", 74.50));
        products.add(new Product("ITM05", "Shampoo", 145.00));
        products.add(new Product("ITM06", "Soap", 30.00));
        products.add(new Product("ITM07", "Laundry Detergent", 210.35));
    }

    private void searchProduct() {
        String text = txtSearch.getText().trim();
        if (text.isEmpty() || text.equals("Enter Item ID")) {
            renderProducts(products);
            return;
        }
        ArrayList<Product> filtered = new ArrayList<>();
        for (Product p : products) {
            if (p.getId().equalsIgnoreCase(text)) filtered.add(p);
        }
        renderProducts(filtered);
    }

    private JButton createButton(String text) {
        JButton button = new JButton(text);
        button.setBackground(BLUE);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        return button;
    }
    
        private void renderProducts(ArrayList<Product> list) {
        productPanel.removeAll();

        for (Product p : list) {
            JPanel row = new JPanel(null);
            row.setPreferredSize(new Dimension(570, 44));
            row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
            row.setBackground(GRAY);

            JLabel name = new JLabel(p.getName());
            JLabel id = new JLabel(p.getId());
            JLabel price = new JLabel("Php " + String.format("%.2f", p.getPrice()));
            JLabel qtyDisplay = new JLabel("1", SwingConstants.CENTER);

            JButton add = createButton("Add");
            JButton plus = createButton("+");
            JButton minus = createButton("-");

            name.setBounds(10, 10, 150, 25);
            id.setBounds(175, 10, 60, 25);
            price.setBounds(245, 10, 100, 25);
            add.setBounds(355, 5, 65, 34);
            plus.setBounds(430, 5, 45, 34);
            qtyDisplay.setBounds(480, 10, 25, 25);
            minus.setBounds(510, 5, 45, 34);

            final int[] qty = {1};

            plus.addActionListener(e -> {
                qty[0]++;
                qtyDisplay.setText(String.valueOf(qty[0]));
            });
            minus.addActionListener(e -> {
                if (qty[0] > 1) {
                    qty[0]--;
                    qtyDisplay.setText(String.valueOf(qty[0]));
                }
            });
            add.addActionListener(e -> {
                addToCart(p, qty[0]);
                qty[0] = 1;
                qtyDisplay.setText("1");
            });

            row.add(name);
            row.add(id);
            row.add(price);
            row.add(add);
            row.add(plus);
            row.add(qtyDisplay);
            row.add(minus);

            productPanel.add(row);
            productPanel.add(Box.createVerticalStrut(3));
        }

        productPanel.revalidate();
        productPanel.repaint();
    }

    private void addToCart(Product product, int quantity) {
        for (CartItem item : cartItems) {
            if (item.getProduct().getId().equals(product.getId())) {
                item.setQuantity(item.getQuantity() + quantity);
                updateCart();
                return;
            }
        }
        cartItems.add(new CartItem(product, quantity));
        updateCart();
    }

    private void updateCart() {
        cartPanel.removeAll();

        for (CartItem item : cartItems) {
            JPanel row = new JPanel(new FlowLayout(FlowLayout.LEFT, 4, 6));
            row.setPreferredSize(new Dimension(242, 40));
            row.setMaximumSize(new Dimension(242, 40));
            row.setBackground(GRAY);

            JLabel name = new JLabel(item.getProduct().getName());
            name.setPreferredSize(new Dimension(95, 25));

            JLabel qty = new JLabel(String.valueOf(item.getQuantity()));
            qty.setPreferredSize(new Dimension(25, 25));

            JLabel price = new JLabel("Php " + String.format("%.2f", item.getSubtotal()));
            price.setPreferredSize(new Dimension(70, 25));

            JButton remove = createButton("x");
            remove.setPreferredSize(new Dimension(32, 25));
            remove.setMargin(new Insets(0, 0, 0, 0));
            remove.addActionListener(e -> {
                cartItems.remove(item);
                updateCart();
            });

            row.add(name);
            row.add(qty);
            row.add(price);
            row.add(remove);

            cartPanel.add(row);
            cartPanel.add(Box.createVerticalStrut(3));
        }

        double subtotal = getSubtotal();
        double discount = getDiscount();
        subtotalLabel.setText(String.format("Subtotal: Php %.2f", subtotal));
        discountLabel.setText(String.format("Discount: Php %.2f", discount));
        totalLabel.setText(String.format("Total Amount Due: Php %.2f", subtotal - discount));

        cartPanel.revalidate();
        cartPanel.repaint();
    }

    private double getSubtotal() {
        double total = 0;
        for (CartItem item : cartItems) total += item.getSubtotal();
        return total;
    }

    private double getDiscount() {
        double discount = 0;
        for (CartItem item : cartItems) {
            if (DISCOUNTED_IDS.contains(item.getProduct().getId())) {
                discount += item.getSubtotal() * DISCOUNT_RATE;
            }
        }
        return discount;
    }

    private void checkout() {
        if (cartItems.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Cart is empty.");
            return;
        }
        JOptionPane.showMessageDialog(this,
                "Total Amount Due: Php " + String.format("%.2f", getSubtotal() - getDiscount()));
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlHeader = new javax.swing.JPanel();
        lblProductTitle = new javax.swing.JLabel();
        lblStoreTitle = new javax.swing.JLabel();
        lblCartTitle = new javax.swing.JLabel();
        txtSearch = new javax.swing.JTextField();
        productScroll = new javax.swing.JScrollPane();
        productPanel = new javax.swing.JPanel();
        pnlCart = new javax.swing.JPanel();
        cartScroll = new javax.swing.JScrollPane();
        cartPanel = new javax.swing.JPanel();
        subtotalLabel = new javax.swing.JLabel();
        discountLabel = new javax.swing.JLabel();
        totalLabel = new javax.swing.JLabel();
        btnSales = new javax.swing.JButton();
        btnCheckout = new javax.swing.JButton();
        btnProducts = new javax.swing.JButton();
        lblDateTime = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Bogart's Grocery Store");
        setBackground(new java.awt.Color(255, 255, 255));
        setMinimumSize(new java.awt.Dimension(900, 525));
        setResizable(false);
        setSize(new java.awt.Dimension(900, 525));
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        pnlHeader.setBackground(new java.awt.Color(105, 175, 215));
        pnlHeader.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblProductTitle.setFont(new java.awt.Font("Arial", 1, 25)); // NOI18N
        lblProductTitle.setForeground(new java.awt.Color(255, 255, 255));
        lblProductTitle.setText("Product List");
        pnlHeader.add(lblProductTitle, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 20, 200, 40));

        lblStoreTitle.setFont(new java.awt.Font("Arial", 1, 20)); // NOI18N
        lblStoreTitle.setText("Bogart's Grocery Store");
        pnlHeader.add(lblStoreTitle, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 10, 220, 40));

        lblCartTitle.setFont(new java.awt.Font("Arial", 1, 25)); // NOI18N
        lblCartTitle.setText("Cart");
        pnlHeader.add(lblCartTitle, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 20, -1, 40));

        getContentPane().add(pnlHeader, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 900, 60));

        txtSearch.setBackground(new java.awt.Color(215, 215, 215));
        txtSearch.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        txtSearch.setForeground(new java.awt.Color(0, 0, 0));
        txtSearch.setText("Enter Item ID");
        getContentPane().add(txtSearch, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 590, 35));

        javax.swing.GroupLayout productPanelLayout = new javax.swing.GroupLayout(productPanel);
        productPanel.setLayout(productPanelLayout);
        productPanelLayout.setHorizontalGroup(
            productPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 584, Short.MAX_VALUE)
        );
        productPanelLayout.setVerticalGroup(
            productPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 294, Short.MAX_VALUE)
        );

        productScroll.setViewportView(productPanel);

        getContentPane().add(productScroll, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 100, 590, 300));

        pnlCart.setBackground(new java.awt.Color(215, 215, 215));
        pnlCart.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        javax.swing.GroupLayout cartPanelLayout = new javax.swing.GroupLayout(cartPanel);
        cartPanel.setLayout(cartPanelLayout);
        cartPanelLayout.setHorizontalGroup(
            cartPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 284, Short.MAX_VALUE)
        );
        cartPanelLayout.setVerticalGroup(
            cartPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 324, Short.MAX_VALUE)
        );

        cartScroll.setViewportView(cartPanel);

        pnlCart.add(cartScroll, new org.netbeans.lib.awtextra.AbsoluteConstraints(-10, -10, 290, 320));

        subtotalLabel.setForeground(new java.awt.Color(0, 0, 0));
        subtotalLabel.setText("Subtotal: Php 0.00");
        pnlCart.add(subtotalLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 310, 250, 18));

        discountLabel.setForeground(new java.awt.Color(0, 0, 0));
        discountLabel.setText("Discount: Php 0.00");
        pnlCart.add(discountLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 330, 250, 18));

        totalLabel.setForeground(new java.awt.Color(0, 0, 0));
        totalLabel.setText("Total Amount Due: Php 0.00");
        pnlCart.add(totalLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 350, 250, 18));

        getContentPane().add(pnlCart, new org.netbeans.lib.awtextra.AbsoluteConstraints(610, 70, 270, 370));

        btnSales.setBackground(new java.awt.Color(105, 175, 215));
        btnSales.setText("Sales History");
        getContentPane().add(btnSales, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 430, 150, 50));

        btnCheckout.setBackground(new java.awt.Color(105, 175, 215));
        btnCheckout.setText("Checkout");
        btnCheckout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCheckoutActionPerformed(evt);
            }
        });
        getContentPane().add(btnCheckout, new org.netbeans.lib.awtextra.AbsoluteConstraints(670, 440, 170, 50));

        btnProducts.setBackground(new java.awt.Color(105, 175, 215));
        btnProducts.setText("Products");
        getContentPane().add(btnProducts, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 430, 150, 50));

        lblDateTime.setText("HH:MM MM/DD/YYYY");
        getContentPane().add(lblDateTime, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 450, 150, 35));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnCheckoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCheckoutActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnCheckoutActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(ProductCartFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ProductCartFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ProductCartFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ProductCartFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new ProductCartFrame().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCheckout;
    private javax.swing.JButton btnProducts;
    private javax.swing.JButton btnSales;
    private javax.swing.JPanel cartPanel;
    private javax.swing.JScrollPane cartScroll;
    private javax.swing.JLabel discountLabel;
    private javax.swing.JLabel lblCartTitle;
    private javax.swing.JLabel lblDateTime;
    private javax.swing.JLabel lblProductTitle;
    private javax.swing.JLabel lblStoreTitle;
    private javax.swing.JPanel pnlCart;
    private javax.swing.JPanel pnlHeader;
    private javax.swing.JPanel productPanel;
    private javax.swing.JScrollPane productScroll;
    private javax.swing.JLabel subtotalLabel;
    private javax.swing.JLabel totalLabel;
    private javax.swing.JTextField txtSearch;
    // End of variables declaration//GEN-END:variables
}
