package logistics;
import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;

public class riderpage extends javax.swing.JFrame {
    
    public riderpage() {
        initComponents();
       
        all.addMouseListener(new java.awt.event.MouseAdapter() {
    public void mouseClicked(java.awt.event.MouseEvent evt) {
        allhighlight.setVisible(true);
        wallethighlight.setVisible(false);
        acceptedhighlight.setVisible(false);
        
        allscrollpane.setVisible(true);
    }
});
        
        accepted.addMouseListener(new java.awt.event.MouseAdapter() {
    public void mouseClicked(java.awt.event.MouseEvent evt) {
        allhighlight.setVisible(false);
        wallethighlight.setVisible(false);
        acceptedhighlight.setVisible(true);
        
        allscrollpane.setVisible(false);
    }
});
        wallet.addMouseListener(new java.awt.event.MouseAdapter() {
    public void mouseClicked(java.awt.event.MouseEvent evt) {
        allhighlight.setVisible(false);
        wallethighlight.setVisible(true);
        acceptedhighlight.setVisible(false);
        
        allscrollpane.setVisible(false);
    }
});
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        fullname = new javax.swing.JLabel();
        profbutton1 = new javax.swing.JLabel();
        profbutton = new javax.swing.JLabel();
        walleticon = new javax.swing.JLabel();
        accepted = new javax.swing.JLabel();
        wallet = new javax.swing.JLabel();
        all = new javax.swing.JLabel();
        allicon = new javax.swing.JLabel();
        acceptedicon = new javax.swing.JLabel();
        allhighlight = new javax.swing.JLabel();
        acceptedhighlight = new javax.swing.JLabel();
        wallethighlight = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        allscrollpane = new javax.swing.JScrollPane();
        allpanel = new javax.swing.JPanel();
        acceptbutton = new javax.swing.JButton();
        viewbutton = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        alltable = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        idfield = new javax.swing.JLabel();
        rideridfield = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Delivery System");
        setAlwaysOnTop(true);
        setResizable(false);
        getContentPane().setLayout(null);

        fullname.setBackground(java.awt.Color.gray);
        fullname.setFont(new java.awt.Font("Arial Rounded MT Bold", 1, 18)); // NOI18N
        fullname.setForeground(new java.awt.Color(255, 255, 255));
        fullname.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        fullname.setText("User");
        getContentPane().add(fullname);
        fullname.setBounds(650, 10, 270, 50);

        profbutton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/helpbutton.png"))); // NOI18N
        getContentPane().add(profbutton1);
        profbutton1.setBounds(35, 15, 40, 40);

        profbutton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/profbutton.png"))); // NOI18N
        getContentPane().add(profbutton);
        profbutton.setBounds(930, 15, 40, 40);

        walleticon.setIcon(new javax.swing.ImageIcon(getClass().getResource("/walleticon.png"))); // NOI18N
        getContentPane().add(walleticon);
        walleticon.setBounds(730, 542, 30, 40);

        accepted.setBackground(java.awt.Color.gray);
        accepted.setFont(new java.awt.Font("Arial Rounded MT Bold", 1, 20)); // NOI18N
        accepted.setForeground(new java.awt.Color(27, 89, 30));
        accepted.setText("                 Accepted");
        accepted.setVisible(false);
        accepted.setPreferredSize(new java.awt.Dimension(333, 70));
        getContentPane().add(accepted);
        accepted.setBounds(340, 530, 333, 70);

        wallet.setBackground(java.awt.Color.gray);
        wallet.setFont(new java.awt.Font("Arial Rounded MT Bold", 1, 20)); // NOI18N
        wallet.setForeground(new java.awt.Color(27, 89, 30));
        wallet.setVisible(false);
        wallet.setText("                  Wallet");
        wallet.setPreferredSize(new java.awt.Dimension(333, 70));
        getContentPane().add(wallet);
        wallet.setBounds(668, 530, 330, 70);

        all.setBackground(java.awt.Color.gray);
        all.setFont(new java.awt.Font("Arial Rounded MT Bold", 1, 20)); // NOI18N
        all.setForeground(new java.awt.Color(27, 89, 30));
        all.setText("                 All");
        all.setPreferredSize(new java.awt.Dimension(333, 70));
        getContentPane().add(all);
        all.setBounds(0, 530, 333, 70);

        allicon.setIcon(new javax.swing.ImageIcon(getClass().getResource("/allicon.png"))); // NOI18N
        getContentPane().add(allicon);
        allicon.setBounds(60, 545, 30, 40);

        acceptedicon.setIcon(new javax.swing.ImageIcon(getClass().getResource("/acceptedicon.png"))); // NOI18N
        getContentPane().add(acceptedicon);
        acceptedicon.setBounds(400, 545, 30, 40);

        allhighlight.setIcon(new javax.swing.ImageIcon(getClass().getResource("/greenpanelhighlight.png"))); // NOI18N
        getContentPane().add(allhighlight);
        allhighlight.setBounds(0, 530, 333, 70);

        acceptedhighlight.setIcon(new javax.swing.ImageIcon(getClass().getResource("/greenpanelhighlight.png"))); // NOI18N
        getContentPane().add(acceptedhighlight);
        acceptedhighlight.setBounds(334, 530, 333, 70);

        wallethighlight.setIcon(new javax.swing.ImageIcon(getClass().getResource("/greenpanelhighlight.png"))); // NOI18N
        getContentPane().add(wallethighlight);
        wallethighlight.setBounds(668, 530, 333, 70);

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminpageheader.png"))); // NOI18N
        getContentPane().add(jLabel3);
        jLabel3.setBounds(0, 0, 1000, 80);

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/greenpanel.png"))); // NOI18N
        getContentPane().add(jLabel2);
        jLabel2.setBounds(0, 530, 1000, 70);

        allpanel.setOpaque(false);
        allpanel.setLayout(null);

        acceptbutton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/acceptsmol.png"))); // NOI18N
        acceptbutton.setBorderPainted(false);
        acceptbutton.setFocusPainted(false);
        acceptbutton.setContentAreaFilled(false);
        acceptbutton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                acceptbuttonActionPerformed(evt);
            }
        });
        allpanel.add(acceptbutton);
        acceptbutton.setBounds(820, 30, 90, 30);

        viewbutton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/viewbutton.png"))); // NOI18N
        viewbutton.setBorderPainted(false);
        viewbutton.setFocusPainted(false);
        viewbutton.setContentAreaFilled(false);
        viewbutton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                viewbuttonActionPerformed(evt);
            }
        });
        allpanel.add(viewbutton);
        viewbutton.setBounds(700, 30, 90, 30);

        jLabel4.setBackground(java.awt.Color.gray);
        jLabel4.setFont(new java.awt.Font("Arial Rounded MT Bold", 1, 24)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(102, 102, 102));
        jLabel4.setText("All Deliveries");
        allpanel.add(jLabel4);
        jLabel4.setBounds(30, 10, 270, 50);

        alltable.setAutoCreateRowSorter(true);
        alltable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "Delivery Type", "Pick Up", "Drop Off", "Distance", "Vehicle Type", "Price", "Payment Type"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.Long.class, java.lang.String.class, java.lang.Long.class, java.lang.Long.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        alltable.setRowHeight(30);
        JTableHeader tableHeader = alltable.getTableHeader();
        tableHeader.setPreferredSize(new Dimension(tableHeader.getPreferredSize().width, 35));

        DefaultTableCellRenderer headerRenderer = (DefaultTableCellRenderer) alltable.getTableHeader().getDefaultRenderer();
        headerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        alltable.getTableHeader().setReorderingAllowed(false);
        alltable.getTableHeader().setResizingAllowed(false);
        jScrollPane1.setViewportView(alltable);
        DefaultTableCellRenderer headeerRenderer = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                JLabel label = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

                if (column % 2 == 0) {
                    label.setBackground(new Color(126, 209, 86));
                } else {
                    label.setBackground(new Color(255, 223, 111));
                }

                label.setHorizontalAlignment(SwingConstants.CENTER);
                return label;
            }
        };
        alltable.getTableHeader().setDefaultRenderer(headeerRenderer);
        if (alltable.getColumnModel().getColumnCount() > 0) {
            alltable.getColumnModel().getColumn(0).setResizable(false);
            alltable.getColumnModel().getColumn(1).setResizable(false);
            alltable.getColumnModel().getColumn(2).setResizable(false);
            alltable.getColumnModel().getColumn(3).setResizable(false);
            alltable.getColumnModel().getColumn(4).setResizable(false);
            alltable.getColumnModel().getColumn(5).setResizable(false);
            alltable.getColumnModel().getColumn(6).setResizable(false);
        }

        allpanel.add(jScrollPane1);
        jScrollPane1.setBounds(70, 80, 850, 330);

        allscrollpane.setViewportView(allpanel);

        allscrollpane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        allscrollpane.setBackground(new Color(0, 0, 0, 0));
        allscrollpane.setViewportBorder(null);
        allscrollpane.getViewport().setBackground(new Color(0, 0, 0, 0));
        allscrollpane.getViewport().setOpaque(false);
        allscrollpane.setOpaque(false);
        allscrollpane.setBorder(null);

        getContentPane().add(allscrollpane);
        allscrollpane.setBounds(0, 70, 1000, 460);

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminpagebg.png"))); // NOI18N
        getContentPane().add(jLabel1);
        jLabel1.setBounds(0, 0, 1000, 530);

        idfield.setBackground(java.awt.Color.gray);
        idfield.setFont(new java.awt.Font("Arial Rounded MT Bold", 1, 18)); // NOI18N
        idfield.setForeground(new java.awt.Color(255, 255, 255));
        idfield.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        getContentPane().add(idfield);
        idfield.setBounds(650, 10, 270, 50);
        getContentPane().add(rideridfield);
        rideridfield.setBounds(260, 30, 0, 0);

        setSize(new java.awt.Dimension(1016, 639));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void viewbuttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_viewbuttonActionPerformed
      
    }//GEN-LAST:event_viewbuttonActionPerformed

    private void acceptbuttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_acceptbuttonActionPerformed
      
    }//GEN-LAST:event_acceptbuttonActionPerformed
public void setNameLabel(String firstName, String lastName, int id, int riderId) {
        String fullName = firstName + " " + lastName;
        fullname.setText(fullName);
        idfield.setText(String.valueOf(id));
        rideridfield.setText(String.valueOf(riderId));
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
            java.util.logging.Logger.getLogger(riderpage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(riderpage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(riderpage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(riderpage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new riderpage().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton acceptbutton;
    private javax.swing.JLabel accepted;
    private javax.swing.JLabel acceptedhighlight;
    private javax.swing.JLabel acceptedicon;
    private javax.swing.JLabel all;
    private javax.swing.JLabel allhighlight;
    private javax.swing.JLabel allicon;
    private javax.swing.JPanel allpanel;
    private javax.swing.JScrollPane allscrollpane;
    private javax.swing.JTable alltable;
    private javax.swing.JLabel fullname;
    private javax.swing.JLabel idfield;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel profbutton;
    private javax.swing.JLabel profbutton1;
    private javax.swing.JLabel rideridfield;
    private javax.swing.JButton viewbutton;
    private javax.swing.JLabel wallet;
    private javax.swing.JLabel wallethighlight;
    private javax.swing.JLabel walleticon;
    // End of variables declaration//GEN-END:variables
}
