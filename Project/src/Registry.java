
import Logic.Clock;
import Logic.FileHandler;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class Registry extends javax.swing.JFrame {

    public Registry() {
        initComponents();
        setResizable(false);
        setTitle("Login");
        ImageIcon logo = new ImageIcon("C:/Users/Client/Downloads/Glossy DailyPick Grocery Badge.png");
        setIconImage(logo.getImage());
        lblError.setVisible(false);//hides error message at startup
        ((javax.swing.GroupLayout)pnlBorder.getLayout()).setHonorsVisibility(lblError, false);
        setLocationRelativeTo(null);//places the window in the center
        pack();//adjusts the window based on the size of my frame

    }

    //displays the local date/time
    private void welcomeDialog() {
        JLabel lblToday = new JLabel("Today is", SwingConstants.CENTER);
        JLabel date = new JLabel("", SwingConstants.CENTER);
        JLabel time = new JLabel("", SwingConstants.CENTER);

        JPanel panel = new JPanel(new GridLayout(3, 2));
        panel.add(lblToday);
        panel.add(time);
        panel.add(date);

        lblToday.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        time.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        date.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        time.setForeground(Color.BLUE);
        Clock.startClock(time, date);
        JOptionPane.showMessageDialog(this, panel, "Welcome", JOptionPane.PLAIN_MESSAGE);

    }

    private boolean enterInitialAmount() {
        //check first if new day or same day before asking for a new cash fund or just showing the current cash fund
        FileHandler file = new FileHandler();

        if (file.newDay()) {
            String input = JOptionPane.showInputDialog(this, "Enter Initial Cash Fund (Php):", "Cash Fund", JOptionPane.PLAIN_MESSAGE);

            if (input == null || input.trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Initial cash fund is required!");
                return false;
            }
            try {
                double amount = Double.parseDouble(input);

                if (amount < 0) {
                    JOptionPane.showMessageDialog(this, "Invalid amount!");
                    return false;
                }

                file.initialAmount(amount);

                JOptionPane.showMessageDialog(this, "Initial Cash Fund: Php " + String.format("%,.2f", amount));
                return true;

            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Please enter a valid amount!");
                return false;
            }
        } else {
            //if same day login and initialamount is already entered prior to the next program run
            double amount = file.loadInitialAmount();
            JOptionPane.showMessageDialog(this, "Current Cash Balance: Php " + String.format("%.2f", amount));
            return true;
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        pnlBorder = new javax.swing.JPanel();
        pnlColoredRec = new javax.swing.JPanel();
        btnLogIn = new javax.swing.JButton();
        lblPass = new javax.swing.JLabel();
        txtFieldCashier = new javax.swing.JTextField();
        lblLogin = new javax.swing.JLabel();
        txtFieldPass = new javax.swing.JPasswordField();
        lblError = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        pnlBorder.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 4, true));
        pnlBorder.setMinimumSize(new java.awt.Dimension(0, 0));

        pnlColoredRec.setBackground(new java.awt.Color(0, 47, 108));

        javax.swing.GroupLayout pnlColoredRecLayout = new javax.swing.GroupLayout(pnlColoredRec);
        pnlColoredRec.setLayout(pnlColoredRecLayout);
        pnlColoredRecLayout.setHorizontalGroup(
            pnlColoredRecLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 892, Short.MAX_VALUE)
        );
        pnlColoredRecLayout.setVerticalGroup(
            pnlColoredRecLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 45, Short.MAX_VALUE)
        );

        btnLogIn.setBackground(new java.awt.Color(255, 213, 79));
        btnLogIn.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        btnLogIn.setText("Log in");
        btnLogIn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLogInActionPerformed(evt);
            }
        });

        lblPass.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblPass.setText("Password:");

        txtFieldCashier.setBackground(new java.awt.Color(217, 217, 217));
        txtFieldCashier.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtFieldCashier.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtFieldCashierKeyTyped(evt);
            }
        });

        lblLogin.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblLogin.setText("Log in ID: ");

        txtFieldPass.setBackground(new java.awt.Color(217, 217, 217));
        txtFieldPass.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtFieldPass.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtFieldPassActionPerformed(evt);
            }
        });
        txtFieldPass.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtFieldPassKeyTyped(evt);
            }
        });

        lblError.setFont(new java.awt.Font("Segoe UI", 2, 10)); // NOI18N
        lblError.setForeground(new java.awt.Color(255, 51, 51));
        lblError.setText("*Incorrect password or id.");

        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Glossy DailyPick Grocery Badge (1).png"))); // NOI18N
        jLabel1.setMaximumSize(new java.awt.Dimension(80, 80));
        jLabel1.setMinimumSize(new java.awt.Dimension(80, 80));
        jLabel1.setPreferredSize(new java.awt.Dimension(80, 80));

        javax.swing.GroupLayout pnlBorderLayout = new javax.swing.GroupLayout(pnlBorder);
        pnlBorder.setLayout(pnlBorderLayout);
        pnlBorderLayout.setHorizontalGroup(
            pnlBorderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlColoredRec, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(pnlBorderLayout.createSequentialGroup()
                .addGap(299, 299, 299)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 309, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlBorderLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(pnlBorderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlBorderLayout.createSequentialGroup()
                        .addGroup(pnlBorderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblLogin)
                            .addComponent(lblPass))
                        .addGap(18, 18, 18)
                        .addGroup(pnlBorderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtFieldCashier, javax.swing.GroupLayout.PREFERRED_SIZE, 240, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblError)
                            .addComponent(txtFieldPass, javax.swing.GroupLayout.PREFERRED_SIZE, 240, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(306, 306, 306))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlBorderLayout.createSequentialGroup()
                        .addComponent(btnLogIn)
                        .addGap(393, 393, 393))))
        );
        pnlBorderLayout.setVerticalGroup(
            pnlBorderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlBorderLayout.createSequentialGroup()
                .addComponent(pnlColoredRec, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, 235, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addGroup(pnlBorderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtFieldCashier, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblLogin))
                .addGap(19, 19, 19)
                .addGroup(pnlBorderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblPass)
                    .addComponent(txtFieldPass, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblError, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnLogIn)
                .addGap(62, 62, 62))
        );

        txtFieldCashier.getAccessibleContext().setAccessibleName("");
        lblError.getAccessibleContext().setAccessibleDescription("");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(pnlBorder, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(pnlBorder, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnLogInActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLogInActionPerformed

        String idBox = txtFieldCashier.getText().trim();
        String passBox = new String(txtFieldPass.getPassword()).trim();//converts the typed password into string

        FileHandler file = new FileHandler();

        //to check whether the credentials match what is entered
        if (file.checkCredentials(idBox, passBox)) {
            if (idBox.equals("Cashier")) {
                welcomeDialog();
                if (enterInitialAmount()) {
                    ProductCartFrame cart = new ProductCartFrame(false, idBox);//naka-boolean para if !isAdmin hay di mag-gana kat mga buttons nga para sa admin lang
                    cart.setVisible(true);
                    this.dispose();
                }

            } else if (idBox.equals("Admin")) {
                welcomeDialog();
                new ProductCartFrame(true, idBox).setVisible(true);//admin buttons/functions available
                this.dispose();
            }
        } else {
            lblError.setVisible(true);//if the credentials entered is wrong
        }

    }//GEN-LAST:event_btnLogInActionPerformed

    private void txtFieldCashierKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtFieldCashierKeyTyped
        lblError.setVisible(false);//if mag-type again si user hay ma-hide uman kat error msg
    }//GEN-LAST:event_txtFieldCashierKeyTyped

    private void txtFieldPassKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtFieldPassKeyTyped
        lblError.setVisible(false);
    }//GEN-LAST:event_txtFieldPassKeyTyped

    private void txtFieldPassActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtFieldPassActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtFieldPassActionPerformed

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
            java.util.logging.Logger.getLogger(Registry.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Registry.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Registry.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Registry.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Registry().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnLogIn;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JLabel lblError;
    private javax.swing.JLabel lblLogin;
    private javax.swing.JLabel lblPass;
    private javax.swing.JPanel pnlBorder;
    private javax.swing.JPanel pnlColoredRec;
    private javax.swing.JTextField txtFieldCashier;
    private javax.swing.JPasswordField txtFieldPass;
    // End of variables declaration//GEN-END:variables
}
