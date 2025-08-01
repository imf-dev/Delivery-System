package logistics;

import java.awt.*;
import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import javax.swing.*;
import javax.swing.table.*;

public class adminpage extends javax.swing.JFrame {
    public adminpage() {
        initComponents();
        
        try {
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/logistics", "root", "");
            String query = "SELECT * FROM users";
            PreparedStatement pst = conn.prepareStatement(query);
            ResultSet rs = pst.executeQuery();

            DefaultTableModel model = (DefaultTableModel) alltable.getModel();
            model.setRowCount(0);

            while (rs.next()) {
                int userID = rs.getInt("id");
                String category = rs.getString("category");
                String firstName = rs.getString("firstname");
                String lastName = rs.getString("lastname");

                model.addRow(new Object[]{userID, category, firstName, lastName});
            }

            pst.close();
            conn.close();
            DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
    for (int i = 0; i < alltable.getColumnCount(); i++) {
        alltable.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
    }
        
    alltable.repaint();
    confirmtable.repaint();
        
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error occurred while fetching user data.");
        }
        
        
        all.addMouseListener(new java.awt.event.MouseAdapter() {
    public void mouseClicked(java.awt.event.MouseEvent evt) {
        allhighlight.setVisible(true);
        clienthighlight.setVisible(false);
        riderhighlight.setVisible(false);
        confirmhighlight.setVisible(false);
        
        confirmpanel.setVisible(false);
        clientpanel.setVisible(false);
        riderpanel.setVisible(false);
        allpanel.setVisible(true);
    }
});

clients.addMouseListener(new java.awt.event.MouseAdapter() {
    public void mouseClicked(java.awt.event.MouseEvent evt) {
        allhighlight.setVisible(false);
        clienthighlight.setVisible(true);
        riderhighlight.setVisible(false);
        confirmhighlight.setVisible(false);
        
        confirmpanel.setVisible(false);
        riderpanel.setVisible(false);
        clientpanel.setVisible(true);
        allpanel.setVisible(false);
        
        try {
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/logistics", "root", "");
            String query = "SELECT * FROM clients";
            PreparedStatement pst = conn.prepareStatement(query);
            ResultSet rs = pst.executeQuery();

            DefaultTableModel model = (DefaultTableModel) clienttable.getModel();
            model.setRowCount(0);

            while (rs.next()) {
                int tempID = rs.getInt("id");
                String firstName = rs.getString("firstname");
                String lastName = rs.getString("lastname");
                String phoneNumber = rs.getString("number");

                model.addRow(new Object[]{tempID, firstName, lastName, phoneNumber});
            }

            pst.close();
            conn.close();

            DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
            centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
            for (int i = 0; i < clienttable.getColumnCount(); i++) {
                clienttable.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
            }

            JTableHeader clienttableheader = clienttable.getTableHeader();
            DefaultTableCellRenderer headerRenderer = (DefaultTableCellRenderer) clienttableheader.getDefaultRenderer();
            headerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
            clienttableheader.setDefaultRenderer(headerRenderer);

        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error occurred while fetching client data.");
        }
    }
});

riders.addMouseListener(new java.awt.event.MouseAdapter() {
    public void mouseClicked(java.awt.event.MouseEvent evt) {
        allhighlight.setVisible(false);
        clienthighlight.setVisible(false);
        riderhighlight.setVisible(true);
        confirmhighlight.setVisible(false);
        
        confirmpanel.setVisible(false);
        riderpanel.setVisible(true);
        clientpanel.setVisible(false);
        allpanel.setVisible(false);
        
        try {
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/logistics", "root", "");
            String query = "SELECT * FROM riders";
            PreparedStatement pst = conn.prepareStatement(query);
            ResultSet rs = pst.executeQuery();

            DefaultTableModel model = (DefaultTableModel) ridertable.getModel();
            model.setRowCount(0);

            while (rs.next()) {
                int tempID = rs.getInt("id");
                String firstName = rs.getString("firstname");
                String lastName = rs.getString("lastname");
                String vehicleType = rs.getString("vehicletype");

                model.addRow(new Object[]{tempID, firstName, lastName, vehicleType});
            }

            pst.close();
            conn.close();

            DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
            centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
            for (int i = 0; i < ridertable.getColumnCount(); i++) {
                ridertable.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
            }

            JTableHeader clienttableheader = ridertable.getTableHeader();
            DefaultTableCellRenderer headerRenderer = (DefaultTableCellRenderer) clienttableheader.getDefaultRenderer();
            headerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
            clienttableheader.setDefaultRenderer(headerRenderer);

        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error occurred while fetching client data.");
        }
    }
});

confirm.addMouseListener(new java.awt.event.MouseAdapter() {
    public void mouseClicked(java.awt.event.MouseEvent evt) {
        allhighlight.setVisible(false);
        clienthighlight.setVisible(false);
        riderhighlight.setVisible(false);
        confirmhighlight.setVisible(true);
        
        confirmpanel.setVisible(true);
        riderpanel.setVisible(false);
        allpanel.setVisible(false);
        clientpanel.setVisible(false);
        
        try {
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/logistics", "root", "");
            String query = "SELECT * FROM confirmations";
            PreparedStatement pst = conn.prepareStatement(query);
            ResultSet rs = pst.executeQuery();

            DefaultTableModel model = (DefaultTableModel) confirmtable.getModel();
            model.setRowCount(0);

            while (rs.next()) {
                int tempID = rs.getInt("confirmid");
                String firstName = rs.getString("firstname");
                String lastName = rs.getString("lastname");
                String vehicleType = rs.getString("vehicletype");

                model.addRow(new Object[]{tempID, firstName, lastName, vehicleType});
            }

            pst.close();
            conn.close();

            DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
            centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
            for (int i = 0; i < confirmtable.getColumnCount(); i++) {
                confirmtable.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
            }

            JTableHeader confirmTableHeader = confirmtable.getTableHeader();
            DefaultTableCellRenderer headerRenderer = (DefaultTableCellRenderer) confirmTableHeader.getDefaultRenderer();
            headerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
            confirmTableHeader.setDefaultRenderer(headerRenderer);

        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error occurred while fetching confirmation data.");
        }
    }
});

        
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        viewpanel = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        viewpanelinside = new javax.swing.JPanel();
        jLabel22 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        idfield = new javax.swing.JTextField();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        passwordfield = new javax.swing.JTextField();
        lastnamefield = new javax.swing.JTextField();
        municipalityfield = new javax.swing.JTextField();
        provincefield = new javax.swing.JTextField();
        sexfield = new javax.swing.JTextField();
        birthdayfield = new javax.swing.JTextField();
        firstnamefield = new javax.swing.JTextField();
        jLabel17 = new javax.swing.JLabel();
        X = new javax.swing.JButton();
        jLabel18 = new javax.swing.JLabel();
        numberfield = new javax.swing.JTextField();
        jLabel19 = new javax.swing.JLabel();
        usernamefield = new javax.swing.JTextField();
        jScrollPane2 = new javax.swing.JScrollPane();
        addressfield = new javax.swing.JTextArea();
        jLabel20 = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        viewpanelconfirm = new javax.swing.JPanel();
        jScrollPane3 = new javax.swing.JScrollPane();
        viewpanelinside1 = new javax.swing.JPanel();
        jLabel24 = new javax.swing.JLabel();
        jLabel25 = new javax.swing.JLabel();
        jLabel26 = new javax.swing.JLabel();
        jLabel27 = new javax.swing.JLabel();
        jLabel28 = new javax.swing.JLabel();
        jLabel29 = new javax.swing.JLabel();
        jLabel30 = new javax.swing.JLabel();
        idfield1 = new javax.swing.JTextField();
        jLabel31 = new javax.swing.JLabel();
        jLabel32 = new javax.swing.JLabel();
        jLabel33 = new javax.swing.JLabel();
        jLabel34 = new javax.swing.JLabel();
        passwordfield1 = new javax.swing.JTextField();
        lastnamefield1 = new javax.swing.JTextField();
        municipalityfield1 = new javax.swing.JTextField();
        provincefield1 = new javax.swing.JTextField();
        sexfield1 = new javax.swing.JTextField();
        birthdayfield1 = new javax.swing.JTextField();
        firstnamefield1 = new javax.swing.JTextField();
        jLabel35 = new javax.swing.JLabel();
        X1 = new javax.swing.JButton();
        jLabel36 = new javax.swing.JLabel();
        numberfield1 = new javax.swing.JTextField();
        platenumberfield = new javax.swing.JTextField();
        usernamefield1 = new javax.swing.JTextField();
        jScrollPane4 = new javax.swing.JScrollPane();
        addressfield1 = new javax.swing.JTextArea();
        jLabel38 = new javax.swing.JLabel();
        jLabel39 = new javax.swing.JLabel();
        profilephoto = new javax.swing.JLabel();
        jLabel40 = new javax.swing.JLabel();
        jLabel41 = new javax.swing.JLabel();
        licensefield = new javax.swing.JTextField();
        jLabel43 = new javax.swing.JLabel();
        vehicletypefield = new javax.swing.JTextField();
        jLabel44 = new javax.swing.JLabel();
        jLabel45 = new javax.swing.JLabel();
        jLabel46 = new javax.swing.JLabel();
        jLabel47 = new javax.swing.JLabel();
        drivinglicense = new javax.swing.JLabel();
        nbi = new javax.swing.JLabel();
        backphoto = new javax.swing.JLabel();
        viewdrivinglicense = new javax.swing.JButton();
        viewbackphoto = new javax.swing.JButton();
        viewnbi = new javax.swing.JButton();
        jLabel48 = new javax.swing.JLabel();
        jLabel49 = new javax.swing.JLabel();
        orcr = new javax.swing.JLabel();
        vieworcr = new javax.swing.JButton();
        jLabel23 = new javax.swing.JLabel();
        viewpanelifrider = new javax.swing.JPanel();
        jScrollPane7 = new javax.swing.JScrollPane();
        viewpanelinside3 = new javax.swing.JPanel();
        jLabel67 = new javax.swing.JLabel();
        jLabel68 = new javax.swing.JLabel();
        jLabel69 = new javax.swing.JLabel();
        jLabel70 = new javax.swing.JLabel();
        jLabel71 = new javax.swing.JLabel();
        jLabel72 = new javax.swing.JLabel();
        jLabel73 = new javax.swing.JLabel();
        idfield2 = new javax.swing.JTextField();
        jLabel74 = new javax.swing.JLabel();
        jLabel75 = new javax.swing.JLabel();
        jLabel76 = new javax.swing.JLabel();
        jLabel77 = new javax.swing.JLabel();
        passwordfield3 = new javax.swing.JTextField();
        lastnamefield3 = new javax.swing.JTextField();
        municipalityfield3 = new javax.swing.JTextField();
        provincefield3 = new javax.swing.JTextField();
        sexfield3 = new javax.swing.JTextField();
        birthdayfield3 = new javax.swing.JTextField();
        firstnamefield3 = new javax.swing.JTextField();
        jLabel78 = new javax.swing.JLabel();
        X3 = new javax.swing.JButton();
        jLabel79 = new javax.swing.JLabel();
        numberfield3 = new javax.swing.JTextField();
        platenumberfield1 = new javax.swing.JTextField();
        usernamefield3 = new javax.swing.JTextField();
        jScrollPane8 = new javax.swing.JScrollPane();
        addressfield3 = new javax.swing.JTextArea();
        jLabel80 = new javax.swing.JLabel();
        jLabel81 = new javax.swing.JLabel();
        profilephoto1 = new javax.swing.JLabel();
        jLabel82 = new javax.swing.JLabel();
        jLabel83 = new javax.swing.JLabel();
        licensefield1 = new javax.swing.JTextField();
        jLabel84 = new javax.swing.JLabel();
        vehicletypefield1 = new javax.swing.JTextField();
        jLabel85 = new javax.swing.JLabel();
        jLabel86 = new javax.swing.JLabel();
        jLabel87 = new javax.swing.JLabel();
        jLabel88 = new javax.swing.JLabel();
        drivinglicense1 = new javax.swing.JLabel();
        nbi1 = new javax.swing.JLabel();
        backphoto1 = new javax.swing.JLabel();
        viewdrivinglicense1 = new javax.swing.JButton();
        viewbackphoto1 = new javax.swing.JButton();
        viewnbi1 = new javax.swing.JButton();
        jLabel89 = new javax.swing.JLabel();
        jLabel90 = new javax.swing.JLabel();
        orcr1 = new javax.swing.JLabel();
        vieworcr1 = new javax.swing.JButton();
        rideridfield = new javax.swing.JLabel();
        jLabel91 = new javax.swing.JLabel();
        allpanel = new javax.swing.JPanel();
        searchfield = new javax.swing.JTextField();
        searchbutton = new javax.swing.JButton();
        alltablescrollpane = new javax.swing.JScrollPane();
        alltable = new javax.swing.JTable();
        jLabel5 = new javax.swing.JLabel();
        clearbutton = new javax.swing.JButton();
        viewbutton = new javax.swing.JButton();
        deletebutton = new javax.swing.JButton();
        riderpanel = new javax.swing.JPanel();
        searchfield3 = new javax.swing.JTextField();
        searchbutton3 = new javax.swing.JButton();
        clienttablescrollpane1 = new javax.swing.JScrollPane();
        ridertable = new javax.swing.JTable();
        jLabel50 = new javax.swing.JLabel();
        clearbutton3 = new javax.swing.JButton();
        viewbutton3 = new javax.swing.JButton();
        deletebutton2 = new javax.swing.JButton();
        clientpanel = new javax.swing.JPanel();
        searchfield2 = new javax.swing.JTextField();
        searchbutton2 = new javax.swing.JButton();
        clienttablescrollpane = new javax.swing.JScrollPane();
        clienttable = new javax.swing.JTable();
        jLabel42 = new javax.swing.JLabel();
        clearbutton2 = new javax.swing.JButton();
        viewbutton2 = new javax.swing.JButton();
        deletebutton1 = new javax.swing.JButton();
        confirmpanel = new javax.swing.JPanel();
        searchfield1 = new javax.swing.JTextField();
        searchbutton1 = new javax.swing.JButton();
        confirmscrollpane = new javax.swing.JScrollPane();
        confirmtable = new javax.swing.JTable();
        jLabel37 = new javax.swing.JLabel();
        clearbutton1 = new javax.swing.JButton();
        acceptbutton = new javax.swing.JButton();
        viewbutton1 = new javax.swing.JButton();
        rejectbutton = new javax.swing.JButton();
        backbutton = new javax.swing.JButton();
        confirm = new javax.swing.JLabel();
        confirmicon = new javax.swing.JLabel();
        confirmhighlight = new javax.swing.JLabel();
        riders = new javax.swing.JLabel();
        ridericon = new javax.swing.JLabel();
        riderhighlight = new javax.swing.JLabel();
        clients = new javax.swing.JLabel();
        clienticon = new javax.swing.JLabel();
        clienthighlight = new javax.swing.JLabel();
        all = new javax.swing.JLabel();
        allicon = new javax.swing.JLabel();
        allhighlight = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Delivery System");
        setAlwaysOnTop(true);
        setPreferredSize(new java.awt.Dimension(1000, 600));
        setResizable(false);
        getContentPane().setLayout(null);

        viewpanel.setOpaque(false);
        viewpanel.setPreferredSize(new java.awt.Dimension(905, 545));
        viewpanel.setLayout(null);
        viewpanel.setVisible(false);

        jScrollPane1.setHorizontalScrollBar(null);
        jScrollPane1.setPreferredSize((new Dimension(775, 465)));

        viewpanelinside.setOpaque(false);
        viewpanelinside.setPreferredSize(new java.awt.Dimension(775, 465));
        viewpanelinside.setLayout(null);

        jLabel22.setBackground(new java.awt.Color(54, 139, 189));
        jLabel22.setOpaque(true);
        viewpanelinside.add(jLabel22);
        jLabel22.setBounds(40, 320, 330, 2);

        jLabel7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/userid.png"))); // NOI18N
        viewpanelinside.add(jLabel7);
        jLabel7.setBounds(40, 80, 50, 50);

        jLabel8.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel8.setText("Municipality");
        viewpanelinside.add(jLabel8);
        jLabel8.setBounds(420, 310, 130, 25);

        jLabel9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/smallbar.png"))); // NOI18N
        viewpanelinside.add(jLabel9);
        jLabel9.setBounds(40, 20, 34, 14);

        jLabel10.setFont(new java.awt.Font("Arial Rounded MT Bold", 1, 20)); // NOI18N
        jLabel10.setText("CLIENT");
        viewpanelinside.add(jLabel10);
        jLabel10.setBounds(50, 30, 100, 30);

        jLabel11.setBackground(new java.awt.Color(54, 139, 189));
        jLabel11.setOpaque(true);
        viewpanelinside.add(jLabel11);
        jLabel11.setBounds(40, 160, 700, 2);

        jLabel12.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(32, 93, 35));
        jLabel12.setText("USER ID");
        viewpanelinside.add(jLabel12);
        jLabel12.setBounds(100, 90, 90, 30);

        idfield.setEditable(false);
        idfield.setBackground(new java.awt.Color(252, 248, 242));
        idfield.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        idfield.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));
        viewpanelinside.add(idfield);
        idfield.setBounds(210, 90, 240, 30);

        jLabel13.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel13.setText("Address");
        viewpanelinside.add(jLabel13);
        jLabel13.setBounds(420, 350, 90, 25);

        jLabel14.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel14.setText("Last Name");
        viewpanelinside.add(jLabel14);
        jLabel14.setBounds(40, 230, 90, 25);

        jLabel15.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel15.setText("First Name");
        viewpanelinside.add(jLabel15);
        jLabel15.setBounds(40, 190, 90, 25);

        jLabel16.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel16.setText("Birthday");
        viewpanelinside.add(jLabel16);
        jLabel16.setBounds(420, 190, 90, 25);

        passwordfield.setEditable(false);
        passwordfield.setBackground(new java.awt.Color(252, 248, 242));
        passwordfield.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));
        viewpanelinside.add(passwordfield);
        passwordfield.setBounds(170, 390, 200, 25);

        lastnamefield.setEditable(false);
        lastnamefield.setBackground(new java.awt.Color(252, 248, 242));
        lastnamefield.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));
        viewpanelinside.add(lastnamefield);
        lastnamefield.setBounds(170, 230, 200, 25);

        municipalityfield.setEditable(false);
        municipalityfield.setBackground(new java.awt.Color(252, 248, 242));
        municipalityfield.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));
        viewpanelinside.add(municipalityfield);
        municipalityfield.setBounds(530, 310, 200, 25);

        provincefield.setEditable(false);
        provincefield.setBackground(new java.awt.Color(252, 248, 242));
        provincefield.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));
        viewpanelinside.add(provincefield);
        provincefield.setBounds(530, 270, 200, 25);

        sexfield.setEditable(false);
        sexfield.setBackground(new java.awt.Color(252, 248, 242));
        sexfield.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));
        viewpanelinside.add(sexfield);
        sexfield.setBounds(530, 230, 200, 25);

        birthdayfield.setEditable(false);
        birthdayfield.setBackground(new java.awt.Color(252, 248, 242));
        birthdayfield.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));
        viewpanelinside.add(birthdayfield);
        birthdayfield.setBounds(530, 190, 200, 25);

        firstnamefield.setEditable(false);
        firstnamefield.setBackground(new java.awt.Color(252, 248, 242));
        firstnamefield.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));
        viewpanelinside.add(firstnamefield);
        firstnamefield.setBounds(170, 190, 200, 25);

        jLabel17.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel17.setText("Sex");
        viewpanelinside.add(jLabel17);
        jLabel17.setBounds(420, 230, 90, 25);

        X.setBorderPainted(false);
        X.setFocusPainted(false);
        X.setContentAreaFilled(false);
        X.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        X.setIcon(new javax.swing.ImageIcon(getClass().getResource("/X.png"))); // NOI18N
        X.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                XActionPerformed(evt);
            }
        });
        viewpanelinside.add(X);
        X.setBounds(710, 10, 40, 40);

        jLabel18.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel18.setText("Phone Number");
        viewpanelinside.add(jLabel18);
        jLabel18.setBounds(40, 270, 130, 25);

        numberfield.setEditable(false);
        numberfield.setBackground(new java.awt.Color(252, 248, 242));
        numberfield.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));
        viewpanelinside.add(numberfield);
        numberfield.setBounds(170, 270, 200, 25);

        jLabel19.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel19.setText("Username");
        viewpanelinside.add(jLabel19);
        jLabel19.setBounds(40, 350, 130, 25);

        usernamefield.setEditable(false);
        usernamefield.setBackground(new java.awt.Color(252, 248, 242));
        usernamefield.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));
        viewpanelinside.add(usernamefield);
        usernamefield.setBounds(170, 350, 200, 25);

        addressfield.setEditable(false);
        addressfield.setBackground(new java.awt.Color(252, 248, 242));
        addressfield.setLineWrap(true);
        addressfield.setWrapStyleWord(true);
        addressfield.setColumns(20);
        addressfield.setRows(5);
        addressfield.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));
        addressfield.setPreferredSize(new java.awt.Dimension(162, 85));
        addressfield.setPreferredSize(new Dimension(162, 80));
        jScrollPane2.setViewportView(addressfield);

        viewpanelinside.add(jScrollPane2);
        jScrollPane2.setBounds(530, 350, 200, 60);

        jLabel20.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel20.setText("Password");
        viewpanelinside.add(jLabel20);
        jLabel20.setBounds(40, 390, 130, 25);

        jLabel21.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel21.setText("Province");
        viewpanelinside.add(jLabel21);
        jLabel21.setBounds(420, 270, 130, 25);

        jScrollPane1.setViewportView(viewpanelinside);

        jScrollPane1.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane1.setBackground(new Color(0, 0, 0, 0));
        jScrollPane1.setViewportBorder(null);
        jScrollPane1.getViewport().setBackground(new Color(0, 0, 0, 0));
        jScrollPane1.getViewport().setOpaque(false);
        jScrollPane1.setOpaque(false);
        jScrollPane1.setBorder(null);

        viewpanel.add(jScrollPane1);
        jScrollPane1.setBounds(65, 40, 775, 465);

        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/viewpanel.png"))); // NOI18N
        viewpanel.add(jLabel6);
        jLabel6.setBounds(0, 0, 905, 545);

        getContentPane().add(viewpanel);
        viewpanel.setBounds(47, 27, 905, 545);

        viewpanelconfirm.setOpaque(false);
        viewpanelconfirm.setPreferredSize(new java.awt.Dimension(905, 545));
        viewpanelconfirm.setLayout(null);
        viewpanelconfirm.setVisible(false);

        jScrollPane3.setHorizontalScrollBar(null);
        jScrollPane3.setPreferredSize(new java.awt.Dimension(775, 465));

        viewpanelinside1.setOpaque(false);
        viewpanelinside1.setPreferredSize(new java.awt.Dimension(775, 1050));
        viewpanelinside1.setLayout(null);

        jLabel24.setBackground(new java.awt.Color(54, 139, 189));
        jLabel24.setOpaque(true);
        viewpanelinside1.add(jLabel24);
        jLabel24.setBounds(40, 330, 330, 2);

        jLabel25.setIcon(new javax.swing.ImageIcon(getClass().getResource("/userid.png"))); // NOI18N
        viewpanelinside1.add(jLabel25);
        jLabel25.setBounds(40, 100, 50, 50);

        jLabel26.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel26.setText("Municipality");
        viewpanelinside1.add(jLabel26);
        jLabel26.setBounds(420, 320, 130, 25);

        jLabel27.setIcon(new javax.swing.ImageIcon(getClass().getResource("/smallbar.png"))); // NOI18N
        viewpanelinside1.add(jLabel27);
        jLabel27.setBounds(40, 20, 34, 14);

        jLabel28.setFont(new java.awt.Font("Arial Rounded MT Bold", 1, 20)); // NOI18N
        jLabel28.setText("RIDERS FOR CONFIRMATION");
        viewpanelinside1.add(jLabel28);
        jLabel28.setBounds(50, 30, 340, 30);

        jLabel29.setBackground(new java.awt.Color(54, 139, 189));
        jLabel29.setOpaque(true);
        viewpanelinside1.add(jLabel29);
        jLabel29.setBounds(40, 175, 420, 2);

        jLabel30.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel30.setForeground(new java.awt.Color(32, 93, 35));
        jLabel30.setText("TEMPORARY ID");
        viewpanelinside1.add(jLabel30);
        jLabel30.setBounds(100, 110, 160, 30);

        idfield1.setEditable(false);
        idfield1.setBackground(new java.awt.Color(252, 248, 242));
        idfield1.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        idfield1.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));
        viewpanelinside1.add(idfield1);
        idfield1.setBounds(260, 110, 200, 30);

        jLabel31.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel31.setText("Address");
        viewpanelinside1.add(jLabel31);
        jLabel31.setBounds(420, 360, 90, 25);

        jLabel32.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel32.setText("Last Name");
        viewpanelinside1.add(jLabel32);
        jLabel32.setBounds(40, 240, 90, 25);

        jLabel33.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel33.setText("First Name");
        viewpanelinside1.add(jLabel33);
        jLabel33.setBounds(40, 200, 90, 25);

        jLabel34.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel34.setText("Birthday");
        viewpanelinside1.add(jLabel34);
        jLabel34.setBounds(420, 200, 90, 25);

        passwordfield1.setEditable(false);
        passwordfield1.setBackground(new java.awt.Color(252, 248, 242));
        passwordfield1.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));
        viewpanelinside1.add(passwordfield1);
        passwordfield1.setBounds(170, 400, 200, 25);

        lastnamefield1.setEditable(false);
        lastnamefield1.setBackground(new java.awt.Color(252, 248, 242));
        lastnamefield1.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));
        viewpanelinside1.add(lastnamefield1);
        lastnamefield1.setBounds(170, 240, 200, 25);

        municipalityfield1.setEditable(false);
        municipalityfield1.setBackground(new java.awt.Color(252, 248, 242));
        municipalityfield1.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));
        viewpanelinside1.add(municipalityfield1);
        municipalityfield1.setBounds(530, 320, 200, 25);

        provincefield1.setEditable(false);
        provincefield1.setBackground(new java.awt.Color(252, 248, 242));
        provincefield1.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));
        viewpanelinside1.add(provincefield1);
        provincefield1.setBounds(530, 280, 200, 25);

        sexfield1.setEditable(false);
        sexfield1.setBackground(new java.awt.Color(252, 248, 242));
        sexfield1.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));
        viewpanelinside1.add(sexfield1);
        sexfield1.setBounds(530, 240, 200, 25);

        birthdayfield1.setEditable(false);
        birthdayfield1.setBackground(new java.awt.Color(252, 248, 242));
        birthdayfield1.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));
        viewpanelinside1.add(birthdayfield1);
        birthdayfield1.setBounds(530, 200, 200, 25);

        firstnamefield1.setEditable(false);
        firstnamefield1.setBackground(new java.awt.Color(252, 248, 242));
        firstnamefield1.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));
        viewpanelinside1.add(firstnamefield1);
        firstnamefield1.setBounds(170, 200, 200, 25);

        jLabel35.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel35.setText("Sex");
        viewpanelinside1.add(jLabel35);
        jLabel35.setBounds(420, 240, 90, 25);

        X1.setBorderPainted(false);
        X1.setFocusPainted(false);
        X1.setContentAreaFilled(false);
        X1.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        X1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/X.png"))); // NOI18N
        X1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                X1ActionPerformed(evt);
            }
        });
        viewpanelinside1.add(X1);
        X1.setBounds(700, 10, 40, 40);

        jLabel36.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel36.setText("Phone Number");
        viewpanelinside1.add(jLabel36);
        jLabel36.setBounds(40, 280, 130, 25);

        numberfield1.setEditable(false);
        numberfield1.setBackground(new java.awt.Color(252, 248, 242));
        numberfield1.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));
        viewpanelinside1.add(numberfield1);
        numberfield1.setBounds(170, 280, 200, 25);

        platenumberfield.setEditable(false);
        platenumberfield.setBackground(new java.awt.Color(252, 248, 242));
        platenumberfield.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));
        viewpanelinside1.add(platenumberfield);
        platenumberfield.setBounds(530, 480, 200, 25);

        usernamefield1.setEditable(false);
        usernamefield1.setBackground(new java.awt.Color(252, 248, 242));
        usernamefield1.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));
        viewpanelinside1.add(usernamefield1);
        usernamefield1.setBounds(170, 360, 200, 25);

        addressfield1.setEditable(false);
        addressfield1.setBackground(new java.awt.Color(252, 248, 242));
        addressfield1.setLineWrap(true);
        addressfield1.setWrapStyleWord(true);
        addressfield1.setColumns(20);
        addressfield1.setRows(5);
        addressfield1.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));
        addressfield1.setPreferredSize(new java.awt.Dimension(162, 85));
        addressfield.setPreferredSize(new Dimension(162, 80));
        jScrollPane4.setViewportView(addressfield1);

        viewpanelinside1.add(jScrollPane4);
        jScrollPane4.setBounds(530, 360, 200, 60);

        jLabel38.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel38.setText("Password");
        viewpanelinside1.add(jLabel38);
        jLabel38.setBounds(40, 400, 130, 25);

        jLabel39.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel39.setText("Province");
        viewpanelinside1.add(jLabel39);
        jLabel39.setBounds(420, 280, 130, 25);

        profilephoto.setBackground(new java.awt.Color(255, 242, 223));
        profilephoto.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(70, 162, 74), 1, true));
        profilephoto.setOpaque(true);
        viewpanelinside1.add(profilephoto);
        profilephoto.setBounds(520, 40, 160, 140);

        jLabel40.setBackground(new java.awt.Color(54, 139, 189));
        jLabel40.setOpaque(true);
        viewpanelinside1.add(jLabel40);
        jLabel40.setBounds(40, 455, 690, 2);

        jLabel41.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel41.setText("Username");
        viewpanelinside1.add(jLabel41);
        jLabel41.setBounds(40, 360, 130, 25);

        licensefield.setEditable(false);
        licensefield.setBackground(new java.awt.Color(252, 248, 242));
        licensefield.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));
        viewpanelinside1.add(licensefield);
        licensefield.setBounds(170, 520, 200, 25);

        jLabel43.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel43.setText("Vehicle Type");
        viewpanelinside1.add(jLabel43);
        jLabel43.setBounds(40, 480, 130, 25);

        vehicletypefield.setEditable(false);
        vehicletypefield.setBackground(new java.awt.Color(252, 248, 242));
        vehicletypefield.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));
        viewpanelinside1.add(vehicletypefield);
        vehicletypefield.setBounds(170, 480, 200, 25);

        jLabel44.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel44.setText("License Number");
        viewpanelinside1.add(jLabel44);
        jLabel44.setBounds(40, 520, 130, 25);

        jLabel45.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel45.setText("Plate Number");
        viewpanelinside1.add(jLabel45);
        jLabel45.setBounds(420, 480, 130, 25);

        jLabel46.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel46.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel46.setText("Back Photo");
        viewpanelinside1.add(jLabel46);
        jLabel46.setBounds(430, 810, 160, 25);

        jLabel47.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel47.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel47.setText("OR & CR");
        viewpanelinside1.add(jLabel47);
        jLabel47.setBounds(430, 590, 160, 25);

        drivinglicense.setBackground(new java.awt.Color(255, 242, 223));
        drivinglicense.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(70, 162, 74), 1, true));
        drivinglicense.setOpaque(true);
        viewpanelinside1.add(drivinglicense);
        drivinglicense.setBounds(160, 840, 160, 140);

        nbi.setBackground(new java.awt.Color(255, 242, 223));
        nbi.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(70, 162, 74), 1, true));
        nbi.setOpaque(true);
        viewpanelinside1.add(nbi);
        nbi.setBounds(160, 620, 160, 140);

        backphoto.setBackground(new java.awt.Color(255, 242, 223));
        backphoto.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(70, 162, 74), 1, true));
        backphoto.setOpaque(true);
        viewpanelinside1.add(backphoto);
        backphoto.setBounds(430, 840, 160, 140);

        viewdrivinglicense.setBorderPainted(false);
        viewdrivinglicense.setFocusPainted(false);
        viewdrivinglicense.setContentAreaFilled(false);
        viewdrivinglicense.setIcon(new javax.swing.ImageIcon(getClass().getResource("/viewsmol.png"))); // NOI18N
        viewdrivinglicense.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                viewdrivinglicenseActionPerformed(evt);
            }
        });
        viewpanelinside1.add(viewdrivinglicense);
        viewdrivinglicense.setBounds(255, 985, 64, 23);

        viewbackphoto.setBorderPainted(false);
        viewbackphoto.setFocusPainted(false);
        viewbackphoto.setContentAreaFilled(false);
        viewbackphoto.setIcon(new javax.swing.ImageIcon(getClass().getResource("/viewsmol.png"))); // NOI18N
        viewbackphoto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                viewbackphotoActionPerformed(evt);
            }
        });
        viewpanelinside1.add(viewbackphoto);
        viewbackphoto.setBounds(525, 985, 64, 23);

        viewnbi.setBorderPainted(false);
        viewnbi.setFocusPainted(false);
        viewnbi.setContentAreaFilled(false);
        viewnbi.setIcon(new javax.swing.ImageIcon(getClass().getResource("/viewsmol.png"))); // NOI18N
        viewnbi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                viewnbiActionPerformed(evt);
            }
        });
        viewpanelinside1.add(viewnbi);
        viewnbi.setBounds(255, 765, 64, 23);

        jLabel48.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel48.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel48.setText("NBI/Brgy/Police Clearance");
        viewpanelinside1.add(jLabel48);
        jLabel48.setBounds(140, 590, 200, 25);

        jLabel49.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel49.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel49.setText("Driving License");
        viewpanelinside1.add(jLabel49);
        jLabel49.setBounds(160, 810, 160, 25);

        orcr.setBackground(new java.awt.Color(255, 242, 223));
        orcr.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(70, 162, 74), 1, true));
        orcr.setOpaque(true);
        viewpanelinside1.add(orcr);
        orcr.setBounds(430, 620, 160, 140);

        vieworcr.setBorderPainted(false);
        vieworcr.setFocusPainted(false);
        vieworcr.setContentAreaFilled(false);
        vieworcr.setIcon(new javax.swing.ImageIcon(getClass().getResource("/viewsmol.png"))); // NOI18N
        vieworcr.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                vieworcrActionPerformed(evt);
            }
        });
        viewpanelinside1.add(vieworcr);
        vieworcr.setBounds(525, 765, 64, 23);

        jScrollPane3.setViewportView(viewpanelinside1);

        jScrollPane3.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane3.setBackground(new Color(0, 0, 0, 0));
        jScrollPane3.setViewportBorder(null);
        jScrollPane3.getViewport().setBackground(new Color(0, 0, 0, 0));
        jScrollPane3.getViewport().setOpaque(false);
        jScrollPane3.setOpaque(false);
        jScrollPane3.setBorder(null);

        viewpanelconfirm.add(jScrollPane3);
        jScrollPane3.setBounds(65, 40, 775, 465);

        jLabel23.setIcon(new javax.swing.ImageIcon(getClass().getResource("/viewpanel.png"))); // NOI18N
        viewpanelconfirm.add(jLabel23);
        jLabel23.setBounds(0, 0, 905, 545);

        getContentPane().add(viewpanelconfirm);
        viewpanelconfirm.setBounds(47, 27, 905, 545);

        viewpanelifrider.setOpaque(false);
        viewpanelifrider.setPreferredSize(new java.awt.Dimension(905, 545));
        viewpanelifrider.setLayout(null);
        viewpanelifrider.setVisible(false);

        jScrollPane7.setHorizontalScrollBar(null);
        jScrollPane7.setPreferredSize(new java.awt.Dimension(775, 465));

        viewpanelinside3.setOpaque(false);
        viewpanelinside3.setPreferredSize(new java.awt.Dimension(775, 1050));
        viewpanelinside3.setLayout(null);

        jLabel67.setBackground(new java.awt.Color(54, 139, 189));
        jLabel67.setOpaque(true);
        viewpanelinside3.add(jLabel67);
        jLabel67.setBounds(40, 330, 330, 2);

        jLabel68.setIcon(new javax.swing.ImageIcon(getClass().getResource("/userid.png"))); // NOI18N
        viewpanelinside3.add(jLabel68);
        jLabel68.setBounds(40, 100, 50, 50);

        jLabel69.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel69.setText("Municipality");
        viewpanelinside3.add(jLabel69);
        jLabel69.setBounds(420, 320, 130, 25);

        jLabel70.setIcon(new javax.swing.ImageIcon(getClass().getResource("/smallbar.png"))); // NOI18N
        viewpanelinside3.add(jLabel70);
        jLabel70.setBounds(40, 20, 34, 14);

        jLabel71.setFont(new java.awt.Font("Arial Rounded MT Bold", 1, 20)); // NOI18N
        jLabel71.setText("RIDER");
        viewpanelinside3.add(jLabel71);
        jLabel71.setBounds(50, 30, 340, 30);

        jLabel72.setBackground(new java.awt.Color(54, 139, 189));
        jLabel72.setOpaque(true);
        viewpanelinside3.add(jLabel72);
        jLabel72.setBounds(40, 175, 420, 2);

        jLabel73.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel73.setForeground(new java.awt.Color(32, 93, 35));
        jLabel73.setText("USER ID");
        viewpanelinside3.add(jLabel73);
        jLabel73.setBounds(100, 110, 160, 30);

        idfield2.setEditable(false);
        idfield2.setBackground(new java.awt.Color(252, 248, 242));
        idfield2.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        idfield2.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));
        viewpanelinside3.add(idfield2);
        idfield2.setBounds(210, 110, 240, 30);

        jLabel74.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel74.setText("Address");
        viewpanelinside3.add(jLabel74);
        jLabel74.setBounds(420, 360, 90, 25);

        jLabel75.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel75.setText("Last Name");
        viewpanelinside3.add(jLabel75);
        jLabel75.setBounds(40, 240, 90, 25);

        jLabel76.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel76.setText("First Name");
        viewpanelinside3.add(jLabel76);
        jLabel76.setBounds(40, 200, 90, 25);

        jLabel77.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel77.setText("Birthday");
        viewpanelinside3.add(jLabel77);
        jLabel77.setBounds(420, 200, 90, 25);

        passwordfield3.setEditable(false);
        passwordfield3.setBackground(new java.awt.Color(252, 248, 242));
        passwordfield3.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));
        viewpanelinside3.add(passwordfield3);
        passwordfield3.setBounds(170, 400, 200, 25);

        lastnamefield3.setEditable(false);
        lastnamefield3.setBackground(new java.awt.Color(252, 248, 242));
        lastnamefield3.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));
        viewpanelinside3.add(lastnamefield3);
        lastnamefield3.setBounds(170, 240, 200, 25);

        municipalityfield3.setEditable(false);
        municipalityfield3.setBackground(new java.awt.Color(252, 248, 242));
        municipalityfield3.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));
        viewpanelinside3.add(municipalityfield3);
        municipalityfield3.setBounds(530, 320, 200, 25);

        provincefield3.setEditable(false);
        provincefield3.setBackground(new java.awt.Color(252, 248, 242));
        provincefield3.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));
        viewpanelinside3.add(provincefield3);
        provincefield3.setBounds(530, 280, 200, 25);

        sexfield3.setEditable(false);
        sexfield3.setBackground(new java.awt.Color(252, 248, 242));
        sexfield3.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));
        viewpanelinside3.add(sexfield3);
        sexfield3.setBounds(530, 240, 200, 25);

        birthdayfield3.setEditable(false);
        birthdayfield3.setBackground(new java.awt.Color(252, 248, 242));
        birthdayfield3.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));
        viewpanelinside3.add(birthdayfield3);
        birthdayfield3.setBounds(530, 200, 200, 25);

        firstnamefield3.setEditable(false);
        firstnamefield3.setBackground(new java.awt.Color(252, 248, 242));
        firstnamefield3.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));
        viewpanelinside3.add(firstnamefield3);
        firstnamefield3.setBounds(170, 200, 200, 25);

        jLabel78.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel78.setText("Sex");
        viewpanelinside3.add(jLabel78);
        jLabel78.setBounds(420, 240, 90, 25);

        X3.setBorderPainted(false);
        X3.setFocusPainted(false);
        X3.setContentAreaFilled(false);
        X3.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        X3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/X.png"))); // NOI18N
        X3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                X3ActionPerformed(evt);
            }
        });
        viewpanelinside3.add(X3);
        X3.setBounds(700, 10, 40, 40);

        jLabel79.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel79.setText("Phone Number");
        viewpanelinside3.add(jLabel79);
        jLabel79.setBounds(40, 280, 130, 25);

        numberfield3.setEditable(false);
        numberfield3.setBackground(new java.awt.Color(252, 248, 242));
        numberfield3.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));
        viewpanelinside3.add(numberfield3);
        numberfield3.setBounds(170, 280, 200, 25);

        platenumberfield1.setEditable(false);
        platenumberfield1.setBackground(new java.awt.Color(252, 248, 242));
        platenumberfield1.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));
        viewpanelinside3.add(platenumberfield1);
        platenumberfield1.setBounds(530, 480, 200, 25);

        usernamefield3.setEditable(false);
        usernamefield3.setBackground(new java.awt.Color(252, 248, 242));
        usernamefield3.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));
        viewpanelinside3.add(usernamefield3);
        usernamefield3.setBounds(170, 360, 200, 25);

        addressfield3.setEditable(false);
        addressfield3.setBackground(new java.awt.Color(252, 248, 242));
        addressfield3.setColumns(20);
        addressfield3.setRows(5);
        addressfield3.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));
        addressfield3.setLineWrap(true);
        addressfield3.setWrapStyleWord(true);
        addressfield3.setPreferredSize(new java.awt.Dimension(162, 85));
        addressfield.setPreferredSize(new Dimension(162, 80));
        jScrollPane8.setViewportView(addressfield3);

        viewpanelinside3.add(jScrollPane8);
        jScrollPane8.setBounds(530, 360, 200, 60);

        jLabel80.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel80.setText("Password");
        viewpanelinside3.add(jLabel80);
        jLabel80.setBounds(40, 400, 130, 25);

        jLabel81.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel81.setText("Province");
        viewpanelinside3.add(jLabel81);
        jLabel81.setBounds(420, 280, 130, 25);

        profilephoto1.setBackground(new java.awt.Color(255, 242, 223));
        profilephoto1.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(70, 162, 74), 1, true));
        profilephoto1.setOpaque(true);
        viewpanelinside3.add(profilephoto1);
        profilephoto1.setBounds(520, 40, 160, 140);

        jLabel82.setBackground(new java.awt.Color(54, 139, 189));
        jLabel82.setOpaque(true);
        viewpanelinside3.add(jLabel82);
        jLabel82.setBounds(40, 455, 690, 2);

        jLabel83.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel83.setText("Username");
        viewpanelinside3.add(jLabel83);
        jLabel83.setBounds(40, 360, 130, 25);

        licensefield1.setEditable(false);
        licensefield1.setBackground(new java.awt.Color(252, 248, 242));
        licensefield1.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));
        viewpanelinside3.add(licensefield1);
        licensefield1.setBounds(170, 520, 200, 25);

        jLabel84.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel84.setText("Vehicle Type");
        viewpanelinside3.add(jLabel84);
        jLabel84.setBounds(40, 480, 130, 25);

        vehicletypefield1.setEditable(false);
        vehicletypefield1.setBackground(new java.awt.Color(252, 248, 242));
        vehicletypefield1.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));
        viewpanelinside3.add(vehicletypefield1);
        vehicletypefield1.setBounds(170, 480, 200, 25);

        jLabel85.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel85.setText("License Number");
        viewpanelinside3.add(jLabel85);
        jLabel85.setBounds(40, 520, 130, 25);

        jLabel86.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel86.setText("Plate Number");
        viewpanelinside3.add(jLabel86);
        jLabel86.setBounds(420, 480, 130, 25);

        jLabel87.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel87.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel87.setText("Back Photo");
        viewpanelinside3.add(jLabel87);
        jLabel87.setBounds(430, 810, 160, 25);

        jLabel88.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel88.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel88.setText("OR & CR");
        viewpanelinside3.add(jLabel88);
        jLabel88.setBounds(430, 590, 160, 25);

        drivinglicense1.setBackground(new java.awt.Color(255, 242, 223));
        drivinglicense1.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(70, 162, 74), 1, true));
        drivinglicense1.setOpaque(true);
        viewpanelinside3.add(drivinglicense1);
        drivinglicense1.setBounds(160, 840, 160, 140);

        nbi1.setBackground(new java.awt.Color(255, 242, 223));
        nbi1.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(70, 162, 74), 1, true));
        nbi1.setOpaque(true);
        viewpanelinside3.add(nbi1);
        nbi1.setBounds(160, 620, 160, 140);

        backphoto1.setBackground(new java.awt.Color(255, 242, 223));
        backphoto1.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(70, 162, 74), 1, true));
        backphoto1.setOpaque(true);
        viewpanelinside3.add(backphoto1);
        backphoto1.setBounds(430, 840, 160, 140);

        viewdrivinglicense1.setBorderPainted(false);
        viewdrivinglicense1.setFocusPainted(false);
        viewdrivinglicense1.setContentAreaFilled(false);
        viewdrivinglicense1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/viewsmol.png"))); // NOI18N
        viewdrivinglicense1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                viewdrivinglicense1ActionPerformed(evt);
            }
        });
        viewpanelinside3.add(viewdrivinglicense1);
        viewdrivinglicense1.setBounds(255, 985, 64, 23);

        viewbackphoto1.setBorderPainted(false);
        viewbackphoto1.setFocusPainted(false);
        viewbackphoto1.setContentAreaFilled(false);
        viewbackphoto1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/viewsmol.png"))); // NOI18N
        viewbackphoto1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                viewbackphoto1ActionPerformed(evt);
            }
        });
        viewpanelinside3.add(viewbackphoto1);
        viewbackphoto1.setBounds(525, 985, 64, 23);

        viewnbi1.setBorderPainted(false);
        viewnbi1.setFocusPainted(false);
        viewnbi1.setContentAreaFilled(false);
        viewnbi1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/viewsmol.png"))); // NOI18N
        viewnbi1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                viewnbi1ActionPerformed(evt);
            }
        });
        viewpanelinside3.add(viewnbi1);
        viewnbi1.setBounds(255, 765, 64, 23);

        jLabel89.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel89.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel89.setText("NBI/Brgy/Police Clearance");
        viewpanelinside3.add(jLabel89);
        jLabel89.setBounds(140, 590, 200, 25);

        jLabel90.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel90.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel90.setText("Driving License");
        viewpanelinside3.add(jLabel90);
        jLabel90.setBounds(160, 810, 160, 25);

        orcr1.setBackground(new java.awt.Color(255, 242, 223));
        orcr1.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(70, 162, 74), 1, true));
        orcr1.setOpaque(true);
        viewpanelinside3.add(orcr1);
        orcr1.setBounds(430, 620, 160, 140);

        vieworcr1.setBorderPainted(false);
        vieworcr1.setFocusPainted(false);
        vieworcr1.setContentAreaFilled(false);
        vieworcr1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/viewsmol.png"))); // NOI18N
        vieworcr1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                vieworcr1ActionPerformed(evt);
            }
        });
        viewpanelinside3.add(vieworcr1);
        vieworcr1.setBounds(525, 765, 64, 23);
        viewpanelinside3.add(rideridfield);
        rideridfield.setBounds(290, 210, 40, 14);

        jScrollPane7.setViewportView(viewpanelinside3);

        jScrollPane7.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane7.setBackground(new Color(0, 0, 0, 0));
        jScrollPane7.setViewportBorder(null);
        jScrollPane7.getViewport().setBackground(new Color(0, 0, 0, 0));
        jScrollPane7.getViewport().setOpaque(false);
        jScrollPane7.setOpaque(false);
        jScrollPane7.setBorder(null);

        viewpanelifrider.add(jScrollPane7);
        jScrollPane7.setBounds(65, 40, 775, 465);

        jLabel91.setIcon(new javax.swing.ImageIcon(getClass().getResource("/viewpanel.png"))); // NOI18N
        viewpanelifrider.add(jLabel91);
        jLabel91.setBounds(0, 0, 905, 545);

        getContentPane().add(viewpanelifrider);
        viewpanelifrider.setBounds(47, 27, 905, 545);

        allpanel.setBackground(new Color(0,0,0,0));
        allpanel.setOpaque(false);
        allpanel.setPreferredSize(new java.awt.Dimension(730, 530));
        allpanel.setLayout(null);

        searchfield.setBackground(new java.awt.Color(252, 248, 242));
        searchfield.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        searchfield.setHorizontalAlignment(javax.swing.JTextField.TRAILING);
        searchfield.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 2, true));
        allpanel.add(searchfield);
        searchfield.setBounds(60, 80, 460, 30);

        searchbutton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/searchbutton.png"))); // NOI18N
        searchbutton.setBorderPainted(false);
        searchbutton.setFocusPainted(false);
        searchbutton.setContentAreaFilled(false);
        searchbutton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                searchbuttonActionPerformed(evt);
            }
        });
        allpanel.add(searchbutton);
        searchbutton.setBounds(530, 80, 30, 30);

        alltable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "USER ID", "CATEGORY", "FIRST NAME", "LAST NAME"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false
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
        alltablescrollpane.setViewportView(alltable);
        if (alltable.getColumnModel().getColumnCount() > 0) {
            alltable.getColumnModel().getColumn(0).setResizable(false);
            alltable.getColumnModel().getColumn(1).setResizable(false);
            alltable.getColumnModel().getColumn(2).setResizable(false);
            alltable.getColumnModel().getColumn(3).setResizable(false);
        }

        allpanel.add(alltablescrollpane);
        alltablescrollpane.setBounds(60, 130, 610, 310);

        jLabel5.setFont(new java.awt.Font("Arial Rounded MT Bold", 1, 24)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(27, 89, 30));
        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel5.setText("ALL USERS");
        allpanel.add(jLabel5);
        jLabel5.setBounds(230, 20, 230, 40);

        clearbutton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/clearbutton.png"))); // NOI18N
        clearbutton.setBorderPainted(false);
        clearbutton.setFocusPainted(false);
        clearbutton.setContentAreaFilled(false);
        clearbutton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                clearbuttonActionPerformed(evt);
            }
        });
        allpanel.add(clearbutton);
        clearbutton.setBounds(580, 80, 90, 30);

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
        viewbutton.setBounds(480, 460, 90, 30);

        deletebutton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/deletebutton.png"))); // NOI18N
        deletebutton.setBorderPainted(false);
        deletebutton.setFocusPainted(false);
        deletebutton.setContentAreaFilled(false);
        deletebutton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deletebuttonActionPerformed(evt);
            }
        });
        allpanel.add(deletebutton);
        deletebutton.setBounds(580, 460, 90, 30);

        allpanel.setBorder(null);

        getContentPane().add(allpanel);
        allpanel.setBounds(270, 70, 730, 530);

        riderpanel.setBackground(new Color(0,0,0,0));
        riderpanel.setOpaque(false);
        riderpanel.setPreferredSize(new java.awt.Dimension(730, 530));
        riderpanel.setVisible(false);
        riderpanel.setLayout(null);

        searchfield3.setBackground(new java.awt.Color(252, 248, 242));
        searchfield3.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        searchfield3.setHorizontalAlignment(javax.swing.JTextField.TRAILING);
        searchfield3.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 2, true));
        searchfield3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                searchfield3ActionPerformed(evt);
            }
        });
        riderpanel.add(searchfield3);
        searchfield3.setBounds(60, 80, 460, 30);

        searchbutton3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/searchbutton.png"))); // NOI18N
        searchbutton3.setBorderPainted(false);
        searchbutton3.setFocusPainted(false);
        searchbutton3.setContentAreaFilled(false);
        searchbutton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                searchbutton3ActionPerformed(evt);
            }
        });
        riderpanel.add(searchbutton3);
        searchbutton3.setBounds(530, 80, 30, 30);

        ridertable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "USER ID", "FIRST NAME", "LAST NAME", "VEHICLE TYPE"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        ridertable.setRowHeight(30);
        JTableHeader tableHeadeerr = ridertable.getTableHeader();
        tableHeadeerr.setPreferredSize(new Dimension(tableHeadeerr.getPreferredSize().width, 35));

        DefaultTableCellRenderer headerRendereerr = (DefaultTableCellRenderer) clienttable.getTableHeader().getDefaultRenderer();
        headerRendereerr.setHorizontalAlignment(SwingConstants.CENTER);
        ridertable.getTableHeader().setReorderingAllowed(false);
        ridertable.getTableHeader().setResizingAllowed(false);
        clienttablescrollpane1.setViewportView(ridertable);
        if (ridertable.getColumnModel().getColumnCount() > 0) {
            ridertable.getColumnModel().getColumn(0).setResizable(false);
            ridertable.getColumnModel().getColumn(1).setResizable(false);
            ridertable.getColumnModel().getColumn(2).setResizable(false);
            ridertable.getColumnModel().getColumn(3).setResizable(false);
        }

        riderpanel.add(clienttablescrollpane1);
        clienttablescrollpane1.setBounds(60, 130, 610, 310);

        jLabel50.setFont(new java.awt.Font("Arial Rounded MT Bold", 1, 24)); // NOI18N
        jLabel50.setForeground(new java.awt.Color(27, 89, 30));
        jLabel50.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel50.setText("RIDERS");
        riderpanel.add(jLabel50);
        jLabel50.setBounds(230, 20, 230, 40);

        clearbutton3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/clearbutton.png"))); // NOI18N
        clearbutton3.setBorderPainted(false);
        clearbutton3.setFocusPainted(false);
        clearbutton3.setContentAreaFilled(false);
        clearbutton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                clearbutton3ActionPerformed(evt);
            }
        });
        riderpanel.add(clearbutton3);
        clearbutton3.setBounds(580, 80, 90, 30);

        viewbutton3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/viewbutton.png"))); // NOI18N
        viewbutton3.setBorderPainted(false);
        viewbutton3.setFocusPainted(false);
        viewbutton3.setContentAreaFilled(false);
        viewbutton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                viewbutton3ActionPerformed(evt);
            }
        });
        riderpanel.add(viewbutton3);
        viewbutton3.setBounds(480, 460, 90, 30);

        deletebutton2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/deletebutton.png"))); // NOI18N
        deletebutton2.setBorderPainted(false);
        deletebutton2.setFocusPainted(false);
        deletebutton2.setContentAreaFilled(false);
        deletebutton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deletebutton2ActionPerformed(evt);
            }
        });
        riderpanel.add(deletebutton2);
        deletebutton2.setBounds(580, 460, 90, 30);

        allpanel.setBorder(null);

        getContentPane().add(riderpanel);
        riderpanel.setBounds(270, 70, 730, 530);

        clientpanel.setBackground(new Color(0,0,0,0));
        clientpanel.setOpaque(false);
        clientpanel.setPreferredSize(new java.awt.Dimension(730, 530));
        clientpanel.setVisible(false);
        clientpanel.setLayout(null);

        searchfield2.setBackground(new java.awt.Color(252, 248, 242));
        searchfield2.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        searchfield2.setHorizontalAlignment(javax.swing.JTextField.TRAILING);
        searchfield2.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 2, true));
        clientpanel.add(searchfield2);
        searchfield2.setBounds(60, 80, 460, 30);

        searchbutton2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/searchbutton.png"))); // NOI18N
        searchbutton2.setBorderPainted(false);
        searchbutton2.setFocusPainted(false);
        searchbutton2.setContentAreaFilled(false);
        searchbutton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                searchbutton2ActionPerformed(evt);
            }
        });
        clientpanel.add(searchbutton2);
        searchbutton2.setBounds(530, 80, 30, 30);

        clienttable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "USER ID", "FIRST NAME", "LAST NAME", "PHONE NUMBER"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        clienttable.setRowHeight(30);
        JTableHeader tableHeadeer = clienttable.getTableHeader();
        tableHeadeer.setPreferredSize(new Dimension(tableHeadeer.getPreferredSize().width, 35));

        DefaultTableCellRenderer headerRendereer = (DefaultTableCellRenderer) clienttable.getTableHeader().getDefaultRenderer();
        headerRendereer.setHorizontalAlignment(SwingConstants.CENTER);
        clienttable.getTableHeader().setReorderingAllowed(false);
        clienttable.getTableHeader().setResizingAllowed(false);
        clienttablescrollpane.setViewportView(clienttable);
        if (clienttable.getColumnModel().getColumnCount() > 0) {
            clienttable.getColumnModel().getColumn(0).setResizable(false);
            clienttable.getColumnModel().getColumn(1).setResizable(false);
            clienttable.getColumnModel().getColumn(2).setResizable(false);
            clienttable.getColumnModel().getColumn(3).setResizable(false);
        }

        clientpanel.add(clienttablescrollpane);
        clienttablescrollpane.setBounds(60, 130, 610, 310);

        jLabel42.setFont(new java.awt.Font("Arial Rounded MT Bold", 1, 24)); // NOI18N
        jLabel42.setForeground(new java.awt.Color(27, 89, 30));
        jLabel42.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel42.setText("CLIENTS");
        clientpanel.add(jLabel42);
        jLabel42.setBounds(230, 20, 230, 40);

        clearbutton2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/clearbutton.png"))); // NOI18N
        clearbutton2.setBorderPainted(false);
        clearbutton2.setFocusPainted(false);
        clearbutton2.setContentAreaFilled(false);
        clearbutton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                clearbutton2ActionPerformed(evt);
            }
        });
        clientpanel.add(clearbutton2);
        clearbutton2.setBounds(580, 80, 90, 30);

        viewbutton2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/viewbutton.png"))); // NOI18N
        viewbutton2.setBorderPainted(false);
        viewbutton2.setFocusPainted(false);
        viewbutton2.setContentAreaFilled(false);
        viewbutton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                viewbutton2ActionPerformed(evt);
            }
        });
        clientpanel.add(viewbutton2);
        viewbutton2.setBounds(480, 460, 90, 30);

        deletebutton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/deletebutton.png"))); // NOI18N
        deletebutton1.setBorderPainted(false);
        deletebutton1.setFocusPainted(false);
        deletebutton1.setContentAreaFilled(false);
        deletebutton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deletebutton1ActionPerformed(evt);
            }
        });
        clientpanel.add(deletebutton1);
        deletebutton1.setBounds(580, 460, 90, 30);

        allpanel.setBorder(null);

        getContentPane().add(clientpanel);
        clientpanel.setBounds(270, 70, 730, 530);

        confirmpanel.setBackground(new Color(0,0,0,0));
        confirmpanel.setOpaque(false);
        confirmpanel.setPreferredSize(new java.awt.Dimension(730, 530));
        confirmpanel.setVisible(false);
        confirmpanel.setLayout(null);

        searchfield1.setBackground(new java.awt.Color(252, 248, 242));
        searchfield1.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        searchfield1.setHorizontalAlignment(javax.swing.JTextField.TRAILING);
        searchfield1.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 2, true));
        confirmpanel.add(searchfield1);
        searchfield1.setBounds(60, 80, 460, 30);

        searchbutton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/searchbutton.png"))); // NOI18N
        searchbutton1.setBorderPainted(false);
        searchbutton1.setFocusPainted(false);
        searchbutton1.setContentAreaFilled(false);
        searchbutton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                searchbutton1ActionPerformed(evt);
            }
        });
        confirmpanel.add(searchbutton1);
        searchbutton1.setBounds(530, 80, 30, 30);

        confirmtable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "TEMPORARY ID", "FIRST NAME", "LAST NAME", "VEHICLE TYPE"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        confirmtable.setRowHeight(30);
        JTableHeader tableHeaderr = confirmtable.getTableHeader();
        tableHeaderr.setPreferredSize(new Dimension(tableHeaderr.getPreferredSize().width, 35));

        DefaultTableCellRenderer headerRendererr = (DefaultTableCellRenderer) confirmtable.getTableHeader().getDefaultRenderer();
        headerRendererr.setHorizontalAlignment(SwingConstants.CENTER);
        confirmtable.getTableHeader().setReorderingAllowed(false);
        confirmtable.getTableHeader().setResizingAllowed(false);
        confirmscrollpane.setViewportView(confirmtable);
        if (confirmtable.getColumnModel().getColumnCount() > 0) {
            confirmtable.getColumnModel().getColumn(0).setResizable(false);
            confirmtable.getColumnModel().getColumn(1).setResizable(false);
            confirmtable.getColumnModel().getColumn(2).setResizable(false);
            confirmtable.getColumnModel().getColumn(3).setResizable(false);
        }

        confirmpanel.add(confirmscrollpane);
        confirmscrollpane.setBounds(60, 130, 610, 310);

        jLabel37.setFont(new java.awt.Font("Arial Rounded MT Bold", 1, 24)); // NOI18N
        jLabel37.setForeground(new java.awt.Color(27, 89, 30));
        jLabel37.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel37.setText("RIDERS FOR CONFIRMATION");
        confirmpanel.add(jLabel37);
        jLabel37.setBounds(150, 20, 390, 40);

        clearbutton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/clearbutton.png"))); // NOI18N
        clearbutton1.setBorderPainted(false);
        clearbutton1.setFocusPainted(false);
        clearbutton1.setContentAreaFilled(false);
        clearbutton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                clearbutton1ActionPerformed(evt);
            }
        });
        confirmpanel.add(clearbutton1);
        clearbutton1.setBounds(580, 80, 90, 30);

        acceptbutton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/acceptsmol.png"))); // NOI18N
        acceptbutton.setBorderPainted(false);
        acceptbutton.setFocusPainted(false);
        acceptbutton.setContentAreaFilled(false);
        acceptbutton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                acceptbuttonActionPerformed(evt);
            }
        });
        confirmpanel.add(acceptbutton);
        acceptbutton.setBounds(480, 460, 90, 30);

        viewbutton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/viewbutton.png"))); // NOI18N
        viewbutton1.setBorderPainted(false);
        viewbutton1.setFocusPainted(false);
        viewbutton1.setContentAreaFilled(false);
        viewbutton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                viewbutton1ActionPerformed(evt);
            }
        });
        confirmpanel.add(viewbutton1);
        viewbutton1.setBounds(60, 460, 90, 30);

        rejectbutton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/rejectsmol.png"))); // NOI18N
        rejectbutton.setBorderPainted(false);
        rejectbutton.setFocusPainted(false);
        rejectbutton.setContentAreaFilled(false);
        rejectbutton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rejectbuttonActionPerformed(evt);
            }
        });
        confirmpanel.add(rejectbutton);
        rejectbutton.setBounds(580, 460, 90, 30);

        allpanel.setBorder(null);

        getContentPane().add(confirmpanel);
        confirmpanel.setBounds(270, 70, 730, 530);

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
        backbutton.setBounds(70, 510, 130, 50);

        confirm.setBackground(java.awt.Color.gray);
        confirm.setFont(new java.awt.Font("Arial Rounded MT Bold", 1, 20)); // NOI18N
        confirm.setForeground(new java.awt.Color(27, 89, 30));
        confirm.setText("            For Confirmation");
        getContentPane().add(confirm);
        confirm.setBounds(0, 320, 270, 60);

        confirmicon.setIcon(new javax.swing.ImageIcon(getClass().getResource("/confirmicon.png"))); // NOI18N
        getContentPane().add(confirmicon);
        confirmicon.setBounds(20, 330, 50, 40);

        confirmhighlight.setBackground(new java.awt.Color(210, 225, 211));
        confirmhighlight.setForeground(new java.awt.Color(210, 225, 211));
        confirmhighlight.setIcon(new javax.swing.ImageIcon(getClass().getResource("/greenpanelhighlight.png"))); // NOI18N
        confirmhighlight.setVisible(false);
        getContentPane().add(confirmhighlight);
        confirmhighlight.setBounds(0, 320, 270, 60);

        riders.setBackground(java.awt.Color.gray);
        riders.setFont(new java.awt.Font("Arial Rounded MT Bold", 1, 20)); // NOI18N
        riders.setForeground(new java.awt.Color(27, 89, 30));
        riders.setText("            Riders");
        getContentPane().add(riders);
        riders.setBounds(0, 260, 270, 60);

        ridericon.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ridericon.png"))); // NOI18N
        getContentPane().add(ridericon);
        ridericon.setBounds(20, 270, 40, 30);

        riderhighlight.setBackground(new java.awt.Color(210, 225, 211));
        riderhighlight.setForeground(new java.awt.Color(210, 225, 211));
        riderhighlight.setIcon(new javax.swing.ImageIcon(getClass().getResource("/greenpanelhighlight.png"))); // NOI18N
        riderhighlight.setVisible(false);
        getContentPane().add(riderhighlight);
        riderhighlight.setBounds(0, 260, 270, 60);

        clients.setBackground(java.awt.Color.gray);
        clients.setFont(new java.awt.Font("Arial Rounded MT Bold", 1, 20)); // NOI18N
        clients.setForeground(new java.awt.Color(27, 89, 30));
        clients.setText("            Clients");
        getContentPane().add(clients);
        clients.setBounds(0, 200, 270, 60);

        clienticon.setIcon(new javax.swing.ImageIcon(getClass().getResource("/clienticon.png"))); // NOI18N
        getContentPane().add(clienticon);
        clienticon.setBounds(20, 210, 40, 40);

        clienthighlight.setBackground(new java.awt.Color(210, 225, 211));
        clienthighlight.setForeground(new java.awt.Color(210, 225, 211));
        clienthighlight.setIcon(new javax.swing.ImageIcon(getClass().getResource("/greenpanelhighlight.png"))); // NOI18N
        clienthighlight.setVisible(false);
        getContentPane().add(clienthighlight);
        clienthighlight.setBounds(0, 200, 270, 60);

        all.setBackground(java.awt.Color.gray);
        all.setFont(new java.awt.Font("Arial Rounded MT Bold", 1, 20)); // NOI18N
        all.setForeground(new java.awt.Color(27, 89, 30));
        all.setText("            All");
        getContentPane().add(all);
        all.setBounds(0, 140, 270, 60);

        allicon.setIcon(new javax.swing.ImageIcon(getClass().getResource("/allicon.png"))); // NOI18N
        getContentPane().add(allicon);
        allicon.setBounds(20, 150, 30, 40);

        allhighlight.setBackground(new java.awt.Color(210, 225, 211));
        allhighlight.setForeground(new java.awt.Color(210, 225, 211));
        allhighlight.setIcon(new javax.swing.ImageIcon(getClass().getResource("/greenpanelhighlight.png"))); // NOI18N
        getContentPane().add(allhighlight);
        allhighlight.setBounds(0, 140, 270, 60);

        jLabel4.setBackground(java.awt.Color.gray);
        jLabel4.setFont(new java.awt.Font("Arial Rounded MT Bold", 1, 24)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(102, 102, 102));
        jLabel4.setText("Accounts");
        getContentPane().add(jLabel4);
        jLabel4.setBounds(30, 70, 120, 70);

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminpageheader.png"))); // NOI18N
        getContentPane().add(jLabel1);
        jLabel1.setBounds(0, 0, 1000, 80);

        jLabel3.setBackground(new java.awt.Color(210, 225, 211));
        jLabel3.setForeground(new java.awt.Color(210, 225, 211));
        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/greenpanel.png"))); // NOI18N
        getContentPane().add(jLabel3);
        jLabel3.setBounds(0, 0, 270, 610);

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminpagebg.png"))); // NOI18N
        getContentPane().add(jLabel2);
        jLabel2.setBounds(0, 0, 1000, 600);

        setSize(new java.awt.Dimension(1016, 639));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void searchbuttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_searchbuttonActionPerformed
        String thesearch = searchfield.getText().trim();
   
    if (thesearch.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Please enter a search query.");
        return;
    }
    try {
        Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/logistics", "root", "");
        String query = "SELECT * FROM users WHERE id = ? OR firstname = ? OR lastname = ?";
        PreparedStatement pst = conn.prepareStatement(query);
        pst.setString(1, thesearch);
        pst.setString(2, thesearch);
        pst.setString(3, thesearch);
        
        ResultSet rs = pst.executeQuery();
        
        DefaultTableModel model = (DefaultTableModel) alltable.getModel();
        model.setRowCount(0); 
        
        while (rs.next()) {
            int userID = rs.getInt("id");
            String category = rs.getString("category");
            String firstName = rs.getString("firstname");
            String lastName = rs.getString("lastname");
            
            model.addRow(new Object[]{userID, category, firstName, lastName});
        }
        
        pst.close();
        conn.close();
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        for (int i = 0; i < alltable.getColumnCount(); i++) {
            alltable.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }
        
    } catch (SQLException e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Error occurred while performing the search.");
    }
    }//GEN-LAST:event_searchbuttonActionPerformed

    private void viewbuttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_viewbuttonActionPerformed
    int selectedRow = alltable.getSelectedRow();
    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(this, "Please select a row to view.");
        return;
    }
    String category = (String) alltable.getValueAt(selectedRow, 1);
    
    if (category.equalsIgnoreCase("client")) {
        try {
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/logistics", "root", "");
            String query = "SELECT * FROM users WHERE id = ?";
            PreparedStatement pst = conn.prepareStatement(query);
            
            int userID = (int) alltable.getValueAt(selectedRow, 0);
            pst.setInt(1, userID);
            
            ResultSet rs = pst.executeQuery();
            
            if (rs.next()) {
                idfield.setText(String.valueOf(rs.getInt("id")));
                firstnamefield.setText(rs.getString("firstname"));
                lastnamefield.setText(rs.getString("lastname"));
                usernamefield.setText(rs.getString("username"));
                passwordfield.setText(rs.getString("password"));
                numberfield.setText(String.valueOf(rs.getLong("number")));
                sexfield.setText(rs.getString("sex"));
                birthdayfield.setText(new SimpleDateFormat("yyyy-MM-dd").format(rs.getDate("birthday")));
                provincefield.setText(rs.getString("province"));
                municipalityfield.setText(rs.getString("municipality"));
                addressfield.setText(rs.getString("address"));
                
                viewpanel.setVisible(true);
                deletebutton.setEnabled(false);
                viewbutton.setEnabled(false);
                alltable.setEnabled(false);
                clearbutton.setEnabled(false);
                alltable.getTableHeader().setEnabled(false);
            } else {
                JOptionPane.showMessageDialog(this, "No user found with ID: " + userID);
            }
            
            pst.close();
            conn.close();
            
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error occurred while fetching user data.");
        }
    } else if (category.equalsIgnoreCase("rider")) {
        try {
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/logistics", "root", "");
            String query = "SELECT * FROM riders WHERE id = ?";
            PreparedStatement pst = conn.prepareStatement(query);
            
            int userID = (int) alltable.getValueAt(selectedRow, 0);
            pst.setInt(1, userID);
            
            ResultSet rs = pst.executeQuery();
            
            if (rs.next()) {
                idfield2.setText(String.valueOf(rs.getInt("id")));
                rideridfield.setText(rs.getString("riderid"));
                firstnamefield3.setText(rs.getString("firstname"));
                lastnamefield3.setText(rs.getString("lastname"));
                usernamefield3.setText(rs.getString("username"));
                passwordfield3.setText(rs.getString("password"));
                numberfield3.setText(String.valueOf(rs.getLong("number")));
                sexfield3.setText(rs.getString("sex"));
                birthdayfield3.setText(new SimpleDateFormat("yyyy-MM-dd").format(rs.getDate("birthday")));
                provincefield3.setText(rs.getString("province"));
                municipalityfield3.setText(rs.getString("municipality"));
                addressfield3.setText(rs.getString("address"));
                vehicletypefield1.setText(rs.getString("vehicletype"));
                platenumberfield1.setText(rs.getString("platenumber"));
                licensefield1.setText(rs.getString("licensenumber"));
                
byte[] profilePhoto = rs.getBytes("profilephoto");
ImageIcon profileIcon = resizeImage(profilePhoto, profilephoto1.getWidth(), profilephoto1.getHeight());
profilephoto1.setIcon(profileIcon);

byte[] nbiPhoto = rs.getBytes("nbi");
ImageIcon nbiIcon = resizeImage(nbiPhoto, nbi1.getWidth(), nbi1.getHeight());
nbi1.setIcon(nbiIcon);

byte[] orcrPhoto = rs.getBytes("orcr");
ImageIcon orcrIcon = resizeImage(orcrPhoto, orcr1.getWidth(), orcr1.getHeight());
orcr1.setIcon(orcrIcon);

byte[] drivingLicensePhoto = rs.getBytes("drivinglicense");
ImageIcon drivingLicenseIcon = resizeImage(drivingLicensePhoto, drivinglicense1.getWidth(), drivinglicense1.getHeight());
drivinglicense1.setIcon(drivingLicenseIcon);

byte[] backPhoto = rs.getBytes("backphoto");
ImageIcon backIcon = resizeImage(backPhoto, backphoto1.getWidth(), backphoto1.getHeight());
backphoto1.setIcon(backIcon);
                
                viewpanelifrider.setVisible(true);
                deletebutton.setEnabled(false);
                viewbutton.setEnabled(false);
                alltable.setEnabled(false);
                clearbutton.setEnabled(false);
                alltable.getTableHeader().setEnabled(false);
            } else {
                JOptionPane.showMessageDialog(this, "No rider found with ID: " + userID);
            }
            
            pst.close();
            conn.close();
            
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error occurred while fetching rider data.");
        }
    } else {
        idfield.setText("");
        firstnamefield.setText("");
        lastnamefield.setText("");
        usernamefield.setText("");
        passwordfield.setText("");
        numberfield.setText("");
        sexfield.setText("");
        birthdayfield.setText("");
        provincefield.setText("");
        municipalityfield.setText("");
        addressfield.setText("");
        
        viewpanel.setVisible(true);
    }
}

private ImageIcon resizeImage(byte[] imageData, int width, int height) {
    Image image = new ImageIcon(imageData).getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
    return new ImageIcon(image);

    }//GEN-LAST:event_viewbuttonActionPerformed

    private void deletebuttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deletebuttonActionPerformed
    int selectedRow = alltable.getSelectedRow();
    
    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(this, "Please select a row to delete.");
        return;
    }
    
    int option = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this record?", "Confirmation", JOptionPane.YES_NO_OPTION);
    
    if (option == JOptionPane.YES_OPTION) {
        int userID = (int) alltable.getValueAt(selectedRow, 0);
        
        try {
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/logistics", "root", "");

            String deleteQuery = "DELETE FROM users WHERE id = ?";
            PreparedStatement deletePst = conn.prepareStatement(deleteQuery);
            deletePst.setInt(1, userID);
            deletePst.executeUpdate();

            DefaultTableModel model = (DefaultTableModel) alltable.getModel();
            model.removeRow(selectedRow);

            deletePst.close();
            conn.close();

            JOptionPane.showMessageDialog(this, "Account deleted successfully.");
            
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error occurred while deleting the record.");
        }
    }
    }//GEN-LAST:event_deletebuttonActionPerformed

    private void clearbuttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clearbuttonActionPerformed
        try {
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/logistics", "root", "");
            String query = "SELECT * FROM users";
            PreparedStatement pst = conn.prepareStatement(query);
            ResultSet rs = pst.executeQuery();

            DefaultTableModel model = (DefaultTableModel) alltable.getModel();
            model.setRowCount(0);

            while (rs.next()) {
                int userID = rs.getInt("id");
                String category = rs.getString("category");
                String firstName = rs.getString("firstname");
                String lastName = rs.getString("lastname");

                model.addRow(new Object[]{userID, category, firstName, lastName});
            }

            pst.close();
            conn.close();
            DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        for (int i = 0; i < alltable.getColumnCount(); i++) {
            alltable.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }

        searchfield.setText("");
        
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error occurred while fetching user data.");
        }
    }//GEN-LAST:event_clearbuttonActionPerformed

    private void XActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_XActionPerformed
        viewpanel.setVisible(false);
        deletebutton1.setEnabled(true);
        viewbutton2.setEnabled(true);
        clienttable.setEnabled(true);
        clienttable.getTableHeader().setEnabled(true);
        clearbutton2.setEnabled(true);
        deletebutton.setEnabled(true);
        viewbutton.setEnabled(true);
        alltable.setEnabled(true);
        clearbutton.setEnabled(true);
        alltable.getTableHeader().setEnabled(true);
    }//GEN-LAST:event_XActionPerformed

    private void X1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_X1ActionPerformed
        viewpanelconfirm.setVisible(false);
        rejectbutton.setEnabled(true);
        acceptbutton.setEnabled(true);
        viewbutton1.setEnabled(true);
        confirmtable.setEnabled(true);
        clearbutton1.setEnabled(true);
        confirmtable.getTableHeader().setEnabled(true);
    }//GEN-LAST:event_X1ActionPerformed

    private void viewnbiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_viewnbiActionPerformed
        int imageId = Integer.parseInt(idfield1.getText());
    displayImage(imageId, "nbi", "images","imageid", "NBI/Brgy/Police Clearance Image");
    }//GEN-LAST:event_viewnbiActionPerformed

    private void viewdrivinglicenseActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_viewdrivinglicenseActionPerformed
        int imageId = Integer.parseInt(idfield1.getText());
    displayImage(imageId, "drivinglicense", "images","imageid", "Driving License ID");
    }//GEN-LAST:event_viewdrivinglicenseActionPerformed

    private void viewbackphotoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_viewbackphotoActionPerformed
       int imageId = Integer.parseInt(idfield1.getText());
    displayImage(imageId, "backphoto", "images","imageid", "Vehicle Back Photo");

    }//GEN-LAST:event_viewbackphotoActionPerformed

    private void vieworcrActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_vieworcrActionPerformed
       int imageId = Integer.parseInt(idfield1.getText());
    displayImage(imageId, "orcr", "images","imageid", "OR & CR Image");
    }//GEN-LAST:event_vieworcrActionPerformed

    private void searchbutton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_searchbutton1ActionPerformed
        String thesearch = searchfield1.getText().trim();

    if (thesearch.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Please enter a search query.");
        return;
    }
    try {
        Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/logistics", "root", "");
        String query = "SELECT * FROM confirmations WHERE confirmid = ? OR firstname = ? OR lastname = ?";
        PreparedStatement pst = conn.prepareStatement(query);
        pst.setString(1, thesearch);
        pst.setString(2, thesearch);
        pst.setString(3, thesearch);
        
        ResultSet rs = pst.executeQuery();
        
        DefaultTableModel model = (DefaultTableModel) confirmtable.getModel();
        model.setRowCount(0); 
        
        while (rs.next()) {
            int tempID = rs.getInt("confirmid");
            String firstName = rs.getString("firstname");
            String lastName = rs.getString("lastname");
            String vehicleType = rs.getString("vehicletype");
            
            model.addRow(new Object[]{tempID, firstName, lastName, vehicleType});
        }
        pst.close();
        conn.close();

        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        for (int i = 0; i < confirmtable.getColumnCount(); i++) {
            confirmtable.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }
        confirmtable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        confirmtable.setColumnSelectionAllowed(false);
        confirmtable.setRowSelectionAllowed(true);
        
    } catch (SQLException e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Error occurred while performing the search.");
    }
    }//GEN-LAST:event_searchbutton1ActionPerformed

    private void clearbutton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clearbutton1ActionPerformed
        searchfield1.setText("");
    try {
        Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/logistics", "root", "");

        String query = "SELECT * FROM confirmations";
        PreparedStatement pst = conn.prepareStatement(query);
        ResultSet rs = pst.executeQuery();
        
        DefaultTableModel model = (DefaultTableModel) confirmtable.getModel();
        model.setRowCount(0);
        
        while (rs.next()) {
            int confirmID = rs.getInt("confirmid");
            String firstName = rs.getString("firstname");
            String lastName = rs.getString("lastname");
            String vehicleType = rs.getString("vehicletype");

            model.addRow(new Object[]{confirmID, firstName, lastName, vehicleType});
        }

        pst.close();
        conn.close();
        
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        for (int i = 0; i < confirmtable.getColumnCount(); i++) {
            confirmtable.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }

    } catch (SQLException e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Error occurred while fetching confirmation data.");
    }
    }//GEN-LAST:event_clearbutton1ActionPerformed

    private void viewbutton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_viewbutton1ActionPerformed
     int selectedRow = confirmtable.getSelectedRow();
    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(this, "Please select a row to view.");
        return;
    }
    
    try {
        Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/logistics", "root", "");
        String query = "SELECT * FROM confirmations WHERE confirmid = ?";
        PreparedStatement pst = conn.prepareStatement(query);
        
        int confirmID = (int) confirmtable.getValueAt(selectedRow, 0);
        pst.setInt(1, confirmID);
        
        ResultSet rs = pst.executeQuery();
        
        if (rs.next()) {
            idfield1.setText(String.valueOf(rs.getInt("confirmid")));
            firstnamefield1.setText(rs.getString("firstname"));
            lastnamefield1.setText(rs.getString("lastname"));
            numberfield1.setText(String.valueOf(rs.getLong("number")));
            usernamefield1.setText(rs.getString("username"));
            passwordfield1.setText(rs.getString("password"));
            birthdayfield1.setText(new SimpleDateFormat("yyyy-MM-dd").format(rs.getDate("birthday")));
            sexfield1.setText(rs.getString("sex"));
            provincefield1.setText(rs.getString("province"));
            municipalityfield1.setText(rs.getString("municipality"));
            addressfield1.setText(rs.getString("address"));
            vehicletypefield.setText(rs.getString("vehicletype"));
            licensefield.setText(rs.getString("licensenumber"));
            platenumberfield.setText(rs.getString("platenumber"));
            
            byte[] profilePhoto = rs.getBytes("profilephoto");
            ImageIcon profileIcon = new ImageIcon(profilePhoto);
            profilephoto.setIcon(profileIcon);
            
            byte[] nbiPhoto = rs.getBytes("nbi");
            ImageIcon nbiIcon = new ImageIcon(nbiPhoto);
            nbi.setIcon(nbiIcon);
            
            byte[] orcrPhoto = rs.getBytes("orcr");
            ImageIcon orcrIcon = new ImageIcon(orcrPhoto);
            orcr.setIcon(orcrIcon);
            
            byte[] drivingLicensePhoto = rs.getBytes("drivinglicense");
            ImageIcon drivingLicenseIcon = new ImageIcon(drivingLicensePhoto);
            drivinglicense.setIcon(drivingLicenseIcon);
            
            byte[] backPhoto = rs.getBytes("backphoto");
            ImageIcon backIcon = new ImageIcon(backPhoto);
            backphoto.setIcon(backIcon);

            viewpanelconfirm.setVisible(true);
            acceptbutton.setEnabled(false);
            rejectbutton.setEnabled(false);
            viewbutton1.setEnabled(false);
            confirmtable.setEnabled(false);
            clearbutton1.setEnabled(false);
            confirmtable.getTableHeader().setEnabled(false);
        } else {
            JOptionPane.showMessageDialog(this, "No confirmation found with ID: " + confirmID);
        }
        
        pst.close();
        conn.close();
        
    } catch (SQLException e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Error occurred while fetching confirmation data.");
    }
    }//GEN-LAST:event_viewbutton1ActionPerformed

    private void rejectbuttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rejectbuttonActionPerformed
    int selectedRow = confirmtable.getSelectedRow();
    
    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(this, "Please select a confirmation to reject.");
        return;
    }
    
    int confirmationID = (int) confirmtable.getValueAt(selectedRow, 0);
    
    int option = JOptionPane.showConfirmDialog(this, "Are you sure you want to reject this confirmation?", "Confirmation", JOptionPane.YES_NO_OPTION);
    
    if (option == JOptionPane.YES_OPTION) {
        try {
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/logistics", "root", "");

            String deleteConfirmationQuery = "DELETE FROM confirmations WHERE confirmid = ?";
            PreparedStatement deleteConfirmationPst = conn.prepareStatement(deleteConfirmationQuery);
            deleteConfirmationPst.setInt(1, confirmationID);
            deleteConfirmationPst.executeUpdate();

            String deleteImageQuery = "DELETE FROM images WHERE imageid = ?";
            PreparedStatement deleteImagePst = conn.prepareStatement(deleteImageQuery);
            deleteImagePst.setInt(1, confirmationID);
            deleteImagePst.executeUpdate();

            JOptionPane.showMessageDialog(this, "Confirmation rejected successfully.");

            String refreshQuery = "SELECT * FROM confirmations";
            PreparedStatement refreshPst = conn.prepareStatement(refreshQuery);
            ResultSet refreshRs = refreshPst.executeQuery();

            DefaultTableModel model = (DefaultTableModel) confirmtable.getModel();
            model.setRowCount(0);

            while (refreshRs.next()) {
                int tempID = refreshRs.getInt("confirmid");
                String firstName = refreshRs.getString("firstname");
                String lastName = refreshRs.getString("lastname");
                String vehicleType = refreshRs.getString("vehicletype");

                model.addRow(new Object[]{tempID, firstName, lastName, vehicleType});
            }

            deleteConfirmationPst.close();
            deleteImagePst.close();
            refreshPst.close();
            conn.close();

        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error occurred while rejecting confirmation.");
        }
    }
    }//GEN-LAST:event_rejectbuttonActionPerformed

    private void acceptbuttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_acceptbuttonActionPerformed
int selectedRow = confirmtable.getSelectedRow();
    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(this, "Please select a row to accept.");
        return;
    }

    int option = JOptionPane.showConfirmDialog(this, "Are you sure you want to accept this confirmation?", "Confirmation", JOptionPane.YES_NO_OPTION);
    if (option != JOptionPane.YES_OPTION) {
        return;
    }

    Connection conn = null;
    PreparedStatement updateConfirmationPst = null;
    PreparedStatement selectImagePst = null;
    PreparedStatement updateImagesPst = null;
    PreparedStatement insertUserPst = null;
    PreparedStatement insertRiderPst = null;
    PreparedStatement deleteConfirmationPst = null;
    PreparedStatement deleteImagePst = null;
    try {
        conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/logistics", "root", "");

        selectedRow = confirmtable.getSelectedRow();
        int confirmID = (int) confirmtable.getValueAt(selectedRow, 0);

        String selectImageQuery = "SELECT profilephoto, nbi, orcr, drivinglicense, backphoto FROM images WHERE imageid = ?";
        selectImagePst = conn.prepareStatement(selectImageQuery);
        selectImagePst.setInt(1, confirmID);
        ResultSet imageRs = selectImagePst.executeQuery();
        byte[] profilephoto = null;
        byte[] nbi = null;
        byte[] orcr = null;
        byte[] drivinglicense = null;
        byte[] backphoto = null;
        if (imageRs.next()) {
            profilephoto = imageRs.getBytes("profilephoto");
            nbi = imageRs.getBytes("nbi");
            orcr = imageRs.getBytes("orcr");
            drivinglicense = imageRs.getBytes("drivinglicense");
            backphoto = imageRs.getBytes("backphoto");
        }

        String updateImagesQuery = "UPDATE confirmations SET profilephoto = ?, nbi = ?, orcr = ?, drivinglicense = ?, backphoto = ?, status = 'approved' WHERE confirmid = ?";
        updateImagesPst = conn.prepareStatement(updateImagesQuery);
        updateImagesPst.setBytes(1, profilephoto);
        updateImagesPst.setBytes(2, nbi);
        updateImagesPst.setBytes(3, orcr);
        updateImagesPst.setBytes(4, drivinglicense);
        updateImagesPst.setBytes(5, backphoto);
        updateImagesPst.setInt(6, confirmID);
        updateImagesPst.executeUpdate();

        String insertUserQuery = "INSERT INTO users (category, username, password, firstname, lastname, number, birthday, sex, address, municipality, province, status) SELECT category, username, password, firstname, lastname, number, birthday, sex, address, municipality, province, status FROM confirmations WHERE confirmid = ?";
        insertUserPst = conn.prepareStatement(insertUserQuery, Statement.RETURN_GENERATED_KEYS);
        insertUserPst.setInt(1, confirmID);
        insertUserPst.executeUpdate();

        ResultSet generatedKeys = insertUserPst.getGeneratedKeys();
        int newUserID = -1;
        if (generatedKeys.next()) {
            newUserID = generatedKeys.getInt(1);
        }

        String insertRiderQuery = "INSERT INTO riders (id, category, username, password, firstname, lastname, number, birthday, sex, address, municipality, province, vehicletype, licensenumber, platenumber, profilephoto, nbi, orcr, drivinglicense, backphoto, status) SELECT ?, category, username, password, firstname, lastname, number, birthday, sex, address, municipality, province, vehicletype, licensenumber, platenumber, ?, ?, ?, ?, ?, status FROM confirmations WHERE confirmid = ?";
        insertRiderPst = conn.prepareStatement(insertRiderQuery);
        insertRiderPst.setInt(1, newUserID);
        insertRiderPst.setBytes(2, profilephoto);
        insertRiderPst.setBytes(3, nbi);
        insertRiderPst.setBytes(4, orcr);
        insertRiderPst.setBytes(5, drivinglicense);
        insertRiderPst.setBytes(6, backphoto);
        insertRiderPst.setInt(7, confirmID);
        insertRiderPst.executeUpdate();

        String deleteConfirmationQuery = "DELETE FROM confirmations WHERE confirmid = ?";
        deleteConfirmationPst = conn.prepareStatement(deleteConfirmationQuery);
        deleteConfirmationPst.setInt(1, confirmID);
        deleteConfirmationPst.executeUpdate();

        String deleteImageQuery = "DELETE FROM images WHERE imageid = ?";
        deleteImagePst = conn.prepareStatement(deleteImageQuery);
        deleteImagePst.setInt(1, confirmID);
        deleteImagePst.executeUpdate();
        
        DefaultTableModel model = (DefaultTableModel) confirmtable.getModel();
        model.removeRow(selectedRow);
        refreshAllTable();
        JOptionPane.showMessageDialog(this, "Confirmation accepted successfully.");
    } catch (SQLException ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(this, "An error occurred while processing the request.");
    } finally {
        try {
            if (updateConfirmationPst != null) updateConfirmationPst.close();
            if (selectImagePst != null) selectImagePst.close();
            if (updateImagesPst != null) updateImagesPst.close();
            if (insertUserPst != null) insertUserPst.close();
            if (insertRiderPst != null) insertRiderPst.close();
            if (deleteConfirmationPst != null) deleteConfirmationPst.close();
            if (deleteImagePst != null) deleteImagePst.close();
            if (conn != null) conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    }//GEN-LAST:event_acceptbuttonActionPerformed

    private void searchbutton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_searchbutton2ActionPerformed
    String thesearch = searchfield2.getText().trim();
   
    if (thesearch.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Please enter a search query.");
        return;
    }
    try {
        Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/logistics", "root", "");
        String query = "SELECT * FROM clients WHERE id = ? OR firstname = ? OR lastname = ?";
        PreparedStatement pst = conn.prepareStatement(query);
        pst.setString(1, thesearch);
        pst.setString(2, thesearch);
        pst.setString(3, thesearch);
        
        ResultSet rs = pst.executeQuery();
        
        DefaultTableModel model = (DefaultTableModel) clienttable.getModel();
        model.setRowCount(0); 
        
        while (rs.next()) {
            int userID = rs.getInt("id");
            String category = rs.getString("firstname");
            String firstName = rs.getString("lastname");
            String phoneNumber = rs.getString("number");
            
            model.addRow(new Object[]{userID, category, firstName, phoneNumber});
        }
        
        pst.close();
        conn.close();
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        for (int i = 0; i < clienttable.getColumnCount(); i++) {
            clienttable.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }
        
    } catch (SQLException e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Error occurred while performing the search.");
    }
    }//GEN-LAST:event_searchbutton2ActionPerformed

    private void clearbutton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clearbutton2ActionPerformed
       searchfield2.setText("");
    try {
        Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/logistics", "root", "");

        String query = "SELECT * FROM clients";
        PreparedStatement pst = conn.prepareStatement(query);
        ResultSet rs = pst.executeQuery();
        
        DefaultTableModel model = (DefaultTableModel) clienttable.getModel();
        model.setRowCount(0);
        
        while (rs.next()) {
            int confirmID = rs.getInt("id");
            String firstName = rs.getString("firstname");
            String lastName = rs.getString("lastname");
            String phoneNumber = rs.getString("number");

            model.addRow(new Object[]{confirmID, firstName, lastName, phoneNumber});
        }

        pst.close();
        conn.close();
        
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        for (int i = 0; i < clienttable.getColumnCount(); i++) {
            clienttable.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }

    } catch (SQLException e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Error occurred while fetching confirmation data.");
    }
    }//GEN-LAST:event_clearbutton2ActionPerformed

    private void viewbutton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_viewbutton2ActionPerformed
        int selectedRow = clienttable.getSelectedRow();
    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(this, "Please select a row to view.");
        return;
    }
        try {
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/logistics", "root", "");
            String query = "SELECT * FROM clients WHERE id = ?";
            PreparedStatement pst = conn.prepareStatement(query);
            
            int userID = (int) clienttable.getValueAt(selectedRow, 0);
            pst.setInt(1, userID);
            
            ResultSet rs = pst.executeQuery();
            
            if (rs.next()) {
                idfield.setText(String.valueOf(rs.getInt("id")));
                firstnamefield.setText(rs.getString("firstname"));
                lastnamefield.setText(rs.getString("lastname"));
                usernamefield.setText(rs.getString("username"));
                passwordfield.setText(rs.getString("password"));
                numberfield.setText(String.valueOf(rs.getLong("number")));
                sexfield.setText(rs.getString("sex"));
                birthdayfield.setText(new SimpleDateFormat("yyyy-MM-dd").format(rs.getDate("birthday")));
                provincefield.setText(rs.getString("province"));
                municipalityfield.setText(rs.getString("municipality"));
                addressfield.setText(rs.getString("address"));
                
                viewpanel.setVisible(true);
                deletebutton1.setEnabled(false);
                viewbutton2.setEnabled(false);
                clienttable.setEnabled(false);
                clearbutton2.setEnabled(false);
                clienttable.getTableHeader().setEnabled(false);
            } else {
                JOptionPane.showMessageDialog(this, "No client found with ID: " + userID);
            }
            
            pst.close();
            conn.close();
            
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error occurred while fetching client data.");
        }
    }//GEN-LAST:event_viewbutton2ActionPerformed

    private void deletebutton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deletebutton1ActionPerformed
       int selectedRow = clienttable.getSelectedRow();
    
    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(this, "Please select a row to delete.");
        return;
    }
    
    int option = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this record?", "Confirmation", JOptionPane.YES_NO_OPTION);
    
    if (option == JOptionPane.YES_OPTION) {
        int userID = (int) clienttable.getValueAt(selectedRow, 0);
        
        try {
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/logistics", "root", "");

            String deleteQuery = "DELETE FROM clients WHERE id = ?";
            PreparedStatement deletePst = conn.prepareStatement(deleteQuery);
            deletePst.setInt(1, userID);
            deletePst.executeUpdate();

            DefaultTableModel model = (DefaultTableModel) clienttable.getModel();
            model.removeRow(selectedRow);

            deletePst.close();
            conn.close();
            refreshAllTable();
            JOptionPane.showMessageDialog(this, "Account deleted successfully.");

        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error occurred while deleting the record.");
        }
    }
    }//GEN-LAST:event_deletebutton1ActionPerformed

    private void X3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_X3ActionPerformed
        viewpanelifrider.setVisible(false);
        deletebutton.setEnabled(true);
        viewbutton.setEnabled(true);
        alltable.setEnabled(true);
        clearbutton.setEnabled(true);
        alltable.getTableHeader().setEnabled(true);
        deletebutton2.setEnabled(true);
        viewbutton3.setEnabled(true); 
        clearbutton3.setEnabled(true);
    }//GEN-LAST:event_X3ActionPerformed

    private void viewdrivinglicense1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_viewdrivinglicense1ActionPerformed
         int imageId = Integer.parseInt(rideridfield.getText());
    displayImage(imageId, "drivinglicense", "riders", "riderid","Driving License ID Image");
    }//GEN-LAST:event_viewdrivinglicense1ActionPerformed

    private void viewbackphoto1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_viewbackphoto1ActionPerformed
         int imageId = Integer.parseInt(rideridfield.getText());
    displayImage(imageId, "backphoto", "riders","riderid", "Vehicle Back Photo Image");
    }//GEN-LAST:event_viewbackphoto1ActionPerformed

    private void viewnbi1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_viewnbi1ActionPerformed
        int imageId = Integer.parseInt(rideridfield.getText());
    displayImage(imageId, "nbi", "riders","riderid", "NBI/Brgy/Police Clearance Image");
    }//GEN-LAST:event_viewnbi1ActionPerformed

    private void vieworcr1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_vieworcr1ActionPerformed
      int imageId = Integer.parseInt(rideridfield.getText());
    displayImage(imageId, "orcr", "riders", "riderid", "OR & CR Image");
    }//GEN-LAST:event_vieworcr1ActionPerformed

    private void searchbutton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_searchbutton3ActionPerformed
        String thesearch = searchfield3.getText().trim();
   
    if (thesearch.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Please enter a search query.");
        return;
    }
    try {
        Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/logistics", "root", "");
        String query = "SELECT * FROM riders WHERE id = ? OR firstname = ? OR lastname = ?";
        PreparedStatement pst = conn.prepareStatement(query);
        pst.setString(1, thesearch);
        pst.setString(2, thesearch);
        pst.setString(3, thesearch);
        
        ResultSet rs = pst.executeQuery();
        
        DefaultTableModel model = (DefaultTableModel) ridertable.getModel();
        model.setRowCount(0); 
        
        while (rs.next()) {
            int userID = rs.getInt("id");
            String firstName = rs.getString("firstname");
            String lastName = rs.getString("lastname");
            String vehicleType = rs.getString("vehicletype");
            
            model.addRow(new Object[]{userID, firstName, lastName, vehicleType});
        }
        
        pst.close();
        conn.close();
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        for (int i = 0; i < ridertable.getColumnCount(); i++) {
            ridertable.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }
        
    } catch (SQLException e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Error occurred while performing the search.");
    }
    }//GEN-LAST:event_searchbutton3ActionPerformed

    private void clearbutton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clearbutton3ActionPerformed
       searchfield3.setText("");
    try {
        Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/logistics", "root", "");

        String query = "SELECT * FROM riders";
        PreparedStatement pst = conn.prepareStatement(query);
        ResultSet rs = pst.executeQuery();
        
        DefaultTableModel model = (DefaultTableModel) ridertable.getModel();
        model.setRowCount(0);
        
        while (rs.next()) {
            int confirmID = rs.getInt("id");
            String firstName = rs.getString("firstname");
            String lastName = rs.getString("lastname");
            String vehicleType = rs.getString("vehicletype");

            model.addRow(new Object[]{confirmID, firstName, lastName, vehicleType});
        }

        pst.close();
        conn.close();
        
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        for (int i = 0; i < ridertable.getColumnCount(); i++) {
            ridertable.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }

    } catch (SQLException e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Error occurred while fetching confirmation data.");
    }

    }//GEN-LAST:event_clearbutton3ActionPerformed

    private void viewbutton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_viewbutton3ActionPerformed
      int selectedRow = ridertable.getSelectedRow();
    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(this, "Please select a row to view.");
        return;
    }
        try {
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/logistics", "root", "");
            String query = "SELECT * FROM riders WHERE id = ?";
            PreparedStatement pst = conn.prepareStatement(query);
            
            int userID = (int) ridertable.getValueAt(selectedRow, 0);
            pst.setInt(1, userID);
            
            ResultSet rs = pst.executeQuery();
            
            if (rs.next()) {
                idfield2.setText(String.valueOf(rs.getInt("id")));
                rideridfield.setText(rs.getString("riderid"));
                firstnamefield3.setText(rs.getString("firstname"));
                lastnamefield3.setText(rs.getString("lastname"));
                usernamefield3.setText(rs.getString("username"));
                passwordfield3.setText(rs.getString("password"));
                numberfield3.setText(String.valueOf(rs.getLong("number")));
                sexfield3.setText(rs.getString("sex"));
                birthdayfield3.setText(new SimpleDateFormat("yyyy-MM-dd").format(rs.getDate("birthday")));
                provincefield3.setText(rs.getString("province"));
                municipalityfield3.setText(rs.getString("municipality"));
                addressfield3.setText(rs.getString("address"));
                vehicletypefield1.setText(rs.getString("vehicletype"));
                platenumberfield1.setText(rs.getString("platenumber"));
                licensefield1.setText(rs.getString("licensenumber"));
                
byte[] profilePhoto = rs.getBytes("profilephoto");
ImageIcon profileIcon = resizeImage(profilePhoto, profilephoto1.getWidth(), profilephoto1.getHeight());
profilephoto1.setIcon(profileIcon);

byte[] nbiPhoto = rs.getBytes("nbi");
ImageIcon nbiIcon = resizeImage(nbiPhoto, nbi1.getWidth(), nbi1.getHeight());
nbi1.setIcon(nbiIcon);

byte[] orcrPhoto = rs.getBytes("orcr");
ImageIcon orcrIcon = resizeImage(orcrPhoto, orcr1.getWidth(), orcr1.getHeight());
orcr1.setIcon(orcrIcon);

byte[] drivingLicensePhoto = rs.getBytes("drivinglicense");
ImageIcon drivingLicenseIcon = resizeImage(drivingLicensePhoto, drivinglicense1.getWidth(), drivinglicense1.getHeight());
drivinglicense1.setIcon(drivingLicenseIcon);

byte[] backPhoto = rs.getBytes("backphoto");
ImageIcon backIcon = resizeImage(backPhoto, backphoto1.getWidth(), backphoto1.getHeight());
backphoto1.setIcon(backIcon);
                
                viewpanelifrider.setVisible(true);
                deletebutton2.setEnabled(false);
                viewbutton3.setEnabled(false);
                ridertable.setEnabled(false);
                clearbutton3.setEnabled(false);
                ridertable.getTableHeader().setEnabled(false);
            } else {
                JOptionPane.showMessageDialog(this, "No rider found with ID: " + userID);
            }
            pst.close();
            conn.close();
            
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error occurred while fetching rider data.");
        }
    }//GEN-LAST:event_viewbutton3ActionPerformed

    private void deletebutton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deletebutton2ActionPerformed
         int selectedRow = ridertable.getSelectedRow();
    
    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(this, "Please select a row to delete.");
        return;
    }
    
    int option = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this record?", "Confirmation", JOptionPane.YES_NO_OPTION);
    
    if (option == JOptionPane.YES_OPTION) {
        int userID = (int) ridertable.getValueAt(selectedRow, 0);
        
        try {
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/logistics", "root", "");

            String deleteQuery = "DELETE FROM riders WHERE id = ?";
            PreparedStatement deletePst = conn.prepareStatement(deleteQuery);
            deletePst.setInt(1, userID);
            deletePst.executeUpdate();

            DefaultTableModel model = (DefaultTableModel) ridertable.getModel();
            model.removeRow(selectedRow);

            deletePst.close();
            conn.close();
            
            refreshAllTable();
            JOptionPane.showMessageDialog(this, "Account deleted successfully.");
            
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error occurred while deleting the record.");
        }
    }
    }//GEN-LAST:event_deletebutton2ActionPerformed

    private void searchfield3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_searchfield3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_searchfield3ActionPerformed

    private void backbuttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_backbuttonActionPerformed
        loginform loginform = new loginform();
        loginform.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_backbuttonActionPerformed
private void displayImage(int imageId, String columnName, String tableName, String columnNameOfID, String title) {
    try {
        Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/logistics", "root", "");
        String query = "SELECT " + columnName + " FROM " + tableName + " WHERE " + columnNameOfID + " = ?";
        PreparedStatement pst = conn.prepareStatement(query);
        pst.setInt(1, imageId);
        
        ResultSet rs = pst.executeQuery();
        if (rs.next()) {
            byte[] imageData = rs.getBytes(columnName);
            if (imageData != null) {
                ImageIcon icon = new ImageIcon(imageData);
                
                int originalWidth = icon.getIconWidth();
                int originalHeight = icon.getIconHeight();
                
                int dialogWidth = 520;
                int scaledWidth = dialogWidth;
                int scaledHeight = (originalHeight * dialogWidth) / originalWidth;
                
                Image scaledImage = icon.getImage().getScaledInstance(scaledWidth, scaledHeight, Image.SCALE_SMOOTH);
                ImageIcon scaledIcon = new ImageIcon(scaledImage);
                
                JLabel label = new JLabel(scaledIcon);
                
                JScrollPane scrollPane = new JScrollPane(label);
                scrollPane.setPreferredSize(new Dimension(dialogWidth, scaledHeight));
                
                JDialog dialog = new JDialog(this, title, Dialog.ModalityType.APPLICATION_MODAL);
                dialog.getContentPane().add(scrollPane);
                dialog.setSize(dialogWidth, 520); 
                dialog.setLocationRelativeTo(this);
                dialog.setVisible(true);
            } else {
                JOptionPane.showMessageDialog(this, "Image data is null.");
            }
        } else {
            JOptionPane.showMessageDialog(this, "Image not found for ID: " + imageId);
        }
        
        pst.close();
        conn.close();
    } catch (SQLException e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Error occurred while fetching the image: " + e.getMessage());
    }
}

private void refreshAllTable() {
    DefaultTableModel allTableModel = (DefaultTableModel) alltable.getModel();
    allTableModel.setRowCount(0); // Clear existing data

    Connection conn = null;
    Statement stmt = null;
    ResultSet rs = null;
    try {
        conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/logistics", "root", "");
        String query = "SELECT * FROM users";
        stmt = conn.createStatement();
        rs = stmt.executeQuery(query);

        while (rs.next()) {
            int id = rs.getInt("id");
            String category = rs.getString("category");
            String username = rs.getString("username");
            String password = rs.getString("password");
            String firstname = rs.getString("firstname");
            String lastname = rs.getString("lastname");
            String number = rs.getString("number");
            Date birthday = rs.getDate("birthday");
            String sex = rs.getString("sex");
            String address = rs.getString("address");
            String municipality = rs.getString("municipality");
            String province = rs.getString("province");
            String status = rs.getString("status");

            allTableModel.addRow(new Object[]{id, category, username, password, firstname, lastname, number, birthday, sex, address, municipality, province, status});
        }
    } catch (SQLException ex) {
        ex.printStackTrace();
    } finally {
        try {
            if (rs != null) rs.close();
            if (stmt != null) stmt.close();
            if (conn != null) conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }}}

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
            java.util.logging.Logger.getLogger(adminpage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(adminpage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(adminpage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(adminpage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new adminpage().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton X;
    private javax.swing.JButton X1;
    private javax.swing.JButton X3;
    private javax.swing.JButton acceptbutton;
    private javax.swing.JTextArea addressfield;
    private javax.swing.JTextArea addressfield1;
    private javax.swing.JTextArea addressfield3;
    private javax.swing.JLabel all;
    private javax.swing.JLabel allhighlight;
    private javax.swing.JLabel allicon;
    private javax.swing.JPanel allpanel;
    private javax.swing.JTable alltable;
    private javax.swing.JScrollPane alltablescrollpane;
    private javax.swing.JButton backbutton;
    private javax.swing.JLabel backphoto;
    private javax.swing.JLabel backphoto1;
    private javax.swing.JTextField birthdayfield;
    private javax.swing.JTextField birthdayfield1;
    private javax.swing.JTextField birthdayfield3;
    private javax.swing.JButton clearbutton;
    private javax.swing.JButton clearbutton1;
    private javax.swing.JButton clearbutton2;
    private javax.swing.JButton clearbutton3;
    private javax.swing.JLabel clienthighlight;
    private javax.swing.JLabel clienticon;
    private javax.swing.JPanel clientpanel;
    private javax.swing.JLabel clients;
    private javax.swing.JTable clienttable;
    private javax.swing.JScrollPane clienttablescrollpane;
    private javax.swing.JScrollPane clienttablescrollpane1;
    private javax.swing.JLabel confirm;
    private javax.swing.JLabel confirmhighlight;
    private javax.swing.JLabel confirmicon;
    private javax.swing.JPanel confirmpanel;
    private javax.swing.JScrollPane confirmscrollpane;
    private javax.swing.JTable confirmtable;
    private javax.swing.JButton deletebutton;
    private javax.swing.JButton deletebutton1;
    private javax.swing.JButton deletebutton2;
    private javax.swing.JLabel drivinglicense;
    private javax.swing.JLabel drivinglicense1;
    private javax.swing.JTextField firstnamefield;
    private javax.swing.JTextField firstnamefield1;
    private javax.swing.JTextField firstnamefield3;
    private javax.swing.JTextField idfield;
    private javax.swing.JTextField idfield1;
    private javax.swing.JTextField idfield2;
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
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel29;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel30;
    private javax.swing.JLabel jLabel31;
    private javax.swing.JLabel jLabel32;
    private javax.swing.JLabel jLabel33;
    private javax.swing.JLabel jLabel34;
    private javax.swing.JLabel jLabel35;
    private javax.swing.JLabel jLabel36;
    private javax.swing.JLabel jLabel37;
    private javax.swing.JLabel jLabel38;
    private javax.swing.JLabel jLabel39;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel40;
    private javax.swing.JLabel jLabel41;
    private javax.swing.JLabel jLabel42;
    private javax.swing.JLabel jLabel43;
    private javax.swing.JLabel jLabel44;
    private javax.swing.JLabel jLabel45;
    private javax.swing.JLabel jLabel46;
    private javax.swing.JLabel jLabel47;
    private javax.swing.JLabel jLabel48;
    private javax.swing.JLabel jLabel49;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel50;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel67;
    private javax.swing.JLabel jLabel68;
    private javax.swing.JLabel jLabel69;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel70;
    private javax.swing.JLabel jLabel71;
    private javax.swing.JLabel jLabel72;
    private javax.swing.JLabel jLabel73;
    private javax.swing.JLabel jLabel74;
    private javax.swing.JLabel jLabel75;
    private javax.swing.JLabel jLabel76;
    private javax.swing.JLabel jLabel77;
    private javax.swing.JLabel jLabel78;
    private javax.swing.JLabel jLabel79;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel80;
    private javax.swing.JLabel jLabel81;
    private javax.swing.JLabel jLabel82;
    private javax.swing.JLabel jLabel83;
    private javax.swing.JLabel jLabel84;
    private javax.swing.JLabel jLabel85;
    private javax.swing.JLabel jLabel86;
    private javax.swing.JLabel jLabel87;
    private javax.swing.JLabel jLabel88;
    private javax.swing.JLabel jLabel89;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JLabel jLabel90;
    private javax.swing.JLabel jLabel91;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane7;
    private javax.swing.JScrollPane jScrollPane8;
    private javax.swing.JTextField lastnamefield;
    private javax.swing.JTextField lastnamefield1;
    private javax.swing.JTextField lastnamefield3;
    private javax.swing.JTextField licensefield;
    private javax.swing.JTextField licensefield1;
    private javax.swing.JTextField municipalityfield;
    private javax.swing.JTextField municipalityfield1;
    private javax.swing.JTextField municipalityfield3;
    private javax.swing.JLabel nbi;
    private javax.swing.JLabel nbi1;
    private javax.swing.JTextField numberfield;
    private javax.swing.JTextField numberfield1;
    private javax.swing.JTextField numberfield3;
    private javax.swing.JLabel orcr;
    private javax.swing.JLabel orcr1;
    private javax.swing.JTextField passwordfield;
    private javax.swing.JTextField passwordfield1;
    private javax.swing.JTextField passwordfield3;
    private javax.swing.JTextField platenumberfield;
    private javax.swing.JTextField platenumberfield1;
    private javax.swing.JLabel profilephoto;
    private javax.swing.JLabel profilephoto1;
    private javax.swing.JTextField provincefield;
    private javax.swing.JTextField provincefield1;
    private javax.swing.JTextField provincefield3;
    private javax.swing.JButton rejectbutton;
    private javax.swing.JLabel riderhighlight;
    private javax.swing.JLabel ridericon;
    private javax.swing.JLabel rideridfield;
    private javax.swing.JPanel riderpanel;
    private javax.swing.JLabel riders;
    private javax.swing.JTable ridertable;
    private javax.swing.JButton searchbutton;
    private javax.swing.JButton searchbutton1;
    private javax.swing.JButton searchbutton2;
    private javax.swing.JButton searchbutton3;
    private javax.swing.JTextField searchfield;
    private javax.swing.JTextField searchfield1;
    private javax.swing.JTextField searchfield2;
    private javax.swing.JTextField searchfield3;
    private javax.swing.JTextField sexfield;
    private javax.swing.JTextField sexfield1;
    private javax.swing.JTextField sexfield3;
    private javax.swing.JTextField usernamefield;
    private javax.swing.JTextField usernamefield1;
    private javax.swing.JTextField usernamefield3;
    private javax.swing.JTextField vehicletypefield;
    private javax.swing.JTextField vehicletypefield1;
    private javax.swing.JButton viewbackphoto;
    private javax.swing.JButton viewbackphoto1;
    private javax.swing.JButton viewbutton;
    private javax.swing.JButton viewbutton1;
    private javax.swing.JButton viewbutton2;
    private javax.swing.JButton viewbutton3;
    private javax.swing.JButton viewdrivinglicense;
    private javax.swing.JButton viewdrivinglicense1;
    private javax.swing.JButton viewnbi;
    private javax.swing.JButton viewnbi1;
    private javax.swing.JButton vieworcr;
    private javax.swing.JButton vieworcr1;
    private javax.swing.JPanel viewpanel;
    private javax.swing.JPanel viewpanelconfirm;
    private javax.swing.JPanel viewpanelifrider;
    private javax.swing.JPanel viewpanelinside;
    private javax.swing.JPanel viewpanelinside1;
    private javax.swing.JPanel viewpanelinside3;
    // End of variables declaration//GEN-END:variables
}
