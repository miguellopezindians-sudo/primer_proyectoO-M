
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


public class registro_articulo2 extends javax.swing.JFrame {
//variables publicas.
    String id_tipo_articulo="",descripcion1="";
    
    public registro_articulo2() {
       
         //inicia.
        initComponents();
        cargar_datos();
        buscar.requestFocus();
        tipo_articulo();
    }
    public registro_articulo2(factura f) {
    initComponents();
    cargar_datos();
    buscar.requestFocus();
    factura_padre = f;
}
    // las funciones.
    void tipo_articulo() {
    try {
        conectar cc = new conectar();
        Connection cn = cc.conexion();
        jComboBox1.removeAllItems();
        String sql = "SELECT id_tipo_articulo,descripcion1 FROM tipo_articulo";

        try {
            Statement st = cn.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                jComboBox1.addItem(rs.getString("id_tipo_articulo") + "-" + rs.getString("descripcion1"));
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
        codigo.setText("");
        descripcion.setText("");
        cantidad.setText("");
        precio_compra.setText("");
        precio_venta.setText("");
        itbis.setText("");
        reorden.setText("");
        codigo.requestFocus(); 
        
    }
    void filtrar(String valor){
    DefaultTableModel modelo2 = (DefaultTableModel)t_datos2.getModel();
    modelo2.setRowCount(0);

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
            modelo2.addRow(registros);
        }
    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(null,ex);
    }        
}
    void cargar_datos(){
DefaultTableModel modelo2 = (DefaultTableModel)t_datos2.getModel();
modelo2.getDataVector().clear();

String[] registros = new String[9];
String sql = "SELECT codigo,descripcion,cantidad,precio_compra,precio_venta,itbis,reorden,date_format(fecha,'%d-%m-%Y') as fecha FROM articulo";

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
        modelo2.addRow(registros);
    }
    t_datos2.setModel(modelo2);
} catch (SQLException ex) {
    JOptionPane.showMessageDialog(null,ex);
}
    }
    void buscar(){

String[] registros = new String[9];
String sql = "SELECT codigo,descripcion,cantidad,precio_compra,precio_venta,itbis,reorden FROM articulo where codigo='"+codigo.getText()+"'";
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
  descripcion.setText(registros[1]);
  cantidad.setText(registros[2]);
  precio_compra.setText(registros[3]);
  precio_venta.setText(registros[4]);
  itbis.setText(registros[5]);
  reorden.setText(registros[6]);
  
  
} catch (SQLException ex){
    JOptionPane.showMessageDialog(null,ex);
}
        
    }
    void limpiar(){
        codigo.setText("");
        descripcion.setText("");
        cantidad.setText("");
        precio_compra.setText("");
        precio_venta.setText("");
        itbis.setText("");
        reorden.setText("");
        
        codigo.requestFocus();
    }
    
    void limpiar2(){
        //codigo.setText("");
        descripcion.setText("");
        cantidad.setText("");
        precio_compra.setText("");
        precio_venta.setText("");
        itbis.setText("");
        reorden.setText("");
         
        codigo.requestFocus();
    }
void guardar(){
    try {
        String sql225 = "INSERT INTO articulo(codigo,descripcion,cantidad,precio_compra,precio_venta,itbis,reorden,id_tipo_articulo,fecha) VALUES ('"+codigo.getText()+"','"+descripcion.getText()+"','"+cantidad.getText()+"','"+precio_compra.getText()+"','"+precio_venta.getText()+"','"+itbis.getText()+"','"+reorden.getText()+"','"+v1.getText()+"',CURDATE())";
        PreparedStatement psk22 = cn.prepareStatement(sql225);

        int n = psk22.executeUpdate();
        if(n>0){
            JOptionPane.showMessageDialog(null, "DATOS GRABADO");
        }
    } catch(SQLException ex){
        JOptionPane.showMessageDialog(null,ex);
    }
}
     javax.swing.JTextField getV1(){
    return v1;
}
 javax.swing.JTextField getV2(){
    return v2;
}
 public void setTipoArticulo(String id, String descripcion){    
    v1.setText(id);
    v2.setText(descripcion);
    jComboBox1.setSelectedItem(id + "-" + descripcion);
}
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        codigo = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        precio_venta = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        reorden = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        cantidad = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        descripcion = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        precio_compra = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        itbis = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jComboBox1 = new javax.swing.JComboBox<>();
        v1 = new javax.swing.JTextField();
        v2 = new javax.swing.JTextField();
        jButton6 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        t_datos2 = new javax.swing.JTable();
        jLabel7 = new javax.swing.JLabel();
        buscar = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("REGISTRO DE ARTICULO");
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowActivated(java.awt.event.WindowEvent evt) {
                formWindowActivated(evt);
            }
        });

        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder("REGISTRO DE ARTICULOS"));

        codigo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                codigoActionPerformed(evt);
            }
        });

        jLabel1.setForeground(new java.awt.Color(0, 153, 153));
        jLabel1.setText("CODIGO");

        precio_venta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                precio_ventaActionPerformed(evt);
            }
        });

        jLabel2.setForeground(new java.awt.Color(0, 153, 153));
        jLabel2.setText("PRECIO_VENTA");

        reorden.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                reordenActionPerformed(evt);
            }
        });

        jLabel3.setForeground(new java.awt.Color(0, 153, 153));
        jLabel3.setText("REORDEN");

        cantidad.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cantidadActionPerformed(evt);
            }
        });

        jLabel4.setForeground(new java.awt.Color(0, 153, 153));
        jLabel4.setText("DESCRIPCION");

        descripcion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                descripcionActionPerformed(evt);
            }
        });

        jLabel5.setForeground(new java.awt.Color(0, 153, 153));
        jLabel5.setText("PRECIO_COMPRA");

        precio_compra.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                precio_compraActionPerformed(evt);
            }
        });

        jLabel6.setForeground(new java.awt.Color(0, 153, 153));
        jLabel6.setText("CANTIDAD");

        itbis.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                itbisActionPerformed(evt);
            }
        });

        jLabel8.setForeground(new java.awt.Color(0, 153, 153));
        jLabel8.setText("ITBIS");

        jLabel9.setForeground(new java.awt.Color(0, 153, 153));
        jLabel9.setText("TIPO ARTICULO");

        jComboBox1.setBackground(new java.awt.Color(0, 153, 153));
        jComboBox1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBox1ActionPerformed(evt);
            }
        });

        v1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                v1MouseClicked(evt);
            }
        });
        v1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                v1ActionPerformed(evt);
            }
        });
        v1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                v1KeyPressed(evt);
            }
        });

        v2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                v2ActionPerformed(evt);
            }
        });

        jButton6.setBackground(new java.awt.Color(0, 153, 153));
        jButton6.setText("TIPO DE ARTICULO");
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3)
                            .addComponent(jLabel2)
                            .addComponent(jLabel5)
                            .addComponent(jLabel6)
                            .addComponent(jLabel4)
                            .addComponent(jLabel1))
                        .addGap(27, 27, 27)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(reorden, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(precio_compra, javax.swing.GroupLayout.PREFERRED_SIZE, 188, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                            .addComponent(descripcion, javax.swing.GroupLayout.PREFERRED_SIZE, 188, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(codigo, javax.swing.GroupLayout.PREFERRED_SIZE, 188, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addComponent(cantidad, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 188, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addComponent(precio_venta, javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(itbis, javax.swing.GroupLayout.Alignment.LEADING))
                                .addGap(50, 50, 50)
                                .addComponent(jLabel9)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(v2, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(v1, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 42, Short.MAX_VALUE)
                                .addComponent(jButton6, javax.swing.GroupLayout.PREFERRED_SIZE, 159, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addComponent(jLabel8))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(8, 8, 8)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel1)
                                    .addComponent(codigo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(17, 17, 17)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(descripcion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel4))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(cantidad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel6)))
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(jButton6, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGroup(jPanel1Layout.createSequentialGroup()
                                    .addComponent(v1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(v2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel5)
                            .addComponent(precio_compra, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(precio_venta, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(itbis, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(reorden, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3))
                .addContainerGap(60, Short.MAX_VALUE))
        );

        t_datos2.setForeground(new java.awt.Color(0, 153, 153));
        t_datos2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "CODIGO", "DESCRIPCION", "CANTIDAD", "PRECIO COMPRA", "PRECIO VENTA", "itbis", "REORDEN", "fecha"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        t_datos2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                t_datos2MouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(t_datos2);
        if (t_datos2.getColumnModel().getColumnCount() > 0) {
            t_datos2.getColumnModel().getColumn(0).setMinWidth(100);
            t_datos2.getColumnModel().getColumn(0).setMaxWidth(100);
            t_datos2.getColumnModel().getColumn(1).setMinWidth(350);
            t_datos2.getColumnModel().getColumn(1).setMaxWidth(350);
            t_datos2.getColumnModel().getColumn(2).setMinWidth(60);
            t_datos2.getColumnModel().getColumn(2).setMaxWidth(60);
            t_datos2.getColumnModel().getColumn(3).setMinWidth(100);
            t_datos2.getColumnModel().getColumn(3).setMaxWidth(100);
            t_datos2.getColumnModel().getColumn(4).setMinWidth(100);
            t_datos2.getColumnModel().getColumn(4).setMaxWidth(100);
            t_datos2.getColumnModel().getColumn(5).setMinWidth(80);
            t_datos2.getColumnModel().getColumn(5).setMaxWidth(80);
            t_datos2.getColumnModel().getColumn(6).setMinWidth(80);
            t_datos2.getColumnModel().getColumn(6).setMaxWidth(80);
            t_datos2.getColumnModel().getColumn(7).setMinWidth(150);
            t_datos2.getColumnModel().getColumn(7).setMaxWidth(150);
        }

        jLabel7.setForeground(new java.awt.Color(0, 153, 153));
        jLabel7.setText("BUSCAR");

        buscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                buscarActionPerformed(evt);
            }
        });
        buscar.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                buscarKeyReleased(evt);
            }
        });

        jButton1.setBackground(new java.awt.Color(0, 153, 153));
        jButton1.setText("GRABAR");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jButton2.setBackground(new java.awt.Color(0, 153, 153));
        jButton2.setText("LIMPIAR");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        jButton3.setBackground(new java.awt.Color(0, 153, 153));
        jButton3.setText("SALIR");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        jButton4.setBackground(new java.awt.Color(0, 153, 153));
        jButton4.setText("MODIFICAR");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });

        jButton5.setBackground(new java.awt.Color(0, 153, 153));
        jButton5.setText("ELIMINAR");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 1019, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 55, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel7)
                        .addGap(27, 27, 27)
                        .addComponent(buscar, javax.swing.GroupLayout.PREFERRED_SIZE, 310, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jButton1)
                        .addGap(18, 18, 18)
                        .addComponent(jButton2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jButton5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jButton4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jButton3))
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(25, 25, 25)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton1)
                    .addComponent(jButton2)
                    .addComponent(jButton4)
                    .addComponent(jButton5)
                    .addComponent(jButton3))
                .addGap(13, 17, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(buscar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel7))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 302, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void codigoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_codigoActionPerformed

    if(codigo.getText().equals("")){
        JOptionPane.showMessageDialog(null,"EL CODIGO ESTA EN BLANCO");
        codigo.requestFocus();
        return;
    }
    limpiar2();
    buscar();
    descripcion.requestFocus();

    }//GEN-LAST:event_codigoActionPerformed

    private void precio_ventaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_precio_ventaActionPerformed
if(precio_venta.getText().equals("")){
        JOptionPane.showMessageDialog(null,"EL PRECIO VENTA ESTA EN BLANCO");
       precio_venta.requestFocus();  
        return;
    }
      itbis.requestFocus();        // TODO add your handling code here:
    }//GEN-LAST:event_precio_ventaActionPerformed

    private void reordenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_reordenActionPerformed
if(reorden.getText().equals("")){
        JOptionPane.showMessageDialog(null,"EL REORDEN ESTA EN BLANCO");
        reorden.requestFocus();
        return;
    }         // TODO add your handling code here:
    }//GEN-LAST:event_reordenActionPerformed

    private void cantidadActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cantidadActionPerformed
if(cantidad.getText().equals("")){
        JOptionPane.showMessageDialog(null,"LA CANTIDAD ESTA EN BLANCO");
        cantidad.requestFocus(); 
        return;
    }
         precio_compra.requestFocus();       // TODO add your handling code here:
    }//GEN-LAST:event_cantidadActionPerformed

    private void descripcionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_descripcionActionPerformed
if(descripcion.getText().equals("")){
        JOptionPane.showMessageDialog(null,"LA DESCRIPCION ESTA EN BLANCO");
        descripcion.requestFocus();
        return;
    }
        cantidad.requestFocus();
               // TODO add your handling code here:
    }//GEN-LAST:event_descripcionActionPerformed

    private void precio_compraActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_precio_compraActionPerformed
    if(precio_compra.getText().equals("")){
        JOptionPane.showMessageDialog(null,"EL PRECIO COMPRA ESTA EN BLANCO");
        precio_compra.requestFocus();
        return;
    }   
    precio_venta.requestFocus();// TODO add your handling code here:
    }//GEN-LAST:event_precio_compraActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed

                                        

if(codigo.getText().equals("")){
    JOptionPane.showMessageDialog(null,"EL CODIGO ESTA EN BLANCO");
    codigo.requestFocus();
    return;
}
if(descripcion.getText().equals("")){
    JOptionPane.showMessageDialog(null,"LA DESCRIPCION ESTA EN BLANCO");
    descripcion.requestFocus();
    return;
}
if(cantidad.getText().equals("")){
    JOptionPane.showMessageDialog(null,"LA CANTIDAD ESTA EN BLANCO");
    cantidad.requestFocus();
    return;
}
if(precio_compra.getText().equals("")){
    JOptionPane.showMessageDialog(null,"EL PRECIO COMPRA ESTA EN BLANCO");
    precio_compra.requestFocus();
    return;
}
if(precio_venta.getText().equals("")){
    JOptionPane.showMessageDialog(null,"EL PRECIO VENTA ESTA EN BLANCO");
    precio_venta.requestFocus();
    return;
}
if(itbis.getText().equals("")){
    JOptionPane.showMessageDialog(null,"EL ITBIS ESTA EN BLANCO. EJEMPLO: 18");
    itbis.requestFocus();
    return;
}
if(reorden.getText().equals("")){
    JOptionPane.showMessageDialog(null,"EL REORDEN ESTA EN BLANCO");
    reorden.requestFocus();
    return;
}
if(v1.getText().equals("")){
    JOptionPane.showMessageDialog(null,"DEBE SELECCIONAR UN TIPO DE ARTICULO");
    jComboBox1.requestFocus();
    return;
}

try {
    java.sql.Statement st = cn.createStatement();
    java.sql.ResultSet rs = st.executeQuery("SELECT codigo FROM articulo WHERE codigo='"+codigo.getText()+"'");
    if(rs.next()){
        JOptionPane.showMessageDialog(null,"ESE CODIGO YA EXISTE");
        codigo.requestFocus();
        return;
    }
} catch(SQLException ex){
    JOptionPane.showMessageDialog(null,ex);
}

guardar();
cargar_datos();

    

   
// TODO add your handling code here:
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
this.dispose();        // TODO add your handling code here:
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
                                       

if(codigo.getText().equals("")){
    JOptionPane.showMessageDialog(null,"EL CODIGO ESTA EN BLANCO");
    codigo.requestFocus();
    return;
}
if(descripcion.getText().equals("")){
    JOptionPane.showMessageDialog(null,"LA DESCRIPCION ESTA EN BLANCO");
    descripcion.requestFocus();
    return;
}
if(cantidad.getText().equals("")){
    JOptionPane.showMessageDialog(null,"LA CANTIDAD ESTA EN BLANCO");
    cantidad.requestFocus();
    return;
}
if(precio_compra.getText().equals("")){
    JOptionPane.showMessageDialog(null,"EL PRECIO COMPRA ESTA EN BLANCO");
    precio_compra.requestFocus();
    return;
}
if(precio_venta.getText().equals("")){
    JOptionPane.showMessageDialog(null,"EL PRECIO VENTA ESTA EN BLANCO");
    precio_venta.requestFocus();
    return;
}
if(itbis.getText().equals("")){
    JOptionPane.showMessageDialog(null,"EL ITBIS ESTA EN BLANCO. EJEMPLO: 18");
    itbis.requestFocus();
    return;
}
if(reorden.getText().equals("")){
    JOptionPane.showMessageDialog(null,"EL REORDEN ESTA EN BLANCO");
    reorden.requestFocus();
    return;
}
if(v1.getText().equals("")){
    JOptionPane.showMessageDialog(null,"DEBE SELECCIONAR UN TIPO DE ARTICULO");
    jComboBox1.requestFocus();
    return;
}

try {
    PreparedStatement psu = cn.prepareStatement("UPDATE articulo SET descripcion='"+descripcion.getText()+"',cantidad='"+cantidad.getText()+"',precio_compra='"+precio_compra.getText()+"',precio_venta='"+precio_venta.getText()+"',itbis='"+itbis.getText()+"',reorden='"+reorden.getText()+"',id_tipo_articulo='"+v1.getText()+"' where codigo='"+codigo.getText()+"'");
    
    psu.executeUpdate();
JOptionPane.showMessageDialog(null,"DATOS MODIFICADOS");
} catch (SQLException ex) {
    Logger.getLogger(registro_articulo2.class.getName())
          .log(Level.SEVERE, null, ex);
}
cargar_datos();
    

    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed


try {
    PreparedStatement psu = cn.prepareStatement("DELETE from articulo where codigo='"+codigo.getText()+"'");
    
    psu.executeUpdate();
JOptionPane.showMessageDialog(null,"DATOS ELIMINADOS");
} catch (SQLException ex) {
    Logger.getLogger(registro_articulo2.class.getName())
          .log(Level.SEVERE, null, ex);
}

  
    }//GEN-LAST:event_jButton5ActionPerformed

    private void buscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_buscarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_buscarActionPerformed

    private void t_datos2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_t_datos2MouseClicked
                                     

int fila = t_datos2.getSelectedRow();
if (fila >= 0) {
    codigo.setText(t_datos2.getValueAt(fila, 0).toString());
    descripcion.setText(t_datos2.getValueAt(fila, 1).toString());
    cantidad.setText(t_datos2.getValueAt(fila, 2).toString());
    precio_compra.setText(t_datos2.getValueAt(fila, 3).toString());
    precio_venta.setText(t_datos2.getValueAt(fila, 4).toString());
    itbis.setText(t_datos2.getValueAt(fila, 5).toString());
    reorden.setText(t_datos2.getValueAt(fila, 6).toString());
   
    if (factura_padre != null) {
        factura_padre.buscar_articulo.setText(codigo.getText());
        this.dispose();
    }
}

    }//GEN-LAST:event_t_datos2MouseClicked

    private void buscarKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_buscarKeyReleased
filtrar(buscar.getText());        // TODO add your handling code here:
    }//GEN-LAST:event_buscarKeyReleased

    private void formWindowActivated(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowActivated
buscar.requestFocus();        // TODO add your handling code here:
    }//GEN-LAST:event_formWindowActivated

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
nuevo();        // TODO add your handling code here:
    }//GEN-LAST:event_jButton2ActionPerformed

    private void itbisActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itbisActionPerformed
if(itbis.getText().equals("")){
        JOptionPane.showMessageDialog(null,"EL ITBIS ESTA EN BLANCO");
       itbis.requestFocus();  
        return;
    }     
reorden.requestFocus();// TODO add your handling code here:
    }//GEN-LAST:event_itbisActionPerformed

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
                                      
   tipo_articulo ventana = new tipo_articulo(this);
    ventana.setVisible(true);
    ventana.setLocationRelativeTo(null);
    }//GEN-LAST:event_jButton6ActionPerformed

    private void v1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_v1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_v1ActionPerformed

    private void v2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_v2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_v2ActionPerformed

    private void jComboBox1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBox1ActionPerformed


    String informacion_combo = "";
    informacion_combo = jComboBox1.getSelectedItem().toString();
    String[] arrayInformacion_combo = informacion_combo.split("-");

    id_tipo_articulo = arrayInformacion_combo[0];
    descripcion1 = arrayInformacion_combo[1];

    v1.setText(id_tipo_articulo);
    v2.setText(descripcion1);

        // TODO add your handling code here:
    }//GEN-LAST:event_jComboBox1ActionPerformed

    private void v1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_v1KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_v1KeyPressed

    private void v1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_v1MouseClicked
     // TODO add your handling code here:
    }//GEN-LAST:event_v1MouseClicked

   
    public static void main(String args[]) {
       
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new registro_articulo2().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField buscar;
    private javax.swing.JTextField cantidad;
    private javax.swing.JTextField codigo;
    private javax.swing.JTextField descripcion;
    private javax.swing.JTextField itbis;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField precio_compra;
    private javax.swing.JTextField precio_venta;
    private javax.swing.JTextField reorden;
    private javax.swing.JTable t_datos2;
    private javax.swing.JTextField v1;
    private javax.swing.JTextField v2;
    // End of variables declaration//GEN-END:variables
factura factura_padre = null;
    conectar cc= new conectar();
    Connection cn = cc.conexion();

}
