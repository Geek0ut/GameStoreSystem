
    
import java.awt.*;
import javax.swing.*;

    public class GearBox_HomePg extends javax.swing.JFrame {
        
        // === CART SYSTEM ===
private java.util.List<Game> cart = new java.util.ArrayList<>();
private double totalPrice = 0.0;


// Add to cart logic
private void addToCart(String gameTitle, double price) {
    // Check if game already exists in the cart
    javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) tblCart.getModel();
    boolean found = false;

    for (int i = 0; i < model.getRowCount(); i++) {
        String existingTitle = model.getValueAt(i, 0).toString();
        if (existingTitle.equals(gameTitle)) {
            int qty = Integer.parseInt(model.getValueAt(i, 2).toString());
            qty++;
            double newTotal = qty * price;
            model.setValueAt(qty, i, 2);
            model.setValueAt(newTotal, i, 3);
            found = true;
            break;
        }
    }

    // If new game, add to table
    if (!found) {
        Object[] row = { gameTitle, price, 1, price };
        model.addRow(row);
    }

    // Update total label
    updateTotal();
}

// Recalculate and update total price label
private void updateTotal() {
    javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) tblcheckout.getModel();
    totalPrice = 0.0;

    for (int i = 0; i < model.getRowCount(); i++) {
        double rowTotal = Double.parseDouble(model.getValueAt(i, 3).toString());
        totalPrice += rowTotal;
    }

    lbltotal.setText("Total: $" + String.format("%.2f", totalPrice));
}
        
        //Constructor
        public GearBox_HomePg(){
        initComponents();
        panelstoreitems.setLayout(new BoxLayout(panelstoreitems, BoxLayout.Y_AXIS));
        panelLibraryGames.setLayout(new BoxLayout(panelLibraryGames, BoxLayout.Y_AXIS));
        }
        
        private void addToCart(Game game) {
    cart.add(game);
    totalPrice += game.getPrice();

    // Update your total label (replace lblTotal with your actual label name)
    lbltotal.setText("Total: $" + String.format("%.2f", totalPrice));

    // Add to your JTable model (replace cartTable with your JTable variable name)
    javax.swing.table.DefaultTableModel model = 
        (javax.swing.table.DefaultTableModel) tblcheckout.getModel();
    model.addRow(new Object[]{game.getTitle(), game.getPrice()});
        }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        BackPanel = new javax.swing.JPanel();
        jTabbedPane1 = new javax.swing.JTabbedPane();
        yourlibrary = new javax.swing.JPanel();
        scrolllibrary = new javax.swing.JScrollPane();
        panelLibraryGames = new javax.swing.JPanel();
        StorePg = new javax.swing.JPanel();
        scrollstore = new javax.swing.JScrollPane();
        jPanel6 = new javax.swing.JPanel();
        Forza = new javax.swing.JLabel();
        Blade = new javax.swing.JLabel();
        HK = new javax.swing.JLabel();
        SS1 = new javax.swing.JLabel();
        btnwishlistFH = new javax.swing.JButton();
        btnAddtocartHK = new javax.swing.JButton();
        btnAddtocartSS = new javax.swing.JButton();
        btnAddtocartGR = new javax.swing.JButton();
        btnAddtocartFH = new javax.swing.JButton();
        btnwishlistHK = new javax.swing.JButton();
        btnwishlistGR = new javax.swing.JButton();
        btnwishlistSS = new javax.swing.JButton();
        panelstoreitems = new javax.swing.JPanel();
        checkout = new javax.swing.JPanel();
        lbltotal = new javax.swing.JLabel();
        btncheckout = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblcheckout = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        scrolllibrary.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);

        javax.swing.GroupLayout panelLibraryGamesLayout = new javax.swing.GroupLayout(panelLibraryGames);
        panelLibraryGames.setLayout(panelLibraryGamesLayout);
        panelLibraryGamesLayout.setHorizontalGroup(
            panelLibraryGamesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 670, Short.MAX_VALUE)
        );
        panelLibraryGamesLayout.setVerticalGroup(
            panelLibraryGamesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1070, Short.MAX_VALUE)
        );

        scrolllibrary.setViewportView(panelLibraryGames);

        javax.swing.GroupLayout yourlibraryLayout = new javax.swing.GroupLayout(yourlibrary);
        yourlibrary.setLayout(yourlibraryLayout);
        yourlibraryLayout.setHorizontalGroup(
            yourlibraryLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, yourlibraryLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(scrolllibrary, javax.swing.GroupLayout.DEFAULT_SIZE, 620, Short.MAX_VALUE)
                .addContainerGap())
        );
        yourlibraryLayout.setVerticalGroup(
            yourlibraryLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(yourlibraryLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(scrolllibrary, javax.swing.GroupLayout.DEFAULT_SIZE, 1082, Short.MAX_VALUE)
                .addContainerGap())
        );

        jTabbedPane1.addTab("Your Library", yourlibrary);

        scrollstore.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);

        jPanel6.setPreferredSize(new java.awt.Dimension(838, 985));

        Forza.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/ForzaHorizon.jpg"))); // NOI18N

        Blade.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/GhostRunner.jpg"))); // NOI18N

        HK.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/HollowKnight.jpg"))); // NOI18N

        SS1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/SilkSong.jpg"))); // NOI18N

        btnwishlistFH.setBackground(new java.awt.Color(0, 204, 255));
        btnwishlistFH.setForeground(new java.awt.Color(102, 102, 102));
        btnwishlistFH.setText("WishList");
        btnwishlistFH.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnwishlistFHActionPerformed(evt);
            }
        });

        btnAddtocartHK.setBackground(new java.awt.Color(0, 204, 255));
        btnAddtocartHK.setForeground(new java.awt.Color(102, 102, 102));
        btnAddtocartHK.setText("Add to Cart");
        btnAddtocartHK.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddtocartHKActionPerformed(evt);
            }
        });

        btnAddtocartSS.setBackground(new java.awt.Color(0, 204, 255));
        btnAddtocartSS.setForeground(new java.awt.Color(102, 102, 102));
        btnAddtocartSS.setText("Add to Cart");
        btnAddtocartSS.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddtocartSSActionPerformed(evt);
            }
        });

        btnAddtocartGR.setBackground(new java.awt.Color(0, 204, 255));
        btnAddtocartGR.setForeground(new java.awt.Color(102, 102, 102));
        btnAddtocartGR.setText("Add to Cart");
        btnAddtocartGR.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddtocartGRActionPerformed(evt);
            }
        });

        btnAddtocartFH.setBackground(new java.awt.Color(0, 204, 255));
        btnAddtocartFH.setForeground(new java.awt.Color(102, 102, 102));
        btnAddtocartFH.setText("Add to Cart");
        btnAddtocartFH.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddtocartFHActionPerformed(evt);
            }
        });

        btnwishlistHK.setBackground(new java.awt.Color(0, 204, 255));
        btnwishlistHK.setForeground(new java.awt.Color(102, 102, 102));
        btnwishlistHK.setText("WishList");
        btnwishlistHK.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnwishlistHKActionPerformed(evt);
            }
        });

        btnwishlistGR.setBackground(new java.awt.Color(0, 204, 255));
        btnwishlistGR.setForeground(new java.awt.Color(102, 102, 102));
        btnwishlistGR.setText("WishList");
        btnwishlistGR.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnwishlistGRActionPerformed(evt);
            }
        });

        btnwishlistSS.setBackground(new java.awt.Color(0, 204, 255));
        btnwishlistSS.setForeground(new java.awt.Color(102, 102, 102));
        btnwishlistSS.setText("WishList");

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(HK, javax.swing.GroupLayout.PREFERRED_SIZE, 182, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Blade, javax.swing.GroupLayout.PREFERRED_SIZE, 182, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(SS1, javax.swing.GroupLayout.PREFERRED_SIZE, 183, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Forza, javax.swing.GroupLayout.PREFERRED_SIZE, 182, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(46, 46, 46)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnwishlistFH, javax.swing.GroupLayout.PREFERRED_SIZE, 97, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnAddtocartFH, javax.swing.GroupLayout.PREFERRED_SIZE, 97, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnAddtocartGR, javax.swing.GroupLayout.PREFERRED_SIZE, 97, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnwishlistGR, javax.swing.GroupLayout.PREFERRED_SIZE, 97, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnAddtocartHK, javax.swing.GroupLayout.PREFERRED_SIZE, 97, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnwishlistHK, javax.swing.GroupLayout.PREFERRED_SIZE, 97, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnAddtocartSS, javax.swing.GroupLayout.PREFERRED_SIZE, 97, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnwishlistSS, javax.swing.GroupLayout.PREFERRED_SIZE, 97, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(484, Short.MAX_VALUE))
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addGap(23, 23, 23)
                        .addComponent(Forza, javax.swing.GroupLayout.PREFERRED_SIZE, 215, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addGap(64, 64, 64)
                        .addComponent(btnAddtocartFH)
                        .addGap(18, 18, 18)
                        .addComponent(btnwishlistFH)))
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addGap(28, 28, 28)
                        .addComponent(Blade, javax.swing.GroupLayout.PREFERRED_SIZE, 215, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addGap(53, 53, 53)
                        .addComponent(btnAddtocartGR)
                        .addGap(18, 18, 18)
                        .addComponent(btnwishlistGR)))
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addGap(32, 32, 32)
                        .addComponent(HK, javax.swing.GroupLayout.PREFERRED_SIZE, 207, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addGap(63, 63, 63)
                        .addComponent(btnAddtocartHK)
                        .addGap(18, 18, 18)
                        .addComponent(btnwishlistHK)))
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addGap(29, 29, 29)
                        .addComponent(SS1))
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addGap(64, 64, 64)
                        .addComponent(btnAddtocartSS)
                        .addGap(18, 18, 18)
                        .addComponent(btnwishlistSS)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        scrollstore.setViewportView(jPanel6);

        javax.swing.GroupLayout panelstoreitemsLayout = new javax.swing.GroupLayout(panelstoreitems);
        panelstoreitems.setLayout(panelstoreitemsLayout);
        panelstoreitemsLayout.setHorizontalGroup(
            panelstoreitemsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 688, Short.MAX_VALUE)
        );
        panelstoreitemsLayout.setVerticalGroup(
            panelstoreitemsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 745, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout StorePgLayout = new javax.swing.GroupLayout(StorePg);
        StorePg.setLayout(StorePgLayout);
        StorePgLayout.setHorizontalGroup(
            StorePgLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(StorePgLayout.createSequentialGroup()
                .addComponent(scrollstore, javax.swing.GroupLayout.PREFERRED_SIZE, 631, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(24, 24, 24)
                .addComponent(panelstoreitems, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        StorePgLayout.setVerticalGroup(
            StorePgLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(StorePgLayout.createSequentialGroup()
                .addContainerGap(172, Short.MAX_VALUE)
                .addComponent(panelstoreitems, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(177, 177, 177))
            .addGroup(StorePgLayout.createSequentialGroup()
                .addComponent(scrollstore, javax.swing.GroupLayout.PREFERRED_SIZE, 733, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        jTabbedPane1.addTab("Store Page", StorePg);

        lbltotal.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        btncheckout.setText("Check Out");

        tblcheckout.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Game", "Price", "Quantity", "Total"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.Double.class, java.lang.Integer.class, java.lang.Double.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tblcheckout);

        javax.swing.GroupLayout checkoutLayout = new javax.swing.GroupLayout(checkout);
        checkout.setLayout(checkoutLayout);
        checkoutLayout.setHorizontalGroup(
            checkoutLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(checkoutLayout.createSequentialGroup()
                .addGroup(checkoutLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(checkoutLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(checkoutLayout.createSequentialGroup()
                            .addGap(118, 118, 118)
                            .addComponent(btncheckout, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(328, 328, 328))
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, checkoutLayout.createSequentialGroup()
                            .addGap(89, 89, 89)
                            .addComponent(lbltotal, javax.swing.GroupLayout.PREFERRED_SIZE, 122, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(87, 87, 87))
        );
        checkoutLayout.setVerticalGroup(
            checkoutLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(checkoutLayout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lbltotal, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btncheckout, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(559, Short.MAX_VALUE))
        );

        jTabbedPane1.addTab("Check-Out", checkout);

        javax.swing.GroupLayout BackPanelLayout = new javax.swing.GroupLayout(BackPanel);
        BackPanel.setLayout(BackPanelLayout);
        BackPanelLayout.setHorizontalGroup(
            BackPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, BackPanelLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jTabbedPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 632, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        BackPanelLayout.setVerticalGroup(
            BackPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, BackPanelLayout.createSequentialGroup()
                .addComponent(jTabbedPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(BackPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(BackPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(88, Short.MAX_VALUE))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnAddtocartHKActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddtocartHKActionPerformed
        addToCart("Hollow Knight", 10.99);
    }//GEN-LAST:event_btnAddtocartHKActionPerformed

    private void btnAddtocartSSActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddtocartSSActionPerformed
        addToCart("SilkSong", 20.01);
    }//GEN-LAST:event_btnAddtocartSSActionPerformed

    private void btnAddtocartGRActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddtocartGRActionPerformed
        addToCart("GhostRunner", 19.99);
    }//GEN-LAST:event_btnAddtocartGRActionPerformed

    private void btnAddtocartFHActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddtocartFHActionPerformed
        addToCart("Forza Horizon 5", 39.99);
    }//GEN-LAST:event_btnAddtocartFHActionPerformed

     // 🔹 MAIN METHOD — Launch the Frame
      public static void main(String args[]) {
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }

        EventQueue.invokeLater(() -> {
            new GearBox_HomePg().setVisible(true);
        });
    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel BackPanel;
    private javax.swing.JLabel Blade;
    private javax.swing.JLabel Forza;
    private javax.swing.JLabel HK;
    private javax.swing.JLabel SS1;
    private javax.swing.JPanel StorePg;
    private javax.swing.JButton btnAddtocartFH;
    private javax.swing.JButton btnAddtocartGR;
    private javax.swing.JButton btnAddtocartHK;
    private javax.swing.JButton btnAddtocartSS;
    private javax.swing.JButton btncheckout;
    private javax.swing.JButton btnwishlistFH;
    private javax.swing.JButton btnwishlistGR;
    private javax.swing.JButton btnwishlistHK;
    private javax.swing.JButton btnwishlistSS;
    private javax.swing.JPanel checkout;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JLabel lbltotal;
    private javax.swing.JPanel panelLibraryGames;
    private javax.swing.JPanel panelstoreitems;
    private javax.swing.JScrollPane scrolllibrary;
    private javax.swing.JScrollPane scrollstore;
    private javax.swing.JTable tblcheckout;
    private javax.swing.JPanel yourlibrary;
    // End of variables declaration//GEN-END:variables


}



