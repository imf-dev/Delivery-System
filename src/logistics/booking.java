package logistics;

public class booking extends javax.swing.JFrame {

    public booking() {
        initComponents();
        String idText = idfield.getText();
    System.out.println("ID Field Text: " + idText);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jPanel1 = new javax.swing.JPanel();
        jLabel24 = new javax.swing.JLabel();
        totalitemsfield = new javax.swing.JTextField();
        sendernamefield = new javax.swing.JTextField();
        sendernumber = new javax.swing.JTextField();
        receivernamefield = new javax.swing.JTextField();
        receivernumber = new javax.swing.JTextField();
        jScrollPane4 = new javax.swing.JScrollPane();
        itemsfield = new javax.swing.JTextArea();
        jScrollPane5 = new javax.swing.JScrollPane();
        pickupaddress = new javax.swing.JTextArea();
        jScrollPane6 = new javax.swing.JScrollPane();
        dropoffaddress = new javax.swing.JTextArea();
        distancefield = new javax.swing.JTextField();
        weightfield = new javax.swing.JTextField();
        dropoffmunicipality = new javax.swing.JComboBox<>();
        dropoffprovince = new javax.swing.JComboBox<>();
        parcelcategory = new javax.swing.JComboBox<>();
        pickupprovince = new javax.swing.JComboBox<>();
        pickupmunicipality = new javax.swing.JComboBox<>();
        packagesfield = new javax.swing.JTextField();
        jLabel23 = new javax.swing.JLabel();
        jLabel25 = new javax.swing.JLabel();
        jLabel26 = new javax.swing.JLabel();
        jLabel22 = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        jLabel27 = new javax.swing.JLabel();
        jLabel28 = new javax.swing.JLabel();
        jLabel31 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        jLabel32 = new javax.swing.JLabel();
        jLabel29 = new javax.swing.JLabel();
        jLabel30 = new javax.swing.JLabel();
        jLabel33 = new javax.swing.JLabel();
        nextbutton = new javax.swing.JButton();
        backbutton = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        idfield = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setAlwaysOnTop(true);
        setPreferredSize(new java.awt.Dimension(1000, 600));
        setResizable(false);
        getContentPane().setLayout(null);

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminpageheader.png"))); // NOI18N
        getContentPane().add(jLabel1);
        jLabel1.setBounds(0, 0, 1000, 93);

        jScrollPane1.setHorizontalScrollBar(null);
        jScrollPane1.setPreferredSize(new java.awt.Dimension(1002, 525));

        jPanel1.setPreferredSize(new java.awt.Dimension(1000, 780));
        jPanel1.setLayout(null);

        jLabel24.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel24.setText("Phone Number");
        jPanel1.add(jLabel24);
        jLabel24.setBounds(500, 140, 120, 30);

        totalitemsfield.setBackground(new java.awt.Color(252, 248, 242));
        totalitemsfield.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        totalitemsfield.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(49, 116, 52), 1, true));
        jPanel1.add(totalitemsfield);
        totalitemsfield.setBounds(660, 520, 140, 30);

        sendernamefield.setBackground(new java.awt.Color(252, 248, 242));
        sendernamefield.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        sendernamefield.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(49, 116, 52), 1, true));
        jPanel1.add(sendernamefield);
        sendernamefield.setBounds(200, 100, 240, 30);

        sendernumber.setBackground(new java.awt.Color(252, 248, 242));
        sendernumber.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        sendernumber.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(49, 116, 52), 1, true));
        jPanel1.add(sendernumber);
        sendernumber.setBounds(200, 140, 240, 30);

        receivernamefield.setBackground(new java.awt.Color(252, 248, 242));
        receivernamefield.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        receivernamefield.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(49, 116, 52), 1, true));
        jPanel1.add(receivernamefield);
        receivernamefield.setBounds(660, 100, 240, 30);

        receivernumber.setBackground(new java.awt.Color(252, 248, 242));
        receivernumber.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        receivernumber.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(49, 116, 52), 1, true));
        jPanel1.add(receivernumber);
        receivernumber.setBounds(660, 140, 240, 30);

        itemsfield.setBackground(new java.awt.Color(252, 248, 242));
        itemsfield.setColumns(20);
        itemsfield.setRows(5);
        itemsfield.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(70, 162, 74), 1, true));
        jScrollPane4.setViewportView(itemsfield);

        jPanel1.add(jScrollPane4);
        jScrollPane4.setBounds(660, 410, 240, 94);

        pickupaddress.setBackground(new java.awt.Color(252, 248, 242));
        pickupaddress.setColumns(20);
        pickupaddress.setRows(5);
        pickupaddress.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(70, 162, 74), 1, true));
        jScrollPane5.setViewportView(pickupaddress);

        jPanel1.add(jScrollPane5);
        jScrollPane5.setBounds(200, 270, 240, 94);

        dropoffaddress.setBackground(new java.awt.Color(252, 248, 242));
        dropoffaddress.setColumns(20);
        dropoffaddress.setRows(5);
        dropoffaddress.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(70, 162, 74), 1, true));
        jScrollPane6.setViewportView(dropoffaddress);

        jPanel1.add(jScrollPane6);
        jScrollPane6.setBounds(660, 270, 240, 94);

        distancefield.setBackground(new java.awt.Color(252, 248, 242));
        distancefield.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        distancefield.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(49, 116, 52), 1, true));
        jPanel1.add(distancefield);
        distancefield.setBounds(200, 410, 140, 30);

        weightfield.setBackground(new java.awt.Color(252, 248, 242));
        weightfield.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        weightfield.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(49, 116, 52), 1, true));
        jPanel1.add(weightfield);
        weightfield.setBounds(200, 530, 140, 30);

        dropoffmunicipality.setBackground(new java.awt.Color(252, 248, 242));
        dropoffmunicipality.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Choose Province", "Cavite", "Laguna", "Batangas", "Rizal", "Quezon" }));
        dropoffmunicipality.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(49, 116, 52)));
        jPanel1.add(dropoffmunicipality);
        dropoffmunicipality.setBounds(660, 230, 240, 30);

        dropoffprovince.setBackground(new java.awt.Color(252, 248, 242));
        dropoffprovince.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Choose Province", "Cavite", "Laguna", "Batangas", "Rizal", "Quezon" }));
        dropoffprovince.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(49, 116, 52)));
        jPanel1.add(dropoffprovince);
        dropoffprovince.setBounds(660, 190, 240, 30);

        parcelcategory.setBackground(new java.awt.Color(252, 248, 242));
        parcelcategory.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Choose Province", "Cavite", "Laguna", "Batangas", "Rizal", "Quezon" }));
        parcelcategory.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(49, 116, 52)));
        jPanel1.add(parcelcategory);
        parcelcategory.setBounds(200, 490, 240, 30);

        pickupprovince.setBackground(new java.awt.Color(252, 248, 242));
        pickupprovince.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Choose Province", "Cavite", "Laguna", "Batangas", "Rizal", "Quezon" }));
        pickupprovince.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(49, 116, 52)));
        jPanel1.add(pickupprovince);
        pickupprovince.setBounds(200, 190, 240, 30);

        pickupmunicipality.setBackground(new java.awt.Color(252, 248, 242));
        pickupmunicipality.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Choose Province", "Cavite", "Laguna", "Batangas", "Rizal", "Quezon" }));
        pickupmunicipality.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(49, 116, 52)));
        jPanel1.add(pickupmunicipality);
        pickupmunicipality.setBounds(200, 230, 240, 30);

        packagesfield.setBackground(new java.awt.Color(252, 248, 242));
        packagesfield.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        packagesfield.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(49, 116, 52), 1, true));
        jPanel1.add(packagesfield);
        packagesfield.setBounds(200, 450, 140, 30);

        jLabel23.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel23.setText("Phone Number");
        jPanel1.add(jLabel23);
        jLabel23.setBounds(60, 140, 120, 30);

        jLabel25.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel25.setText("Receiver’s Name");
        jPanel1.add(jLabel25);
        jLabel25.setBounds(500, 100, 140, 30);

        jLabel26.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel26.setText("Drop-off Location");
        jPanel1.add(jLabel26);
        jLabel26.setBounds(500, 190, 150, 30);

        jLabel22.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel22.setText("Sender’s Name");
        jPanel1.add(jLabel22);
        jLabel22.setBounds(60, 100, 120, 30);

        jLabel21.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        jLabel21.setForeground(new java.awt.Color(70, 162, 74));
        jLabel21.setText("RECEIVER:");
        jPanel1.add(jLabel21);
        jLabel21.setBounds(500, 70, 110, 30);

        jLabel20.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        jLabel20.setForeground(new java.awt.Color(70, 162, 74));
        jLabel20.setText("SENDER:");
        jPanel1.add(jLabel20);
        jLabel20.setBounds(60, 70, 110, 30);

        jLabel27.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel27.setText("Items Included");
        jPanel1.add(jLabel27);
        jLabel27.setBounds(500, 410, 120, 30);

        jLabel28.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel28.setText("Pick-up Location");
        jPanel1.add(jLabel28);
        jLabel28.setBounds(60, 190, 120, 30);

        jLabel31.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel31.setText("Total No. of Items");
        jPanel1.add(jLabel31);
        jLabel31.setBounds(500, 520, 140, 30);

        jLabel19.setFont(new java.awt.Font("Arial Rounded MT Bold", 1, 30)); // NOI18N
        jLabel19.setForeground(new java.awt.Color(6, 78, 125));
        jLabel19.setText("Delivery Details");
        jPanel1.add(jLabel19);
        jLabel19.setBounds(360, 10, 260, 40);

        jLabel32.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel32.setText("Total Weight");
        jPanel1.add(jLabel32);
        jLabel32.setBounds(60, 530, 140, 30);

        jLabel29.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel29.setText("No. of Packages");
        jPanel1.add(jLabel29);
        jLabel29.setBounds(60, 450, 140, 30);

        jLabel30.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel30.setText("Distance");
        jPanel1.add(jLabel30);
        jLabel30.setBounds(60, 410, 120, 30);

        jLabel33.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel33.setText("Parcel Category");
        jPanel1.add(jLabel33);
        jLabel33.setBounds(60, 490, 140, 30);

        nextbutton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/nextbutton.png"))); // NOI18N
        nextbutton.setBorderPainted(false);
        nextbutton.setFocusPainted(false);
        nextbutton.setContentAreaFilled(false);
        jPanel1.add(nextbutton);
        nextbutton.setBounds(770, 680, 135, 50);

        backbutton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/backbutton.png"))); // NOI18N
        backbutton.setBorderPainted(false);
        backbutton.setFocusPainted(false);
        backbutton.setContentAreaFilled(false);
        backbutton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                backbuttonActionPerformed(evt);
            }
        });
        jPanel1.add(backbutton);
        backbutton.setBounds(90, 680, 135, 50);

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/longbg.png"))); // NOI18N
        jPanel1.add(jLabel3);
        jLabel3.setBounds(0, 0, 1000, 780);
        jPanel1.add(idfield);
        idfield.setBounds(260, 70, 0, 0);

        jScrollPane1.setViewportView(jPanel1);

        getContentPane().add(jScrollPane1);
        jScrollPane1.setBounds(0, 75, 1000, 525);

        setSize(new java.awt.Dimension(1016, 639));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void backbuttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_backbuttonActionPerformed
        homepage homepage = new homepage();
        homepage.setVisible(true);
        this.setVisible(false);
    }//GEN-LAST:event_backbuttonActionPerformed
    public void setNameLabel(int id) {
        idfield.setText(String.valueOf(id));
        
    }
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
            java.util.logging.Logger.getLogger(booking.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(booking.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(booking.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(booking.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new booking().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton backbutton;
    private javax.swing.JTextField distancefield;
    private javax.swing.JTextArea dropoffaddress;
    private javax.swing.JComboBox<String> dropoffmunicipality;
    private javax.swing.JComboBox<String> dropoffprovince;
    private javax.swing.JLabel idfield;
    private javax.swing.JTextArea itemsfield;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel29;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel30;
    private javax.swing.JLabel jLabel31;
    private javax.swing.JLabel jLabel32;
    private javax.swing.JLabel jLabel33;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JScrollPane jScrollPane6;
    private javax.swing.JButton nextbutton;
    private javax.swing.JTextField packagesfield;
    private javax.swing.JComboBox<String> parcelcategory;
    private javax.swing.JTextArea pickupaddress;
    private javax.swing.JComboBox<String> pickupmunicipality;
    private javax.swing.JComboBox<String> pickupprovince;
    private javax.swing.JTextField receivernamefield;
    private javax.swing.JTextField receivernumber;
    private javax.swing.JTextField sendernamefield;
    private javax.swing.JTextField sendernumber;
    private javax.swing.JTextField totalitemsfield;
    private javax.swing.JTextField weightfield;
    // End of variables declaration//GEN-END:variables
}
