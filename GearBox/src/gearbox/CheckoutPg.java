package gearbox;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;


public class CheckoutPg extends javax.swing.JFrame {

    private int userId;
    private DefaultTableModel cartModel;

    // Inner class for session
    public static class LoggedUserSession {
        public static int userID;
        public static String username;

        public static void setUser(int id, String name) {
            userID = id;
            username = name;
        }

        public static int getUserId() {
            return userID;
        }

        public static void clearSession() {
            userID = 0; 
            username = null;
        }
    }

    public CheckoutPg(int userId, DefaultTableModel cartModel) {
        initComponents();
        this.userId = userId;
        this.cartModel = cartModel;
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        paymentGroup = new javax.swing.ButtonGroup();
        ChkBg = new javax.swing.JPanel();
        lblpayment = new javax.swing.JLabel();
        rdbtnVISA = new javax.swing.JRadioButton();
        rdbtnMC = new javax.swing.JRadioButton();
        lbldetails = new javax.swing.JLabel();
        lblcountry = new javax.swing.JLabel();
        Chkname = new javax.swing.JTextField();
        lblname = new javax.swing.JLabel();
        cmbcountry = new javax.swing.JComboBox<>();
        lblCDnum = new javax.swing.JLabel();
        ChkCDnum = new javax.swing.JTextField();
        lblexpdate = new javax.swing.JLabel();
        cmbmon = new javax.swing.JComboBox<>();
        cmbday = new javax.swing.JComboBox<>();
        btnChkPay = new javax.swing.JButton();
        lblplsselect = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        ChkBg.setBackground(new java.awt.Color(102, 102, 102));

        lblpayment.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblpayment.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblpayment.setText("Payment");
        lblpayment.setToolTipText("");

        paymentGroup.add(rdbtnVISA);

        paymentGroup.add(rdbtnMC);
        rdbtnMC.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rdbtnMCActionPerformed(evt);
            }
        });

        lbldetails.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbldetails.setText("Selected Payment Details");
        lbldetails.setToolTipText("");

        lblcountry.setText("Country");

        lblname.setText("Full Name");

        cmbcountry.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Sri Lanka", "Canada", "Japan", "Australia", "Germany", "United States", "United Kingdom", "New Zealand", "Switzerland", "Norway", "Singapore", "Finland", "Sweden", "Ireland", "Netherlands" }));
        cmbcountry.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbcountryActionPerformed(evt);
            }
        });

        lblCDnum.setText("Card Number");

        lblexpdate.setText("Expiration Date");

        cmbmon.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12" }));

        cmbday.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31" }));

        btnChkPay.setBackground(new java.awt.Color(0, 204, 255));
        btnChkPay.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnChkPay.setForeground(new java.awt.Color(102, 102, 102));
        btnChkPay.setText("Pay");
        btnChkPay.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnChkPayActionPerformed(evt);
            }
        });

        lblplsselect.setText("Please select a Payment Method");

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/VISA-Logo-2006_1.png"))); // NOI18N

        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/MasterCard_Logo.svg.png"))); // NOI18N
        jLabel2.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);

        javax.swing.GroupLayout ChkBgLayout = new javax.swing.GroupLayout(ChkBg);
        ChkBg.setLayout(ChkBgLayout);
        ChkBgLayout.setHorizontalGroup(
            ChkBgLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, ChkBgLayout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(btnChkPay, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(63, 63, 63))
            .addGroup(ChkBgLayout.createSequentialGroup()
                .addGroup(ChkBgLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(ChkBgLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(lblpayment, javax.swing.GroupLayout.PREFERRED_SIZE, 107, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(ChkBgLayout.createSequentialGroup()
                        .addGroup(ChkBgLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(ChkBgLayout.createSequentialGroup()
                                .addGap(79, 79, 79)
                                .addComponent(lblname, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(192, 192, 192))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, ChkBgLayout.createSequentialGroup()
                                .addContainerGap()
                                .addGroup(ChkBgLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblCDnum, javax.swing.GroupLayout.PREFERRED_SIZE, 134, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(Chkname, javax.swing.GroupLayout.PREFERRED_SIZE, 320, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(ChkCDnum, javax.swing.GroupLayout.PREFERRED_SIZE, 271, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(16, 16, 16)))
                        .addGroup(ChkBgLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblcountry, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cmbcountry, javax.swing.GroupLayout.PREFERRED_SIZE, 167, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(ChkBgLayout.createSequentialGroup()
                                .addGap(14, 14, 14)
                                .addGroup(ChkBgLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblexpdate)
                                    .addGroup(ChkBgLayout.createSequentialGroup()
                                        .addComponent(cmbmon, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(cmbday, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))))
                    .addGroup(ChkBgLayout.createSequentialGroup()
                        .addGap(38, 38, 38)
                        .addComponent(lblplsselect))
                    .addGroup(ChkBgLayout.createSequentialGroup()
                        .addGap(47, 47, 47)
                        .addGroup(ChkBgLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lbldetails, javax.swing.GroupLayout.PREFERRED_SIZE, 232, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(ChkBgLayout.createSequentialGroup()
                                .addComponent(rdbtnVISA)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(rdbtnMC)
                                .addGap(18, 18, 18)
                                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addContainerGap(81, Short.MAX_VALUE))
        );
        ChkBgLayout.setVerticalGroup(
            ChkBgLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(ChkBgLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblpayment, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(ChkBgLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(ChkBgLayout.createSequentialGroup()
                        .addComponent(lblplsselect, javax.swing.GroupLayout.PREFERRED_SIZE, 13, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(ChkBgLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(rdbtnVISA, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(rdbtnMC, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(59, 59, 59)
                        .addComponent(lbldetails, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(26, 26, 26)
                        .addGroup(ChkBgLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblcountry)
                            .addComponent(lblname))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(ChkBgLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(cmbcountry, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(Chkname, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(52, 52, 52)
                        .addGroup(ChkBgLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblCDnum)
                            .addComponent(lblexpdate))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(ChkBgLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(ChkCDnum, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cmbmon, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cmbday, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnChkPay, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(34, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(ChkBg, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(ChkBg, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void rdbtnMCActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rdbtnMCActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_rdbtnMCActionPerformed

    private void cmbcountryActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbcountryActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbcountryActionPerformed

    private void btnChkPayActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnChkPayActionPerformed
        String fullname = Chkname.getText().trim();
        String country = cmbcountry.getSelectedItem().toString();
        String cardNumber = ChkCDnum.getText().trim();
        String expMonth = cmbmon.getSelectedItem().toString();
        String expDay = cmbday.getSelectedItem().toString();

        String paymentMethod = rdbtnVISA.isSelected() ? "VISA" : (rdbtnMC.isSelected() ? "MasterCard" : "");

        if (fullname.isEmpty() || cardNumber.isEmpty() || paymentMethod.isEmpty()) {
            JOptionPane.showMessageDialog(this, "⚠️ Please fill all fields and select a payment method!");
            return;
        }

        try (Connection conn = DBConnection.getConnection()) {
            String sql = """
                INSERT INTO purchases (user_id, fullname, country, method, card_number, exp_date, purchase_date)
                VALUES (?, ?, ?, ?, ?, ?, ?)
                """;

            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setInt(1, LoggedUserSession.getUserId());
            pst.setString(2, fullname);
            pst.setString(3, country);
            pst.setString(4, paymentMethod);
            pst.setString(5, cardNumber);
            pst.setString(6, expMonth + "/" + expDay);
            pst.setTimestamp(7, new java.sql.Timestamp(System.currentTimeMillis()));

            pst.executeUpdate();

            JOptionPane.showMessageDialog(this, "✅ Payment successful!");
            this.dispose();
            
            homePg home= new homePg();
            home.setVisible(true);

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "❌ Database Error: " + e.getMessage());
        }
    }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
        // Simulate a logged-in user for testing
        LoggedUserSession.setUser(1, "TestUser");

        javax.swing.table.DefaultTableModel dummyModel = new javax.swing.table.DefaultTableModel();
        CheckoutPg checkout = new CheckoutPg(LoggedUserSession.getUserId(), dummyModel);
        checkout.setVisible(true);
    });
        
    }//GEN-LAST:event_btnChkPayActionPerformed



    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel ChkBg;
    private javax.swing.JTextField ChkCDnum;
    private javax.swing.JTextField Chkname;
    private javax.swing.JButton btnChkPay;
    private javax.swing.JComboBox<String> cmbcountry;
    private javax.swing.JComboBox<String> cmbday;
    private javax.swing.JComboBox<String> cmbmon;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel lblCDnum;
    private javax.swing.JLabel lblcountry;
    private javax.swing.JLabel lbldetails;
    private javax.swing.JLabel lblexpdate;
    private javax.swing.JLabel lblname;
    private javax.swing.JLabel lblpayment;
    private javax.swing.JLabel lblplsselect;
    private javax.swing.ButtonGroup paymentGroup;
    private javax.swing.JRadioButton rdbtnMC;
    private javax.swing.JRadioButton rdbtnVISA;
    // End of variables declaration//GEN-END:variables
}
