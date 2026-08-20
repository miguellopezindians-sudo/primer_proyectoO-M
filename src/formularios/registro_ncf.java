
/*package formularios;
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


public class registro_ncf extends javax.swing.JFrame {
//variables publicas.
    String id_tipo_articulo="",descripcion1="";
    
    public registro_ncf() {
       
         //inicia.
        initComponents();
        cargar_datos();
        buscar.requestFocus();
        tipo_articulo();
    }
    public registro_ncf(factura f) {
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
        num_constante.setText("");
        num_inicial.setText("");
        cantidad.setText("");
        fecha.setText("");
        incremento.setText("");
        limite.setText("");
        reorden.setText("");
        num_constante.requestFocus(); 
        
    }
    void filtrar(String valor){
    DefaultTableModel modelo2 = (DefaultTableModel)t_datos222.getModel();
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
DefaultTableModel modelo2 = (DefaultTableModel)t_datos222.getModel();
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
    t_datos222.setModel(modelo2);
} catch (SQLException ex) {
    JOptionPane.showMessageDialog(null,ex);
}
    }
    void buscar(){

String[] registros = new String[9];
String sql = "SELECT codigo,descripcion,cantidad,precio_compra,precio_venta,itbis,reorden FROM articulo where codigo='"+num_constante.getText()+"'";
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
  num_inicial.setText(registros[1]);
  cantidad.setText(registros[2]);
  fecha.setText(registros[3]);
  incremento.setText(registros[4]);
  limite.setText(registros[5]);
  reorden.setText(registros[6]);
  
  
} catch (SQLException ex){
    JOptionPane.showMessageDialog(null,ex);
}
        
    }
    void limpiar(){
        num_constante.setText("");
        num_inicial.setText("");
        cantidad.setText("");
        fecha.setText("");
        incremento.setText("");
        limite.setText("");
        reorden.setText("");
        
        num_constante.requestFocus();
    }
    
    void limpiar2(){
        //codigo.setText("");
        num_inicial.setText("");
        cantidad.setText("");
        fecha.setText("");
        incremento.setText("");
        limite.setText("");
        reorden.setText("");
         
        num_constante.requestFocus();
    }
void guardar(){
    try {
        String sql225 = "INSERT INTO articulo(codigo,descripcion,cantidad,precio_compra,precio_venta,itbis,reorden,id_tipo_articulo,fecha) VALUES ('"+num_constante.getText()+"','"+num_inicial.getText()+"','"+cantidad.getText()+"','"+fecha.getText()+"','"+incremento.getText()+"','"+limite.getText()+"','"+reorden.getText()+"','"+id_ncf.getText()+"',CURDATE())";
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
    return id_ncf;
}
 javax.swing.JTextField getV2(){
    return v2;
}
 public void setTipoArticulo(String id, String descripcion){    
    id_ncf.setText(id);
    v2.setText(descripcion);
    jComboBox1.setSelectedItem(id + "-" + descripcion);
}
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        num_constante = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        incremento = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        cantidad = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        num_inicial = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        fecha = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        limite = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jComboBox1 = new javax.swing.JComboBox<>();
        id_ncf = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        t_datos222 = new javax.swing.JTable();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("REGISTRO DE ARTICULO");
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowActivated(java.awt.event.WindowEvent evt) {
                formWindowActivated(evt);
            }
        });

        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder("REGISTRO DE NCF"));

        num_constante.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                num_constanteActionPerformed(evt);
            }
        });

        jLabel1.setForeground(new java.awt.Color(0, 153, 153));
        jLabel1.setText("NO. CONSTANTE");

        incremento.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                incrementoActionPerformed(evt);
            }
        });

        jLabel2.setForeground(new java.awt.Color(0, 153, 153));
        jLabel2.setText("INCREMENTO ");

        jLabel3.setForeground(new java.awt.Color(0, 153, 153));
        jLabel3.setText("LIMITE");

        cantidad.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cantidadActionPerformed(evt);
            }
        });

        jLabel4.setForeground(new java.awt.Color(0, 153, 153));
        jLabel4.setText("NO. INICIAL");

        num_inicial.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                num_inicialActionPerformed(evt);
            }
        });

        jLabel5.setForeground(new java.awt.Color(0, 153, 153));
        jLabel5.setText("FECHA DE VENCIMIENTO");

        fecha.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                fechaActionPerformed(evt);
            }
        });

        jLabel6.setForeground(new java.awt.Color(0, 153, 153));
        jLabel6.setText("CANTIDAD");

        limite.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                limiteActionPerformed(evt);
            }
        });

        jLabel8.setForeground(new java.awt.Color(0, 153, 153));
        jLabel8.setText("ID FISCAL");

        jLabel9.setForeground(new java.awt.Color(0, 153, 153));
        jLabel9.setText("TIPO NCF");

        jComboBox1.setBackground(new java.awt.Color(0, 153, 153));
        jComboBox1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBox1ActionPerformed(evt);
            }
        });

        id_ncf.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                id_ncfMouseClicked(evt);
            }
        });
        id_ncf.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                id_ncfActionPerformed(evt);
            }
        });
        id_ncf.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                id_ncfKeyPressed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(4, 4, 4)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel9)
                        .addGap(55, 55, 55)
                        .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(30, 30, 30)
                        .addComponent(jLabel5)
                        .addGap(18, 18, 18)
                        .addComponent(fecha, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addGap(13, 13, 13)
                        .addComponent(num_constante, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(110, 110, 110)
                        .addComponent(jLabel8)
                        .addGap(23, 23, 23)
                        .addComponent(id_ncf, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel4)
                        .addGap(43, 43, 43)
                        .addComponent(num_inicial, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(90, 90, 90)
                        .addComponent(jLabel2)
                        .addGap(19, 19, 19)
                        .addComponent(incremento, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel6)
                        .addGap(50, 50, 50)
                        .addComponent(cantidad, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(120, 120, 120)
                        .addComponent(jLabel3)
                        .addGap(31, 31, 31)
                        .addComponent(limite, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5)
                    .addComponent(fecha, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(13, 13, 13)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1)
                    .addComponent(num_constante, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel8)
                    .addComponent(id_ncf, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel4)
                    .addComponent(num_inicial, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(10, 10, 10)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addComponent(incremento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(8, 8, 8)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel6)
                    .addComponent(cantidad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(30, 30, 30)
                        .addComponent(jLabel3))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addComponent(limite, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
        );

        t_datos222.setForeground(new java.awt.Color(0, 153, 153));
        t_datos222.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "NO. INICIAL", "CANTIDAD", "FECHA INSCRIPCION", "INCREMENTO", "ESTATUS", "ID", "NUM CONSTANTE", "LIMITE"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        t_datos222.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                t_datos222MouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(t_datos222);
        if (t_datos222.getColumnModel().getColumnCount() > 0) {
            t_datos222.getColumnModel().getColumn(0).setMinWidth(200);
            t_datos222.getColumnModel().getColumn(0).setMaxWidth(200);
            t_datos222.getColumnModel().getColumn(1).setMinWidth(60);
            t_datos222.getColumnModel().getColumn(1).setMaxWidth(60);
            t_datos222.getColumnModel().getColumn(2).setMinWidth(150);
            t_datos222.getColumnModel().getColumn(2).setMaxWidth(150);
            t_datos222.getColumnModel().getColumn(3).setMinWidth(100);
            t_datos222.getColumnModel().getColumn(3).setMaxWidth(100);
            t_datos222.getColumnModel().getColumn(4).setMinWidth(100);
            t_datos222.getColumnModel().getColumn(4).setMaxWidth(100);
            t_datos222.getColumnModel().getColumn(5).setMinWidth(60);
            t_datos222.getColumnModel().getColumn(5).setMaxWidth(60);
            t_datos222.getColumnModel().getColumn(6).setMinWidth(100);
            t_datos222.getColumnModel().getColumn(6).setMaxWidth(100);
            t_datos222.getColumnModel().getColumn(7).setMinWidth(100);
            t_datos222.getColumnModel().getColumn(7).setMaxWidth(100);
        }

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

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(jButton4, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 221, Short.MAX_VALUE)
                            .addComponent(jButton1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jButton2, javax.swing.GroupLayout.DEFAULT_SIZE, 221, Short.MAX_VALUE)
                            .addComponent(jButton3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 871, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 89, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton1)
                    .addComponent(jButton2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton4)
                    .addComponent(jButton3))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 302, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(108, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void num_constanteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_num_constanteActionPerformed

    if(num_constante.getText().equals("")){
        JOptionPane.showMessageDialog(null,"EL CODIGO ESTA EN BLANCO");
        num_constante.requestFocus();
        return;
    }
    limpiar2();
    buscar();
    num_inicial.requestFocus();

    }//GEN-LAST:event_num_constanteActionPerformed

    private void incrementoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_incrementoActionPerformed
if(incremento.getText().equals("")){
        JOptionPane.showMessageDialog(null,"EL PRECIO VENTA ESTA EN BLANCO");
       incremento.requestFocus();  
        return;
    }
      limite.requestFocus();        // TODO add your handling code here:
    }//GEN-LAST:event_incrementoActionPerformed

    private void cantidadActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cantidadActionPerformed
if(cantidad.getText().equals("")){
        JOptionPane.showMessageDialog(null,"LA CANTIDAD ESTA EN BLANCO");
        cantidad.requestFocus(); 
        return;
    }
         fecha.requestFocus();       // TODO add your handling code here:
    }//GEN-LAST:event_cantidadActionPerformed

    private void num_inicialActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_num_inicialActionPerformed
if(num_inicial.getText().equals("")){
        JOptionPane.showMessageDialog(null,"LA DESCRIPCION ESTA EN BLANCO");
        num_inicial.requestFocus();
        return;
    }
        cantidad.requestFocus();
               // TODO add your handling code here:
    }//GEN-LAST:event_num_inicialActionPerformed

    private void fechaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_fechaActionPerformed
    if(fecha.getText().equals("")){
        JOptionPane.showMessageDialog(null,"EL PRECIO COMPRA ESTA EN BLANCO");
        fecha.requestFocus();
        return;
    }   
    incremento.requestFocus();// TODO add your handling code here:
    }//GEN-LAST:event_fechaActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed

                                        

if(num_constante.getText().equals("")){
    JOptionPane.showMessageDialog(null,"EL CODIGO ESTA EN BLANCO");
    num_constante.requestFocus();
    return;
}
if(num_inicial.getText().equals("")){
    JOptionPane.showMessageDialog(null,"LA DESCRIPCION ESTA EN BLANCO");
    num_inicial.requestFocus();
    return;
}
if(cantidad.getText().equals("")){
    JOptionPane.showMessageDialog(null,"LA CANTIDAD ESTA EN BLANCO");
    cantidad.requestFocus();
    return;
}
if(fecha.getText().equals("")){
    JOptionPane.showMessageDialog(null,"EL PRECIO COMPRA ESTA EN BLANCO");
    fecha.requestFocus();
    return;
}
if(incremento.getText().equals("")){
    JOptionPane.showMessageDialog(null,"EL PRECIO VENTA ESTA EN BLANCO");
    incremento.requestFocus();
    return;
}
if(limite.getText().equals("")){
    JOptionPane.showMessageDialog(null,"EL ITBIS ESTA EN BLANCO. EJEMPLO: 18");
    limite.requestFocus();
    return;
}
if(reorden.getText().equals("")){
    JOptionPane.showMessageDialog(null,"EL REORDEN ESTA EN BLANCO");
    reorden.requestFocus();
    return;
}
if(id_ncf.getText().equals("")){
    JOptionPane.showMessageDialog(null,"DEBE SELECCIONAR UN TIPO DE ARTICULO");
    jComboBox1.requestFocus();
    return;
}

try {
    java.sql.Statement st = cn.createStatement();
    java.sql.ResultSet rs = st.executeQuery("SELECT codigo FROM articulo WHERE codigo='"+num_constante.getText()+"'");
    if(rs.next()){
        JOptionPane.showMessageDialog(null,"ESE CODIGO YA EXISTE");
        num_constante.requestFocus();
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
                                       

if(num_constante.getText().equals("")){
    JOptionPane.showMessageDialog(null,"EL CODIGO ESTA EN BLANCO");
    num_constante.requestFocus();
    return;
}
if(num_inicial.getText().equals("")){
    JOptionPane.showMessageDialog(null,"LA DESCRIPCION ESTA EN BLANCO");
    num_inicial.requestFocus();
    return;
}
if(cantidad.getText().equals("")){
    JOptionPane.showMessageDialog(null,"LA CANTIDAD ESTA EN BLANCO");
    cantidad.requestFocus();
    return;
}
if(fecha.getText().equals("")){
    JOptionPane.showMessageDialog(null,"EL PRECIO COMPRA ESTA EN BLANCO");
    fecha.requestFocus();
    return;
}
if(incremento.getText().equals("")){
    JOptionPane.showMessageDialog(null,"EL PRECIO VENTA ESTA EN BLANCO");
    incremento.requestFocus();
    return;
}
if(limite.getText().equals("")){
    JOptionPane.showMessageDialog(null,"EL ITBIS ESTA EN BLANCO. EJEMPLO: 18");
    limite.requestFocus();
    return;
}
if(reorden.getText().equals("")){
    JOptionPane.showMessageDialog(null,"EL REORDEN ESTA EN BLANCO");
    reorden.requestFocus();
    return;
}
if(id_ncf.getText().equals("")){
    JOptionPane.showMessageDialog(null,"DEBE SELECCIONAR UN TIPO DE ARTICULO");
    jComboBox1.requestFocus();
    return;
}

try {
    PreparedStatement psu = cn.prepareStatement("UPDATE articulo SET descripcion='"+num_inicial.getText()+"',cantidad='"+cantidad.getText()+"',precio_compra='"+fecha.getText()+"',precio_venta='"+incremento.getText()+"',itbis='"+limite.getText()+"',reorden='"+reorden.getText()+"',id_tipo_articulo='"+id_ncf.getText()+"' where codigo='"+num_constante.getText()+"'");
    
    psu.executeUpdate();
JOptionPane.showMessageDialog(null,"DATOS MODIFICADOS");
} catch (SQLException ex) {
    Logger.getLogger(registro_ncf.class.getName())
          .log(Level.SEVERE, null, ex);
}
cargar_datos();
    

    }//GEN-LAST:event_jButton4ActionPerformed

    private void t_datos222MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_t_datos222MouseClicked
                                     

int fila = t_datos222.getSelectedRow();
if (fila >= 0) {
    num_constante.setText(t_datos222.getValueAt(fila, 0).toString());
    num_inicial.setText(t_datos222.getValueAt(fila, 1).toString());
    cantidad.setText(t_datos222.getValueAt(fila, 2).toString());
    fecha.setText(t_datos222.getValueAt(fila, 3).toString());
    incremento.setText(t_datos222.getValueAt(fila, 4).toString());
    limite.setText(t_datos222.getValueAt(fila, 5).toString());
    reorden.setText(t_datos222.getValueAt(fila, 6).toString());
   
    if (factura_padre != null) {
        factura_padre.buscar_articulo.setText(num_constante.getText());
        this.dispose();
    }
}

    }//GEN-LAST:event_t_datos222MouseClicked

    private void formWindowActivated(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowActivated
buscar.requestFocus();        // TODO add your handling code here:
    }//GEN-LAST:event_formWindowActivated

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
nuevo();        // TODO add your handling code here:
    }//GEN-LAST:event_jButton2ActionPerformed

    private void limiteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_limiteActionPerformed
if(limite.getText().equals("")){
        JOptionPane.showMessageDialog(null,"EL ITBIS ESTA EN BLANCO");
       limite.requestFocus();  
        return;
    }     
reorden.requestFocus();// TODO add your handling code here:
    }//GEN-LAST:event_limiteActionPerformed

    private void id_ncfActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_id_ncfActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_id_ncfActionPerformed

    private void jComboBox1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBox1ActionPerformed


    String informacion_combo = "";
    informacion_combo = jComboBox1.getSelectedItem().toString();
    String[] arrayInformacion_combo = informacion_combo.split("-");

    id_tipo_articulo = arrayInformacion_combo[0];
    descripcion1 = arrayInformacion_combo[1];

    id_ncf.setText(id_tipo_articulo);
    v2.setText(descripcion1);

        // TODO add your handling code here:
    }//GEN-LAST:event_jComboBox1ActionPerformed

    private void id_ncfKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_id_ncfKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_id_ncfKeyPressed

    private void id_ncfMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_id_ncfMouseClicked
     // TODO add your handling code here:
    }//GEN-LAST:event_id_ncfMouseClicked

   
    public static void main(String args[]) {
       
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new registro_ncf().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField cantidad;
    private javax.swing.JTextField fecha;
    private javax.swing.JTextField id_ncf;
    private javax.swing.JTextField incremento;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField limite;
    private javax.swing.JTextField num_constante;
    private javax.swing.JTextField num_inicial;
    private javax.swing.JTable t_datos222;
    // End of variables declaration//GEN-END:variables
factura factura_padre = null;
    conectar cc= new conectar();
    Connection cn = cc.conexion();

}
*/