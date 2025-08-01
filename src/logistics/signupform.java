package logistics;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.DefaultComboBoxModel;
import javax.swing.*;
import javax.swing.ScrollPaneConstants;

public class signupform extends javax.swing.JFrame {

    public signupform() {
        initComponents();
        
    provincecombobox.setModel(new DefaultComboBoxModel<>(new String[]{"Choose Province", "Cavite", "Laguna", "Batangas", "Rizal", "Quezon"}));

    municipalitycombobox.setModel(new DefaultComboBoxModel<>(new String[]{"Choose Municipality"}));

    provincecombobox.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            provincecomboboxActionPerformed(evt);
        }
    });
    
   numberfield.addKeyListener(new KeyAdapter() {
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                if (!(Character.isDigit(c) || isValidSpecialCharacter(c) || c == KeyEvent.VK_BACK_SPACE || c == KeyEvent.VK_ENTER)) {
                    e.consume();
                    showWarningDialog("Only numbers are allowed!!");
                }
            }
        });
    
    }
@SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jPanel1 = new javax.swing.JPanel();
        unsee = new javax.swing.JButton();
        see = new javax.swing.JButton();
        category = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        forrider = new javax.swing.JButton();
        forclient = new javax.swing.JButton();
        passwordfield = new javax.swing.JPasswordField();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        numberfield = new javax.swing.JTextField();
        firstnamefield = new javax.swing.JTextField();
        jLabel18 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        usernamefield = new javax.swing.JTextField();
        jLabel22 = new javax.swing.JLabel();
        jLabel23 = new javax.swing.JLabel();
        lastnamefield1 = new javax.swing.JTextField();
        municipalitycombobox = new javax.swing.JComboBox<>();
        jLabel24 = new javax.swing.JLabel();
        jLabel25 = new javax.swing.JLabel();
        sexcombobox = new javax.swing.JComboBox<>();
        provincecombobox = new javax.swing.JComboBox<>();
        jLabel27 = new javax.swing.JLabel();
        jLabel28 = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        addressfield = new javax.swing.JTextArea();
        backbutton = new javax.swing.JButton();
        submitbutton = new javax.swing.JButton();
        nextbutton = new javax.swing.JButton();
        birthdayfield = new com.toedter.calendar.JDateChooser();
        jLabel2 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Delivery System");
        setAlwaysOnTop(true);
        setResizable(false);
        getContentPane().setLayout(null);

        jScrollPane1.setPreferredSize(new java.awt.Dimension(750, 810));

        jPanel1.setBackground(new Color(0, 0, 0, 0));
        jPanel1.setOpaque(false);
        jPanel1.setPreferredSize(new java.awt.Dimension(750, 810));
        jPanel1.setOpaque(false);
        jPanel1.setLayout(null);
        jPanel1.setBorder(null);

        unsee.setIcon(new javax.swing.ImageIcon(getClass().getResource("/unsee.png"))); // NOI18N
        unsee.setBorderPainted(false);
        unsee.setFocusPainted(false);
        unsee.setContentAreaFilled(false);
        unsee.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                unseeActionPerformed(evt);
            }
        });
        jPanel1.add(unsee);
        unsee.setBounds(680, 170, 30, 30);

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
        jPanel1.add(see);
        see.setBounds(680, 170, 30, 30);

        category.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        category.setText("-----");
        jPanel1.add(category);
        category.setBounds(130, 30, 120, 30);

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/smallbar.png"))); // NOI18N
        jPanel1.add(jLabel3);
        jLabel3.setBounds(40, 10, 70, 40);

        jLabel4.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel4.setText("Sign Up as");
        jPanel1.add(jLabel4);
        jLabel4.setBounds(50, 30, 100, 30);

        jLabel5.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel5.setText("or");
        jPanel1.add(jLabel5);
        jLabel5.setBounds(370, 30, 30, 30);

        jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/smallbar2.png"))); // NOI18N
        jPanel1.add(jLabel6);
        jLabel6.setBounds(40, 70, 60, 50);

        jLabel7.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel7.setText("Personal Information");
        jPanel1.add(jLabel7);
        jLabel7.setBounds(50, 220, 210, 40);

        jLabel8.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/birthdayicon.png"))); // NOI18N
        jPanel1.add(jLabel8);
        jLabel8.setBounds(400, 260, 30, 40);

        jLabel9.setFont(new java.awt.Font("SansSerif", 0, 15)); // NOI18N
        jLabel9.setText("Last Name");
        jPanel1.add(jLabel9);
        jLabel9.setBounds(230, 260, 160, 40);

        jLabel10.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/password.png"))); // NOI18N
        jPanel1.add(jLabel10);
        jLabel10.setBounds(400, 130, 20, 40);

        jLabel11.setFont(new java.awt.Font("SansSerif", 0, 15)); // NOI18N
        jLabel11.setText("Sex");
        jPanel1.add(jLabel11);
        jLabel11.setBounds(440, 340, 160, 40);

        forrider.setBackground(new Color(0,0,0,0));
        forrider.setIcon(new javax.swing.ImageIcon(getClass().getResource("/forrider.png"))); // NOI18N
        forrider.setBorderPainted(false);
        forrider.setFocusPainted(false);
        forrider.setContentAreaFilled(false);
        forrider.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                forriderActionPerformed(evt);
            }
        });
        jPanel1.add(forrider);
        forrider.setBounds(250, 20, 110, 60);

        forclient.setBackground(new Color(0,0,0,0));
        forclient.setIcon(new javax.swing.ImageIcon(getClass().getResource("/forclient.png"))); // NOI18N
        forclient.setBorderPainted(false);
        forclient.setFocusPainted(false);
        forclient.setContentAreaFilled(false);
        forclient.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                forclientActionPerformed(evt);
            }
        });
        jPanel1.add(forclient);
        forclient.setBounds(410, 20, 110, 60);

        passwordfield.setBackground(new java.awt.Color(252, 248, 242));
        passwordfield.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 2, true));
        passwordfield.setEchoChar('•');
        passwordfield.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                passwordfieldActionPerformed(evt);
            }
        });
        jPanel1.add(passwordfield);
        passwordfield.setBounds(410, 170, 270, 30);

        jLabel12.setText("(min 6 characters)");
        jPanel1.add(jLabel12);
        jLabel12.setBounds(430, 200, 110, 20);

        jLabel13.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel13.setIcon(new javax.swing.ImageIcon(getClass().getResource("/smallbar2.png"))); // NOI18N
        jPanel1.add(jLabel13);
        jLabel13.setBounds(40, 210, 70, 30);

        jLabel14.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel14.setText("Create Account");
        jPanel1.add(jLabel14);
        jLabel14.setBounds(50, 90, 130, 40);

        jLabel15.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel15.setIcon(new javax.swing.ImageIcon(getClass().getResource("/email.png"))); // NOI18N
        jPanel1.add(jLabel15);
        jLabel15.setBounds(60, 130, 30, 40);

        jLabel16.setFont(new java.awt.Font("SansSerif", 0, 15)); // NOI18N
        jLabel16.setText("Email");
        jPanel1.add(jLabel16);
        jLabel16.setBounds(100, 130, 160, 40);

        jLabel17.setFont(new java.awt.Font("SansSerif", 0, 15)); // NOI18N
        jLabel17.setText("Municipality");
        jPanel1.add(jLabel17);
        jLabel17.setBounds(410, 450, 160, 40);

        numberfield.setBackground(new java.awt.Color(252, 248, 242));
        numberfield.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 2, true));
        jPanel1.add(numberfield);
        numberfield.setBounds(70, 380, 300, 30);

        firstnamefield.setBackground(new java.awt.Color(252, 248, 242));
        firstnamefield.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 2, true));
        jPanel1.add(firstnamefield);
        firstnamefield.setBounds(70, 300, 140, 30);

        jLabel18.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel18.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sexicon.png"))); // NOI18N
        jPanel1.add(jLabel18);
        jLabel18.setBounds(400, 340, 30, 40);

        jLabel19.setFont(new java.awt.Font("SansSerif", 0, 15)); // NOI18N
        jLabel19.setText("Password");
        jPanel1.add(jLabel19);
        jLabel19.setBounds(430, 130, 160, 40);

        jLabel20.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel20.setIcon(new javax.swing.ImageIcon(getClass().getResource("/nameicon.png"))); // NOI18N
        jPanel1.add(jLabel20);
        jLabel20.setBounds(60, 260, 30, 40);

        jLabel21.setFont(new java.awt.Font("SansSerif", 0, 15)); // NOI18N
        jLabel21.setText("First Name");
        jPanel1.add(jLabel21);
        jLabel21.setBounds(90, 260, 160, 40);

        usernamefield.setBackground(new java.awt.Color(252, 248, 242));
        usernamefield.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 2, true));
        jPanel1.add(usernamefield);
        usernamefield.setBounds(70, 170, 300, 30);

        jLabel22.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel22.setIcon(new javax.swing.ImageIcon(getClass().getResource("/locationicon.png"))); // NOI18N
        jPanel1.add(jLabel22);
        jLabel22.setBounds(60, 450, 30, 40);

        jLabel23.setFont(new java.awt.Font("SansSerif", 0, 15)); // NOI18N
        jLabel23.setText("Birthday");
        jPanel1.add(jLabel23);
        jLabel23.setBounds(440, 260, 160, 40);

        lastnamefield1.setBackground(new java.awt.Color(252, 248, 242));
        lastnamefield1.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 2, true));
        jPanel1.add(lastnamefield1);
        lastnamefield1.setBounds(230, 300, 140, 30);

        municipalitycombobox.setBackground(new java.awt.Color(252, 248, 242));
        municipalitycombobox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Choose Municipality" }));
        municipalitycombobox.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        municipalitycombobox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                municipalitycomboboxActionPerformed(evt);
            }
        });
        jPanel1.add(municipalitycombobox);
        municipalitycombobox.setBounds(410, 490, 300, 30);

        jLabel24.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel24.setIcon(new javax.swing.ImageIcon(getClass().getResource("/phoneicon.png"))); // NOI18N
        jPanel1.add(jLabel24);
        jLabel24.setBounds(60, 340, 30, 40);

        jLabel25.setFont(new java.awt.Font("SansSerif", 0, 15)); // NOI18N
        jLabel25.setText("Phone Number");
        jPanel1.add(jLabel25);
        jLabel25.setBounds(90, 340, 160, 40);

        sexcombobox.setBackground(new java.awt.Color(252, 248, 242));
        sexcombobox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Choose Sex", "Male", "Female" }));
        sexcombobox.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        sexcombobox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                sexcomboboxActionPerformed(evt);
            }
        });
        jPanel1.add(sexcombobox);
        sexcombobox.setBounds(410, 380, 300, 30);

        provincecombobox.setBackground(new java.awt.Color(252, 248, 242));
        provincecombobox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Choose Province", "Cavite", "Laguna", "Batangas", "Rizal", "Quezon" }));
        provincecombobox.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        provincecombobox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                provincecomboboxActionPerformed(evt);
            }
        });
        jPanel1.add(provincecombobox);
        provincecombobox.setBounds(70, 490, 300, 30);

        jLabel27.setFont(new java.awt.Font("SansSerif", 0, 15)); // NOI18N
        jLabel27.setText("Street Address");
        jPanel1.add(jLabel27);
        jLabel27.setBounds(70, 530, 160, 40);

        jLabel28.setFont(new java.awt.Font("SansSerif", 0, 15)); // NOI18N
        jLabel28.setText("Province");
        jPanel1.add(jLabel28);
        jLabel28.setBounds(90, 450, 160, 40);

        addressfield.setBackground(new java.awt.Color(252, 248, 242));
        addressfield.setLineWrap(true);
        addressfield.setWrapStyleWord(true);
        addressfield.setColumns(20);
        addressfield.setRows(5);
        addressfield.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2));
        jScrollPane3.setViewportView(addressfield);

        jPanel1.add(jScrollPane3);
        jScrollPane3.setBounds(70, 570, 300, 96);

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
        backbutton.setBounds(70, 710, 130, 50);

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
        submitbutton.setBounds(590, 710, 130, 50);

        nextbutton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/nextbutton.png"))); // NOI18N
        nextbutton.setBorderPainted(false);
        nextbutton.setFocusPainted(false);
        nextbutton.setContentAreaFilled(false);
        nextbutton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                nextbuttonActionPerformed(evt);
            }
        });
        jPanel1.add(nextbutton);
        nextbutton.setBounds(590, 710, 130, 50);

        birthdayfield.setBackground(new java.awt.Color(252, 248, 242));
        birthdayfield.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2));
        birthdayfield.setDateFormatString("yyyy-MM-dd");
        jPanel1.add(birthdayfield);
        birthdayfield.setBounds(410, 300, 300, 30);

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

        setSize(new java.awt.Dimension(1016, 639));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void forriderActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_forriderActionPerformed
        category.setText("Rider");
        forclient.setIcon(new javax.swing.ImageIcon(getClass().getResource("/forclientgray.png")));
        forrider.setIcon(new javax.swing.ImageIcon(getClass().getResource("/forrider.png")));
        nextbutton.setVisible(true);
        submitbutton.setVisible(false);
    }//GEN-LAST:event_forriderActionPerformed

    private void forclientActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_forclientActionPerformed
        category.setText("Client");
        forrider.setIcon(new javax.swing.ImageIcon(getClass().getResource("/forridergray.png")));
        forclient.setIcon(new javax.swing.ImageIcon(getClass().getResource("/forclient.png")));
        submitbutton.setVisible(true);
        nextbutton.setVisible(false);
    }//GEN-LAST:event_forclientActionPerformed

    private void passwordfieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_passwordfieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_passwordfieldActionPerformed

    private void sexcomboboxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_sexcomboboxActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_sexcomboboxActionPerformed

    private void provincecomboboxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_provincecomboboxActionPerformed
        String selectedProvince = (String) provincecombobox.getSelectedItem();
    switch (selectedProvince) {
        case "Cavite":
            municipalitycombobox.setModel(new DefaultComboBoxModel<>(new String[]{"Choose Municipality", "Alfonso", "Amadeo", "Bacoor", "Carmona", "Cavite city", "Dasmariñas", "Gen Mariano Alvarez", "General Emilio Aguinaldo", "General Trias", "Imus city", "Indang", "Kawit", "Magallanes", "Maragondon", "Mendez (Mendez-Nuñez)", "Naic", "Noveleta", "Rosario", "Silang", "Tagaytay city", "Tanza", "Ternate", "Trece Martirez"}));
            break;
        case "Laguna":
            municipalitycombobox.setModel(new DefaultComboBoxModel<>(new String[]{"Choose Municipality", "Alaminos", "Bay", "Cabuyao", "Calamba city", "Calauan", "Cavinti", "City of Biñan", "Famy", "Kalayaan", "Liliw", "Los Baños", "Luisiana", "Lumban", "Mabitac", "Magdalena", "Majayjay", "Nagcarlan", "Paete", "Pagsanjan", "Pakil", "Pangil", "Pila", "Rizal", "San Pablo", "San Pedro", "Santa Cruz", "Santa Maria", "Siniloan", "Sta. Rosa City", "Victoria"}));
            break;
        case "Batangas":
            municipalitycombobox.setModel(new DefaultComboBoxModel<>(new String[]{"Choose Municipality", "Agoncillo", "Alitagtag", "Balayan", "Balete", "Batangas city", "Bauan", "Calaca", "Calatagan", "Cuenca", "Ibaan", "Laurel", "Lemery", "Lian", "Lipa city", "Lobo", "Mabini", "Malvar", "Mataasnakahoy", "Nasugbu", "Padre Garcia", "Rosario", "San Jose", "San Juan", "San Luis", "San Nicolas", "San Pascual", "Santa Teresita", "Sto.Tomas City", "Taal", "Talisay", "Tanauna city", "Taysan", "Tingloy"}));
            break;
        case "Rizal":
            municipalitycombobox.setModel(new DefaultComboBoxModel<>(new String[]{"Choose Municipality", "Angono", "Antipolo", "Baras", "Binangonan", "Cainta", "Cardona", "Jala-jala", "Morong", "Pililla", "Rodriguez", "San Mateo", "Tanay", "Taytay", "Teresa"}));
            break;
        case "Quezon":
            municipalitycombobox.setModel(new DefaultComboBoxModel<>(new String[]{"Choose Municipality", "Agdangan", "Alabat", "Atimonan", "Buenavista", "Burdeos", "Calauag", "Candelaria", "Catanauan", "Dolores", "General Luna", "General Nakar", "Guinayangan", "Gumaca", "Infanta", "Jomalig", "Lopez", "Lucban", "Lucena City", "Macalelon", "Mauban", "Mulanay", "Padre Burgos", "Pagbilao", "Panukulan", "Patnanungan", "Perez", "Pitogo", "Plaridel", "Polillo", "Quezon", "Real", "Sampaloc", "San Andres", "San Antonio", "San Francisco", "San Narciso", "Sariaya", "Tagkawayan", "Tayabas City", "Tiaong", "Unisan"}));
            break;
        default:
            municipalitycombobox.setModel(new DefaultComboBoxModel<>(new String[]{"Choose Municipality"}));
            break;
    }
    }//GEN-LAST:event_provincecomboboxActionPerformed

    private void municipalitycomboboxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_municipalitycomboboxActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_municipalitycomboboxActionPerformed

    private void unseeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_unseeActionPerformed
        unsee.setVisible(false);
        see.setVisible(true);
        passwordfield.setEchoChar('\0');
    }//GEN-LAST:event_unseeActionPerformed

    private void seeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_seeActionPerformed
        see.setVisible(false);
        unsee.setVisible(true);
        passwordfield.setEchoChar('•');
    }//GEN-LAST:event_seeActionPerformed

    private void backbuttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_backbuttonActionPerformed
    this.setVisible(false);
    
    loginpage loginpage = new loginpage(); 
    loginpage.setVisible(true);

    }//GEN-LAST:event_backbuttonActionPerformed

    private void submitbuttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_submitbuttonActionPerformed
    // Validate fields
    if (usernamefield.getText().isEmpty() ||
            category.getText().equals("-----") ||
            new String(passwordfield.getPassword()).isEmpty() ||
            new String(passwordfield.getPassword()).length() < 6 ||
            firstnamefield.getText().isEmpty() ||
            lastnamefield1.getText().isEmpty() ||
            birthdayfield.getDate() == null ||
            numberfield.getText().isEmpty() || !numberfield.getText().matches("\\d+") ||
            sexcombobox.getSelectedItem().equals("Choose Sex") ||
            provincecombobox.getSelectedItem().equals("Choose Province") ||
            municipalitycombobox.getSelectedItem().equals("Choose Municipality") ||
            addressfield.getText().isEmpty()) {
        showWarningDialog("Please Input all the necessary details");
        return;
    }
    String categoryText = category.getText();
    String usernameText = usernamefield.getText();
    String passwordText = new String(passwordfield.getPassword());
    String firstnameText = firstnamefield.getText();
    String lastnameText = lastnamefield1.getText();
    long numberValue = Long.parseLong(numberfield.getText());
    java.sql.Date birthdayValue = new java.sql.Date(birthdayfield.getDate().getTime());
    String sexText = sexcombobox.getSelectedItem().toString();
    String addressText = addressfield.getText();
    String municipalityText = municipalitycombobox.getSelectedItem().toString();
    String provinceText = provincecombobox.getSelectedItem().toString();
    String status = (categoryText.equals("Client")) ? "approved" : "pending"; // Set status based on category
    
    if (checkusername(usernameText)) {
        JOptionPane.showMessageDialog(this, "Username is taken");
        return;
    }
    
    try {
        Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/logistics", "root", "");
        String query = "INSERT INTO users (category, username, password, firstname, lastname, number, birthday, sex, address, municipality, province, status) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        PreparedStatement pst = conn.prepareStatement(query);
        pst.setString(1, categoryText);
        pst.setString(2, usernameText);
        pst.setString(3, passwordText);
        pst.setString(4, firstnameText);
        pst.setString(5, lastnameText);
        pst.setLong(6, numberValue);
        pst.setDate(7, birthdayValue);
        pst.setString(8, sexText);
        pst.setString(9, addressText);
        pst.setString(10, municipalityText);
        pst.setString(11, provinceText);
        pst.setString(12, status); // Set status in the query
        pst.executeUpdate();
        pst.close();
        conn.close();

        JOptionPane.showMessageDialog(this, "ACCOUNT CREATED");
        this.setVisible(false); 
        loginpage loginPage = new loginpage(); 
        loginPage.setVisible(true);

    } catch (SQLException e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "CAN'T CREATE ACCOUNT");
    }
}

    private void showWarningDialog(String message) {
        JDialog dialog = new JDialog(this, "Warning", true);
        dialog.setLayout(new BorderLayout());
        dialog.setSize(300, 150);
        JLabel label = new JLabel(message, SwingConstants.CENTER);
        dialog.add(label, BorderLayout.CENTER);
        dialog.setLocationRelativeTo(this); // Center the dialog on the frame
        dialog.setVisible(true);
    }
        public boolean isValidSpecialCharacter(char c) {
    return c == ' ' || c == '-' || c == '(' || c == ')' || c == '+';
    
    }//GEN-LAST:event_submitbuttonActionPerformed

    private void nextbuttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nextbuttonActionPerformed
if (usernamefield.getText().isEmpty() ||
            category.getText().equals("-----") ||
            new String(passwordfield.getPassword()).isEmpty() ||
            new String(passwordfield.getPassword()).length() < 6 ||
            firstnamefield.getText().isEmpty() ||
            lastnamefield1.getText().isEmpty() ||
            birthdayfield.getDate() == null ||
            numberfield.getText().isEmpty() || !numberfield.getText().matches("\\d+") ||
            sexcombobox.getSelectedItem().equals("Choose Sex") ||
            provincecombobox.getSelectedItem().equals("Choose Province") ||
            municipalitycombobox.getSelectedItem().equals("Choose Municipality") ||
            addressfield.getText().isEmpty()) {
        showWarningDialog("Please Input all the necessary details");
        return;
    }
    String categoryText = category.getText();
    String usernameText = usernamefield.getText();
    String passwordText = new String(passwordfield.getPassword());
    String firstnameText = firstnamefield.getText();
    String lastnameText = lastnamefield1.getText();
    long numberValue = Long.parseLong(numberfield.getText());
    java.sql.Date birthdayValue = new java.sql.Date(birthdayfield.getDate().getTime());
    String sexText = sexcombobox.getSelectedItem().toString();
    String addressText = addressfield.getText();
    String municipalityText = municipalitycombobox.getSelectedItem().toString();
    String provinceText = provincecombobox.getSelectedItem().toString();
    String status = (categoryText.equals("Client")) ? "approved" : "pending"; // Set status based on category

    if (checkusername(usernameText)) {
        JOptionPane.showMessageDialog(this, "Username is taken");
        return;
    }
    
    try {
        Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/logistics", "root", "");
        String query = "INSERT INTO confirmations (category, username, password, firstname, lastname, number, birthday, sex, address, municipality, province, status) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        PreparedStatement pst = conn.prepareStatement(query);
        pst.setString(1, categoryText);
        pst.setString(2, usernameText);
        pst.setString(3, passwordText);
        pst.setString(4, firstnameText);
        pst.setString(5, lastnameText);
        pst.setLong(6, numberValue);
        pst.setDate(7, birthdayValue);
        pst.setString(8, sexText);
        pst.setString(9, addressText);
        pst.setString(10, municipalityText);
        pst.setString(11, provinceText);
        pst.setString(12, status);

        pst.executeUpdate();

        pst.close();
        conn.close();

        JOptionPane.showMessageDialog(this, "GET STARTED AS A RIDER!");

        signupform2 signupForm2 = new signupform2();
        signupForm2.setVisible(true);
        this.setVisible(false);

    } catch (SQLException e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Error creating account");
    }
    }//GEN-LAST:event_nextbuttonActionPerformed
    
    private boolean checkusername(String username) {
    try {
        Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/logistics", "root", "");
        
        // Check in the users table
        String queryUsers = "SELECT * FROM users WHERE username = ?";
        PreparedStatement pstUsers = conn.prepareStatement(queryUsers);
        pstUsers.setString(1, username);
        ResultSet rsUsers = pstUsers.executeQuery();
        
        if (rsUsers.next()) {
            pstUsers.close();
            conn.close();
            return true; // Username is taken in the users table
        }
        
        // Check in the confirmations table
        String queryConfirmations = "SELECT * FROM confirmations WHERE username = ?";
        PreparedStatement pstConfirmations = conn.prepareStatement(queryConfirmations);
        pstConfirmations.setString(1, username);
        ResultSet rsConfirmations = pstConfirmations.executeQuery();
        
        if (rsConfirmations.next()) {
            pstConfirmations.close();
            conn.close();
            return true; // Username is taken in the confirmations table
        }
        
        pstUsers.close();
        pstConfirmations.close();
        conn.close();
        
    } catch (SQLException e) {
        e.printStackTrace();
    }
    
    return false; // Username is not taken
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
            java.util.logging.Logger.getLogger(signupform.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(signupform.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(signupform.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(signupform.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new signupform().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextArea addressfield;
    private javax.swing.JButton backbutton;
    private com.toedter.calendar.JDateChooser birthdayfield;
    private javax.swing.JLabel category;
    private javax.swing.JTextField firstnamefield;
    private javax.swing.JButton forclient;
    private javax.swing.JButton forrider;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTextField lastnamefield1;
    private javax.swing.JComboBox<String> municipalitycombobox;
    private javax.swing.JButton nextbutton;
    private javax.swing.JTextField numberfield;
    private javax.swing.JPasswordField passwordfield;
    private javax.swing.JComboBox<String> provincecombobox;
    private javax.swing.JButton see;
    private javax.swing.JComboBox<String> sexcombobox;
    private javax.swing.JButton submitbutton;
    private javax.swing.JButton unsee;
    private javax.swing.JTextField usernamefield;
    // End of variables declaration//GEN-END:variables
}
