package gearbox;

import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class homePg extends javax.swing.JFrame {

    // === CART SYSTEM ===
    private double totalPrice = 0.0;
    
    public homePg() {
    initComponents(); // Builds your UI
}

    //️ Add selected game to cart
// 🛍️ Add selected game to cart
private void addToCart(String gameName, double price) {
     DefaultTableModel cartModel = (DefaultTableModel) tblCheckout.getModel();

    // Add the game as a new row in the cart
    cartModel.addRow(new Object[]{gameName, 1, price}); // Columns: Game, Quantity, Price

    // Update total price
    totalPrice += price;

    // Update the label to show the total
    lbltotal.setText(String.format("$%.2f", totalPrice));

    // Show a message
    JOptionPane.showMessageDialog(this, "🛒 Added to Cart: " + gameName);
}


    // Update total label
    private void updateTotal() {
        javax.swing.table.DefaultTableModel model =
                (javax.swing.table.DefaultTableModel) tblCheckout.getModel();
        totalPrice = 0.0;

        for (int i = 0; i < model.getRowCount(); i++) {
            double rowTotal = Double.parseDouble(model.getValueAt(i, 3).toString());
            totalPrice += rowTotal;
        }

        lbltotal.setText("Total: $" + String.format("%.2f", totalPrice));
        
        // 🧮 Update the label to show the total
        lbltotal.setText(String.format("$%.2f", totalPrice));
    }

   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Forza = new javax.swing.JLabel();
        Panel1Bg = new javax.swing.JPanel();
        jTabbedPaneMainContain = new javax.swing.JTabbedPane();
        yourlibrary = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        StorePg = new javax.swing.JPanel();
        GamesScrllContainer = new javax.swing.JScrollPane();
        GameScrllPanel = new javax.swing.JPanel();
        btnAddcartGR = new javax.swing.JButton();
        btnWishlistFH = new javax.swing.JButton();
        GR = new javax.swing.JLabel();
        forza = new javax.swing.JLabel();
        SS = new javax.swing.JLabel();
        HK = new javax.swing.JLabel();
        btnWishlistHK = new javax.swing.JButton();
        btnWishlistGR = new javax.swing.JButton();
        btnWishlistSS = new javax.swing.JButton();
        btnAddcartFH = new javax.swing.JButton();
        btnAddcartHK = new javax.swing.JButton();
        btnAddcartSS = new javax.swing.JButton();
        Checkout = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblCheckout = new javax.swing.JTable();
        btnCheckout = new javax.swing.JButton();
        lbltotal = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();

        Forza.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/ForzaHorizon.jpg"))); // NOI18N

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jTabbedPaneMainContain.setBackground(new java.awt.Color(102, 102, 102));
        jTabbedPaneMainContain.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 204, 204)));
        jTabbedPaneMainContain.setForeground(new java.awt.Color(153, 153, 153));

        jPanel1.setBackground(new java.awt.Color(102, 102, 102));

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/gearimggray.jpg"))); // NOI18N

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 545, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 570, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        javax.swing.GroupLayout yourlibraryLayout = new javax.swing.GroupLayout(yourlibrary);
        yourlibrary.setLayout(yourlibraryLayout);
        yourlibraryLayout.setHorizontalGroup(
            yourlibraryLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        yourlibraryLayout.setVerticalGroup(
            yourlibraryLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(yourlibraryLayout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        jTabbedPaneMainContain.addTab("Library", yourlibrary);

        StorePg.setBackground(new java.awt.Color(102, 102, 102));

        GamesScrllContainer.setBackground(new java.awt.Color(102, 102, 102));
        GamesScrllContainer.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_ALWAYS);

        GameScrllPanel.setBackground(new java.awt.Color(102, 102, 102));

        btnAddcartGR.setBackground(new java.awt.Color(0, 204, 255));
        btnAddcartGR.setForeground(new java.awt.Color(102, 102, 102));
        btnAddcartGR.setText("Add To Cart");
        btnAddcartGR.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddcartGRActionPerformed(evt);
            }
        });

        btnWishlistFH.setBackground(new java.awt.Color(0, 204, 255));
        btnWishlistFH.setForeground(new java.awt.Color(102, 102, 102));
        btnWishlistFH.setText("WishList");
        btnWishlistFH.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnWishlistFHActionPerformed(evt);
            }
        });

        GR.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/GhostRunner.jpg"))); // NOI18N
        GR.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 204, 204), 2));

        forza.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/ForzaHorizon.jpg"))); // NOI18N
        forza.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 204, 204), 2));

        SS.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/SilkSong.jpg"))); // NOI18N
        SS.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 204, 204), 2));

        HK.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/HollowKnight.jpg"))); // NOI18N
        HK.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 204, 204), 2));

        btnWishlistHK.setBackground(new java.awt.Color(0, 204, 255));
        btnWishlistHK.setForeground(new java.awt.Color(102, 102, 102));
        btnWishlistHK.setText("WishList");
        btnWishlistHK.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnWishlistHKActionPerformed(evt);
            }
        });

        btnWishlistGR.setBackground(new java.awt.Color(0, 204, 255));
        btnWishlistGR.setForeground(new java.awt.Color(102, 102, 102));
        btnWishlistGR.setText("WishList");
        btnWishlistGR.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnWishlistGRActionPerformed(evt);
            }
        });

        btnWishlistSS.setBackground(new java.awt.Color(0, 204, 255));
        btnWishlistSS.setForeground(new java.awt.Color(102, 102, 102));
        btnWishlistSS.setText("WishList");
        btnWishlistSS.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnWishlistSSActionPerformed(evt);
            }
        });

        btnAddcartFH.setBackground(new java.awt.Color(0, 204, 255));
        btnAddcartFH.setForeground(new java.awt.Color(102, 102, 102));
        btnAddcartFH.setText("Add To Cart");
        btnAddcartFH.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddcartFHActionPerformed(evt);
            }
        });

        btnAddcartHK.setBackground(new java.awt.Color(0, 204, 255));
        btnAddcartHK.setForeground(new java.awt.Color(102, 102, 102));
        btnAddcartHK.setText("Add To Cart");
        btnAddcartHK.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddcartHKActionPerformed(evt);
            }
        });

        btnAddcartSS.setBackground(new java.awt.Color(0, 204, 255));
        btnAddcartSS.setForeground(new java.awt.Color(102, 102, 102));
        btnAddcartSS.setText("Add To Cart");
        btnAddcartSS.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddcartSSActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout GameScrllPanelLayout = new javax.swing.GroupLayout(GameScrllPanel);
        GameScrllPanel.setLayout(GameScrllPanelLayout);
        GameScrllPanelLayout.setHorizontalGroup(
            GameScrllPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(GameScrllPanelLayout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(GameScrllPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(SS, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(GameScrllPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(GR, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                        .addComponent(forza, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(HK, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)))
                .addGroup(GameScrllPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(GameScrllPanelLayout.createSequentialGroup()
                        .addGap(42, 42, 42)
                        .addGroup(GameScrllPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnAddcartGR, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnWishlistFH, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnWishlistHK, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnWishlistGR, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnAddcartFH, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnAddcartHK, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(GameScrllPanelLayout.createSequentialGroup()
                        .addGap(38, 38, 38)
                        .addGroup(GameScrllPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnWishlistSS, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnAddcartSS, javax.swing.GroupLayout.DEFAULT_SIZE, 136, Short.MAX_VALUE))))
                .addGap(150, 150, 150))
        );
        GameScrllPanelLayout.setVerticalGroup(
            GameScrllPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(GameScrllPanelLayout.createSequentialGroup()
                .addGroup(GameScrllPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(GameScrllPanelLayout.createSequentialGroup()
                        .addGap(67, 67, 67)
                        .addComponent(btnWishlistFH)
                        .addGap(18, 18, 18)
                        .addComponent(btnAddcartFH))
                    .addGroup(GameScrllPanelLayout.createSequentialGroup()
                        .addGap(19, 19, 19)
                        .addComponent(forza, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGroup(GameScrllPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(GameScrllPanelLayout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(GR))
                    .addGroup(GameScrllPanelLayout.createSequentialGroup()
                        .addGap(34, 34, 34)
                        .addComponent(btnWishlistGR)
                        .addGap(18, 18, 18)
                        .addComponent(btnAddcartGR)))
                .addGroup(GameScrllPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(GameScrllPanelLayout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(HK, javax.swing.GroupLayout.PREFERRED_SIZE, 249, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(GameScrllPanelLayout.createSequentialGroup()
                        .addGap(55, 55, 55)
                        .addComponent(btnWishlistHK)
                        .addGap(18, 18, 18)
                        .addComponent(btnAddcartHK)))
                .addGroup(GameScrllPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(GameScrllPanelLayout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(SS))
                    .addGroup(GameScrllPanelLayout.createSequentialGroup()
                        .addGap(32, 32, 32)
                        .addComponent(btnWishlistSS)
                        .addGap(18, 18, 18)
                        .addComponent(btnAddcartSS)))
                .addContainerGap(25, Short.MAX_VALUE))
        );

        GamesScrllContainer.setViewportView(GameScrllPanel);

        javax.swing.GroupLayout StorePgLayout = new javax.swing.GroupLayout(StorePg);
        StorePg.setLayout(StorePgLayout);
        StorePgLayout.setHorizontalGroup(
            StorePgLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(GamesScrllContainer, javax.swing.GroupLayout.DEFAULT_SIZE, 545, Short.MAX_VALUE)
        );
        StorePgLayout.setVerticalGroup(
            StorePgLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(GamesScrllContainer, javax.swing.GroupLayout.DEFAULT_SIZE, 574, Short.MAX_VALUE)
        );

        jTabbedPaneMainContain.addTab("Game Store", StorePg);

        Checkout.setBackground(new java.awt.Color(102, 102, 102));

        tblCheckout.setBackground(new java.awt.Color(102, 102, 102));
        tblCheckout.setFont(new java.awt.Font("Segoe UI Black", 0, 12)); // NOI18N
        tblCheckout.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Game", "Quantity", "Price"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.Double.class, java.lang.Integer.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tblCheckout);

        btnCheckout.setBackground(new java.awt.Color(0, 204, 255));
        btnCheckout.setFont(new java.awt.Font("Segoe UI Black", 1, 14)); // NOI18N
        btnCheckout.setForeground(new java.awt.Color(102, 102, 102));
        btnCheckout.setText("Check-Out");
        btnCheckout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCheckoutActionPerformed(evt);
            }
        });

        lbltotal.setFont(new java.awt.Font("Segoe UI Black", 1, 24)); // NOI18N
        lbltotal.setForeground(new java.awt.Color(0, 0, 0));
        lbltotal.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lbltotal.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        jLabel1.setBackground(new java.awt.Color(102, 102, 102));
        jLabel1.setFont(new java.awt.Font("Segoe UI Black", 1, 24)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel1.setText("Total=");

        javax.swing.GroupLayout CheckoutLayout = new javax.swing.GroupLayout(Checkout);
        Checkout.setLayout(CheckoutLayout);
        CheckoutLayout.setHorizontalGroup(
            CheckoutLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(CheckoutLayout.createSequentialGroup()
                .addGroup(CheckoutLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addGroup(CheckoutLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(btnCheckout)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbltotal, javax.swing.GroupLayout.PREFERRED_SIZE, 104, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 93, Short.MAX_VALUE))
        );
        CheckoutLayout.setVerticalGroup(
            CheckoutLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(CheckoutLayout.createSequentialGroup()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 234, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(CheckoutLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(CheckoutLayout.createSequentialGroup()
                        .addGap(23, 23, 23)
                        .addComponent(btnCheckout, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(CheckoutLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(CheckoutLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lbltotal, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(281, Short.MAX_VALUE))
        );

        jTabbedPaneMainContain.addTab("Checkout", Checkout);

        javax.swing.GroupLayout Panel1BgLayout = new javax.swing.GroupLayout(Panel1Bg);
        Panel1Bg.setLayout(Panel1BgLayout);
        Panel1BgLayout.setHorizontalGroup(
            Panel1BgLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jTabbedPaneMainContain, javax.swing.GroupLayout.Alignment.TRAILING)
        );
        Panel1BgLayout.setVerticalGroup(
            Panel1BgLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jTabbedPaneMainContain, javax.swing.GroupLayout.PREFERRED_SIZE, 604, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Panel1Bg, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(Panel1Bg, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnAddcartGRActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddcartGRActionPerformed
        addToCart("GhostRunner", 19.99);
    }//GEN-LAST:event_btnAddcartGRActionPerformed

    private void btnWishlistFHActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnWishlistFHActionPerformed
       // Wishlist button for FH clicked
    System.out.println("Wishlist FH button clicked!");
    }//GEN-LAST:event_btnWishlistFHActionPerformed

    private void btnWishlistHKActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnWishlistHKActionPerformed
         // Wishlist button for HK clicked
    System.out.println("Wishlist HK button clicked!");
    }//GEN-LAST:event_btnWishlistHKActionPerformed

    private void btnWishlistGRActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnWishlistGRActionPerformed
         // Wishlist button for GR clicked
    System.out.println("Wishlist GR button clicked!");
    }//GEN-LAST:event_btnWishlistGRActionPerformed

    private void btnWishlistSSActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnWishlistSSActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnWishlistSSActionPerformed

    private void btnAddcartFHActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddcartFHActionPerformed
       addToCart("Forza Horizon 5", 39.99);
    }//GEN-LAST:event_btnAddcartFHActionPerformed

    private void btnAddcartHKActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddcartHKActionPerformed
         addToCart("Hollow Knight", 10.99);
    }//GEN-LAST:event_btnAddcartHKActionPerformed

    private void btnAddcartSSActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddcartSSActionPerformed
         addToCart("SilkSong", 20.01);
    }//GEN-LAST:event_btnAddcartSSActionPerformed

    private void btnCheckoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCheckoutActionPerformed
         int userId = LoggedUserSession.getUserId();
    DefaultTableModel cartModel = (DefaultTableModel) tblCheckout.getModel(); // example cart

    CheckoutPg checkout = new CheckoutPg(userId, cartModel);
    checkout.setVisible(true);
    this.dispose(); // optional: close HomePg
    }//GEN-LAST:event_btnCheckoutActionPerformed

   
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
            java.util.logging.Logger.getLogger(homePg.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(homePg.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(homePg.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(homePg.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new homePg().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel Checkout;
    private javax.swing.JLabel Forza;
    private javax.swing.JLabel GR;
    private javax.swing.JPanel GameScrllPanel;
    private javax.swing.JScrollPane GamesScrllContainer;
    private javax.swing.JLabel HK;
    private javax.swing.JPanel Panel1Bg;
    private javax.swing.JLabel SS;
    private javax.swing.JPanel StorePg;
    private javax.swing.JButton btnAddcartFH;
    private javax.swing.JButton btnAddcartGR;
    private javax.swing.JButton btnAddcartHK;
    private javax.swing.JButton btnAddcartSS;
    private javax.swing.JButton btnCheckout;
    private javax.swing.JButton btnWishlistFH;
    private javax.swing.JButton btnWishlistGR;
    private javax.swing.JButton btnWishlistHK;
    private javax.swing.JButton btnWishlistSS;
    private javax.swing.JLabel forza;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTabbedPane jTabbedPaneMainContain;
    private javax.swing.JLabel lbltotal;
    private javax.swing.JTable tblCheckout;
    private javax.swing.JPanel yourlibrary;
    // End of variables declaration//GEN-END:variables
}

