/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package logistics;

import java.awt.Color;
import javax.swing.JOptionPane;

/**
 *
 * @author pc
 */
public class adminform extends javax.swing.JFrame {

    public adminform() {
        initComponents();
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel5 = new javax.swing.JLabel();
        backbutton = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        loginbutton = new javax.swing.JButton();
        jLabel16 = new javax.swing.JLabel();
        usernamefield = new javax.swing.JTextField();
        jLabel17 = new javax.swing.JLabel();
        passwordfield = new javax.swing.JPasswordField();
        unsee = new javax.swing.JButton();
        see = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Delivery System");
        setAlwaysOnTop(true);
        setResizable(false);
        getContentPane().setLayout(null);

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/passadmin.png"))); // NOI18N
        getContentPane().add(jLabel5);
        jLabel5.setBounds(200, 330, 60, 90);

        backbutton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/backbutton.png"))); // NOI18N
        backbutton.setBorderPainted(false);
        backbutton.setFocusPainted(false);
        backbutton.setContentAreaFilled(false);
        backbutton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                backbuttonActionPerformed(evt);
            }
        });
        getContentPane().add(backbutton);
        backbutton.setBounds(200, 450, 130, 50);

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/idadmin_1.png"))); // NOI18N
        getContentPane().add(jLabel4);
        jLabel4.setBounds(200, 210, 60, 90);

        jLabel18.setFont(new java.awt.Font("Arial Rounded MT Bold", 1, 30)); // NOI18N
        jLabel18.setForeground(new java.awt.Color(0, 102, 0));
        jLabel18.setText("LOG IN AS ADMIN");
        getContentPane().add(jLabel18);
        jLabel18.setBounds(350, 140, 310, 30);

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Big line.png"))); // NOI18N
        getContentPane().add(jLabel3);
        jLabel3.setBounds(340, 80, 340, 90);

        loginbutton.setBackground(new Color(0,0,0,0));
        loginbutton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/loginsmol.png"))); // NOI18N
        loginbutton.setBorderPainted(false);
        loginbutton.setFocusPainted(false);
        loginbutton.setContentAreaFilled(false);
        loginbutton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                loginbuttonActionPerformed(evt);
            }
        });
        getContentPane().add(loginbutton);
        loginbutton.setBounds(680, 450, 130, 50);

        jLabel16.setFont(new java.awt.Font("SansSerif", 0, 24)); // NOI18N
        jLabel16.setText("Admin ID");
        getContentPane().add(jLabel16);
        jLabel16.setBounds(260, 240, 160, 40);

        usernamefield.setBackground(new java.awt.Color(252, 248, 242));
        usernamefield.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        usernamefield.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 2, true));
        usernamefield.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                usernamefieldActionPerformed(evt);
            }
        });
        getContentPane().add(usernamefield);
        usernamefield.setBounds(400, 240, 350, 50);

        jLabel17.setFont(new java.awt.Font("SansSerif", 0, 24)); // NOI18N
        jLabel17.setText("Password");
        getContentPane().add(jLabel17);
        jLabel17.setBounds(250, 360, 160, 40);

        passwordfield.setBackground(new java.awt.Color(252, 248, 242));
        passwordfield.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        passwordfield.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 2, true));
        passwordfield.setEchoChar('•');
        passwordfield.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                passwordfieldActionPerformed(evt);
            }
        });
        getContentPane().add(passwordfield);
        passwordfield.setBounds(400, 360, 350, 50);

        unsee.setIcon(new javax.swing.ImageIcon(getClass().getResource("/unsee.png"))); // NOI18N
        unsee.setBorderPainted(false);
        unsee.setFocusPainted(false);
        unsee.setContentAreaFilled(false);
        unsee.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                unseeActionPerformed(evt);
            }
        });
        getContentPane().add(unsee);
        unsee.setBounds(750, 370, 40, 30);

        see.setIcon(new javax.swing.ImageIcon(getClass().getResource("/see.png"))); // NOI18N
        see.setBorderPainted(false);
        see.setFocusPainted(false);
        see.setContentAreaFilled(false);
        see.setVisible(false);
        see.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                seeActionPerformed(evt);
            }
        });
        getContentPane().add(see);
        see.setBounds(750, 370, 40, 30);

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/loginpanel.png"))); // NOI18N
        getContentPane().add(jLabel2);
        jLabel2.setBounds(0, 0, 970, 590);

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/loginbg.png"))); // NOI18N
        jLabel1.setText("jLabel1");
        getContentPane().add(jLabel1);
        jLabel1.setBounds(0, 0, 1000, 600);

        setSize(new java.awt.Dimension(1016, 639));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void usernamefieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_usernamefieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_usernamefieldActionPerformed

    private void passwordfieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_passwordfieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_passwordfieldActionPerformed

    private void unseeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_unseeActionPerformed
        unsee.setVisible(false);
        see.setVisible(true);
        passwordfield.setEchoChar('\0');
    }//GEN-LAST:event_unseeActionPerformed

    private void seeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_seeActionPerformed
        unsee.setVisible(true);
        see.setVisible(false);
        passwordfield.setEchoChar('•');
    }//GEN-LAST:event_seeActionPerformed

    private void backbuttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_backbuttonActionPerformed
        this.setVisible(false);

        loginform loginform = new loginform();
        loginform.setVisible(true);
    }//GEN-LAST:event_backbuttonActionPerformed

    private void loginbuttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_loginbuttonActionPerformed
        String username = usernamefield.getText();
    String password = new String(passwordfield.getPassword());

    if (username.isEmpty() || password.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Please input all the necessary details", "Error", JOptionPane.ERROR_MESSAGE);
        return;
    }
    if (!username.equals("admin") || !password.equals("12345")) {
        JOptionPane.showMessageDialog(this, "Incorrect inputs", "Error", JOptionPane.ERROR_MESSAGE);
        return;
    }
    java.awt.EventQueue.invokeLater(new Runnable() {
        public void run() {
            new adminpage().setVisible(true);
            dispose(); 
        }
    });

    }//GEN-LAST:event_loginbuttonActionPerformed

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
            java.util.logging.Logger.getLogger(adminform.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(adminform.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(adminform.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(adminform.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new adminform().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton backbutton;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JButton loginbutton;
    private javax.swing.JPasswordField passwordfield;
    private javax.swing.JButton see;
    private javax.swing.JButton unsee;
    private javax.swing.JTextField usernamefield;
    // End of variables declaration//GEN-END:variables
}
