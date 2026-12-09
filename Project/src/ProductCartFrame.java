
import Logic.ProductFileHandler;
import Logic.Product;
import Logic.CartItem;
import Logic.Clock;
import Logic.ReceiptData;
import Product.ProductsCatalog;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.swing.*;
import java.time.LocalDate;
import java.time.LocalTime;

/**
 *
 * @author ACER
 */
public class ProductCartFrame extends javax.swing.JFrame {

    /**
     * Creates new form ProductCartFrame
     */
    
    private static SalesHistoryAndProductList salesHistory;
    private String logIn;//stores the logId, serves as the receipt cashierID 
    private boolean admin;
    private final Color BLUE = new Color(95, 167, 208);
    private final Color GRAY = new Color(204, 204, 204);

    // Only these products get a discount (change the IDs or rate here)
    private final List<String> DISCOUNTED_IDS = Arrays.asList("ITM02", "ITM04");
    private final double DISCOUNT_RATE = 0.10;

    private ArrayList<Product> products = new ArrayList<>();
    private ArrayList<CartItem> cartItems = new ArrayList<>();

    public ProductCartFrame(boolean Admin, String logInId) {
        initComponents();
        setTitle("Cart");
        if (salesHistory == null) {
            salesHistory = new SalesHistoryAndProductList();
        }
        this.logIn = logInId;//from registry
        this.admin = Admin;
        btnSales.setVisible(Admin);
        btnProducts.setVisible(Admin);
        salesHistory.setLogIn(logInId);//for the back arrow of salesHistory 

        setLocationRelativeTo(null);
        getRootPane().setBorder(BorderFactory.createLineBorder(Color.BLACK, 4));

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

        Clock.startClock(Time, Date);

        ProductFileHandler.initializeFile();
        products = ProductFileHandler.loadProducts();
        if (products.isEmpty()) {
            initializeProducts();
            ProductFileHandler.saveProducts(products);
        }

        renderProducts(products);
    }

    private void initializeProducts() {
        products.add(new Product("Fresh Milk", "ITM01" , 145.25));
        products.add(new Product("Coffee", "ITM02", 37.00));
        products.add(new Product("Sugar", "ITM03", 55.00));
        products.add(new Product("Biscuits", "ITM04", 74.50));
        products.add(new Product("Shampoo", "ITM05", 145.00));
        products.add(new Product("Soap", "ITM06", 30.00));
        products.add(new Product("Laundry Detergent", "ITM07", 210.35));
    }

    private void searchProduct() {
        String text = txtSearch.getText().trim();
        if (text.isEmpty() || text.equals("Enter Item ID")) {
            renderProducts(products);
            return;
        }
        ArrayList<Product> filtered = new ArrayList<>();
        for (Product p : products) {
            if (p.getId().equalsIgnoreCase(text)) {
                filtered.add(p);
            }
        }
        renderProducts(filtered);
    }

    private JButton createButton(String text) {
        JButton button = new JButton(text);
        button.setBackground(new Color(255,213,79));
        button.setForeground(Color.BLACK);
        button.setFocusPainted(false);
        return button;
    }

 //////////////// nag iba ako it code iya 
    private void renderProducts(ArrayList<Product> list) {
        productPanel.removeAll();
        ProductsCatalog catalog = ProductsCatalog.getInstance();
        catalog.syncStockFromFile();

        for (int i = 0; i < list.size(); i++) {
            final Product p = list.get(i);
            ProductsCatalog.Item catalogItem = catalog.findById(p.getId());

            int currentStock = 0;
            if (catalogItem != null) {
                currentStock = catalogItem.getStock();
            }

            JPanel row = new JPanel(null);
            row.setPreferredSize(new Dimension(570, 44));
            row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
            row.setBackground(GRAY);

            JLabel name = new JLabel(p.getName());
            JLabel id = new JLabel(p.getId());
            JLabel price = new JLabel("Php " + String.format("%.2f", p.getPrice()) + " (Stock: " + currentStock + ")");
            final JLabel qtyDisplay = new JLabel("1", SwingConstants.CENTER);

            JButton add = createButton("Add");
            JButton plus = createButton("+");
            JButton minus = createButton("-");

            name.setBounds(10, 10, 125, 25);
            id.setBounds(140, 10, 55, 25);
            price.setBounds(200, 10, 150, 25);
            add.setBounds(355, 5, 65, 34);
            plus.setBounds(430, 5, 45, 34);
            qtyDisplay.setBounds(480, 10, 25, 25);
            minus.setBounds(510, 5, 45, 34);

            if (currentStock <= 0) {
                add.setEnabled(false);
                plus.setEnabled(false);
                qtyDisplay.setText("0");
            }

            final int maxStock = currentStock;
            final int[] qty = new int[1];
            qty[0] = 1;
            if (maxStock <= 0) {
                qty[0] = 0;
            }

            plus.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    if (qty[0] < maxStock) {
                        qty[0]++;
                        qtyDisplay.setText(String.valueOf(qty[0]));
                    }
                }
            });

            minus.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    if (qty[0] > 1) {
                        qty[0]--;
                        qtyDisplay.setText(String.valueOf(qty[0]));
                    }
                }
            });

            add.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    if (qty[0] > 0) {
                        addToCart(p, qty[0]);
                        qty[0] = 1;
                        qtyDisplay.setText("1");
                    }
                }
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
        if (product == null || quantity <= 0) {
            return;
        }

        ProductsCatalog catalog = ProductsCatalog.getInstance();
        catalog.syncStockFromFile();
        ProductsCatalog.Item stockItem = catalog.findById(product.getId());

        int availableStock = 0;
        if (stockItem != null) {
            availableStock = stockItem.getStock();
        }

        if (availableStock < quantity) {
            JOptionPane.showMessageDialog(this, "Not enough stock. Available: " + availableStock);
            return;
        }

        boolean deducted = catalog.deductStockAndSave(product.getId(), quantity);
        if (!deducted) {
            return;
        }

        for (int i = 0; i < cartItems.size(); i++) {
            CartItem item = cartItems.get(i);
            if (item.getProduct().getId().equals(product.getId())) {
                item.setQuantity(item.getQuantity() + quantity);
                updateCart();
                renderProducts(products);
                return;
            }
        }

        cartItems.add(new CartItem(product, quantity));
        updateCart();
        renderProducts(products);
        
        
        ////////////////////////////////////////////////////////
        if (salesHistory != null) {
            salesHistory.refreshStockView();
        }
    }
     private void updateCart() {
        cartPanel.removeAll();

        for (int i = 0; i < cartItems.size(); i++) {
            final CartItem item = cartItems.get(i);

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
            remove.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    ProductsCatalog catalog = ProductsCatalog.getInstance();
                    catalog.syncStockFromFile();
                    ProductsCatalog.Item stockItem = catalog.findById(item.getProduct().getId());
                    if (stockItem != null) {
                        catalog.addStockAndSave(stockItem, item.getQuantity());
                    }
                    cartItems.remove(item);
                    updateCart();
                    renderProducts(products);
                }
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
        for (CartItem item : cartItems) {
            total += item.getSubtotal();
        }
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
        
        double subtotal = getSubtotal();//beforediscount
        double discount = getDiscount();
        double total = subtotal - discount;//after discount
        double vatable = total / 1.12;
        double vatAmount = total - vatable;

        ReceiptData receiptData = new ReceiptData(logIn, "", LocalDate.now(), LocalTime.now(), subtotal, discount, total, 0.00, 0.00, vatable, vatAmount, new ArrayList<CartItem>(cartItems));//collects all the transaction information then passes the results to receipt
        
        Receipt payment = new Receipt(receiptData, salesHistory, admin);//pasa kat transInfo ag connect do receipt ui sa saleshistory ui
        payment.setVisible(true);

        this.dispose();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlHeader = new javax.swing.JPanel();
        lblProductTitle = new javax.swing.JLabel();
        lblStoreTitle = new javax.swing.JLabel();
        lblCartTitle = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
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
        Time = new javax.swing.JLabel();
        Date = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Bogart's Grocery Store");
        setBackground(new java.awt.Color(255, 255, 255));
        setMinimumSize(new java.awt.Dimension(898, 552));
        setSize(new java.awt.Dimension(898, 552));

        pnlHeader.setBackground(new java.awt.Color(0, 47, 108));
        pnlHeader.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblProductTitle.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblProductTitle.setForeground(new java.awt.Color(255, 255, 255));
        lblProductTitle.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblProductTitle.setText("Product List");
        lblProductTitle.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        pnlHeader.add(lblProductTitle, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 10, 200, 30));

        lblStoreTitle.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblStoreTitle.setForeground(new java.awt.Color(255, 255, 255));
        lblStoreTitle.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblStoreTitle.setText("DailyPick Grocery Store");
        lblStoreTitle.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        pnlHeader.add(lblStoreTitle, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 10, 220, 40));

        lblCartTitle.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblCartTitle.setForeground(new java.awt.Color(255, 255, 255));
        lblCartTitle.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblCartTitle.setText("Cart");
        lblCartTitle.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        pnlHeader.add(lblCartTitle, new org.netbeans.lib.awtextra.AbsoluteConstraints(740, 10, -1, 30));

        jButton1.setBackground(new java.awt.Color(0, 47, 108));
        jButton1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setText("x");
        jButton1.setBorder(null);
        jButton1.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        pnlHeader.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 40, 30));

        txtSearch.setBackground(new java.awt.Color(204, 204, 204));
        txtSearch.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtSearch.setText("Enter Item ID");

        javax.swing.GroupLayout productPanelLayout = new javax.swing.GroupLayout(productPanel);
        productPanel.setLayout(productPanelLayout);
        productPanelLayout.setHorizontalGroup(
            productPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        productPanelLayout.setVerticalGroup(
            productPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        productScroll.setViewportView(productPanel);

        pnlCart.setBackground(new java.awt.Color(204, 204, 204));
        pnlCart.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        javax.swing.GroupLayout cartPanelLayout = new javax.swing.GroupLayout(cartPanel);
        cartPanel.setLayout(cartPanelLayout);
        cartPanelLayout.setHorizontalGroup(
            cartPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        cartPanelLayout.setVerticalGroup(
            cartPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        cartScroll.setViewportView(cartPanel);

        pnlCart.add(cartScroll, new org.netbeans.lib.awtextra.AbsoluteConstraints(-10, -10, 290, 320));

        subtotalLabel.setText("Subtotal: Php 0.00");
        pnlCart.add(subtotalLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 310, 250, 18));

        discountLabel.setText("Discount: Php 0.00");
        pnlCart.add(discountLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 330, 250, 18));

        totalLabel.setText("Total Amount Due: Php 0.00");
        pnlCart.add(totalLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 350, 250, 18));

        btnSales.setBackground(new java.awt.Color(255, 213, 79));
        btnSales.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        btnSales.setText("Sales History");
        btnSales.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnSalesMouseClicked(evt);
            }
        });
        btnSales.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSalesActionPerformed(evt);
            }
        });

        btnCheckout.setBackground(new java.awt.Color(255, 213, 79));
        btnCheckout.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        btnCheckout.setText("Checkout");
        btnCheckout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCheckoutActionPerformed(evt);
            }
        });

        btnProducts.setBackground(new java.awt.Color(255, 213, 79));
        btnProducts.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        btnProducts.setText("Products");
        btnProducts.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnProductsMouseClicked(evt);
            }
        });

        Time.setBackground(new java.awt.Color(255, 255, 255));
        Time.setForeground(new java.awt.Color(95, 167, 208));
        Time.setText("jLabel6");
        Time.setOpaque(true);

        Date.setForeground(new java.awt.Color(102, 102, 102));
        Date.setText("jLabel6");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlHeader, javax.swing.GroupLayout.PREFERRED_SIZE, 900, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 590, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(productScroll, javax.swing.GroupLayout.PREFERRED_SIZE, 590, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(10, 10, 10)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(Time, javax.swing.GroupLayout.PREFERRED_SIZE, 58, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(Date))
                        .addGap(60, 60, 60)
                        .addComponent(btnSales, javax.swing.GroupLayout.PREFERRED_SIZE, 162, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnProducts, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pnlCart, javax.swing.GroupLayout.PREFERRED_SIZE, 270, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(60, 60, 60)
                        .addComponent(btnCheckout, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pnlHeader, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(txtSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(5, 5, 5)
                        .addComponent(productScroll, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(33, 33, 33)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addComponent(Time))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(btnSales)
                                    .addComponent(btnProducts, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(0, 0, Short.MAX_VALUE)))
                        .addGap(0, 0, 0)
                        .addComponent(Date))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(10, 10, 10)
                        .addComponent(pnlCart, javax.swing.GroupLayout.PREFERRED_SIZE, 370, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnCheckout, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addGap(10, 10, 10))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnCheckoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCheckoutActionPerformed
        // TODO add your handling code here:
        checkout();
    }//GEN-LAST:event_btnCheckoutActionPerformed

    private void btnSalesMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnSalesMouseClicked
        // TODO add your handling code here:
        salesHistory.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnSalesMouseClicked

    private void btnProductsMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnProductsMouseClicked
        // TODO add your handling code here:
        salesHistory.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnProductsMouseClicked

    private void btnSalesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSalesActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnSalesActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
        new Registry().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton1ActionPerformed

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
              // new ProductCartFrame().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel Date;
    private javax.swing.JLabel Time;
    private javax.swing.JButton btnCheckout;
    private javax.swing.JButton btnProducts;
    private javax.swing.JButton btnSales;
    private javax.swing.JPanel cartPanel;
    private javax.swing.JScrollPane cartScroll;
    private javax.swing.JLabel discountLabel;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel lblCartTitle;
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
