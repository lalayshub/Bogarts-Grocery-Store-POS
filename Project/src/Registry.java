
import Logic.Clock;
import Logic.FileHandler;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class Registry extends javax.swing.JFrame {

    public Registry() {
        initComponents();
        lblError.setVisible(false);
        setLocationRelativeTo(null);//places the window in the center
        pack();//adjusts the window based on the size of my frame

    }
    //displays the local date/time
    private void messageDialog() {
        JLabel lblToday = new JLabel("Today is", SwingConstants.CENTER);
        JLabel date = new JLabel("", SwingConstants.CENTER);
        JLabel time = new JLabel("", SwingConstants.CENTER);

        JPanel panel = new JPanel(new GridLayout(3, 2));
        panel.add(lblToday);
        panel.add(time);
        panel.add(date);

        lblToday.setFont(new Font("Segoe", Font.PLAIN, 16));
        time.setFont(new Font("Segoe", Font.PLAIN, 14));
        date.setFont(new Font("Segoe", Font.PLAIN, 14));

        time.setForeground(Color.BLUE);
        Clock.startClock(time, date);
        JOptionPane.showMessageDialog(this, panel,"Welcome", JOptionPane.PLAIN_MESSAGE);

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        pnlBorder = new javax.swing.JPanel();
        pnlColoredRec = new javax.swing.JPanel();
        lblShop = new javax.swing.JLabel();
        btnLogIn = new javax.swing.JButton();
        lblPass = new javax.swing.JLabel();
        txtFieldCashier = new javax.swing.JTextField();
        lblLogin = new javax.swing.JLabel();
        txtFieldPass = new javax.swing.JPasswordField();
        lblError = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        pnlBorder.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 4, true));
        pnlBorder.setMaximumSize(new java.awt.Dimension(898, 552));
        pnlBorder.setMinimumSize(new java.awt.Dimension(898, 552));

        pnlColoredRec.setBackground(new java.awt.Color(95, 167, 208));

        lblShop.setBackground(new java.awt.Color(95, 167, 208));
        lblShop.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblShop.setForeground(new java.awt.Color(255, 255, 255));
        lblShop.setText("Bogart's Grocery Store");

        javax.swing.GroupLayout pnlColoredRecLayout = new javax.swing.GroupLayout(pnlColoredRec);
        pnlColoredRec.setLayout(pnlColoredRecLayout);
        pnlColoredRecLayout.setHorizontalGroup(
            pnlColoredRecLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlColoredRecLayout.createSequentialGroup()
                .addContainerGap(349, Short.MAX_VALUE)
                .addComponent(lblShop)
                .addGap(348, 348, 348))
        );
        pnlColoredRecLayout.setVerticalGroup(
            pnlColoredRecLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlColoredRecLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblShop)
                .addContainerGap(14, Short.MAX_VALUE))
        );

        btnLogIn.setBackground(new java.awt.Color(95, 167, 208));
        btnLogIn.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnLogIn.setForeground(new java.awt.Color(255, 255, 255));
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
        txtFieldPass.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtFieldPassKeyTyped(evt);
            }
        });

        lblError.setFont(new java.awt.Font("Segoe UI", 2, 10)); // NOI18N
        lblError.setForeground(new java.awt.Color(255, 51, 51));
        lblError.setText("*Incorrect password or username.");

        javax.swing.GroupLayout pnlBorderLayout = new javax.swing.GroupLayout(pnlBorder);
        pnlBorder.setLayout(pnlBorderLayout);
        pnlBorderLayout.setHorizontalGroup(
            pnlBorderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlColoredRec, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlBorderLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(pnlBorderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlBorderLayout.createSequentialGroup()
                        .addGroup(pnlBorderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblPass, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(lblLogin, javax.swing.GroupLayout.Alignment.TRAILING))
                        .addGap(18, 18, 18)
                        .addGroup(pnlBorderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtFieldCashier, javax.swing.GroupLayout.PREFERRED_SIZE, 240, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtFieldPass, javax.swing.GroupLayout.PREFERRED_SIZE, 240, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblError))
                        .addGap(275, 275, 275))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlBorderLayout.createSequentialGroup()
                        .addComponent(btnLogIn)
                        .addGap(403, 403, 403))))
        );
        pnlBorderLayout.setVerticalGroup(
            pnlBorderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlBorderLayout.createSequentialGroup()
                .addComponent(pnlColoredRec, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(118, 118, 118)
                .addGroup(pnlBorderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtFieldCashier, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblLogin))
                .addGap(50, 50, 50)
                .addGroup(pnlBorderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblPass)
                    .addComponent(txtFieldPass, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblError)
                .addGap(63, 63, 63)
                .addComponent(btnLogIn)
                .addContainerGap(148, Short.MAX_VALUE))
        );

        txtFieldCashier.getAccessibleContext().setAccessibleName("");
        lblError.getAccessibleContext().setAccessibleDescription("");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(pnlBorder, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(pnlBorder, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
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
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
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
                messageDialog();
                new ProductCartFrame(false, idBox).setVisible(true);//naka-boolean para if !isAdmin hay di mag-gana kat mga buttons nga para sa admin lang
                this.dispose();
            } else if (idBox.equals("Admin")) {
                messageDialog();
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
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JLabel lblError;
    private javax.swing.JLabel lblLogin;
    private javax.swing.JLabel lblPass;
    private javax.swing.JLabel lblShop;
    private javax.swing.JPanel pnlBorder;
    private javax.swing.JPanel pnlColoredRec;
    private javax.swing.JTextField txtFieldCashier;
    private javax.swing.JPasswordField txtFieldPass;
    // End of variables declaration//GEN-END:variables
}
