
package formularios;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.DecimalFormat;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import primer_proyectoo.m.conectar;


public class nomina_empleado extends javax.swing.JFrame {

    public nomina_empleado() {
        initComponents();
        
        //iniciar_datos2();
        buscar1.requestFocus();
        
    }
    void eliminar(){
        id_empleado.setText("");
        nombre1.setText("");
        apellido1.setText("");
        sexo1.setText("");
        sueldo.setText("");
        cargo.setText("");
        seguro.setText("");
        afp.setText("");
        consumo.setText("");
        t_deduccion.setText("");
        s_neto.setText("");
        id_empleado.requestFocus();
    }
     void limpiar(){
          id_empleado.setText("");
        nombre1.setText("");
        apellido1.setText("");
        sexo1.setText("");
        sueldo.setText("");
        cargo.setText("");
        seguro.setText("");
        afp.setText("");
        consumo.setText("");
        id_empleado.requestFocus();
        
    }
     


void llenar_nomina(){
    DefaultTableModel modelo2 = (DefaultTableModel) t_tabla1.getModel();
    DecimalFormat formateador2 = new DecimalFormat("########.##");

    float sueldo2 = Float.parseFloat(sueldo.getText());
    float seguro2 = Float.parseFloat(seguro.getText());
    float afp2 = Float.parseFloat(afp.getText());
    float consumo2 = Float.parseFloat(consumo.getText());

    float t_deduccion2 = seguro2 + afp2 + consumo2;
    float s_neto2 = sueldo2 - t_deduccion2;

    Object[] registros = new Object[11];
    registros[0] = id_empleado.getText();
    registros[1] = nombre1.getText();
    registros[2] = apellido1.getText();
    registros[3] = sexo1.getText();
    registros[4] = sueldo.getText();
    registros[5] = cargo.getText();
    registros[6] = seguro.getText();
    registros[7] = afp.getText();
    registros[8] = consumo.getText();
    registros[9] = formateador2.format(t_deduccion2);
    registros[10] = formateador2.format(s_neto2);

    modelo2.addRow(registros);
    t_tabla1.setModel(modelo2);

    limpiar();
    id_empleado.requestFocus();
}
void guardar2(){
    
    try {
    String sql225="";
    sql225= "INSERT INTO nomina_empleado(id_empleado,nombre1,apellido1,sexo1,sueldo,cargo,seguro,afp,consumo) VALUES ('"+id_empleado.getText()+"','"+nombre1.getText()+"','"+apellido1.getText()+"','"+sexo1.getText()+"','"+sueldo.getText()+"','"+cargo.getText()+"','"+seguro.getText()+"','"+afp.getText()+"','"+consumo.getText()+"')";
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
void iniciar_datos2(){
DefaultTableModel modelo2 = (DefaultTableModel)t_tabla1.getModel();
modelo2.getDataVector().clear();

String[] registros = new String[11];
String sql = "SELECT id_empleado,nombre1,apellido1,sexo1,sueldo,cargo,seguro,afp,consumo FROM nomina_empleado";

try {
    Statement st = cn.createStatement();
    ResultSet rs = st.executeQuery(sql);

    while(rs.next()){
       registros[0] = rs.getString("id_empleado");
        registros[1] = rs.getString("nombre1");
        registros[2] = rs.getString("apellido1");
        registros[3] = rs.getString("sexo1");
        registros[4] = rs.getString("sueldo");
        registros[5] = rs.getString("cargo");
         registros[6] = rs.getString("seguro");
        registros[7] = rs.getString("afp");
        registros[8] = rs.getString("consumo");
        
        float t_deduccion3 = Float.parseFloat(registros[6]) + Float.parseFloat(registros[7]) + Float.parseFloat(registros[8]);
        float s_neto3 = Float.parseFloat(registros[4]) - t_deduccion3;
        registros[9] = String.valueOf(t_deduccion3);
        registros[10] = String.valueOf(s_neto3);
        
        modelo2.addRow(registros);
    }
    t_tabla1.setModel(modelo2);
} catch (SQLException ex) {
    JOptionPane.showMessageDialog(null,ex);
}
    }

void grabar_detalle2(){
    for (int i = 0; i < t_tabla1.getRowCount(); i++) {
        try {
            String sql225 = "INSERT INTO nomina_empleado(id_empleado,nombre1,apellido1,sexo1,sueldo,cargo,seguro,afp,consumo,t_deduccion,s_neto) VALUES(" +
                    "'" + t_tabla1.getValueAt(i, 0).toString() + "', " +
                    "'" + t_tabla1.getValueAt(i, 1).toString() + "', " +
                    "'" + t_tabla1.getValueAt(i, 2).toString() + "', " +
                    "'" + t_tabla1.getValueAt(i, 3).toString() + "', " +
                    "'" + t_tabla1.getValueAt(i, 4).toString() + "', " +
                    "'" + t_tabla1.getValueAt(i, 5).toString() + "', " +
                    "'" + t_tabla1.getValueAt(i, 6).toString() + "', " +
                    "'" + t_tabla1.getValueAt(i, 7).toString() + "', " +
                    "'" + t_tabla1.getValueAt(i, 8).toString() + "', " +
                    "'" + t_tabla1.getValueAt(i, 9).toString() + "', " +
                    "'" + t_tabla1.getValueAt(i, 10).toString() + "')";

            PreparedStatement psz2 = cn.prepareStatement(sql225);
            int n = psz2.executeUpdate();

        } catch(SQLException ex){
            JOptionPane.showMessageDialog(null, ex);
        }
    }
}
void sumar_nomina(){
    DecimalFormat formateador = new DecimalFormat("#,###,###.##");
    DecimalFormat formateador2 = new DecimalFormat("########.##");

    float total_deduccion2 = 0;
    float total_neto2 = 0;

    for(int i=0; i<t_tabla1.getRowCount(); i++){

        Object val9 = t_tabla1.getValueAt(i, 9);
        String jded = (val9 != null && !val9.toString().isEmpty()) ? val9.toString() : "0";
        try { total_deduccion2 += Float.parseFloat(jded); } catch(NumberFormatException e){}

        Object val10 = t_tabla1.getValueAt(i, 10);
        String jneto = (val10 != null && !val10.toString().isEmpty()) ? val10.toString() : "0";
        try { total_neto2 += Float.parseFloat(jneto); } catch(NumberFormatException e){}
    }

    t_deduccion.setText(formateador.format(total_deduccion2));   
    s_neto.setText(formateador.format(total_neto2));              

    t_deduccion_guardar = formateador2.format(total_deduccion2);  
    s_neto_guardar = formateador2.format(total_neto2);          
}


void buscar1(){

String[] registros = new String[12];
String sql = "SELECT id_empleado,nombre1,apellido1,sexo1,sueldo,cargo,seguro,afp,consumo,t_deduccion,s_neto FROM nomina_empleado where id_empleado='"+id_empleado.getText()+"'";
try {
    Statement st = cn.createStatement();
    ResultSet rs = st.executeQuery(sql);
    
    while(rs.next()){
        registros[0] = rs.getString("id_empleado");
        registros[1] = rs.getString("nombre1");
        registros[2] = rs.getString("apellido1");
        registros[3] = rs.getString("sexo1");
         registros[4] = rs.getString("sueldo");
        registros[5] = rs.getString("cargo");
         registros[6] = rs.getString("seguro");
         registros[7] = rs.getString("afp");
        registros[8] = rs.getString("consumo");
        registros[9] = rs.getString("t_deduccion");
              registros[10] = rs.getString("s_neto");
        
       
    }
  nombre1.setText(registros[1]);
  apellido1.setText(registros[2]);
  sexo1.setText(registros[3]);
  sueldo.setText(registros[4]);
  cargo.setText(registros[5]);
  seguro.setText(registros[6]);
  afp.setText(registros[7]);
  consumo.setText(registros[8]);
 
  
} catch (SQLException ex){
    JOptionPane.showMessageDialog(null,ex);
}
        
    }
void filtrar1(String valor){
    DefaultTableModel modelo2 = (DefaultTableModel)t_tabla1.getModel();
    modelo2.setRowCount(0);

    String[] registros = new String[12];
    String sql = "SELECT id_empleado,nombre1,apellido1,sexo1,sueldo,cargo,seguro,afp,consumo,t_deduccion,s_neto FROM nomina_empleado WHERE UPPER(id_empleado) LIKE UPPER('%"+valor+"%') OR UPPER(nombre1) LIKE UPPER('%"+valor+"%')";

    try {
        Statement st = cn.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while(rs.next()){
            registros[0] = rs.getString("id_empleado");
            registros[1] = rs.getString("nombre1");
            registros[2] = rs.getString("apellido1");
            registros[3] = rs.getString("sexo1");
             registros[4] = rs.getString("sueldo");
              registros[5] = rs.getString("cargo");
              registros[6] = rs.getString("seguro");
             registros[7] = rs.getString("afp");
              registros[8] = rs.getString("consumo");
              registros[9] = rs.getString("t_deduccion");
              registros[10] = rs.getString("s_neto");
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
        id_empleado = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        nombre1 = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        apellido1 = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        sexo1 = new javax.swing.JTextField();
        jButton3 = new javax.swing.JButton();
        jLabel6 = new javax.swing.JLabel();
        buscar1 = new javax.swing.JTextField();
        jButton6 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        t_tabla1 = new javax.swing.JTable();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        sueldo = new javax.swing.JTextField();
        cargo = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        seguro = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        afp = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        consumo = new javax.swing.JTextField();
        jLabel12 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        t_deduccion = new javax.swing.JTextField();
        s_neto = new javax.swing.JTextField();
        jButton5 = new javax.swing.JButton();
        jButton7 = new javax.swing.JButton();
        jButton8 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        id_empleado.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                id_empleadoMouseClicked(evt);
            }
        });
        id_empleado.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                id_empleadoActionPerformed(evt);
            }
        });

        jLabel3.setForeground(new java.awt.Color(0, 153, 153));
        jLabel3.setText("NOMBRE");

        nombre1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                nombre1ActionPerformed(evt);
            }
        });

        jLabel4.setForeground(new java.awt.Color(0, 153, 153));
        jLabel4.setText("APELLIDO");

        apellido1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                apellido1ActionPerformed(evt);
            }
        });

        jLabel5.setForeground(new java.awt.Color(0, 153, 153));
        jLabel5.setText("SEXO");

        sexo1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                sexo1ActionPerformed(evt);
            }
        });

        jButton3.setBackground(new java.awt.Color(0, 153, 153));
        jButton3.setText("LIMPIAR");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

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

        jButton6.setBackground(new java.awt.Color(0, 153, 153));
        jButton6.setText("SALIR DE LA APLICACION");
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });

        t_tabla1.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        t_tabla1.setForeground(new java.awt.Color(0, 153, 153));
        t_tabla1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID EMPLEADO", "NOMBRE", "APELLIDO", "SEXO", "SUELDO", "CARGO", "SEGURO", "AFP", "CONSUMO", "t_deduccion", "s_neto"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        t_tabla1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                t_tabla1MouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(t_tabla1);
        if (t_tabla1.getColumnModel().getColumnCount() > 0) {
            t_tabla1.getColumnModel().getColumn(0).setMinWidth(60);
            t_tabla1.getColumnModel().getColumn(0).setMaxWidth(60);
            t_tabla1.getColumnModel().getColumn(1).setMinWidth(150);
            t_tabla1.getColumnModel().getColumn(1).setMaxWidth(150);
            t_tabla1.getColumnModel().getColumn(2).setMinWidth(150);
            t_tabla1.getColumnModel().getColumn(2).setMaxWidth(150);
            t_tabla1.getColumnModel().getColumn(3).setMinWidth(80);
            t_tabla1.getColumnModel().getColumn(3).setMaxWidth(80);
            t_tabla1.getColumnModel().getColumn(4).setMinWidth(100);
            t_tabla1.getColumnModel().getColumn(4).setMaxWidth(100);
            t_tabla1.getColumnModel().getColumn(5).setMinWidth(150);
            t_tabla1.getColumnModel().getColumn(5).setMaxWidth(150);
            t_tabla1.getColumnModel().getColumn(6).setMinWidth(100);
            t_tabla1.getColumnModel().getColumn(6).setMaxWidth(100);
            t_tabla1.getColumnModel().getColumn(7).setMinWidth(100);
            t_tabla1.getColumnModel().getColumn(7).setMaxWidth(100);
            t_tabla1.getColumnModel().getColumn(8).setMinWidth(100);
            t_tabla1.getColumnModel().getColumn(8).setMaxWidth(100);
            t_tabla1.getColumnModel().getColumn(9).setMinWidth(100);
            t_tabla1.getColumnModel().getColumn(9).setMaxWidth(100);
            t_tabla1.getColumnModel().getColumn(10).setMinWidth(100);
            t_tabla1.getColumnModel().getColumn(10).setMaxWidth(100);
        }

        jLabel7.setForeground(new java.awt.Color(0, 153, 153));
        jLabel7.setText("ID EMPLEADO");

        jLabel8.setForeground(new java.awt.Color(0, 153, 153));
        jLabel8.setText("SUELDO");

        sueldo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                sueldoActionPerformed(evt);
            }
        });

        cargo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cargoActionPerformed(evt);
            }
        });

        jLabel9.setForeground(new java.awt.Color(0, 153, 153));
        jLabel9.setText("CARGO");

        seguro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                seguroActionPerformed(evt);
            }
        });

        jLabel10.setForeground(new java.awt.Color(0, 153, 153));
        jLabel10.setText("SEGURO");

        afp.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                afpActionPerformed(evt);
            }
        });

        jLabel11.setForeground(new java.awt.Color(0, 153, 153));
        jLabel11.setText("AFP");

        consumo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                consumoActionPerformed(evt);
            }
        });

        jLabel12.setForeground(new java.awt.Color(0, 153, 153));
        jLabel12.setText("CONSUMO");

        jLabel1.setForeground(new java.awt.Color(0, 153, 153));
        jLabel1.setText("S NETO");

        jLabel2.setForeground(new java.awt.Color(0, 153, 153));
        jLabel2.setText("T DEDUCCION");

        s_neto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                s_netoActionPerformed(evt);
            }
        });

        jButton5.setBackground(new java.awt.Color(0, 153, 153));
        jButton5.setText("GUARDAR");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });

        jButton7.setBackground(new java.awt.Color(0, 153, 153));
        jButton7.setText("MODIFICAR NOMINA");
        jButton7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton7ActionPerformed(evt);
            }
        });

        jButton8.setBackground(new java.awt.Color(0, 153, 153));
        jButton8.setText("ELIMINAR NOMINA");
        jButton8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton8ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel10)
                        .addGap(48, 48, 48)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(consumo, javax.swing.GroupLayout.DEFAULT_SIZE, 139, Short.MAX_VALUE)
                            .addComponent(afp)
                            .addComponent(seguro, javax.swing.GroupLayout.Alignment.TRAILING)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3)
                            .addComponent(jLabel5)
                            .addComponent(jLabel4)
                            .addComponent(jLabel7))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(cargo, javax.swing.GroupLayout.DEFAULT_SIZE, 139, Short.MAX_VALUE)
                            .addComponent(sueldo)
                            .addComponent(sexo1)
                            .addComponent(apellido1)
                            .addComponent(nombre1)
                            .addComponent(id_empleado)))
                    .addComponent(jLabel8)
                    .addComponent(jLabel9)
                    .addComponent(jLabel11)
                    .addComponent(jLabel12)
                    .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 222, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(4, 4, 4)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jButton7, javax.swing.GroupLayout.PREFERRED_SIZE, 218, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jButton6, javax.swing.GroupLayout.PREFERRED_SIZE, 218, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jButton8, javax.swing.GroupLayout.PREFERRED_SIZE, 218, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(36, 36, 36)
                        .addComponent(jLabel6)
                        .addGap(18, 18, 18)
                        .addComponent(buscar1, javax.swing.GroupLayout.PREFERRED_SIZE, 433, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jButton5, javax.swing.GroupLayout.PREFERRED_SIZE, 222, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(740, 740, 740)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(s_neto, javax.swing.GroupLayout.PREFERRED_SIZE, 122, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 88, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(18, 18, 18)
                                        .addComponent(t_deduccion, javax.swing.GroupLayout.PREFERRED_SIZE, 122, javax.swing.GroupLayout.PREFERRED_SIZE))))
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 1190, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(44, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(buscar1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel6))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 513, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(t_deduccion, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(s_neto, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(jButton5, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(307, 307, 307))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(id_empleado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel7))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(nombre1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(apellido1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(sexo1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(11, 11, 11)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(sueldo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel9)
                    .addComponent(cargo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel10)
                    .addComponent(seguro, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel11)
                    .addComponent(afp, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel12)
                    .addComponent(consumo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(206, 206, 206)
                .addComponent(jButton3)
                .addGap(18, 18, 18)
                .addComponent(jButton6)
                .addGap(18, 18, 18)
                .addComponent(jButton7)
                .addGap(18, 18, 18)
                .addComponent(jButton8)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 752, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void id_empleadoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_id_empleadoActionPerformed
if(id_empleado.getText().equals("")){
        JOptionPane.showMessageDialog(null,"EL ID DEL EMPLEADO ESTA EN BLANCO");
        id_empleado.requestFocus();
        return;
}       
        nombre1.requestFocus();
                 
    }//GEN-LAST:event_id_empleadoActionPerformed

    private void nombre1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nombre1ActionPerformed
if(nombre1.getText().equals("")){
        JOptionPane.showMessageDialog(null,"EL NOMBRE ESTA EN BLANCO");
        nombre1.requestFocus();
        return;
}        
apellido1.requestFocus();
    }//GEN-LAST:event_nombre1ActionPerformed

    private void apellido1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_apellido1ActionPerformed
if(apellido1.getText().equals("")){
        JOptionPane.showMessageDialog(null,"EL APELLIDO ESTA EN BLANCO");
        apellido1.requestFocus();
        return;
}       
sexo1.requestFocus();
    }//GEN-LAST:event_apellido1ActionPerformed

    private void sexo1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_sexo1ActionPerformed
if(sexo1.getText().equals("")){
        JOptionPane.showMessageDialog(null,"EL SEXO ESTA EN BLANCO");
        sexo1.requestFocus();
        return;
}         
sueldo.requestFocus();
    }//GEN-LAST:event_sexo1ActionPerformed

    private void buscar1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_buscar1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_buscar1ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
limpiar();        // TODO add your handling code here:
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
this.dispose();        // TODO add your handling code here:
    }//GEN-LAST:event_jButton6ActionPerformed

    private void t_tabla1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_t_tabla1MouseClicked
 int fila = t_tabla1.getSelectedRow();
        if (fila >= 0) {
        id_empleado.setText(t_tabla1.getValueAt(fila, 0).toString());
        nombre1.setText(t_tabla1.getValueAt(fila, 1).toString());
        apellido1.setText(t_tabla1.getValueAt(fila, 2).toString());
        sexo1.setText(t_tabla1.getValueAt(fila, 3).toString());
        sueldo.setText(t_tabla1.getValueAt(fila, 4).toString());
        cargo.setText(t_tabla1.getValueAt(fila, 5).toString());
        seguro.setText(t_tabla1.getValueAt(fila, 6).toString());
        afp.setText(t_tabla1.getValueAt(fila, 7).toString());
        consumo.setText(t_tabla1.getValueAt(fila, 8).toString());
        t_deduccion.setText(t_tabla1.getValueAt(fila, 9).toString());
        s_neto.setText(t_tabla1.getValueAt(fila, 10).toString());
        
    }
    }//GEN-LAST:event_t_tabla1MouseClicked

    private void buscar1KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_buscar1KeyReleased
filtrar1(buscar1.getText());         // TODO add your handling code here:
    }//GEN-LAST:event_buscar1KeyReleased

    private void sueldoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_sueldoActionPerformed
if(sueldo.getText().equals("")){
        JOptionPane.showMessageDialog(null,"EL SUELDO ESTA EN BLANCO");
        sueldo.requestFocus();
        return;
}       
        cargo.requestFocus();
                    
    }//GEN-LAST:event_sueldoActionPerformed

    private void cargoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cargoActionPerformed
if(cargo.getText().equals("")){
        JOptionPane.showMessageDialog(null,"EL CARGO ESTA EN BLANCO");
        cargo.requestFocus();
        return;
}       
        
        seguro.requestFocus();
    }//GEN-LAST:event_cargoActionPerformed

    private void seguroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_seguroActionPerformed
if(seguro.getText().equals("")){
        JOptionPane.showMessageDialog(null,"EL SEGURO ESTA EN BLANCO");
        seguro.requestFocus();
        return;
}       
        
        afp.requestFocus();        // TODO add your handling code here:
    }//GEN-LAST:event_seguroActionPerformed

    private void afpActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_afpActionPerformed
if(afp.getText().equals("")){
        JOptionPane.showMessageDialog(null,"EL AFP ESTA EN BLANCO");
        afp.requestFocus();
        return;
}       
        
        consumo.requestFocus();        // TODO add your handling code here:
    }//GEN-LAST:event_afpActionPerformed

    private void consumoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_consumoActionPerformed
if(consumo.getText().equals("")){
        JOptionPane.showMessageDialog(null,"EL CONSUMO ESTA EN BLANCO");
        consumo.requestFocus();
        return;
}       
        llenar_nomina();
        sumar_nomina();
        
    }//GEN-LAST:event_consumoActionPerformed

    private void s_netoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_s_netoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_s_netoActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
                                       

    
        grabar_detalle2();
      JOptionPane.showMessageDialog(null,"GUARDADO CON EXITO");
      iniciar_datos2();
    
    }//GEN-LAST:event_jButton5ActionPerformed

    private void id_empleadoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_id_empleadoMouseClicked
 registrar_empleado f = new registrar_empleado();
    f.setVisible(true);
          // TODO add your handling code here:
    }//GEN-LAST:event_id_empleadoMouseClicked

    private void jButton7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton7ActionPerformed
if(nombre1.getText().equals("")){
    JOptionPane.showMessageDialog(null,"EL NOMBRE ESTA EN BLANCO");
    nombre1.requestFocus();
    return;
}
if(apellido1.getText().equals("")){
    JOptionPane.showMessageDialog(null,"EL APELLIDO ESTA EN BLANCO");
    apellido1.requestFocus();
    return;
}
if(sexo1.getText().equals("")){
    JOptionPane.showMessageDialog(null,"EL SEXO ESTA EN BLANCO");
    sexo1.requestFocus();
    return;
}
if(sueldo.getText().equals("")){
    JOptionPane.showMessageDialog(null,"EL SUELDO ESTA EN BLANCO");
    sueldo.requestFocus();
    return;
}
if(cargo.getText().equals("")){
    JOptionPane.showMessageDialog(null,"EL CARGO ESTA EN BLANCO");
    cargo.requestFocus();
    return;
}
if(seguro.getText().equals("")){
    JOptionPane.showMessageDialog(null,"EL SEGURO ESTA EN BLANCO");
    seguro.requestFocus();
    return;
}
if(afp.getText().equals("")){
    JOptionPane.showMessageDialog(null,"EL AFP ESTA EN BLANCO");
    afp.requestFocus();
    return;
}
if(consumo.getText().equals("")){
    JOptionPane.showMessageDialog(null,"EL CONSUMO ESTA EN BLANCO");
    consumo.requestFocus();
    return;
}
        try {
    PreparedStatement psu = cn.prepareStatement("UPDATE nomina_empleado SET nombre1='"+nombre1.getText()+"',apellido1='"+apellido1.getText()+"',sexo1='"+sexo1.getText()+"',sueldo='"+sueldo.getText()+"',cargo='"+cargo.getText()+"',seguro='"+seguro.getText()+"',afp='"+afp.getText()+"',consumo='"+consumo.getText()+"' where id_empleado='"+id_empleado.getText()+"'");
    
    psu.executeUpdate();
JOptionPane.showMessageDialog(null,"DATOS MODIFICADOS");
} catch (SQLException ex) {
    Logger.getLogger(nomina_empleado.class.getName())
          .log(Level.SEVERE, null, ex);
}     
iniciar_datos2();        // TODO add your handling code here:
    }//GEN-LAST:event_jButton7ActionPerformed

    private void jButton8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton8ActionPerformed
try {
    PreparedStatement psu = cn.prepareStatement("DELETE from nomina_empleado where id_empleado='"+id_empleado.getText()+"'");
    
    psu.executeUpdate();
JOptionPane.showMessageDialog(null,"DATOS ELIMINADOS");
} catch (SQLException ex) {
    Logger.getLogger(registrar_empleado.class.getName())
          .log(Level.SEVERE, null, ex);
}

 eliminar();        // TODO add your handling code here:
    }//GEN-LAST:event_jButton8ActionPerformed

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
            java.util.logging.Logger.getLogger(nomina_empleado.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(nomina_empleado.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(nomina_empleado.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(nomina_empleado.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new nomina_empleado().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField afp;
    public static javax.swing.JTextField apellido1;
    public static javax.swing.JTextField buscar1;
    public static javax.swing.JTextField cargo;
    private javax.swing.JTextField consumo;
    public static javax.swing.JTextField id_empleado;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JButton jButton7;
    private javax.swing.JButton jButton8;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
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
    public static javax.swing.JTextField nombre1;
    private javax.swing.JTextField s_neto;
    private javax.swing.JTextField seguro;
    public static javax.swing.JTextField sexo1;
    public static javax.swing.JTextField sueldo;
    private javax.swing.JTextField t_deduccion;
    private javax.swing.JTable t_tabla1;
    // End of variables declaration//GEN-END:variables
 conectar cc= new conectar();
    Connection cn = cc.conexion();
    String t_deduccion_guardar="", s_neto_guardar="";
}
