

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
import javax.swing.JOptionPane;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.table.DefaultTableModel;
import java.sql.ResultSet;




public class StudentRegistration extends javax.swing.JFrame {
    
    public void loadTableData() {
    DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
    model.setRowCount(0); // Clear existing rows

    Connection c = Connect.ConnectToDB();
    try {
        PreparedStatement pst = c.prepareStatement("SELECT * FROM student");
        ResultSet rs = pst.executeQuery();

        while (rs.next()) {
            String id = rs.getString("id");
            String name = rs.getString("name");
            String birthday = rs.getString("birth_day");
            String grade = rs.getString("grade");

            model.addRow(new Object[]{id, name, birthday, grade});
        }
    } catch (SQLException ex) {
        Logger.getLogger(StudentRegistration.class.getName()).log(Level.SEVERE, null, ex);
        JOptionPane.showMessageDialog(rootPane, "Error loading data: " + ex.getMessage());
}
}

    
    public StudentRegistration() {
        initComponents();
        loadTableData();
        
        jTable1.addMouseListener(new java.awt.event.MouseAdapter() {
    public void mouseClicked(java.awt.event.MouseEvent evt) {
        int row = jTable1.getSelectedRow();
        txtid.setText(jTable1.getValueAt(row, 0).toString());
        txtname.setText(jTable1.getValueAt(row, 1).toString());
        txtbirthday.setText(jTable1.getValueAt(row, 2).toString());

        // Separate grade (e.g., "6A" -> "6" and "A")
        String fullGrade = jTable1.getValueAt(row, 3).toString();
        if (fullGrade.length() >= 2) {
            GradeCombobox1.setSelectedItem(fullGrade.substring(0, fullGrade.length() - 1));
            GradeCombobox2.setSelectedItem(fullGrade.substring(fullGrade.length() - 1));
        }
    }
});
    }
    
    
public void clear(){
    
        txtbirthday.setText("");
        txtid.setText("");
        txtname.setText("");
        GradeCombobox1.setSelectedIndex(0);
        GradeCombobox2.setSelectedIndex(0);
    }
   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        tbldisplay = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        GradeCombobox2 = new javax.swing.JComboBox<>();
        GradeCombobox1 = new javax.swing.JComboBox<>();
        btnSerach = new javax.swing.JButton();
        jButton6 = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();
        btnUpdate = new javax.swing.JButton();
        btnClear = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        txtbirthday = new javax.swing.JTextField();
        txtid = new javax.swing.JTextField();
        txtname = new javax.swing.JTextField();
        btnsave = new javax.swing.JButton();
        lblbackgroun = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        tbldisplay.setToolTipText("");

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Id", "Name", "BirthDay", "Grade"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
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
        jTable1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable1MouseClicked(evt);
            }
        });
        tbldisplay.setViewportView(jTable1);

        getContentPane().add(tbldisplay, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 500, 640, 260));

        GradeCombobox2.setForeground(new java.awt.Color(51, 51, 51));
        GradeCombobox2.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "A", "B", "C", "D", "E", "F", "G", "H", "I", "J" }));
        getContentPane().add(GradeCombobox2, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 380, -1, -1));

        GradeCombobox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "6", "7", "8", "9", "10", "11", "12", "13" }));
        getContentPane().add(GradeCombobox1, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 380, -1, -1));

        btnSerach.setBackground(new java.awt.Color(204, 0, 0));
        btnSerach.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        btnSerach.setForeground(new java.awt.Color(255, 255, 255));
        btnSerach.setText("Search");
        btnSerach.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSerachActionPerformed(evt);
            }
        });
        getContentPane().add(btnSerach, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 320, 120, 40));

        jButton6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/close icon.png"))); // NOI18N
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton6, new org.netbeans.lib.awtextra.AbsoluteConstraints(1088, 0, 50, -1));

        jButton1.setBackground(new java.awt.Color(204, 4, 1));
        jButton1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setText("Delete");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 200, 120, 40));

        btnUpdate.setBackground(new java.awt.Color(204, 0, 0));
        btnUpdate.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        btnUpdate.setForeground(new java.awt.Color(255, 255, 255));
        btnUpdate.setText("Update");
        btnUpdate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUpdateActionPerformed(evt);
            }
        });
        getContentPane().add(btnUpdate, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 260, 120, 40));

        btnClear.setBackground(new java.awt.Color(204, 0, 0));
        btnClear.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        btnClear.setForeground(new java.awt.Color(255, 255, 255));
        btnClear.setText("Clear");
        btnClear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnClearActionPerformed(evt);
            }
        });
        getContentPane().add(btnClear, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 380, 120, 40));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(242, 242, 242));
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/isue.jpg"))); // NOI18N
        jLabel1.setText("Student Registration");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 40, 530, 60));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel2.setText("Student ID");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 150, 239, 46));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel3.setText("Student Name");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 220, 239, 46));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel5.setText("Grade");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 370, 239, 46));

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel6.setText("Birth Day");
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 300, 239, 46));

        txtbirthday.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        getContentPane().add(txtbirthday, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 300, 310, 40));

        txtid.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        getContentPane().add(txtid, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 150, 310, 40));

        txtname.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        getContentPane().add(txtname, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 220, 310, 40));

        btnsave.setBackground(new java.awt.Color(204, 0, 0));
        btnsave.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        btnsave.setForeground(new java.awt.Color(242, 242, 242));
        btnsave.setText("Save");
        btnsave.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnsaveActionPerformed(evt);
            }
        });
        getContentPane().add(btnsave, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 140, 120, 40));

        lblbackgroun.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/All Page Backgraound.jpg"))); // NOI18N
        getContentPane().add(lblbackgroun, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1140, 770));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
        dispose();

       
    }//GEN-LAST:event_jButton6ActionPerformed

    private void btnsaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnsaveActionPerformed
        PreparedStatement pst;
        Connection c=Connect.ConnectToDB();
        String id = txtid.getText();
        String name = txtname.getText();
        String birth_day = txtbirthday.getText();
        String gradeNumber = (String) GradeCombobox1.getSelectedItem();
        String gradeLetter = (String) GradeCombobox2.getSelectedItem();
    String fullGrade = gradeNumber + gradeLetter; // e.g., "6A", "9B"

        if(txtid.getText().equals("")){
                JOptionPane.showMessageDialog(rootPane, "Please enter Student ID");
                txtid.requestFocus();
        }
        else if(txtname.getText().equals("")){
                JOptionPane.showMessageDialog(rootPane, "Please enter Student Name");
                txtname.requestFocus();
        }
        else if(txtbirthday.getText().equals("")){
                JOptionPane.showMessageDialog(rootPane, "Please enter Birthday");
                txtbirthday.requestFocus();
        }
        
        else{
        try {
          pst = c.prepareStatement("INSERT INTO `library`.`student` (`id`, `name`, `birth_day`, `grade`) VALUES (?, ?, ?, ?)");
            pst.setString(1, id);
            pst.setString(2, name);
            pst.setString(3, birth_day);
            pst.setString(4, fullGrade); // Save combined grade
            pst.executeUpdate();
            JOptionPane.showMessageDialog(rootPane, "Record Saved", "Saved", JOptionPane.INFORMATION_MESSAGE);
            clear();
            
            loadTableData();
        } catch (SQLException ex) {
           if (ex.getMessage().contains("Duplicate")) {
        JOptionPane.showMessageDialog(rootPane, "This Student ID already exists.");
    } else {
        JOptionPane.showMessageDialog(rootPane, "Error: " + ex.getMessage());
    }
        }
        }

    }//GEN-LAST:event_btnsaveActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
   int selectedRow = jTable1.getSelectedRow();

    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(rootPane, "Please select a student to delete.");
        return;
    }

    String studentId = jTable1.getValueAt(selectedRow, 0).toString(); // Assuming ID is in column 0

    int confirm = JOptionPane.showConfirmDialog(rootPane, "Are you sure you want to delete this student?", "Confirm Delete", JOptionPane.YES_NO_OPTION);

    if (confirm == JOptionPane.YES_OPTION) {
        try {
            Connection c = Connect.ConnectToDB();
            PreparedStatement pst = c.prepareStatement("DELETE FROM student WHERE id = ?");
            pst.setString(1, studentId);
            int rowsAffected = pst.executeUpdate();

            if (rowsAffected > 0) {
                JOptionPane.showMessageDialog(rootPane, "Student deleted successfully.");
                loadTableData(); // Refresh the table
            } else {
                JOptionPane.showMessageDialog(rootPane, "Student not found.");
            }
            } catch (SQLException ex) {
            Logger.getLogger(StudentRegistration.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(rootPane, "Error: " + ex.getMessage());
        }
    }

    }//GEN-LAST:event_jButton1ActionPerformed

    private void btnUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateActionPerformed
    
    int selectedRow = jTable1.getSelectedRow();

    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(rootPane, "Please select a student to update.");
        return;
    }

    // Get the ID from the selected row (column 0)
    String selectedId = jTable1.getValueAt(selectedRow, 0).toString();

    // Get new values from input fields
    String newName = txtname.getText();
    String newBirthday = txtbirthday.getText();
    String newGradeNumber = (String) GradeCombobox1.getSelectedItem();
    String newGradeLetter = (String) GradeCombobox2.getSelectedItem();
    String newFullGrade = newGradeNumber + newGradeLetter;

    // Input validations
    if (newName.isEmpty() || newBirthday.isEmpty()) {
        JOptionPane.showMessageDialog(rootPane, "Please fill all the fields.");
        return;
    }

    try {
        Connection c = Connect.ConnectToDB();
        PreparedStatement pst = c.prepareStatement("UPDATE student SET name = ?, birth_day = ?, grade = ? WHERE id = ?");
        pst.setString(1, newName);
        pst.setString(2, newBirthday);
        pst.setString(3, newFullGrade);
        pst.setString(4, selectedId);

        int rowsAffected = pst.executeUpdate();

        if (rowsAffected > 0) {
            JOptionPane.showMessageDialog(rootPane, "Student updated successfully.");
            loadTableData(); // Refresh the table
            clear(); // Clear form fields
        } else {
            JOptionPane.showMessageDialog(rootPane, "Update failed. Student not found.");
        }

    } catch (SQLException ex) {
        Logger.getLogger(StudentRegistration.class.getName()).log(Level.SEVERE, null, ex);
        JOptionPane.showMessageDialog(rootPane, "Error: " + ex.getMessage());
    }


    }//GEN-LAST:event_btnUpdateActionPerformed

    private void btnSerachActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSerachActionPerformed
       String id = txtid.getText().trim();

    if (id.isEmpty()) {
        JOptionPane.showMessageDialog(rootPane, "Please enter a Student ID to search.");
        return;
    }

    DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
    model.setRowCount(0); // Clear the table

    Connection c = Connect.ConnectToDB();
    try {
        PreparedStatement pst = c.prepareStatement("SELECT * FROM student WHERE id = ?");
        pst.setString(1, id);
        ResultSet rs = pst.executeQuery();

        if (rs.next()) {
            String name = rs.getString("name");
            String birthday = rs.getString("birth_day");
            String grade = rs.getString("grade");

            // Add the row to the table model
            model.addRow(new Object[]{id, name, birthday, grade});

            // Fill the form fields
            txtname.setText(name);
            txtbirthday.setText(birthday);

            if (grade.length() >= 2) {
                GradeCombobox1.setSelectedItem(grade.substring(0, grade.length() - 1));
                GradeCombobox2.setSelectedItem(grade.substring(grade.length() - 1));
            }

        } else {
            JOptionPane.showMessageDialog(rootPane, "No student found with the given ID.");
        }

    } catch (SQLException ex) {
        Logger.getLogger(StudentRegistration.class.getName()).log(Level.SEVERE, null, ex);
        JOptionPane.showMessageDialog(rootPane, "Error: " + ex.getMessage());
    }
    }//GEN-LAST:event_btnSerachActionPerformed

    private void btnClearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClearActionPerformed
         clear();            
    loadTableData(); 
    }//GEN-LAST:event_btnClearActionPerformed

    private void jTable1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable1MouseClicked
      
    }//GEN-LAST:event_jTable1MouseClicked

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
       
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new StudentRegistration().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> GradeCombobox1;
    private javax.swing.JComboBox<String> GradeCombobox2;
    private javax.swing.JButton btnClear;
    private javax.swing.JButton btnSerach;
    private javax.swing.JButton btnUpdate;
    private javax.swing.JButton btnsave;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton6;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JTable jTable1;
    private javax.swing.JLabel lblbackgroun;
    private javax.swing.JScrollPane tbldisplay;
    private javax.swing.JTextField txtbirthday;
    private javax.swing.JTextField txtid;
    private javax.swing.JTextField txtname;
    // End of variables declaration//GEN-END:variables
}
