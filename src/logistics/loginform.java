package logistics;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.*;
import javax.swing.JOptionPane;

public class loginform extends javax.swing.JFrame {

    public loginform() {
        initComponents();
        
admin.setForeground(Color.RED);
admin.setText("<html><u>Admin</u></html>");
admin.setCursor(new Cursor(Cursor.HAND_CURSOR));

admin.addMouseListener(new MouseAdapter() {
    @Override
    public void mouseClicked(MouseEvent e) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new adminform().setVisible(true);
                dispose(); 
            }
        });
    }
    @Override
    public void mouseEntered(MouseEvent e) {
        admin.setForeground(new Color(255, 153, 153));
    }
    @Override
    public void mouseExited(MouseEvent e) {
        admin.setForeground(Color.RED);
    }
});
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        backbutton = new javax.swing.JButton();
        loginbutton = new javax.swing.JButton();
        unsee = new javax.swing.JButton();
        see = new javax.swing.JButton();
        usernamefield = new javax.swing.JTextField();
        passwordfield = new javax.swing.JPasswordField();
        jLabel17 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        admin = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        guest = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        forclient = new javax.swing.JButton();
        forrider = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        category = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Delivery System");
        setAlwaysOnTop(true);
        setResizable(false);
        getContentPane().setLayout(null);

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
        backbutton.setBounds(450, 460, 130, 50);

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
        loginbutton.setBounds(690, 460, 130, 50);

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
        unsee.setBounds(790, 360, 30, 20);

        see.setIcon(new javax.swing.ImageIcon(getClass().getResource("/see.png"))); // NOI18N
        see.setBorderPainted(false);
        see.setFocusPainted(false);
        see.setContentAreaFilled(false);
        see.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                seeActionPerformed(evt);
            }
        });
        see.setVisible(false);
        getContentPane().add(see);
        see.setBounds(790, 360, 30, 20);

        usernamefield.setBackground(new java.awt.Color(252, 248, 242));
        usernamefield.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        usernamefield.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 2, true));
        getContentPane().add(usernamefield);
        usernamefield.setBounds(470, 250, 320, 40);

        passwordfield.setBackground(new java.awt.Color(252, 248, 242));
        passwordfield.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        passwordfield.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 2, true));
        passwordfield.setEchoChar('•');
        passwordfield.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                passwordfieldActionPerformed(evt);
            }
        });
        getContentPane().add(passwordfield);
        passwordfield.setBounds(470, 350, 320, 40);

        jLabel17.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jLabel17.setText("Password");
        getContentPane().add(jLabel17);
        jLabel17.setBounds(500, 310, 160, 40);

        jLabel20.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel20.setIcon(new javax.swing.ImageIcon(getClass().getResource("/nameicon.png"))); // NOI18N
        getContentPane().add(jLabel20);
        jLabel20.setBounds(460, 210, 30, 40);

        jLabel10.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/password.png"))); // NOI18N
        getContentPane().add(jLabel10);
        jLabel10.setBounds(460, 310, 20, 40);

        admin.setFont(new java.awt.Font("Tahoma", 3, 14)); // NOI18N
        admin.setForeground(new java.awt.Color(204, 0, 51));
        admin.setText("Admin");
        getContentPane().add(admin);
        admin.setBounds(270, 450, 50, 40);

        jLabel16.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jLabel16.setText("Email");
        getContentPane().add(jLabel16);
        jLabel16.setBounds(500, 210, 160, 40);

        guest.setFont(new java.awt.Font("Tahoma", 2, 18)); // NOI18N
        guest.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        guest.setText("or");
        getContentPane().add(guest);
        guest.setBounds(170, 280, 180, 40);

        jLabel6.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel6.setText("Log In as");
        getContentPane().add(jLabel6);
        jLabel6.setBounds(200, 450, 100, 40);

        forclient.setBackground(new Color(0,0,0,0));
        forclient.setIcon(new javax.swing.ImageIcon(getClass().getResource("/forclient1.png"))); // NOI18N
        forclient.setBorderPainted(false);
        forclient.setFocusPainted(false);
        forclient.setContentAreaFilled(false);
        forclient.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                forclientActionPerformed(evt);
            }
        });
        getContentPane().add(forclient);
        forclient.setBounds(170, 320, 180, 90);

        forrider.setBackground(new Color(0,0,0,0));
        forrider.setIcon(new javax.swing.ImageIcon(getClass().getResource("/forrider1.png"))); // NOI18N
        forrider.setBorderPainted(false);
        forrider.setFocusPainted(false);
        forrider.setContentAreaFilled(false);
        forrider.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                forriderActionPerformed(evt);
            }
        });
        getContentPane().add(forrider);
        forrider.setBounds(170, 190, 180, 90);

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/line.png"))); // NOI18N
        getContentPane().add(jLabel5);
        jLabel5.setBounds(340, 140, 100, 430);

        category.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        category.setText("-----");
        getContentPane().add(category);
        category.setBounds(500, 140, 120, 30);

        jLabel4.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel4.setText("Log In as");
        getContentPane().add(jLabel4);
        jLabel4.setBounds(430, 140, 100, 30);

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/smallbar.png"))); // NOI18N
        getContentPane().add(jLabel3);
        jLabel3.setBounds(420, 120, 70, 40);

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

    private void passwordfieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_passwordfieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_passwordfieldActionPerformed

    private void seeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_seeActionPerformed
        see.setVisible(false);
        unsee.setVisible(true);
        passwordfield.setEchoChar('•');
    }//GEN-LAST:event_seeActionPerformed

    private void unseeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_unseeActionPerformed
        unsee.setVisible(false);
        see.setVisible(true);
        passwordfield.setEchoChar('\0');
    }//GEN-LAST:event_unseeActionPerformed

    private void forriderActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_forriderActionPerformed
        category.setText("Rider");
        forclient.setIcon(new javax.swing.ImageIcon(getClass().getResource("/forclient1gray.png")));
        forrider.setIcon(new javax.swing.ImageIcon(getClass().getResource("/forrider1.png")));
    }//GEN-LAST:event_forriderActionPerformed

    private void forclientActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_forclientActionPerformed
        category.setText("Client");
        forrider.setIcon(new javax.swing.ImageIcon(getClass().getResource("/forrider1gray.png")));
        forclient.setIcon(new javax.swing.ImageIcon(getClass().getResource("/forclient1.png")));
    }//GEN-LAST:event_forclientActionPerformed

    private void backbuttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_backbuttonActionPerformed
        this.setVisible(false);
    
    loginpage loginpage = new loginpage(); 
    loginpage.setVisible(true);
    }//GEN-LAST:event_backbuttonActionPerformed

    private void loginbuttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_loginbuttonActionPerformed
        String username = usernamefield.getText();
    String password = new String(passwordfield.getPassword());
    try {
        Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/logistics", "root", "");
        
        String queryUsers = "SELECT * FROM users WHERE username = ? AND password = ?";
        PreparedStatement pstUsers = conn.prepareStatement(queryUsers);
        pstUsers.setString(1, username);
        pstUsers.setString(2, password);
        ResultSet rsUsers = pstUsers.executeQuery();

        if (rsUsers.next()) {
            String category = rsUsers.getString("category");
            String status = rsUsers.getString("status");
            String firstName = rsUsers.getString("firstname");
        String lastName = rsUsers.getString("lastname");
        int id = rsUsers.getInt("id");

            if (category.equals("Client")) {
                if (status.equals("approved")) {
                    JOptionPane.showMessageDialog(this, "Login Successful");
                    homepage homepage = new homepage();
                    booking booking = new booking();
                    booking.setNameLabel(id);
                    homepage.setNameLabel(firstName, lastName);
                    homepage.setVisible(true);
                    this.setVisible(false);
                } else {
                    JOptionPane.showMessageDialog(this, "Your account is not yet approved");
                }
             } else if (category.equals("Rider")) {
                if (status.equals("approved")) {
                    String queryRiders = "SELECT riderid FROM riders WHERE riderid = ?";
                    PreparedStatement pstRiders = conn.prepareStatement(queryRiders);
                    pstRiders.setInt(1, id);
                    ResultSet rsRiders = pstRiders.executeQuery();

                    if (rsRiders.next()) {
                        int riderId = rsRiders.getInt("riderid");
                        
                        JOptionPane.showMessageDialog(this, "Login Successful");
                        riderpage riderpage = new riderpage();
                        riderpage.setNameLabel(firstName, lastName, id, riderId);
                        riderpage.setVisible(true);
                        this.setVisible(false);
                    } else {
                        JOptionPane.showMessageDialog(this, "Rider ID not found");
                    }

                    pstRiders.close();
                } else if (status.equals("pending")) {
                    JOptionPane.showMessageDialog(this, "Your account is not yet approved");
                } else if (status.equals("rejected")) {
                    JOptionPane.showMessageDialog(this, "Your account is rejected");
                }
            }
        } else {
            String queryConfirmations = "SELECT * FROM confirmations WHERE username = ? AND status = 'pending'";
            PreparedStatement pstConfirmations = conn.prepareStatement(queryConfirmations);
            pstConfirmations.setString(1, username);
            ResultSet rsConfirmations = pstConfirmations.executeQuery();
            
            if (rsConfirmations.next()) {
                JOptionPane.showMessageDialog(this, "Your account is not yet approved");
            } else {
                JOptionPane.showMessageDialog(this, "Invalid username or password");
            }
        }

        pstUsers.close();
        conn.close();
    } catch (SQLException e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Error logging in");
    }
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
            java.util.logging.Logger.getLogger(loginform.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(loginform.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(loginform.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(loginform.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new loginform().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel admin;
    private javax.swing.JButton backbutton;
    private javax.swing.JLabel category;
    private javax.swing.JButton forclient;
    private javax.swing.JButton forrider;
    private javax.swing.JLabel guest;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JButton loginbutton;
    private javax.swing.JPasswordField passwordfield;
    private javax.swing.JButton see;
    private javax.swing.JButton unsee;
    private javax.swing.JTextField usernamefield;
    // End of variables declaration//GEN-END:variables
}
