/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package Java_CrudOpr;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import java.text.DateFormat;
import java.text.MessageFormat;
import java.text.SimpleDateFormat;
import java.util.Vector;

/**
 *
 * @author Dell
 */
public class Java_CrudOpr extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Java_CrudOpr.class.getName());

    private static final String username = "root";
    private static final String password = "";
    private static final String dataconn = "jdbc:mysql://localhost:3306/studentdb";

    Connection sqlConn = null;
    PreparedStatement pst = null;
    ResultSet rs = null;
    int q, id, i, deleteItem;

    public Java_CrudOpr() {
        initComponents();
    }

//--------------------Function---------------------------------
    public void updateDB() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            sqlConn = DriverManager.getConnection(dataconn, username, password);
            pst = sqlConn.prepareStatement("SELECT * FROM connector");
            rs = pst.executeQuery();

            DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
            model.setRowCount(0);

            while (rs.next()) {
                Vector row = new Vector();

                row.add(rs.getInt("id"));
                row.add(rs.getString("studentid"));
                row.add(rs.getString("firstname"));
                row.add(rs.getString("surname"));
                row.add(rs.getString("address"));
                row.add(rs.getString("postcode"));
                row.add(rs.getString("telephone"));

                model.addRow(row);
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, ex);
        }
    }

//-----------------End Function----------------------------------//
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jTextStudentid = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jTextFirstname = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jTextSurname = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        jTextAddress = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        jTextPostcode = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        jTextTelephone = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jPanel3 = new javax.swing.JPanel();
        jbtnUpdate = new javax.swing.JButton();
        jbtnAddNew = new javax.swing.JButton();
        jbtnReset = new javax.swing.JButton();
        jbtnPrint = new javax.swing.JButton();
        jbtnExit = new javax.swing.JButton();
        jbtnDelete = new javax.swing.JButton();
        jPanel4 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(95, 158, 160), 8));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(95, 158, 160), 8));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel2.setText("Student ID");
        jPanel2.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, -1, -1));

        jTextStudentid.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jTextStudentid.addActionListener(this::jTextStudentidActionPerformed);
        jPanel2.add(jTextStudentid, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 20, 540, -1));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel3.setText("Firstname");
        jPanel2.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 70, -1, -1));

        jTextFirstname.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jTextFirstname.addActionListener(this::jTextFirstnameActionPerformed);
        jPanel2.add(jTextFirstname, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 70, 540, -1));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel4.setText("Surname");
        jPanel2.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 120, -1, -1));

        jTextSurname.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jTextSurname.addActionListener(this::jTextSurnameActionPerformed);
        jPanel2.add(jTextSurname, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 120, 540, -1));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel5.setText("Address");
        jPanel2.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 170, -1, -1));

        jTextAddress.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jTextAddress.addActionListener(this::jTextAddressActionPerformed);
        jPanel2.add(jTextAddress, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 170, 540, -1));

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel6.setText("Post Code");
        jPanel2.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 220, -1, -1));

        jTextPostcode.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jTextPostcode.addActionListener(this::jTextPostcodeActionPerformed);
        jPanel2.add(jTextPostcode, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 220, 540, -1));

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel7.setText("Telephone");
        jPanel2.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 270, -1, -1));

        jTextTelephone.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jTextTelephone.addActionListener(this::jTextTelephoneActionPerformed);
        jPanel2.add(jTextTelephone, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 270, 540, -1));

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Student ID", "Firstname", "Surname", "Address", "Post Code", "Telephone"
            }
        ));
        jTable1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable1MouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(jTable1);

        jPanel2.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 320, 690, 190));

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 130, 730, 530));

        jPanel3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(95, 158, 160), 8));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jbtnUpdate.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jbtnUpdate.setText("Update");
        jbtnUpdate.addActionListener(this::jbtnUpdateActionPerformed);
        jPanel3.add(jbtnUpdate, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 80, 190, -1));

        jbtnAddNew.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jbtnAddNew.setText("ADD New");
        jbtnAddNew.addActionListener(this::jbtnAddNewActionPerformed);
        jPanel3.add(jbtnAddNew, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 30, 190, -1));

        jbtnReset.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jbtnReset.setText("Reset");
        jbtnReset.addActionListener(this::jbtnResetActionPerformed);
        jPanel3.add(jbtnReset, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 180, 190, -1));

        jbtnPrint.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jbtnPrint.setText("Print");
        jbtnPrint.addActionListener(this::jbtnPrintActionPerformed);
        jPanel3.add(jbtnPrint, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 130, 190, -1));

        jbtnExit.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jbtnExit.setText("Exit");
        jbtnExit.addActionListener(this::jbtnExitActionPerformed);
        jPanel3.add(jbtnExit, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 280, 190, -1));

        jbtnDelete.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jbtnDelete.setText("Delete");
        jbtnDelete.addActionListener(this::jbtnDeleteActionPerformed);
        jPanel3.add(jbtnDelete, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 230, 190, -1));

        jPanel1.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(750, 130, 230, 530));

        jPanel4.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED));
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 60)); // NOI18N
        jLabel1.setText("CRUD Operations");
        jPanel4.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 10, 560, -1));

        jPanel1.add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 970, 110));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 990, 670));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jTextStudentidActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextStudentidActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextStudentidActionPerformed

    private void jTextFirstnameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextFirstnameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextFirstnameActionPerformed

    private void jTextSurnameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextSurnameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextSurnameActionPerformed

    private void jTextAddressActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextAddressActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextAddressActionPerformed

    private void jTextPostcodeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextPostcodeActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextPostcodeActionPerformed

    private void jTextTelephoneActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextTelephoneActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextTelephoneActionPerformed
    private JFrame frame;
    private void jbtnExitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtnExitActionPerformed
        frame = new JFrame("Exit");
        if (JOptionPane.showConfirmDialog(frame, "Confirm if you want to exit", "MySQL Connector",
                JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            System.exit(0);

        }
    }//GEN-LAST:event_jbtnExitActionPerformed

    private void jbtnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtnDeleteActionPerformed
        DefaultTableModel RecordTable = (DefaultTableModel) jTable1.getModel();
        int SelectedRows = jTable1.getSelectedRow();

        try {
            id = Integer.parseInt(RecordTable.getValueAt(SelectedRows, 0).toString());
            deleteItem = JOptionPane.showConfirmDialog(null, "Confirm if you want to delete item",
                    "Warning", JOptionPane.YES_NO_OPTION);
            if (deleteItem == JOptionPane.YES_OPTION) {
                Class.forName("com.mysql.cj.jdbc.Driver");
                sqlConn = DriverManager.getConnection(dataconn, username, password);
                pst = sqlConn.prepareStatement("delete from connector where id = ?");

                pst.setInt(1, id);
                pst.executeUpdate();
                JOptionPane.showMessageDialog(this, "Record Deleted");
                updateDB();

                jTextStudentid.setText("");
                jTextStudentid.requestFocus();
                jTextFirstname.setText("");
                jTextSurname.setText("");
                jTextAddress.setText("");

            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(Java_CrudOpr.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);

        } catch (SQLException ex) {
            System.err.println(ex);

        }

    }//GEN-LAST:event_jbtnDeleteActionPerformed

    private void jbtnResetActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtnResetActionPerformed
        jTextStudentid.setText("");
        jTextFirstname.setText("");
        jTextSurname.setText("");
        jTextAddress.setText("");
        jTextPostcode.setText("");
        jTextTelephone.setText("");

    }//GEN-LAST:event_jbtnResetActionPerformed

    private void jbtnAddNewActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtnAddNewActionPerformed
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            sqlConn = DriverManager.getConnection(dataconn, username, password);
            pst = sqlConn.prepareStatement("insert into connector(StudentID,Firstname,Surname, Address,Postcode, Telephone) value(?,?,?,?,?,?)");

            pst.setString(1, jTextStudentid.getText());
            pst.setString(2, jTextFirstname.getText());
            pst.setString(3, jTextSurname.getText());
            pst.setString(4, jTextAddress.getText());
            pst.setString(5, jTextPostcode.getText());
            pst.setString(6, jTextTelephone.getText());

            pst.executeUpdate();
            JOptionPane.showMessageDialog(this, "Record Added");
            updateDB();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }//GEN-LAST:event_jbtnAddNewActionPerformed

    private void jTable1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable1MouseClicked

        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
        int SelectedRows = jTable1.getSelectedRow();
        jTextStudentid.setText(model.getValueAt(SelectedRows, 1).toString());
        jTextFirstname.setText(model.getValueAt(SelectedRows, 2).toString());
        jTextSurname.setText(model.getValueAt(SelectedRows, 3).toString());
        jTextAddress.setText(model.getValueAt(SelectedRows, 4).toString());
        jTextPostcode.setText(model.getValueAt(SelectedRows, 5).toString());
        jTextTelephone.setText(model.getValueAt(SelectedRows, 6).toString());

    }//GEN-LAST:event_jTable1MouseClicked

    private void jbtnPrintActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtnPrintActionPerformed
        MessageFormat header = new MessageFormat("Printing in Progress");
        MessageFormat footer = new MessageFormat("Page {0,number, integer}");

        try {
            jTable1.print(JTable.PrintMode.NORMAL, header, footer);
        } catch (java.awt.print.PrinterException e) {
            System.err.format("No Printer Found..", e.getMessage());
        }

    }//GEN-LAST:event_jbtnPrintActionPerformed

    private void jbtnUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtnUpdateActionPerformed
        DefaultTableModel RecordTable = (DefaultTableModel) jTable1.getModel();
        int SelectedRows = jTable1.getSelectedRow();

        try {
            id = Integer.parseInt(RecordTable.getValueAt(SelectedRows, 0).toString());
            Class.forName("com.mysql.cj.jdbc.Driver");
            sqlConn = DriverManager.getConnection(dataconn, username, password);
            pst = sqlConn.prepareStatement(
                    "UPDATE connector SET StudentID=?, Firstname=?, Surname=?, Address=?, Postcode=?, Telephone=? WHERE id=?"
            );

            pst.setString(1, jTextStudentid.getText());
            pst.setString(2, jTextFirstname.getText());
            pst.setString(3, jTextSurname.getText());
            pst.setString(4, jTextAddress.getText());
            pst.setString(5, jTextPostcode.getText());
            pst.setString(6, jTextTelephone.getText());
            pst.setInt(7, id);

            pst.executeUpdate();
            JOptionPane.showMessageDialog(this, "Record Updated");
            updateDB();
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(Java_CrudOpr.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);

        } catch (SQLException ex) {
            java.util.logging.Logger.getLogger(Java_CrudOpr.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);

        }
    }//GEN-LAST:event_jbtnUpdateActionPerformed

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
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new Java_CrudOpr().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField jTextAddress;
    private javax.swing.JTextField jTextFirstname;
    private javax.swing.JTextField jTextPostcode;
    private javax.swing.JTextField jTextStudentid;
    private javax.swing.JTextField jTextSurname;
    private javax.swing.JTextField jTextTelephone;
    private javax.swing.JButton jbtnAddNew;
    private javax.swing.JButton jbtnDelete;
    private javax.swing.JButton jbtnExit;
    private javax.swing.JButton jbtnPrint;
    private javax.swing.JButton jbtnReset;
    private javax.swing.JButton jbtnUpdate;
    // End of variables declaration//GEN-END:variables
}
