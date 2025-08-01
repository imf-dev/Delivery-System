package logistics;

import java.awt.Color;
import javax.swing.ScrollPaneConstants;

public class homepage extends javax.swing.JFrame {

    public homepage() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jPanel1 = new javax.swing.JPanel();
        placeorder = new javax.swing.JButton();
        jLabel11 = new javax.swing.JLabel();
        bookadeliverynow = new javax.swing.JButton();
        jLabel10 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        idfield = new javax.swing.JLabel();
        fullname = new javax.swing.JLabel();
        helpbutton = new javax.swing.JLabel();
        profbutton = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(null);

        jScrollPane1.setHorizontalScrollBar(null);

        jPanel1.setPreferredSize(new java.awt.Dimension(1000, 2275));
        jPanel1.setLayout(null);

        placeorder.setIcon(new javax.swing.ImageIcon(getClass().getResource("/placeorder_1.png"))); // NOI18N
        placeorder.setBorderPainted(false);
        placeorder.setFocusPainted(false);
        placeorder.setContentAreaFilled(false);
        placeorder.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                placeorderActionPerformed(evt);
            }
        });
        jPanel1.add(placeorder);
        placeorder.setBounds(650, 210, 270, 63);

        jLabel11.setIcon(new javax.swing.ImageIcon(getClass().getResource("/footer.png"))); // NOI18N
        jPanel1.add(jLabel11);
        jLabel11.setBounds(0, 1940, 1000, 340);

        bookadeliverynow.setIcon(new javax.swing.ImageIcon(getClass().getResource("/bookadeliverynow_1.png"))); // NOI18N
        bookadeliverynow.setBorderPainted(false);
        bookadeliverynow.setFocusPainted(false);
        bookadeliverynow.setContentAreaFilled(false);
        bookadeliverynow.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bookadeliverynowActionPerformed(evt);
            }
        });
        jPanel1.add(bookadeliverynow);
        bookadeliverynow.setBounds(280, 1780, 420, 63);

        jLabel10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/qr.png"))); // NOI18N
        jPanel1.add(jLabel10);
        jLabel10.setBounds(540, 1210, 320, 420);

        jLabel9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/phone.png"))); // NOI18N
        jPanel1.add(jLabel9);
        jLabel9.setBounds(140, 1110, 320, 650);

        jLabel2.setFont(new java.awt.Font("Arial Black", 1, 30)); // NOI18N
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("DELIVER-EASE MOBILE APP");
        jPanel1.add(jLabel2);
        jLabel2.setBounds(230, 1040, 550, 60);

        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/barline2.png"))); // NOI18N
        jPanel1.add(jLabel8);
        jLabel8.setBounds(300, 980, 400, 60);

        jLabel7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/trucks.png"))); // NOI18N
        jPanel1.add(jLabel7);
        jLabel7.setBounds(610, 520, 350, 340);

        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/benefits.png"))); // NOI18N
        jPanel1.add(jLabel6);
        jLabel6.setBounds(20, 390, 590, 560);

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/kuya.png"))); // NOI18N
        jPanel1.add(jLabel4);
        jLabel4.setBounds(20, 20, 950, 330);

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/barline.png"))); // NOI18N
        jPanel1.add(jLabel5);
        jLabel5.setBounds(20, 305, 945, 70);

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/longbg.png"))); // NOI18N
        jPanel1.add(jLabel1);
        jLabel1.setBounds(0, 0, 1000, 2270);
        jPanel1.add(idfield);
        idfield.setBounds(590, 170, 0, 0);

        jScrollPane1.setViewportView(jPanel1);

        jScrollPane1.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane1.setBackground(new Color(0, 0, 0, 0));
        jScrollPane1.setViewportBorder(null);
        jScrollPane1.getViewport().setBackground(new Color(0, 0, 0, 0));
        jScrollPane1.getViewport().setOpaque(false);
        jScrollPane1.setOpaque(false);
        jScrollPane1.setBorder(null);

        getContentPane().add(jScrollPane1);
        jScrollPane1.setBounds(0, 70, 1000, 530);

        fullname.setBackground(java.awt.Color.gray);
        fullname.setFont(new java.awt.Font("Arial Rounded MT Bold", 1, 18)); // NOI18N
        fullname.setForeground(new java.awt.Color(255, 255, 255));
        fullname.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        fullname.setText("User");
        getContentPane().add(fullname);
        fullname.setBounds(650, 10, 270, 50);

        helpbutton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/helpbutton.png"))); // NOI18N
        getContentPane().add(helpbutton);
        helpbutton.setBounds(35, 15, 40, 40);

        profbutton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/profbutton.png"))); // NOI18N
        getContentPane().add(profbutton);
        profbutton.setBounds(930, 15, 40, 40);

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminpageheader.png"))); // NOI18N
        getContentPane().add(jLabel3);
        jLabel3.setBounds(0, 0, 1000, 80);

        setSize(new java.awt.Dimension(1016, 639));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents
    
    private void placeorderActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_placeorderActionPerformed

    booking booking = new booking();
    booking.setVisible(true); 
    this.dispose();

    }//GEN-LAST:event_placeorderActionPerformed

    private void bookadeliverynowActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bookadeliverynowActionPerformed
        String idText = idfield.getText();
    System.out.println("ID Field Text: " + idText);
    }//GEN-LAST:event_bookadeliverynowActionPerformed
public void setNameLabel(String firstName, String lastName) {
        String fullName = firstName + " " + lastName;
        fullname.setText(fullName);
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
            java.util.logging.Logger.getLogger(homepage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(homepage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(homepage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(homepage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new homepage().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton bookadeliverynow;
    private javax.swing.JLabel fullname;
    private javax.swing.JLabel helpbutton;
    private javax.swing.JLabel idfield;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JButton placeorder;
    private javax.swing.JLabel profbutton;
    // End of variables declaration//GEN-END:variables
}
