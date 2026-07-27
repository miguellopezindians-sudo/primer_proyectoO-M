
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


public class tipo_articulo extends javax.swing.JFrame {
//variables publicas.
    
    public tipo_articulo() {
         //inicia.
        initComponents();
       cargar_datos();
        buscar2.requestFocus();
    }
    public tipo_articulo(factura f) {
    initComponents();
    
    buscar2.requestFocus();
    factura_padre = f;
}
    public tipo_articulo(registro_articulo2 r) {      
    initComponents();
    cargar_datos();
    buscar2.requestFocus();
    registro_padre = r;
}
    // las funciones.
    void nuevo(){
        id_tipo_articulo.setText("");
        descripcion1.setText("");
       
        id_tipo_articulo.requestFocus(); 
    }
   void filtrar(String valor){
    DefaultTableModel modelo2 = (DefaultTableModel)tabla1.getModel();
    modelo2.setRowCount(0);

    String[] registros = new String[2];  // ✅ Cambiar de 8 a 2
    String sql = "SELECT id_tipo_articulo, descripcion1 FROM tipo_articulo WHERE UPPER(id_tipo_articulo) LIKE UPPER('%"+valor+"%') OR UPPER(descripcion1) LIKE UPPER('%"+valor+"%')";
    // ✅ Agregar descripcion al SELECT

    try {
        Statement st = cn.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while(rs.next()){
            registros[0] = rs.getString("id_tipo_articulo");
            registros[1] = rs.getString("descripcion1");  // ✅ Ahora sí existe en el SELECT
           
            modelo2.addRow(registros);
        }
    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(null,ex);
    }        
}
    void cargar_datos(){
DefaultTableModel modelo2 = (DefaultTableModel)tabla1.getModel();
modelo2.getDataVector().clear();

String[] registros = new String[8];
String sql = "SELECT id_tipo_articulo,descripcion1 FROM tipo_articulo";

try {
    Statement st = cn.createStatement();
    ResultSet rs = st.executeQuery(sql);

    while(rs.next()){
       registros[0] = rs.getString("id_tipo_articulo");
        registros[1] = rs.getString("descripcion1");
        
        modelo2.addRow(registros);
    }
    tabla1.setModel(modelo2);
} catch (SQLException ex) {
    JOptionPane.showMessageDialog(null,ex);
}
    }
   
    void buscar2(){

String[] registros = new String[8];
String sql = "SELECT id_tipo_articulo,descripcion1 FROM tipo_articulo where id_tipo_articulo='"+id_tipo_articulo.getText()+"'";
try {
    Statement st = cn.createStatement();
    ResultSet rs = st.executeQuery(sql);
    
    while(rs.next()){
        registros[0] = rs.getString("id_tipo_articulo");
        registros[1] = rs.getString("descripcion1");
    
        
       
    }
  descripcion1.setText(registros[1]);
  
  
} catch (SQLException ex){
    JOptionPane.showMessageDialog(null,ex);
}
        
    }
    void limpiar(){
        id_tipo_articulo.setText("");
        descripcion1.setText("");
     
        id_tipo_articulo.requestFocus();
    }
    
    void limpiar2(){
        //codigo.setText("");
        descripcion1.setText("");
        
        id_tipo_articulo.requestFocus();
    }
void guardar(){
    
    try {
    String sql225="";
    sql225= "INSERT INTO tipo_articulo(id_tipo_articulo,descripcion1) VALUES ('"+id_tipo_articulo.getText()+"','"+descripcion1.getText()+"')";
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
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        id_tipo_articulo = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        descripcion1 = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        buscar2 = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        tabla1 = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("REGISTRO DE ARTICULO");
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowActivated(java.awt.event.WindowEvent evt) {
                formWindowActivated(evt);
            }
        });

        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder("TIPO ARTICULO"));

        id_tipo_articulo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                id_tipo_articuloActionPerformed(evt);
            }
        });

        jLabel1.setForeground(new java.awt.Color(0, 153, 153));
        jLabel1.setText("ID TIPO ARTICULO");

        jLabel4.setForeground(new java.awt.Color(0, 153, 153));
        jLabel4.setText("DESCRIPCION");

        descripcion1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                descripcion1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(descripcion1, javax.swing.GroupLayout.DEFAULT_SIZE, 188, Short.MAX_VALUE)
                    .addComponent(id_tipo_articulo))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 19, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(id_tipo_articulo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(21, 21, 21)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(descripcion1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jLabel7.setForeground(new java.awt.Color(0, 153, 153));
        jLabel7.setText("BUSCAR EL TIPO DE ARTICULO POR CODIGO Y TIPO");

        buscar2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                buscar2ActionPerformed(evt);
            }
        });
        buscar2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                buscar2KeyReleased(evt);
            }
        });

        jButton1.setBackground(new java.awt.Color(0, 153, 153));
        jButton1.setText("GUARDAR");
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

        tabla1.setForeground(new java.awt.Color(0, 153, 153));
        tabla1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "CODIGO", "DESCRIPCION"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tabla1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tabla1MouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(tabla1);
        if (tabla1.getColumnModel().getColumnCount() > 0) {
            tabla1.getColumnModel().getColumn(0).setMinWidth(300);
            tabla1.getColumnModel().getColumn(0).setMaxWidth(300);
            tabla1.getColumnModel().getColumn(1).setMinWidth(300);
            tabla1.getColumnModel().getColumn(1).setMaxWidth(300);
        }

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(25, 25, 25)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(buscar2, javax.swing.GroupLayout.DEFAULT_SIZE, 310, Short.MAX_VALUE)
                                .addComponent(jButton1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jButton2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jButton4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 310, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 310, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(44, 44, 44)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 597, Short.MAX_VALUE)
                .addGap(47, 47, 47))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(40, 40, 40)
                        .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(buscar2, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jButton1)
                        .addGap(18, 18, 18)
                        .addComponent(jButton2)
                        .addGap(18, 18, 18)
                        .addComponent(jButton4)
                        .addGap(18, 18, 18)
                        .addComponent(jButton3))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(23, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void id_tipo_articuloActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_id_tipo_articuloActionPerformed

    if(id_tipo_articulo.getText().equals("")){
        JOptionPane.showMessageDialog(null,"EL CODIGO ESTA EN BLANCO");
        id_tipo_articulo.requestFocus();
        return;
    }
    limpiar2();
    buscar2();
    descripcion1.requestFocus();

    }//GEN-LAST:event_id_tipo_articuloActionPerformed

    private void descripcion1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_descripcion1ActionPerformed
if(descripcion1.getText().equals("")){
        JOptionPane.showMessageDialog(null,"LA DESCRIPCION ESTA EN BLANCO");
        descripcion1.requestFocus();
        return;
    }
      
               // TODO add your handling code here:
    }//GEN-LAST:event_descripcion1ActionPerformed

    private void buscar2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_buscar2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_buscar2ActionPerformed

    private void buscar2KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_buscar2KeyReleased
filtrar(buscar2.getText());        // TODO add your handling code here:
    }//GEN-LAST:event_buscar2KeyReleased

    private void formWindowActivated(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowActivated
buscar2.requestFocus();        // TODO add your handling code here:
    }//GEN-LAST:event_formWindowActivated

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed

        try {
            java.sql.Statement st = cn.createStatement();
            java.sql.ResultSet rs = st.executeQuery("SELECT id_tipo_articulo FROM tipo_articulo WHERE id_tipo_articulo='"+id_tipo_articulo.getText()+"'");
            if(rs.next()){
                JOptionPane.showMessageDialog(null,"ESE CODIGO YA EXISTE");
                id_tipo_articulo.requestFocus();
                return;
            }
        } catch(SQLException ex){
            JOptionPane.showMessageDialog(null,ex);
        }

        guardar();
        

        // TODO add your handling code here:
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        nuevo();        // TODO add your handling code here:
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        this.dispose();        // TODO add your handling code here:
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
if(descripcion1.getText().equals("")){
    JOptionPane.showMessageDialog(null,"LA DESCRIPCION ESTA EN BLANCO");
    descripcion1.requestFocus();
    return;
}

        try {
            PreparedStatement psu = cn.prepareStatement("UPDATE tipo_articulo SET descripcion1='"+descripcion1.getText()+"' where id_tipo_articulo='"+id_tipo_articulo.getText()+"'");

            psu.executeUpdate();
            JOptionPane.showMessageDialog(null,"DATOS MODIFICADOS");
        } catch (SQLException ex) {
            Logger.getLogger(registro_articulo2.class.getName())
            .log(Level.SEVERE, null, ex);
        }
        
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton4ActionPerformed

    private void tabla1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tabla1MouseClicked
                                  
    int fila = tabla1.getSelectedRow();
    if (fila >= 0) {
        id_tipo_articulo.setText(tabla1.getValueAt(fila, 0).toString());
        descripcion1.setText(tabla1.getValueAt(fila, 1).toString());
        
        if (factura_padre != null) {
            factura_padre.buscar_articulo.setText(id_tipo_articulo.getText());
            this.dispose();
        }

        if (registro_padre != null) {
            registro_padre.setTipoArticulo(id_tipo_articulo.getText(), descripcion1.getText());   // CAMBIO
            this.dispose();
        }
    }  

    }//GEN-LAST:event_tabla1MouseClicked

   
    public static void main(String args[]) {
       
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new tipo_articulo().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField buscar2;
    private javax.swing.JTextField descripcion1;
    private javax.swing.JTextField id_tipo_articulo;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable tabla1;
    // End of variables declaration//GEN-END:variables
factura factura_padre = null;
registro_articulo2 registro_padre = null;
    conectar cc= new conectar();
    Connection cn = cc.conexion();

}
