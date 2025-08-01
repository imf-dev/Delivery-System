package logistics;
import java.awt.Color;

public class loginpage extends javax.swing.JFrame {

    public loginpage() {
        initComponents();
        
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        guest = new javax.swing.JLabel();
        signupbut = new javax.swing.JButton();
        loginbutton = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Delivery System");
        setAlwaysOnTop(true);
        setPreferredSize(new java.awt.Dimension(1000, 600));
        setResizable(false);
        getContentPane().setLayout(null);

        guest.setFont(new java.awt.Font("Tahoma", 2, 18)); // NOI18N
        guest.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        guest.setText("or");
        getContentPane().add(guest);
        guest.setBounds(590, 290, 170, 50);

        signupbut.setBackground(new Color(0, 0, 0, 0));
        signupbut.setIcon(new javax.swing.ImageIcon(getClass().getResource("/signupbut.png"))); // NOI18N
        signupbut.setBorderPainted(false);
        signupbut.setFocusPainted(false);
        signupbut.setContentAreaFilled(false);
        signupbut.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                signupbutActionPerformed(evt);
            }
        });
        getContentPane().add(signupbut);
        signupbut.setBounds(590, 340, 180, 110);

        loginbutton.setBackground(new Color(0, 0, 0, 0));
        loginbutton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/loginbut.png"))); // NOI18N
        loginbutton.setBorderPainted(false);
        loginbutton.setFocusPainted(false);
        loginbutton.setContentAreaFilled(false);
        loginbutton.setBorder(null);
        loginbutton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                loginbuttonActionPerformed(evt);
            }
        });
        getContentPane().add(loginbutton);
        loginbutton.setBounds(590, 180, 180, 110);

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/line.png"))); // NOI18N
        getContentPane().add(jLabel4);
        jLabel4.setBounds(420, 130, 100, 430);

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/logo.png"))); // NOI18N
        getContentPane().add(jLabel3);
        jLabel3.setBounds(160, 160, 270, 300);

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

    private void signupbutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_signupbutActionPerformed
    signupform signupForm = new signupform();
    signupForm.setVisible(true);
    this.dispose(); 
    }//GEN-LAST:event_signupbutActionPerformed

    private void loginbuttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_loginbuttonActionPerformed
     loginform loginform = new loginform();
    loginform.setVisible(true);
    this.dispose(); 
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
            java.util.logging.Logger.getLogger(loginpage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(loginpage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(loginpage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(loginpage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new loginpage().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel guest;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JButton loginbutton;
    private javax.swing.JButton signupbut;
    // End of variables declaration//GEN-END:variables
}
