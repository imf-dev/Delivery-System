package logistics;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.sql.*;
import javax.imageio.ImageIO;
import javax.sql.rowset.serial.SerialBlob;
import javax.sql.rowset.serial.SerialException;
import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;

public class signupform2 extends javax.swing.JFrame {

    public signupform2() {
        initComponents();
        
     terms.setForeground(Color.RED);
        terms.setText("<html><u>Terms and Conditions and <br>  Privacy Policy</u></html>");
        terms.setCursor(new Cursor(Cursor.HAND_CURSOR));
        terms.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                // Load and display the terms panel asynchronously
                SwingUtilities.invokeLater(new Runnable() {
                    @Override
                    public void run() {
                        jScrollPane2.setVisible(true);
                        showTermsDialog();
                    }
                });
            }
        });
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jPanel1 = new javax.swing.JPanel();
        vehiclecombobox = new javax.swing.JComboBox<>();
        category = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        backbutton = new javax.swing.JButton();
        submitbutton = new javax.swing.JButton();
        platenumberfield = new javax.swing.JTextField();
        jLabel17 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        licensefield = new javax.swing.JTextField();
        orcr = new javax.swing.JLabel();
        drivinglicense = new javax.swing.JLabel();
        backphoto = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        jLabel22 = new javax.swing.JLabel();
        jLabel23 = new javax.swing.JLabel();
        nbi = new javax.swing.JLabel();
        jLabel25 = new javax.swing.JLabel();
        jLabel26 = new javax.swing.JLabel();
        jLabel27 = new javax.swing.JLabel();
        agreecheckbox = new javax.swing.JCheckBox();
        terms = new javax.swing.JLabel();
        drivinglicenseupload = new javax.swing.JButton();
        drivinglicenseinfo = new javax.swing.JButton();
        nbiupload = new javax.swing.JButton();
        orcrupload = new javax.swing.JButton();
        backphotoupload = new javax.swing.JButton();
        profilephotoupload = new javax.swing.JButton();
        profilephotoinfo = new javax.swing.JButton();
        nbiinfo = new javax.swing.JButton();
        orcrinfo = new javax.swing.JButton();
        backphotoinfo = new javax.swing.JButton();
        profilephoto = new javax.swing.JLabel();
        profilephotobig = new javax.swing.JLabel();
        nbibig = new javax.swing.JLabel();
        drivinglicensebig = new javax.swing.JLabel();
        backphotobig = new javax.swing.JLabel();
        orcrbig = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        termspanel = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        infospanel = new javax.swing.JPanel();
        infoss = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Delivery System");
        setAlwaysOnTop(true);
        setResizable(false);
        setSize(new java.awt.Dimension(1000, 600));
        getContentPane().setLayout(null);

        jScrollPane1.setHorizontalScrollBar(null);
        jScrollPane1.setPreferredSize(new java.awt.Dimension(750, 550));

        jPanel1.setBackground(new Color(0, 0, 0, 0));
        jPanel1.setOpaque(false);
        jPanel1.setPreferredSize(new java.awt.Dimension(750, 828));
        jPanel1.setOpaque(false);
        jPanel1.setLayout(null);
        jPanel1.setBorder(null);

        vehiclecombobox.setBackground(new java.awt.Color(252, 248, 242));
        vehiclecombobox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Choose Vehicle Type", "Motorcycle 50kg", "SUV 300kg", "Pick-Up 800kg", "FB Truck 2000kg", "Aluminum Truck 5000kg" }));
        vehiclecombobox.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        vehiclecombobox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                vehiclecomboboxActionPerformed(evt);
            }
        });
        jPanel1.add(vehiclecombobox);
        vehiclecombobox.setBounds(60, 100, 280, 30);

        category.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        category.setText("Rider");
        jPanel1.add(category);
        category.setBounds(130, 30, 120, 30);

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/smallbar.png"))); // NOI18N
        jPanel1.add(jLabel3);
        jLabel3.setBounds(40, 10, 70, 40);

        jLabel4.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel4.setText("Sign Up as");
        jPanel1.add(jLabel4);
        jLabel4.setBounds(50, 30, 100, 30);

        jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/smallbar2.png"))); // NOI18N
        jPanel1.add(jLabel6);
        jLabel6.setBounds(40, 220, 60, 50);

        jLabel10.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/licenseicon.png"))); // NOI18N
        jPanel1.add(jLabel10);
        jLabel10.setBounds(380, 60, 30, 40);

        jLabel14.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel14.setText("Supporting Documents");
        jPanel1.add(jLabel14);
        jLabel14.setBounds(50, 240, 260, 40);

        jLabel15.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel15.setIcon(new javax.swing.ImageIcon(getClass().getResource("/vehicleicon.png"))); // NOI18N
        jPanel1.add(jLabel15);
        jLabel15.setBounds(50, 140, 30, 40);

        jLabel19.setFont(new java.awt.Font("SansSerif", 0, 15)); // NOI18N
        jLabel19.setText("License Number");
        jPanel1.add(jLabel19);
        jLabel19.setBounds(410, 60, 160, 40);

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
        backbutton.setBounds(550, 660, 130, 50);

        submitbutton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/submitbutton.png"))); // NOI18N
        submitbutton.setBorderPainted(false);
        submitbutton.setFocusPainted(false);
        submitbutton.setContentAreaFilled(false);
        submitbutton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                submitbuttonActionPerformed(evt);
            }
        });
        jPanel1.add(submitbutton);
        submitbutton.setBounds(550, 720, 130, 50);

        platenumberfield.setBackground(new java.awt.Color(252, 248, 242));
        platenumberfield.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 2, true));
        platenumberfield.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                platenumberfieldActionPerformed(evt);
            }
        });
        jPanel1.add(platenumberfield);
        platenumberfield.setBounds(60, 180, 280, 30);

        jLabel17.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel17.setIcon(new javax.swing.ImageIcon(getClass().getResource("/vehicleicon.png"))); // NOI18N
        jPanel1.add(jLabel17);
        jLabel17.setBounds(50, 60, 30, 40);

        jLabel18.setFont(new java.awt.Font("SansSerif", 0, 15)); // NOI18N
        jLabel18.setText("Vehicle Type");
        jPanel1.add(jLabel18);
        jLabel18.setBounds(80, 60, 160, 40);

        licensefield.setBackground(new java.awt.Color(252, 248, 242));
        licensefield.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 2, true));
        licensefield.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                licensefieldActionPerformed(evt);
            }
        });
        jPanel1.add(licensefield);
        licensefield.setBounds(390, 100, 280, 30);

        orcr.setBackground(new java.awt.Color(255, 242, 223));
        orcr.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(70, 162, 74), 1, true));
        orcr.setOpaque(true);
        jPanel1.add(orcr);
        orcr.setBounds(520, 330, 160, 140);

        drivinglicense.setBackground(new java.awt.Color(255, 242, 223));
        drivinglicense.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(70, 162, 74), 1, true));
        drivinglicense.setOpaque(true);
        jPanel1.add(drivinglicense);
        drivinglicense.setBounds(60, 560, 160, 140);

        backphoto.setBackground(new java.awt.Color(255, 242, 223));
        backphoto.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(70, 162, 74), 1, true));
        backphoto.setOpaque(true);
        jPanel1.add(backphoto);
        backphoto.setBounds(290, 560, 160, 140);

        jLabel20.setFont(new java.awt.Font("SansSerif", 0, 15)); // NOI18N
        jLabel20.setText("Vehicle Plate Number");
        jPanel1.add(jLabel20);
        jLabel20.setBounds(80, 140, 160, 40);

        jLabel22.setFont(new java.awt.Font("SansSerif", 0, 13)); // NOI18N
        jLabel22.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel22.setText("Valid NBI/Brgy/Police Clearance");
        jPanel1.add(jLabel22);
        jLabel22.setBounds(260, 300, 220, 30);

        jLabel23.setFont(new java.awt.Font("SansSerif", 0, 13)); // NOI18N
        jLabel23.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel23.setText("OR & CR");
        jPanel1.add(jLabel23);
        jLabel23.setBounds(520, 300, 160, 30);

        nbi.setBackground(new java.awt.Color(255, 242, 223));
        nbi.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(70, 162, 74), 1, true));
        nbi.setOpaque(true);
        jPanel1.add(nbi);
        nbi.setBounds(290, 330, 160, 140);

        jLabel25.setFont(new java.awt.Font("SansSerif", 0, 13)); // NOI18N
        jLabel25.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel25.setText("Vehicle Back Photo");
        jPanel1.add(jLabel25);
        jLabel25.setBounds(290, 530, 160, 30);

        jLabel26.setFont(new java.awt.Font("SansSerif", 0, 13)); // NOI18N
        jLabel26.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel26.setText("Driving License ID");
        jPanel1.add(jLabel26);
        jLabel26.setBounds(60, 530, 160, 30);

        jLabel27.setFont(new java.awt.Font("SansSerif", 0, 13)); // NOI18N
        jLabel27.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel27.setText("Profile Photo");
        jPanel1.add(jLabel27);
        jLabel27.setBounds(60, 300, 160, 30);

        agreecheckbox.setBackground(new java.awt.Color(255, 255, 255));
        agreecheckbox.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        agreecheckbox.setText("   I agree to Deliver-ease’s");
        agreecheckbox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                agreecheckboxActionPerformed(evt);
            }
        });
        jPanel1.add(agreecheckbox);
        agreecheckbox.setBounds(510, 570, 210, 23);

        terms.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        terms.setText("Terms and Conditions and Privacy Policy");
        jPanel1.add(terms);
        terms.setBounds(540, 590, 230, 40);

        drivinglicenseupload.setIcon(new javax.swing.ImageIcon(getClass().getResource("/upload.png"))); // NOI18N
        drivinglicenseupload.setBorderPainted(false);
        drivinglicenseupload.setFocusPainted(false);
        drivinglicenseupload.setContentAreaFilled(false);
        drivinglicenseupload.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                drivinglicenseuploadActionPerformed(evt);
            }
        });
        jPanel1.add(drivinglicenseupload);
        drivinglicenseupload.setBounds(130, 710, 60, 20);

        drivinglicenseinfo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/info.png"))); // NOI18N
        drivinglicenseinfo.setBorderPainted(false);
        drivinglicenseinfo.setFocusPainted(false);
        drivinglicenseinfo.setContentAreaFilled(false);
        drivinglicenseinfo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                drivinglicenseinfoActionPerformed(evt);
            }
        });
        jPanel1.add(drivinglicenseinfo);
        drivinglicenseinfo.setBounds(200, 710, 20, 20);

        nbiupload.setIcon(new javax.swing.ImageIcon(getClass().getResource("/upload.png"))); // NOI18N
        nbiupload.setBorderPainted(false);
        nbiupload.setFocusPainted(false);
        nbiupload.setContentAreaFilled(false);
        nbiupload.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                nbiuploadActionPerformed(evt);
            }
        });
        jPanel1.add(nbiupload);
        nbiupload.setBounds(360, 480, 60, 20);

        orcrupload.setIcon(new javax.swing.ImageIcon(getClass().getResource("/upload.png"))); // NOI18N
        orcrupload.setBorderPainted(false);
        orcrupload.setFocusPainted(false);
        orcrupload.setContentAreaFilled(false);
        orcrupload.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                orcruploadActionPerformed(evt);
            }
        });
        jPanel1.add(orcrupload);
        orcrupload.setBounds(590, 480, 60, 20);

        backphotoupload.setIcon(new javax.swing.ImageIcon(getClass().getResource("/upload.png"))); // NOI18N
        backphotoupload.setBorderPainted(false);
        backphotoupload.setFocusPainted(false);
        backphotoupload.setContentAreaFilled(false);
        backphotoupload.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                backphotouploadActionPerformed(evt);
            }
        });
        jPanel1.add(backphotoupload);
        backphotoupload.setBounds(360, 710, 60, 20);

        profilephotoupload.setIcon(new javax.swing.ImageIcon(getClass().getResource("/upload.png"))); // NOI18N
        profilephotoupload.setBorderPainted(false);
        profilephotoupload.setFocusPainted(false);
        profilephotoupload.setContentAreaFilled(false);
        profilephotoupload.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                profilephotouploadActionPerformed(evt);
            }
        });
        jPanel1.add(profilephotoupload);
        profilephotoupload.setBounds(130, 480, 60, 20);

        profilephotoinfo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/info.png"))); // NOI18N
        profilephotoinfo.setBorderPainted(false);
        profilephotoinfo.setFocusPainted(false);
        profilephotoinfo.setContentAreaFilled(false);
        profilephotoinfo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                profilephotoinfoActionPerformed(evt);
            }
        });
        jPanel1.add(profilephotoinfo);
        profilephotoinfo.setBounds(200, 480, 20, 20);

        nbiinfo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/info.png"))); // NOI18N
        nbiinfo.setBorderPainted(false);
        nbiinfo.setFocusPainted(false);
        nbiinfo.setContentAreaFilled(false);
        nbiinfo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                nbiinfoActionPerformed(evt);
            }
        });
        jPanel1.add(nbiinfo);
        nbiinfo.setBounds(430, 480, 20, 20);

        orcrinfo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/info.png"))); // NOI18N
        orcrinfo.setBorderPainted(false);
        orcrinfo.setFocusPainted(false);
        orcrinfo.setContentAreaFilled(false);
        orcrinfo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                orcrinfoActionPerformed(evt);
            }
        });
        jPanel1.add(orcrinfo);
        orcrinfo.setBounds(660, 480, 20, 20);

        backphotoinfo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/info.png"))); // NOI18N
        backphotoinfo.setBorderPainted(false);
        backphotoinfo.setFocusPainted(false);
        backphotoinfo.setContentAreaFilled(false);
        backphotoinfo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                backphotoinfoActionPerformed(evt);
            }
        });
        jPanel1.add(backphotoinfo);
        backphotoinfo.setBounds(430, 710, 20, 20);

        profilephoto.setBackground(new java.awt.Color(255, 242, 223));
        profilephoto.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(70, 162, 74), 1, true));
        profilephoto.setOpaque(true);
        jPanel1.add(profilephoto);
        profilephoto.setBounds(60, 330, 160, 140);

        profilephotobig.setText("jLabel7");
        jPanel1.add(profilephotobig);
        profilephotobig.setBounds(120, 380, 34, 14);

        nbibig.setText("jLabel7");
        jPanel1.add(nbibig);
        nbibig.setBounds(120, 380, 34, 14);

        drivinglicensebig.setText("jLabel7");
        jPanel1.add(drivinglicensebig);
        drivinglicensebig.setBounds(120, 380, 34, 14);

        backphotobig.setText("jLabel7");
        jPanel1.add(backphotobig);
        backphotobig.setBounds(120, 380, 34, 14);

        orcrbig.setText("jLabel7");
        jPanel1.add(orcrbig);
        orcrbig.setBounds(120, 380, 34, 14);

        jScrollPane1.setViewportView(jPanel1);

        getContentPane().add(jScrollPane1);
        jScrollPane1.setBounds(110, 94, 780, 465);
        jScrollPane1.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane1.setBackground(new Color(0, 0, 0, 0));
        jScrollPane1.setViewportBorder(null);
        jScrollPane1.getViewport().setBackground(new Color(0, 0, 0, 0));
        jScrollPane1.getViewport().setOpaque(false);
        jScrollPane1.setOpaque(false);
        jScrollPane1.setBorder(null);

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/loginpanel.png"))); // NOI18N
        getContentPane().add(jLabel2);
        jLabel2.setBounds(0, 0, 980, 600);

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/loginbg.png"))); // NOI18N
        getContentPane().add(jLabel1);
        jLabel1.setBounds(0, 0, 1000, 600);

        jScrollPane2.setHorizontalScrollBar(null);
        jScrollPane2.setPreferredSize(new java.awt.Dimension(450, 500));
        jScrollPane2.setVisible(false);

        termspanel.setPreferredSize(new java.awt.Dimension(450, 1450));
        termspanel.setRequestFocusEnabled(false);
        termspanel.setLayout(null);

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/termsandconditions.png"))); // NOI18N
        termspanel.add(jLabel5);
        jLabel5.setBounds(0, 0, 450, 1500);

        jScrollPane2.setViewportView(termspanel);

        getContentPane().add(jScrollPane2);
        jScrollPane2.setBounds(0, 0, 450, 500);

        jScrollPane3.setHorizontalScrollBar(null);
        jScrollPane3.setPreferredSize(new java.awt.Dimension(440, 500));
        jScrollPane3.setVisible(false);

        infospanel.setPreferredSize(new java.awt.Dimension(450, 1450));
        infospanel.setRequestFocusEnabled(false);
        infospanel.setLayout(null);

        infoss.setIcon(new javax.swing.ImageIcon(getClass().getResource("/profilephotoinfo.png"))); // NOI18N
        infospanel.add(infoss);
        infoss.setBounds(0, 0, 450, 700);

        jScrollPane3.setViewportView(infospanel);

        getContentPane().add(jScrollPane3);
        jScrollPane3.setBounds(0, 0, 440, 500);

        setSize(new java.awt.Dimension(1016, 639));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void platenumberfieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_platenumberfieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_platenumberfieldActionPerformed

    private void licensefieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_licensefieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_licensefieldActionPerformed

    private void agreecheckboxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_agreecheckboxActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_agreecheckboxActionPerformed

    private void profilephotouploadActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_profilephotouploadActionPerformed
    JFileChooser fileChooser = new JFileChooser();
    fileChooser.setCurrentDirectory(new File(System.getProperty("user.home")));
    
    FileNameExtensionFilter filter = new FileNameExtensionFilter("Image files", "jpg", "jpeg", "png", "gif");
    fileChooser.setFileFilter(filter);

    int result = fileChooser.showOpenDialog(this);
    
    if (result == JFileChooser.APPROVE_OPTION) {
        File selectedFile = fileChooser.getSelectedFile();
        String imagePath = selectedFile.getAbsolutePath();
        
        ImageIcon resizedImageIcon = resizeImage(imagePath, profilephoto.getWidth(), profilephoto.getHeight());
        profilephoto.setIcon(resizedImageIcon);

        ImageIcon originalImageIcon = new ImageIcon(imagePath);
        profilephotobig.setIcon(originalImageIcon);
    }

    }//GEN-LAST:event_profilephotouploadActionPerformed

    private void nbiuploadActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nbiuploadActionPerformed
    JFileChooser fileChooser = new JFileChooser();
    fileChooser.setCurrentDirectory(new File(System.getProperty("user.home")));
    
    FileNameExtensionFilter filter = new FileNameExtensionFilter("Image files", "jpg", "jpeg", "png", "gif");
    fileChooser.setFileFilter(filter);

    int result = fileChooser.showOpenDialog(this);
    
    if (result == JFileChooser.APPROVE_OPTION) {
        File selectedFile = fileChooser.getSelectedFile();
        String imagePath = selectedFile.getAbsolutePath();
        
        ImageIcon resizedImageIcon = resizeImage(imagePath, nbi.getWidth(), nbi.getHeight());
        nbi.setIcon(resizedImageIcon);
        
        ImageIcon originalImageIcon = new ImageIcon(imagePath);
        nbibig.setIcon(originalImageIcon);
    }
    }//GEN-LAST:event_nbiuploadActionPerformed

    private void vehiclecomboboxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_vehiclecomboboxActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_vehiclecomboboxActionPerformed

    private void orcruploadActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_orcruploadActionPerformed
        JFileChooser fileChooser = new JFileChooser();
    fileChooser.setCurrentDirectory(new File(System.getProperty("user.home")));
    
    FileNameExtensionFilter filter = new FileNameExtensionFilter("Image files", "jpg", "jpeg", "png", "gif");
    fileChooser.setFileFilter(filter);

    int result = fileChooser.showOpenDialog(this);
    
    if (result == JFileChooser.APPROVE_OPTION) {
        File selectedFile = fileChooser.getSelectedFile();
        String imagePath = selectedFile.getAbsolutePath();
        
        ImageIcon resizedImageIcon = resizeImage(imagePath, orcr.getWidth(), orcr.getHeight());
        orcr.setIcon(resizedImageIcon);
        
        ImageIcon originalImageIcon = new ImageIcon(imagePath);
        orcrbig.setIcon(originalImageIcon);
    }
    }//GEN-LAST:event_orcruploadActionPerformed

    private void drivinglicenseuploadActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_drivinglicenseuploadActionPerformed
        JFileChooser fileChooser = new JFileChooser();
    fileChooser.setCurrentDirectory(new File(System.getProperty("user.home")));
    
    FileNameExtensionFilter filter = new FileNameExtensionFilter("Image files", "jpg", "jpeg", "png", "gif");
    fileChooser.setFileFilter(filter);

    int result = fileChooser.showOpenDialog(this);
    
    if (result == JFileChooser.APPROVE_OPTION) {
        File selectedFile = fileChooser.getSelectedFile();
        String imagePath = selectedFile.getAbsolutePath();
        
        ImageIcon resizedImageIcon = resizeImage(imagePath, drivinglicense.getWidth(), drivinglicense.getHeight());
        drivinglicense.setIcon(resizedImageIcon);
        
        ImageIcon originalImageIcon = new ImageIcon(imagePath);
        drivinglicensebig.setIcon(originalImageIcon);
    }
    }//GEN-LAST:event_drivinglicenseuploadActionPerformed

    private void backphotouploadActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_backphotouploadActionPerformed
    JFileChooser fileChooser = new JFileChooser();
    fileChooser.setCurrentDirectory(new File(System.getProperty("user.home")));
    
    FileNameExtensionFilter filter = new FileNameExtensionFilter("Image files", "jpg", "jpeg", "png", "gif");
    fileChooser.setFileFilter(filter);

    int result = fileChooser.showOpenDialog(this);
    
    if (result == JFileChooser.APPROVE_OPTION) {
        File selectedFile = fileChooser.getSelectedFile();
        String imagePath = selectedFile.getAbsolutePath();
        
        ImageIcon resizedImageIcon = resizeImage(imagePath, backphoto.getWidth(), backphoto.getHeight());
        backphoto.setIcon(resizedImageIcon);
        
        ImageIcon originalImageIcon = new ImageIcon(imagePath);
        backphotobig.setIcon(originalImageIcon);

    }
    }//GEN-LAST:event_backphotouploadActionPerformed

    private void backbuttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_backbuttonActionPerformed
        signupform signupform = new signupform(); 
    signupform.setVisible(true); 
    this.dispose();
    }//GEN-LAST:event_backbuttonActionPerformed

    private void submitbuttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_submitbuttonActionPerformed
    String vehicleType = vehiclecombobox.getSelectedItem().toString();
    String licenseNumber = licensefield.getText();
    String plateNumber = platenumberfield.getText();

    if (vehicleType.equals("Choose Vehicle Type") || licenseNumber.isEmpty() || plateNumber.isEmpty() ||
        profilephoto.getIcon() == null || nbi.getIcon() == null || orcr.getIcon() == null || 
        drivinglicense.getIcon() == null || backphoto.getIcon() == null || !agreecheckbox.isSelected()) {
        JOptionPane.showMessageDialog(this, "Please input all the necessary details", "Error", JOptionPane.ERROR_MESSAGE);
        return;
    }
    Connection conn = null;
    PreparedStatement updateStmt = null;
    ResultSet rs = null;

    try {
        Class.forName("com.mysql.cj.jdbc.Driver");

        conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/logistics", "root", "");

        String query = "SELECT MAX(confirmid) FROM confirmations";
        Statement stmt = conn.createStatement();
        rs = stmt.executeQuery(query);

        int confirmid = 0;
        if (rs.next()) {
            confirmid = rs.getInt(1); 
        } else {
            JOptionPane.showMessageDialog(this, "Error: Unable to retrieve confirmid", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        updateStmt = conn.prepareStatement("UPDATE confirmations SET vehicletype=?, licensenumber=?, platenumber=?, profilephoto=?, nbi=?, orcr=?, drivinglicense=?, backphoto=? WHERE confirmid = ?");

        updateStmt.setString(1, vehicleType);
        updateStmt.setString(2, licenseNumber);
        updateStmt.setString(3, plateNumber);

        updateStmt.setBlob(4, iconToBlob(profilephoto.getIcon())); 
        updateStmt.setBlob(5, iconToBlob(nbi.getIcon())); 
        updateStmt.setBlob(6, iconToBlob(orcr.getIcon())); 
        updateStmt.setBlob(7, iconToBlob(drivinglicense.getIcon())); 
        updateStmt.setBlob(8, iconToBlob(backphoto.getIcon()));

        updateStmt.setInt(9, confirmid);

        int rowsAffected = updateStmt.executeUpdate();

        if (rowsAffected > 0) {
            PreparedStatement insertImagesStmt = conn.prepareStatement("INSERT INTO images (profilephoto, nbi, orcr, drivinglicense, backphoto) VALUES (?, ?, ?, ?, ?)");
            insertImagesStmt.setBlob(1, originalIconToBlob(profilephotobig.getIcon())); 
            insertImagesStmt.setBlob(2, originalIconToBlob(nbibig.getIcon())); 
            insertImagesStmt.setBlob(3, originalIconToBlob(orcrbig.getIcon())); 
            insertImagesStmt.setBlob(4, originalIconToBlob(drivinglicensebig.getIcon())); 
            insertImagesStmt.setBlob(5, originalIconToBlob(backphotobig.getIcon())); 
            insertImagesStmt.executeUpdate();
            insertImagesStmt.close();

            System.out.println("Update successful.");
            JOptionPane.showMessageDialog(this, "Waiting for Approval");
            this.dispose();
            java.awt.EventQueue.invokeLater(new Runnable() {
                public void run() {
                    new loginpage().setVisible(true);
                }
            });
        } else {
            System.out.println("Update failed.");
        }
    } catch (ClassNotFoundException | SQLException e) {
        e.printStackTrace();
    } finally {
        if (rs != null) {
            try {
                rs.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        if (updateStmt != null) {
            try {
                updateStmt.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}

private Blob originalIconToBlob(Icon icon) throws SQLException {
    if (icon != null && icon instanceof ImageIcon) {
        ImageIcon imageIcon = (ImageIcon) icon;
        Image image = imageIcon.getImage();

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        try {
            ImageIO.write(toBufferedImage(image), "png", baos);
        } catch (IOException e) {
            throw new SQLException("Error converting icon to Blob: " + e.getMessage());
        }

        byte[] bytes = baos.toByteArray();
        try {
            return new SerialBlob(bytes);
        } catch (SerialException e) {
            throw new SQLException("Error converting icon to Blob: " + e.getMessage());
        }
    } else {
        return null;
    }
    }//GEN-LAST:event_submitbuttonActionPerformed

    private void profilephotoinfoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_profilephotoinfoActionPerformed
    JDialog dialog = new JDialog(this, "Profile Photo Info", true);
    dialog.setSize(460, 500); 

    jScrollPane3.setPreferredSize(new Dimension(445, 500));
    jScrollPane3.setVisible(true);
    infospanel.setPreferredSize(new Dimension(445, 700));

    ImageIcon icon = new ImageIcon(getClass().getResource("/profilephotoinfo.png"));
    infoss.setIcon(icon);
    dialog.add(jScrollPane3);
    dialog.setLocationRelativeTo(null);
    dialog.setVisible(true);
    
    }//GEN-LAST:event_profilephotoinfoActionPerformed

    private void nbiinfoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nbiinfoActionPerformed
    JDialog dialog = new JDialog(this, "Valid NBI/Brgy/Police Clearance Info", true);
    dialog.setSize(460, 500); 

    jScrollPane3.setPreferredSize(new Dimension(445, 500));
    jScrollPane3.setVisible(true);
    infospanel.setPreferredSize(new Dimension(445, 700));

    ImageIcon icon = new ImageIcon(getClass().getResource("/nbiinfo.png"));
    infoss.setIcon(icon);
    dialog.add(jScrollPane3);
    dialog.setLocationRelativeTo(null);
    dialog.setVisible(true);
    }//GEN-LAST:event_nbiinfoActionPerformed

    private void orcrinfoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_orcrinfoActionPerformed
JDialog dialog = new JDialog(this, "OR & CR Info", true);
    dialog.setSize(460, 500); 

    jScrollPane3.setPreferredSize(new Dimension(445, 500));
    jScrollPane3.setVisible(true);
    infospanel.setPreferredSize(new Dimension(445, 580));

    ImageIcon icon = new ImageIcon(getClass().getResource("/orcrinfo.png"));
    infoss.setIcon(icon);
    dialog.add(jScrollPane3);
    dialog.setLocationRelativeTo(null);
    dialog.setVisible(true);
    }//GEN-LAST:event_orcrinfoActionPerformed

    private void drivinglicenseinfoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_drivinglicenseinfoActionPerformed
    JDialog dialog = new JDialog(this, "Driving License ID Info", true);
    dialog.setSize(460, 500); 

    jScrollPane3.setPreferredSize(new Dimension(445, 500));
    jScrollPane3.setVisible(true);
    infospanel.setPreferredSize(new Dimension(445, 560));

    ImageIcon icon = new ImageIcon(getClass().getResource("/drivinglicenseinfo.png"));
    infoss.setIcon(icon);
    dialog.add(jScrollPane3);
    dialog.setLocationRelativeTo(null);
    dialog.setVisible(true);
    }//GEN-LAST:event_drivinglicenseinfoActionPerformed

    private void backphotoinfoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_backphotoinfoActionPerformed
JDialog dialog = new JDialog(this, "Vehicle Back Photo Info", true);
    dialog.setSize(460, 500); 

    jScrollPane3.setPreferredSize(new Dimension(445, 500));
    jScrollPane3.setVisible(true);
    infospanel.setPreferredSize(new Dimension(445, 560));

    ImageIcon icon = new ImageIcon(getClass().getResource("/backphotoinfo.png"));
    infoss.setIcon(icon);
    dialog.add(jScrollPane3);
    dialog.setLocationRelativeTo(null);
    dialog.setVisible(true);
    }//GEN-LAST:event_backphotoinfoActionPerformed

    private void showTermsDialog() {
    JDialog dialog = new JDialog(this, "Terms and Conditions", true); 
    dialog.setSize(470, 500);
    dialog.setLocationRelativeTo(null);

    JPanel termsPanel = new JPanel();
    termsPanel.setPreferredSize(new Dimension(450, 500));
    termsPanel.setLayout(new BorderLayout());
    termsPanel.add(jScrollPane2);
    dialog.add(termsPanel);

    dialog.setVisible(true);
}

private ImageIcon resizeImage(String imagePath, int width, int height) {
    ImageIcon imageIcon = new ImageIcon(imagePath);
    Image image = imageIcon.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
    return new ImageIcon(image);
}
    
private Blob iconToBlob(Icon icon) throws SQLException {
    if (icon != null && icon instanceof ImageIcon) {
        ImageIcon imageIcon = (ImageIcon) icon;
        Image image = imageIcon.getImage();

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        try {
            ImageIO.write(toBufferedImage(image), "png", baos);
        } catch (IOException e) {
            throw new SQLException("Error converting icon to Blob: " + e.getMessage());
        }

        byte[] bytes = baos.toByteArray();
        try {
            return new SerialBlob(bytes);
        } catch (SerialException e) {
            throw new SQLException("Error converting icon to Blob: " + e.getMessage());
        }
    } else {
        return null;
    }
}

private BufferedImage toBufferedImage(Image img) {
    if (img instanceof BufferedImage) {
        return (BufferedImage) img;
    }

    BufferedImage bufferedImage = new BufferedImage(img.getWidth(null), img.getHeight(null), BufferedImage.TYPE_INT_ARGB);
    Graphics2D g2d = bufferedImage.createGraphics();
    g2d.drawImage(img, 0, 0, null);
    g2d.dispose();
    return bufferedImage;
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
            java.util.logging.Logger.getLogger(signupform2.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(signupform2.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(signupform2.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(signupform2.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new signupform2().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JCheckBox agreecheckbox;
    private javax.swing.JButton backbutton;
    private javax.swing.JLabel backphoto;
    private javax.swing.JLabel backphotobig;
    private javax.swing.JButton backphotoinfo;
    private javax.swing.JButton backphotoupload;
    private javax.swing.JLabel category;
    private javax.swing.JLabel drivinglicense;
    private javax.swing.JLabel drivinglicensebig;
    private javax.swing.JButton drivinglicenseinfo;
    private javax.swing.JButton drivinglicenseupload;
    private javax.swing.JPanel infospanel;
    private javax.swing.JLabel infoss;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTextField licensefield;
    private javax.swing.JLabel nbi;
    private javax.swing.JLabel nbibig;
    private javax.swing.JButton nbiinfo;
    private javax.swing.JButton nbiupload;
    private javax.swing.JLabel orcr;
    private javax.swing.JLabel orcrbig;
    private javax.swing.JButton orcrinfo;
    private javax.swing.JButton orcrupload;
    private javax.swing.JTextField platenumberfield;
    private javax.swing.JLabel profilephoto;
    private javax.swing.JLabel profilephotobig;
    private javax.swing.JButton profilephotoinfo;
    private javax.swing.JButton profilephotoupload;
    private javax.swing.JButton submitbutton;
    private javax.swing.JLabel terms;
    private javax.swing.JPanel termspanel;
    private javax.swing.JComboBox<String> vehiclecombobox;
    // End of variables declaration//GEN-END:variables
}
