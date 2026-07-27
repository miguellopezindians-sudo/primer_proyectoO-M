
package formularios;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import primer_proyectoo.m.conectar;


public class registrar_empleado extends javax.swing.JFrame {
 

    public registrar_empleado() {
        
        initComponents();
        iniciar_datos();
        buscar1.requestFocus();
         
        
    }
    void eliminar(){
        id_empleado2.setText("");
        nombre2.setText("");
        apellido2.setText("");
        sexo2.setText("");
        sueldo2.setText("");
        cargo2.setText("");
        
        id_empleado2.requestFocus();
    }
     void limpiar(){
          id_empleado2.setText("");
        nombre2.setText("");
        apellido2.setText("");
        sexo2.setText("");
        sueldo2.setText("");
        cargo2.setText("");
       
        id_empleado2.requestFocus();
        
    }
void guardar(){
    
    try {
    String sql225="";
    sql225= "INSERT INTO registrar_empleado(id_empleado2,nombre2,apellido2,sexo2,sueldo2,cargo2) VALUES ('"+id_empleado2.getText()+"','"+nombre2.getText()+"','"+apellido2.getText()+"','"+sexo2.getText()+"','"+sueldo2.getText()+"','"+cargo2.getText()+"')";
    PreparedStatement psk22 = cn.prepareStatement(sql225);

    int n;
    n= psk22.executeUpdate();
    if(n>0){
        JOptionPane.showMessageDialog(null, "DATOS GRABADO");
    }

} catch(SQLException ex){
    JOptionPane.showMessageDialog(null,ex);
}
}
void iniciar_datos(){
DefaultTableModel modelo2 = (DefaultTableModel)t_tabla11.getModel();
modelo2.getDataVector().clear();

String[] registros = new String[6];
String sql = "SELECT id_empleado2,nombre2,apellido2,sexo2,sueldo2,cargo2 FROM registrar_empleado";

try {
    Statement st = cn.createStatement();
    ResultSet rs = st.executeQuery(sql);

    while(rs.next()){
       registros[0] = rs.getString("id_empleado2");
        registros[1] = rs.getString("nombre2");
        registros[2] = rs.getString("apellido2");
        registros[3] = rs.getString("sexo2");
        registros[4] = rs.getString("sueldo2");
        registros[5] = rs.getString("cargo2");
        
        modelo2.addRow(registros);
    }
    t_tabla11.setModel(modelo2);
} catch (SQLException ex) {
    JOptionPane.showMessageDialog(null,ex);
}
    }

void buscar1(){

String[] registros = new String[6];
String sql = "SELECT id_empleado2,nombre2,apellido2,sexo2,sueldo2,cargo2 FROM registrar_empleado where id_empleado2='"+id_empleado2.getText()+"'";
try {
    Statement st = cn.createStatement();
    ResultSet rs = st.executeQuery(sql);
    
    while(rs.next()){
        registros[0] = rs.getString("id_empleado2");
        registros[1] = rs.getString("nombre2");
        registros[2] = rs.getString("apellido2");
        registros[3] = rs.getString("sexo2");
         registros[4] = rs.getString("sueldo2");
        registros[5] = rs.getString("cargo2");
        
        
       
    }
  nombre2.setText(registros[1]);
  apellido2.setText(registros[2]);
  sexo2.setText(registros[3]);
  sueldo2.setText(registros[4]);
  cargo2.setText(registros[5]);
  
 
  
} catch (SQLException ex){
    JOptionPane.showMessageDialog(null,ex);
}
        
    }
void filtrar1(String valor){
    DefaultTableModel modelo2 = (DefaultTableModel)t_tabla11.getModel();
    modelo2.setRowCount(0);

    String[] registros = new String[6];
    String sql = "SELECT id_empleado2,nombre2,apellido2,sexo2,sueldo2,cargo2 FROM registrar_empleado WHERE UPPER(id_empleado2) LIKE UPPER('%"+valor+"%') OR UPPER(nombre2) LIKE UPPER('%"+valor+"%')";

    try {
        Statement st = cn.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while(rs.next()){
            registros[0] = rs.getString("id_empleado2");
            registros[1] = rs.getString("nombre2");
            registros[2] = rs.getString("apellido2");
            registros[3] = rs.getString("sexo2");
             registros[4] = rs.getString("sueldo2");
              registros[5] = rs.getString("cargo2");
             
            modelo2.addRow(registros);
        }
    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(null,ex);
    }        
}
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        id_empleado2 = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        nombre2 = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        apellido2 = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        sexo2 = new javax.swing.JTextField();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jLabel6 = new javax.swing.JLabel();
        buscar1 = new javax.swing.JTextField();
        jButton5 = new javax.swing.JButton();
        jButton6 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        t_tabla11 = new javax.swing.JTable();
        modificar = new javax.swing.JButton();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        sueldo2 = new javax.swing.JTextField();
        cargo2 = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(204, 204, 204));
        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder("REGISTRAR EMPLEADO"));

        id_empleado2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                id_empleado2ActionPerformed(evt);
            }
        });

        jLabel3.setForeground(new java.awt.Color(0, 153, 153));
        jLabel3.setText("NOMBRE");

        nombre2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                nombre2ActionPerformed(evt);
            }
        });

        jLabel4.setBackground(new java.awt.Color(204, 204, 204));
        jLabel4.setForeground(new java.awt.Color(0, 153, 153));
        jLabel4.setText("APELLIDO");

        apellido2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                apellido2ActionPerformed(evt);
            }
        });

        jLabel5.setBackground(new java.awt.Color(204, 204, 204));
        jLabel5.setForeground(new java.awt.Color(0, 153, 153));
        jLabel5.setText("SEXO");

        sexo2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                sexo2ActionPerformed(evt);
            }
        });

        jButton2.setBackground(new java.awt.Color(0, 153, 153));
        jButton2.setText("GUARDAR");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        jButton3.setBackground(new java.awt.Color(0, 153, 153));
        jButton3.setText("LIMPIAR");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        jLabel6.setBackground(new java.awt.Color(204, 204, 204));
        jLabel6.setForeground(new java.awt.Color(0, 153, 153));
        jLabel6.setText("BUSCAR");

        buscar1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                buscar1ActionPerformed(evt);
            }
        });
        buscar1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                buscar1KeyReleased(evt);
            }
        });

        jButton5.setBackground(new java.awt.Color(0, 153, 153));
        jButton5.setText("ELI MINAR DATOS");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });

        jButton6.setBackground(new java.awt.Color(0, 153, 153));
        jButton6.setText("SALIR DE LA APLICACION");
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });

        t_tabla11.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        t_tabla11.setForeground(new java.awt.Color(0, 153, 153));
        t_tabla11.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID EMPLEADO", "NOMBRE", "APELLIDO", "SEXO", "SUELDO", "CARGO"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        t_tabla11.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                t_tabla11MouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(t_tabla11);
        if (t_tabla11.getColumnModel().getColumnCount() > 0) {
            t_tabla11.getColumnModel().getColumn(0).setMinWidth(60);
            t_tabla11.getColumnModel().getColumn(0).setMaxWidth(60);
            t_tabla11.getColumnModel().getColumn(1).setMinWidth(200);
            t_tabla11.getColumnModel().getColumn(1).setMaxWidth(200);
            t_tabla11.getColumnModel().getColumn(2).setMinWidth(200);
            t_tabla11.getColumnModel().getColumn(2).setMaxWidth(200);
            t_tabla11.getColumnModel().getColumn(3).setMinWidth(80);
            t_tabla11.getColumnModel().getColumn(3).setMaxWidth(80);
            t_tabla11.getColumnModel().getColumn(4).setMinWidth(150);
            t_tabla11.getColumnModel().getColumn(4).setMaxWidth(150);
            t_tabla11.getColumnModel().getColumn(5).setMinWidth(150);
            t_tabla11.getColumnModel().getColumn(5).setMaxWidth(150);
        }

        modificar.setBackground(new java.awt.Color(0, 153, 153));
        modificar.setText("MODIFICAR");
        modificar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                modificarActionPerformed(evt);
            }
        });

        jLabel7.setForeground(new java.awt.Color(0, 153, 153));
        jLabel7.setText("ID EMPLEADO");

        jLabel8.setBackground(new java.awt.Color(204, 204, 204));
        jLabel8.setForeground(new java.awt.Color(0, 153, 153));
        jLabel8.setText("SUELDO");

        sueldo2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                sueldo2ActionPerformed(evt);
            }
        });

        cargo2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cargo2ActionPerformed(evt);
            }
        });

        jLabel9.setBackground(new java.awt.Color(204, 204, 204));
        jLabel9.setForeground(new java.awt.Color(0, 153, 153));
        jLabel9.setText("CARGO");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jButton6, javax.swing.GroupLayout.PREFERRED_SIZE, 218, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jButton5, javax.swing.GroupLayout.PREFERRED_SIZE, 222, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(modificar, javax.swing.GroupLayout.PREFERRED_SIZE, 222, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 222, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel3)
                                    .addComponent(jLabel5)
                                    .addComponent(jLabel4)
                                    .addComponent(jLabel7))
                                .addGap(18, 18, 18)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(cargo2, javax.swing.GroupLayout.DEFAULT_SIZE, 139, Short.MAX_VALUE)
                                    .addComponent(sueldo2)
                                    .addComponent(sexo2)
                                    .addComponent(apellido2)
                                    .addComponent(nombre2)
                                    .addComponent(id_empleado2)))
                            .addComponent(jLabel8)
                            .addComponent(jLabel9)
                            .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 222, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel6)
                                .addGap(36, 36, 36)
                                .addComponent(buscar1, javax.swing.GroupLayout.PREFERRED_SIZE, 433, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 841, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addContainerGap(34, Short.MAX_VALUE))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(id_empleado2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel7))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel3)
                            .addComponent(nombre2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel4)
                            .addComponent(apellido2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel5)
                            .addComponent(sexo2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(11, 11, 11)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel8)
                            .addComponent(sueldo2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel9)
                            .addComponent(cargo2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(154, 154, 154)
                        .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jButton3)
                        .addGap(18, 18, 18)
                        .addComponent(modificar)
                        .addGap(18, 18, 18)
                        .addComponent(jButton5)
                        .addGap(76, 130, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel6)
                            .addComponent(buscar1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 513, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(33, 33, 33)
                .addComponent(jButton6)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 22, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 17, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void id_empleado2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_id_empleado2ActionPerformed
if(id_empleado2.getText().equals("")){
        JOptionPane.showMessageDialog(null,"EL ID DEL EMPLEADO ESTA EN BLANCO");
        id_empleado2.requestFocus();
        return;
}       
        nombre2.requestFocus();
        buscar1();          
    }//GEN-LAST:event_id_empleado2ActionPerformed

    private void nombre2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nombre2ActionPerformed
if(nombre2.getText().equals("")){
        JOptionPane.showMessageDialog(null,"EL NOMBRE ESTA EN BLANCO");
        nombre2.requestFocus();
        return;
}        
apellido2.requestFocus();
    }//GEN-LAST:event_nombre2ActionPerformed

    private void apellido2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_apellido2ActionPerformed
if(apellido2.getText().equals("")){
        JOptionPane.showMessageDialog(null,"EL APELLIDO ESTA EN BLANCO");
        apellido2.requestFocus();
        return;
}       
sexo2.requestFocus();
    }//GEN-LAST:event_apellido2ActionPerformed

    private void sexo2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_sexo2ActionPerformed
if(sexo2.getText().equals("")){
        JOptionPane.showMessageDialog(null,"EL SEXO ESTA EN BLANCO");
        sexo2.requestFocus();
        return;
}         
sueldo2.requestFocus();
    }//GEN-LAST:event_sexo2ActionPerformed

    private void buscar1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_buscar1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_buscar1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
if(id_empleado2.getText().equals("")){
    JOptionPane.showMessageDialog(null,"EL ID EMPLEADO ESTA EN BLANCO");
id_empleado2.requestFocus();
return;
}
if(nombre2.getText().equals("")){
    JOptionPane.showMessageDialog(null,"EL NOMBRE ESTA EN BLANCO");
nombre2.requestFocus();
return;
}
if(apellido2.getText().equals("")){
    JOptionPane.showMessageDialog(null,"EL APELLIDO ESTA EN BLANCO");
apellido2.requestFocus();
return;
}
if(sexo2.getText().equals("")){
    JOptionPane.showMessageDialog(null,"EL SEXO ESTA EN BLANCO");
sexo2.requestFocus();
return;
}
if(sueldo2.getText().equals("")){
    JOptionPane.showMessageDialog(null,"EL SUELDO ESTA EN BLANCO");
sueldo2.requestFocus();
return;
}
if(cargo2.getText().equals("")){
    JOptionPane.showMessageDialog(null,"EL CARGO ESTA EN BLANCO");
cargo2.requestFocus();
return;
}

try {
    java.sql.Statement st = cn.createStatement();
    java.sql.ResultSet rs = st.executeQuery("SELECT id_empleado2 FROM registrar_empleado WHERE id_empleado2='"+id_empleado2.getText()+"'");
    if(rs.next()){
        JOptionPane.showMessageDialog(null,"ESE CODIGO YA EXISTE");
        id_empleado2.requestFocus();
        return;
    }
} catch(SQLException ex){
    JOptionPane.showMessageDialog(null,ex);
}
guardar();
iniciar_datos();
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed

try {
    PreparedStatement psu = cn.prepareStatement("DELETE from registrar_empleado where id_empleado2='"+id_empleado2.getText()+"'");
    
    psu.executeUpdate();
JOptionPane.showMessageDialog(null,"DATOS ELIMINADOS");
} catch (SQLException ex) {
    Logger.getLogger(registrar_empleado.class.getName())
          .log(Level.SEVERE, null, ex);
}

 eliminar();           // TODO add your handling code here:
    }//GEN-LAST:event_jButton5ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
limpiar();        // TODO add your handling code here:
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
this.dispose();        // TODO add your handling code here:
    }//GEN-LAST:event_jButton6ActionPerformed

    private void modificarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_modificarActionPerformed
if(nombre2.getText().equals("")){
    JOptionPane.showMessageDialog(null,"EL NOMBRE ESTA EN BLANCO");
    nombre2.requestFocus();
    return;
}
if(apellido2.getText().equals("")){
    JOptionPane.showMessageDialog(null,"EL APELLIDO ESTA EN BLANCO");
    apellido2.requestFocus();
    return;
}
if(sexo2.getText().equals("")){
    JOptionPane.showMessageDialog(null,"EL SEXO ESTA EN BLANCO");
    sexo2.requestFocus();
    return;
}
if(sueldo2.getText().equals("")){
    JOptionPane.showMessageDialog(null,"EL SUELDO ESTA EN BLANCO");
    sueldo2.requestFocus();
    return;
}
if(cargo2.getText().equals("")){
    JOptionPane.showMessageDialog(null,"EL CARGO ESTA EN BLANCO");
    cargo2.requestFocus();
    return;
}

        try {
    PreparedStatement psu = cn.prepareStatement("UPDATE registrar_empleado SET nombre2='"+nombre2.getText()+"',apellido2='"+apellido2.getText()+"',sexo2='"+sexo2.getText()+"',sueldo2='"+sueldo2.getText()+"',cargo2='"+cargo2.getText()+"' where id_empleado2='"+id_empleado2.getText()+"'");
    
    psu.executeUpdate();
JOptionPane.showMessageDialog(null,"DATOS MODIFICADOS");
} catch (SQLException ex) {
    Logger.getLogger(registrar_empleado.class.getName())
          .log(Level.SEVERE, null, ex);
}     
iniciar_datos();
    }//GEN-LAST:event_modificarActionPerformed

    private void t_tabla11MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_t_tabla11MouseClicked
int fila = t_tabla11.getSelectedRow();
    if (fila >= 0) {
        id_empleado2.setText(t_tabla11.getValueAt(fila, 0).toString());
        nombre2.setText(t_tabla11.getValueAt(fila, 1).toString());
        apellido2.setText(t_tabla11.getValueAt(fila, 2).toString());
        sexo2.setText(t_tabla11.getValueAt(fila, 3).toString());
        sueldo2.setText(t_tabla11.getValueAt(fila, 4).toString());
        cargo2.setText(t_tabla11.getValueAt(fila, 5).toString());
        
    }

    if (fila >= 0 && nomina_empleado.id_empleado != null) {
       nomina_empleado.id_empleado.setText(t_tabla11.getValueAt(fila, 0).toString());
       nomina_empleado.nombre1.setText(t_tabla11.getValueAt(fila, 1).toString());
       nomina_empleado.apellido1.setText(t_tabla11.getValueAt(fila, 2).toString());
       nomina_empleado.sexo1.setText(t_tabla11.getValueAt(fila, 3).toString());
       nomina_empleado.sueldo.setText(t_tabla11.getValueAt(fila, 4).toString());
       nomina_empleado.cargo.setText(t_tabla11.getValueAt(fila, 5).toString());
       nomina_empleado.buscar1.requestFocus();
       this.dispose();
    }
    if (fila >= 0 && mant_usuario.id_empleado4 != null) {
        mant_usuario.id_empleado4.setText(t_tabla11.getValueAt(fila, 0).toString());
        mant_usuario.id_empleado5.setText(t_tabla11.getValueAt(fila, 1).toString());
     //  mant_usuario.buscar1.requestFocus();
       this.dispose();
    }

     
    }//GEN-LAST:event_t_tabla11MouseClicked

    private void buscar1KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_buscar1KeyReleased
filtrar1(buscar1.getText());         // TODO add your handling code here:
    }//GEN-LAST:event_buscar1KeyReleased

    private void sueldo2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_sueldo2ActionPerformed
if(sueldo2.getText().equals("")){
        JOptionPane.showMessageDialog(null,"EL SUELDO ESTA EN BLANCO");
        sueldo2.requestFocus();
        return;
}       
        cargo2.requestFocus();
                    
    }//GEN-LAST:event_sueldo2ActionPerformed

    private void cargo2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cargo2ActionPerformed
if(cargo2.getText().equals("")){
        JOptionPane.showMessageDialog(null,"EL CARGO ESTA EN BLANCO");
        cargo2.requestFocus();
        return;
}       
        
        
    }//GEN-LAST:event_cargo2ActionPerformed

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
            java.util.logging.Logger.getLogger(registrar_empleado.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(registrar_empleado.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(registrar_empleado.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(registrar_empleado.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new registrar_empleado().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public static javax.swing.JTextField apellido2;
    private javax.swing.JTextField buscar1;
    public javax.swing.JTextField cargo2;
    private javax.swing.JTextField id_empleado2;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JButton modificar;
    private javax.swing.JTextField nombre2;
    public static javax.swing.JTextField sexo2;
    public static javax.swing.JTextField sueldo2;
    private javax.swing.JTable t_tabla11;
    // End of variables declaration//GEN-END:variables
 conectar cc= new conectar();
    Connection cn = cc.conexion();
}
