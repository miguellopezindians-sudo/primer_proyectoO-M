
package formularios;
//aqui se colocan las librerias.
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


public class consulta_generar extends javax.swing.JFrame {
//variables publicas.
    String id_tipo_articulo="",descripcion1="";
    
    public consulta_generar() {
       
         //inicia.
        initComponents();
        cargar_datos();
        codigo11.setEnabled(false);
        cambiar.setEnabled(false);
        
      //
        tipo_articulo();
    }
    public consulta_generar(factura f) {
    initComponents();
    cargar_datos();
    //buscar.requestFocus();
    factura_padre = f;
}
    // las funciones.
    void cargar_datos(){
    DefaultTableModel modelo2 = (DefaultTableModel)jTable1.getModel();
    modelo2.getDataVector().clear();

    Object[] registros = new Object[8];
    String sql = "SELECT codigo,descripcion,cantidad,precio_compra,precio_venta,itbis,reorden FROM articulo";

    try {
        Statement st = cn.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while(rs.next()){
            registros[0] = rs.getString("codigo");
            registros[1] = rs.getString("descripcion");
            registros[2] = rs.getString("cantidad");
            registros[3] = rs.getString("precio_compra");
            registros[4] = rs.getString("precio_venta");
            registros[5] = rs.getString("itbis");
            registros[6] = rs.getString("reorden");
          //  registros[7] = rs.getString("referencia");
            modelo2.addRow(registros);
        }
        jTable1.setModel(modelo2);
    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(null, ex);
    }
}
    void tipo_articulo() {
    try {
        conectar cc = new conectar();
        Connection cn = cc.conexion();
        //jComboBox1.removeAllItems();
        String sql = "SELECT id_tipo_articulo,descripcion1 FROM tipo_articulo";

        try {
            Statement st = cn.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
               // jComboBox1.addItem(rs.getString("id_tipo_articulo") + "-" + rs.getString("descripcion1"));
            }

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex);
        }
        cn.close();
    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, e);
    }
}
    void nuevo(){
        codigo11.setText("");
        descripcion11.setText("");
        cantidad11.setText("");
        precio_compra11.setText("");
        precio_venta11.setText("");
        itbis11.setText("");
        reorden11.setText("");
        codigo11.requestFocus(); 
        
    }
    void filtrar(String valor){
   // DefaultTableModel modelo2 = (DefaultTableModel)t_datos2.getModel();
    //modelo2.setRowCount(0);

    String[] registros = new String[9];
    String sql = "SELECT codigo,descripcion,cantidad,precio_compra,precio_venta,itbis,reorden,date_format(fecha,'%d-%m-%Y') as fecha FROM articulo WHERE UPPER(codigo) LIKE UPPER('%"+valor+"%') OR UPPER(descripcion) LIKE UPPER('%"+valor+"%')";

    try {
        Statement st = cn.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while(rs.next()){
            registros[0] = rs.getString("codigo");
            registros[1] = rs.getString("descripcion");
            registros[2] = rs.getString("cantidad");
            registros[3] = rs.getString("precio_compra");
            registros[4] = rs.getString("precio_venta");
            registros[5] = rs.getString("itbis");
            registros[6] = rs.getString("reorden");
           
            registros[7] = rs.getString("fecha");
   //         modelo2.addRow(registros);
        }
    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(null,ex);
    }        
}
   
    void buscar(){

String[] registros = new String[9];
String sql = "SELECT codigo,descripcion,cantidad,precio_compra,precio_venta,itbis,reorden FROM articulo where codigo='"+codigo11.getText()+"'";
try {
    Statement st = cn.createStatement();
    ResultSet rs = st.executeQuery(sql);
    
    while(rs.next()){
        registros[0] = rs.getString("codigo");
        registros[1] = rs.getString("descripcion");
        registros[2] = rs.getString("cantidad");
        registros[3] = rs.getString("precio_compra");
        registros[4] = rs.getString("precio_venta");
        registros[5] = rs.getString("itbis");
        registros[6] = rs.getString("reorden");
         
       
    }
  descripcion11.setText(registros[1]);
  cantidad11.setText(registros[2]);
  precio_compra11.setText(registros[3]);
  precio_venta11.setText(registros[4]);
  itbis11.setText(registros[5]);
  reorden11.setText(registros[6]);
  
  
} catch (SQLException ex){
    JOptionPane.showMessageDialog(null,ex);
}
        
    }
    void limpiar(){
        codigo11.setText("");
        descripcion11.setText("");
        cantidad11.setText("");
        precio_compra11.setText("");
        precio_venta11.setText("");
        itbis11.setText("");
        reorden11.setText("");
        
        codigo11.requestFocus();
    }
    
    void limpiar2(){
        //codigo.setText("");
        descripcion11.setText("");
        cantidad11.setText("");
        precio_compra11.setText("");
        precio_venta11.setText("");
        itbis11.setText("");
        reorden11.setText("");
         
        codigo11.requestFocus();
    }
void guardar(){
    try {
        String sql225 = "INSERT INTO articulo(codigo,descripcion,cantidad,precio_compra,precio_venta,itbis,reorden,id_tipo_articulo,fecha) VALUES ('"+codigo11.getText()+"','"+descripcion11.getText()+"','"+cantidad11.getText()+"','"+precio_compra11.getText()+"','"+precio_venta11.getText()+"','"+itbis11.getText()+"','"+reorden11.getText()+"',CURDATE())";
        PreparedStatement psk22 = cn.prepareStatement(sql225);

        int n = psk22.executeUpdate();
        if(n>0){
            JOptionPane.showMessageDialog(null, "DATOS GRABADO");
        }
    } catch(SQLException ex){
        JOptionPane.showMessageDialog(null,ex);
    }
}
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        codigo11 = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        precio_venta11 = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        reorden11 = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        cantidad11 = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        descripcion11 = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        precio_compra11 = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        itbis11 = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        referencia11 = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        ubicacion11 = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        nombre = new javax.swing.JRadioButton();
        cambiar = new javax.swing.JTextField();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jButton7 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("REGISTRO DE ARTICULO");
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowActivated(java.awt.event.WindowEvent evt) {
                formWindowActivated(evt);
            }
        });

        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder("CONSULTA GENERAR"));

        codigo11.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                codigo11ActionPerformed(evt);
            }
        });

        jLabel1.setText("CODIGO");

        precio_venta11.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                precio_venta11ActionPerformed(evt);
            }
        });

        jLabel2.setText("PRECIO_VENTA");

        reorden11.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                reorden11ActionPerformed(evt);
            }
        });

        jLabel3.setText("REORDEN");

        cantidad11.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cantidad11ActionPerformed(evt);
            }
        });

        jLabel4.setText("DESCRIPCION");

        descripcion11.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                descripcion11ActionPerformed(evt);
            }
        });

        jLabel5.setText("PRECIO_COMPRA");

        precio_compra11.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                precio_compra11ActionPerformed(evt);
            }
        });

        jLabel6.setText("CANTIDAD");

        itbis11.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                itbis11ActionPerformed(evt);
            }
        });

        jLabel8.setText("ITBIS");

        referencia11.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                referencia11ActionPerformed(evt);
            }
        });

        jLabel10.setText("UBICACION");

        ubicacion11.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ubicacion11ActionPerformed(evt);
            }
        });

        jLabel11.setText("REFERENCIA");

        nombre.setText("CAMBIAR CODIGO");
        nombre.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                nombreActionPerformed(evt);
            }
        });

        cambiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cambiarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel6)
                            .addComponent(jLabel4))
                        .addGap(48, 48, 48)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(descripcion11, javax.swing.GroupLayout.PREFERRED_SIZE, 188, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cantidad11, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 188, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel1Layout.createSequentialGroup()
                            .addComponent(jLabel1)
                            .addGap(81, 81, 81)
                            .addComponent(codigo11, javax.swing.GroupLayout.PREFERRED_SIZE, 188, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(jPanel1Layout.createSequentialGroup()
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel3)
                                .addComponent(jLabel5)
                                .addComponent(jLabel2))
                            .addGap(27, 27, 27)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(reorden11, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(precio_compra11, javax.swing.GroupLayout.PREFERRED_SIZE, 188, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(precio_venta11, javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(itbis11, javax.swing.GroupLayout.Alignment.LEADING))))
                        .addComponent(jLabel8)))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(40, 40, 40)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel10)
                            .addComponent(jLabel11))
                        .addGap(27, 27, 27)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(ubicacion11, javax.swing.GroupLayout.PREFERRED_SIZE, 672, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(referencia11, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(72, 72, 72)
                        .addComponent(nombre)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(cambiar, javax.swing.GroupLayout.PREFERRED_SIZE, 159, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(21, 21, 21)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel1)
                            .addComponent(codigo11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(nombre)
                        .addComponent(cambiar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(descripcion11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel4))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(cantidad11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel6))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel5)
                            .addComponent(precio_compra11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(ubicacion11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel10))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(referencia11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel11))))
                .addGap(20, 20, 20)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(precio_venta11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(itbis11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(reorden11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3))
                .addContainerGap(34, Short.MAX_VALUE))
        );

        jButton2.setText("CANCELAR");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        jButton3.setText("SALIR");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        jButton5.setText("ELIMINAR");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID ARTICULO", "DESCRIPCION", "CANTIDAD", "PRECIO COM.", "PRECIO VEN.", "ITBIS", "REORDEN", "REFERENCIA"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTable1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable1MouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(jTable1);
        if (jTable1.getColumnModel().getColumnCount() > 0) {
            jTable1.getColumnModel().getColumn(0).setMinWidth(100);
            jTable1.getColumnModel().getColumn(0).setMaxWidth(100);
            jTable1.getColumnModel().getColumn(1).setMinWidth(400);
            jTable1.getColumnModel().getColumn(1).setMaxWidth(400);
            jTable1.getColumnModel().getColumn(2).setMinWidth(80);
            jTable1.getColumnModel().getColumn(2).setMaxWidth(80);
            jTable1.getColumnModel().getColumn(3).setMinWidth(100);
            jTable1.getColumnModel().getColumn(3).setMaxWidth(100);
            jTable1.getColumnModel().getColumn(4).setMinWidth(100);
            jTable1.getColumnModel().getColumn(4).setMaxWidth(100);
            jTable1.getColumnModel().getColumn(5).setMinWidth(80);
            jTable1.getColumnModel().getColumn(5).setMaxWidth(80);
            jTable1.getColumnModel().getColumn(6).setMinWidth(80);
            jTable1.getColumnModel().getColumn(6).setMaxWidth(80);
            jTable1.getColumnModel().getColumn(7).setMinWidth(100);
            jTable1.getColumnModel().getColumn(7).setMaxWidth(100);
        }

        jButton7.setText("ACTUALIZAR");
        jButton7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton7ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 1041, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 269, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(jButton7, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 269, Short.MAX_VALUE)
                        .addComponent(jButton3, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jButton5, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(232, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(19, 19, 19)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 482, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(107, 107, 107))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void codigo11ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_codigo11ActionPerformed

    if(codigo11.getText().equals("")){
        JOptionPane.showMessageDialog(null,"EL CODIGO ESTA EN BLANCO");
        codigo11.requestFocus();
        return;
    }
    limpiar2();
    buscar();
    descripcion11.requestFocus();

    }//GEN-LAST:event_codigo11ActionPerformed

    private void precio_venta11ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_precio_venta11ActionPerformed
if(precio_venta11.getText().equals("")){
        JOptionPane.showMessageDialog(null,"EL PRECIO VENTA ESTA EN BLANCO");
       precio_venta11.requestFocus();  
        return;
    }
      itbis11.requestFocus();        // TODO add your handling code here:
    }//GEN-LAST:event_precio_venta11ActionPerformed

    private void reorden11ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_reorden11ActionPerformed
if(reorden11.getText().equals("")){
        JOptionPane.showMessageDialog(null,"EL REORDEN ESTA EN BLANCO");
        reorden11.requestFocus();
        return;
    }         // TODO add your handling code here:
    }//GEN-LAST:event_reorden11ActionPerformed

    private void cantidad11ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cantidad11ActionPerformed
if(cantidad11.getText().equals("")){
        JOptionPane.showMessageDialog(null,"LA CANTIDAD ESTA EN BLANCO");
        cantidad11.requestFocus(); 
        return;
    }
         precio_compra11.requestFocus();       // TODO add your handling code here:
    }//GEN-LAST:event_cantidad11ActionPerformed

    private void descripcion11ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_descripcion11ActionPerformed
if(descripcion11.getText().equals("")){
        JOptionPane.showMessageDialog(null,"LA DESCRIPCION ESTA EN BLANCO");
        descripcion11.requestFocus();
        return;
    }
        cantidad11.requestFocus();
               // TODO add your handling code here:
    }//GEN-LAST:event_descripcion11ActionPerformed

    private void precio_compra11ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_precio_compra11ActionPerformed
    if(precio_compra11.getText().equals("")){
        JOptionPane.showMessageDialog(null,"EL PRECIO COMPRA ESTA EN BLANCO");
        precio_compra11.requestFocus();
        return;
    }   
    precio_venta11.requestFocus();// TODO add your handling code here:
    }//GEN-LAST:event_precio_compra11ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
this.dispose();        // TODO add your handling code here:
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed


try {
    PreparedStatement psu = cn.prepareStatement("DELETE from articulo where codigo='"+codigo11.getText()+"'");
    
    psu.executeUpdate();
JOptionPane.showMessageDialog(null,"DATOS ELIMINADOS");
} catch (SQLException ex) {
    Logger.getLogger(consulta_generar.class.getName())
          .log(Level.SEVERE, null, ex);
}

  
    }//GEN-LAST:event_jButton5ActionPerformed

    private void formWindowActivated(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowActivated
//buscar.requestFocus();        // TODO add your handling code here:
    }//GEN-LAST:event_formWindowActivated

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
nuevo();        // TODO add your handling code here:
    }//GEN-LAST:event_jButton2ActionPerformed

    private void itbis11ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itbis11ActionPerformed
if(itbis11.getText().equals("")){
        JOptionPane.showMessageDialog(null,"EL ITBIS ESTA EN BLANCO");
       itbis11.requestFocus();  
        return;
    }     
reorden11.requestFocus();// TODO add your handling code here:
    }//GEN-LAST:event_itbis11ActionPerformed

    private void jButton7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton7ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton7ActionPerformed

    private void referencia11ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_referencia11ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_referencia11ActionPerformed

    private void ubicacion11ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ubicacion11ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ubicacion11ActionPerformed

    private void jTable1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable1MouseClicked

    int fila = jTable1.getSelectedRow();
    if (fila >= 0) {
        codigo11.setText(jTable1.getValueAt(fila, 0).toString());
        descripcion11.setText(jTable1.getValueAt(fila, 1).toString());
        cantidad11.setText(jTable1.getValueAt(fila, 2).toString());
        precio_compra11.setText(jTable1.getValueAt(fila, 3).toString());
        precio_venta11.setText(jTable1.getValueAt(fila, 4).toString());
        itbis11.setText(jTable1.getValueAt(fila, 5).toString());
        reorden11.setText(jTable1.getValueAt(fila, 6).toString());
    }
        // TODO add your handling code here:
    }//GEN-LAST:event_jTable1MouseClicked

    private void nombreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nombreActionPerformed

    if (nombre.isSelected()) {
        codigo11.setEnabled(true);
        cambiar.setEnabled(true);
        cambiar.setText(codigo11.getText());
        JOptionPane.showMessageDialog(null, "Ahora puedes cambiar el código con cuidado");
    } else {
        codigo11.setEnabled(false);
        cambiar.setEnabled(false);
    }
        // TODO add your handling code here:
    }//GEN-LAST:event_nombreActionPerformed

    private void cambiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cambiarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cambiarActionPerformed

   
    public static void main(String args[]) {
       
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new consulta_generar().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField cambiar;
    private javax.swing.JTextField cantidad11;
    private javax.swing.JTextField codigo11;
    private javax.swing.JTextField descripcion11;
    private javax.swing.JTextField itbis11;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton7;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable1;
    private javax.swing.JRadioButton nombre;
    private javax.swing.JTextField precio_compra11;
    private javax.swing.JTextField precio_venta11;
    private javax.swing.JTextField referencia11;
    private javax.swing.JTextField reorden11;
    private javax.swing.JTextField ubicacion11;
    // End of variables declaration//GEN-END:variables
factura factura_padre = null;
    conectar cc= new conectar();
    Connection cn = cc.conexion();
    

}
