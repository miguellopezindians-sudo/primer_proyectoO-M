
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


public class mantenimiento_ncf extends javax.swing.JFrame {
//variables publicas.
    
    public mantenimiento_ncf() {
         //inicia.
        initComponents();
       cargar_datos();
        buscar2.requestFocus();
    }
    public mantenimiento_ncf(factura f) {
    initComponents();
    
    buscar2.requestFocus();
    factura_padre = f;
}
    // las funciones.
    void nuevo(){
        id_ncf.setText("");
        des_ncf.setText("");
       
        id_ncf.requestFocus(); 
    }
   void filtrar(String valor){
    DefaultTableModel modelo2 = (DefaultTableModel)tabla5.getModel();
    modelo2.setRowCount(0);

    String[] registros = new String[2];  // ✅ Cambiar de 8 a 2
    String sql = "SELECT id_ncf,des_ncf FROM tipo_ncf WHERE UPPER(id_ncf) LIKE UPPER('%"+valor+"%') OR UPPER(des_ncf) LIKE UPPER('%"+valor+"%')";
    

    try {
        Statement st = cn.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while(rs.next()){
            registros[0] = rs.getString("id_ncf");
            registros[1] = rs.getString("des_ncf");  
           
            modelo2.addRow(registros);
        }
    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(null,ex);
    }        
}
    void cargar_datos(){
DefaultTableModel modelo2 = (DefaultTableModel)tabla5.getModel();
modelo2.getDataVector().clear();

String[] registros = new String[8];
String sql = "SELECT id_ncf,des_ncf FROM tipo_ncf";

try {
    Statement st = cn.createStatement();
    ResultSet rs = st.executeQuery(sql);

    while(rs.next()){
       registros[0] = rs.getString("id_ncf");
        registros[1] = rs.getString("des_ncf");
        
        modelo2.addRow(registros);
    }
    tabla5.setModel(modelo2);
} catch (SQLException ex) {
    JOptionPane.showMessageDialog(null,ex);
}
    }
   
    void buscar2(){

String[] registros = new String[8];
String sql = "SELECT id_ncf,des_ncf FROM tipo_ncf where id_ncf='"+id_ncf.getText()+"'";
try {
    Statement st = cn.createStatement();
    ResultSet rs = st.executeQuery(sql);
    
    while(rs.next()){
        registros[0] = rs.getString("id_ncf");
        registros[1] = rs.getString("des_ncf");
    
        
       
    }
  des_ncf.setText(registros[1]);
  
  
} catch (SQLException ex){
    JOptionPane.showMessageDialog(null,ex);
}
        
    }
    void limpiar(){
        id_ncf.setText("");
        des_ncf.setText("");
     
        id_ncf.requestFocus();
    }
    
    void limpiar2(){
        //codigo.setText("");
        des_ncf.setText("");
        
        id_ncf.requestFocus();
    }
void guardar(){
    
    try {
    String sql225="";
    sql225= "INSERT INTO tipo_ncf(id_ncf,des_ncf) VALUES ('"+id_ncf.getText()+"','"+des_ncf.getText()+"')";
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
        id_ncf = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        des_ncf = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        buscar2 = new javax.swing.JTextField();
        jPanel2 = new javax.swing.JPanel();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        tabla5 = new javax.swing.JTable();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("REGISTRO DE ARTICULO");
        setBackground(new java.awt.Color(204, 204, 204));
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowActivated(java.awt.event.WindowEvent evt) {
                formWindowActivated(evt);
            }
        });

        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder("REGISTRAR NCF"));

        id_ncf.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                id_ncfActionPerformed(evt);
            }
        });

        jLabel1.setForeground(new java.awt.Color(0, 153, 153));
        jLabel1.setText("ID NCF");

        jLabel4.setForeground(new java.awt.Color(0, 153, 153));
        jLabel4.setText("DESCRIPCION");

        des_ncf.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                des_ncfActionPerformed(evt);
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
                    .addComponent(des_ncf, javax.swing.GroupLayout.DEFAULT_SIZE, 188, Short.MAX_VALUE)
                    .addComponent(id_ncf))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 19, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(id_ncf, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(21, 21, 21)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(des_ncf, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jLabel7.setForeground(new java.awt.Color(0, 153, 153));
        jLabel7.setText("BUSCAR NCF");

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

        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder("TIPOS NCF"));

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

        tabla5.setBackground(new java.awt.Color(0, 153, 153));
        tabla5.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "CODIGO", "TIPO NCF"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tabla5.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tabla5MouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(tabla5);
        if (tabla5.getColumnModel().getColumnCount() > 0) {
            tabla5.getColumnModel().getColumn(0).setMinWidth(300);
            tabla5.getColumnModel().getColumn(0).setMaxWidth(300);
            tabla5.getColumnModel().getColumn(1).setMinWidth(300);
            tabla5.getColumnModel().getColumn(1).setMaxWidth(300);
        }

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

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 600, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(jButton4, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jButton1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 289, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 310, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 310, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton1)
                    .addComponent(jButton2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton4)
                    .addComponent(jButton3))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(buscar2, javax.swing.GroupLayout.PREFERRED_SIZE, 310, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 310, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(18, 18, 18)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(27, 27, 27)
                        .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(buscar2, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(79, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void id_ncfActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_id_ncfActionPerformed

    if(id_ncf.getText().equals("")){
        JOptionPane.showMessageDialog(null,"EL ID DEL COMPROBANTE ESTA EN BLANCO");
        id_ncf.requestFocus();
        return;
    }
    limpiar2();
    buscar2();
    des_ncf.requestFocus();

    }//GEN-LAST:event_id_ncfActionPerformed

    private void des_ncfActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_des_ncfActionPerformed
if(des_ncf.getText().equals("")){
        JOptionPane.showMessageDialog(null,"LA DESCRIPCION DEL COMPROBANTE ESTA EN BLANCO");
        des_ncf.requestFocus();
        return;
    }
      
               // TODO add your handling code here:
    }//GEN-LAST:event_des_ncfActionPerformed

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
            java.sql.ResultSet rs = st.executeQuery("SELECT id_ncf FROM tipo_ncf WHERE id_ncf='"+id_ncf.getText()+"'");
            if(rs.next()){
                JOptionPane.showMessageDialog(null,"ESE CODIGO YA EXISTE");
                id_ncf.requestFocus();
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
if(des_ncf.getText().equals("")){
    JOptionPane.showMessageDialog(null,"LA DESCRIPCION ESTA EN BLANCO");
    des_ncf.requestFocus();
    return;
}

        try {
            PreparedStatement psu = cn.prepareStatement("UPDATE tipo_ncf SET des_ncf='"+des_ncf.getText()+"' where id_ncf='"+id_ncf.getText()+"'");

            psu.executeUpdate();
            JOptionPane.showMessageDialog(null,"DATOS MODIFICADOS");
        } catch (SQLException ex) {
            Logger.getLogger(registro_articulo2.class.getName())
            .log(Level.SEVERE, null, ex);
        }
        
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton4ActionPerformed

    private void tabla5MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tabla5MouseClicked
int fila = tabla5.getSelectedRow();
    if (fila >= 0) {
        id_ncf.setText(tabla5.getValueAt(fila, 0).toString());
        des_ncf.setText(tabla5.getValueAt(fila, 1).toString());
        
        if (factura_padre != null) {
            factura_padre.setNcf(id_ncf.getText(), des_ncf.getText());   
            this.dispose();
        }
    }  
    }//GEN-LAST:event_tabla5MouseClicked

   
    public static void main(String args[]) {
       
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new mantenimiento_ncf().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField buscar2;
    private javax.swing.JTextField des_ncf;
    private javax.swing.JTextField id_ncf;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable tabla5;
    // End of variables declaration//GEN-END:variables
factura factura_padre = null;
    conectar cc= new conectar();
    Connection cn = cc.conexion();

}
