
package formularios;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.logging.Level;
import java.util.logging.Logger;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.engine.util.JRLoader;
import net.sf.jasperreports.view.JasperViewer;
import primer_proyectoo.m.conectar;
import primer_proyectoo.m.lista_articulo;


public class factura extends javax.swing.JFrame {

    static void getText() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    
    public factura() {
        initComponents();
      //  cargar_datos();
      buscar_articulo.getText();
      subir_num_factura();
    }
    void imprimir() {
    DecimalFormat formateador = new DecimalFormat("#,###,###,###.##");
    ArrayList lista = new ArrayList();

    for (int i = 0; i < tabla2.getRowCount(); i++) {
        lista_articulo mortizar = new lista_articulo(tabla2.getValueAt(i, 2)+"",tabla2.getValueAt(i, 1)+"", 
                tabla2.getValueAt(i, 4)+"",tabla2.getValueAt(i, 5)+"",tabla2.getValueAt(i, 6)+"");
                lista.add(mortizar);
    }

    JasperReport jr = null;
    try {
        jr = (JasperReport) JRLoader.loadObjectFromFile("src/reporte/imprimir_factura.jasper");

        HashMap parametro = new HashMap();
        parametro.put("empresa", "EMPRESA DE PROGRAMACION");
        
        parametro.put("num_factura", "000099");
        parametro.put("sub_total", reorden1.getText());
        parametro.put("itbis", reorden2.getText());
        parametro.put("total", total_factura.getText());
       

        JasperPrint jp = JasperFillManager.fillReport(jr, parametro, new JRBeanCollectionDataSource(lista));

        JasperViewer jv = new JasperViewer(jp, false);
        jv.setVisible(true);

    } catch (JRException ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(null, "ERROR\n" + ex.getMessage());
    }
}
    
    
    
    void subir_num_factura(){
    

String[] registros = new String[8];
String sql = "SELECT id_factura FROM contador";

try {
    Statement st = cn.createStatement();
    ResultSet rs = st.executeQuery(sql);
    
    while(rs.next()){
        registros[0] = rs.getString("id_factura");
      
    }
    int num_factura=Integer.parseInt(registros[0]);
    num_factura=num_factura+1;
    
    id_factura.setText("PC1-"+String.valueOf(num_factura));
   
} catch (SQLException ex) {
    JOptionPane.showMessageDialog(null, ex);
}
    }
      void grabar_factura(){
        
        String codigo_art="", cantidad_art="";
    
    
    try {
        String sql225 = "";
        sql225 = "INSERT INTO factura(id_factura,fecha_fac,id_usuario,id_cliente,tipo_factura,tipo_pago,sub_total,itbis,total) VALUES('"+id_factura.getText()+"',now(),"
                + "'001','002','AL CONTADO','EFECTIVO','"+reorden1.getText()+"','"+reorden2.getText()+"','"+total_factura.getText()+"')";
                               
        PreparedStatement hola = cn.prepareStatement(sql225);

        int n;
        n = hola.executeUpdate();
        if (n > 0) {
            
        }
    
    }catch(SQLException ex){
        JOptionPane.showMessageDialog(null,ex);
    }   
           
        
    }
    void grabar_detalle(){
        
        String codigo_art="", cantidad_art="";
        for (int i = 0; i < tabla2.getRowCount(); i++) {
    
    try {
        String sql225 = "";
        sql225 = "INSERT INTO detalle_factura(id_factura,id_articulo,des_articulo,cant,precio,itbis,importe2) VALUES('00001','"+tabla2.getValueAt(i, 0).toString()+"','"+tabla2.getValueAt(i, 1).toString()+"','"+tabla2.getValueAt(i, 2).toString()+"','"+tabla2.getValueAt(i, 4).toString()+"','"+tabla2.getValueAt(i, 5).toString()+"'"
                + ",'"+tabla2.getValueAt(i, 6).toString()+"')";
        PreparedStatement hola = cn.prepareStatement(sql225);

        int n;
        n = hola.executeUpdate();
        if (n > 0) {
            
        }
    
    }catch(SQLException ex){
        JOptionPane.showMessageDialog(null,ex);
    }   
        }   
        
    }
    
    void actualizar_inventario(){
        String codigo_art="", cantidad_art="";
        for (int i = 0; i < tabla2.getRowCount(); i++) {
    codigo_art= (tabla2.getValueAt(i, 0).toString());
    cantidad_art= (tabla2.getValueAt(i, 2).toString());
    try {
        PreparedStatement psU = cn.prepareStatement("UPDATE articulo SET cantidad=cantidad-'"+cantidad_art+"' where codigo='"+codigo_art+"' ");
        psU.executeUpdate();
      
        
    } catch (SQLException ex) {
        Logger.getLogger(factura.class.getName()).log(Level.SEVERE, null, ex);
    }
    
        }
        
        
    }
    void sumar_productos() {
    DecimalFormat formateador = new DecimalFormat("#########.##");

    float sub_total2 = 0;
    float itbis_total2 = 0;
    float gran_total2 = 0;

    for (int i = 0; i < tabla2.getRowCount(); i++) {

        // IMPORTE - columna 6
        Object val6 = tabla2.getValueAt(i, 6);
        String jtotal = (val6 != null && !val6.toString().isEmpty()) ? val6.toString() : "0";
        try {
            sub_total2 += Float.parseFloat(jtotal);
        } catch (NumberFormatException e) {}

        // ITBIS - columna 5
        Object val5 = tabla2.getValueAt(i, 5);
        String jitbis = (val5 != null && !val5.toString().isEmpty()) ? val5.toString() : "0";
        try {
            itbis_total2 += Float.parseFloat(jitbis);
        } catch (NumberFormatException e) {}
    }

    gran_total2 = sub_total2 + itbis_total2;

    reorden1.setText(formateador.format(sub_total2));       // SUB TOTAL
    reorden2.setText(formateador.format(itbis_total2));     // TOTAL ITBIS
    total_factura.setText(formateador.format(gran_total2)); // TOTAL GENERAL
}
    void llenar(){
    DefaultTableModel modelo2 = (DefaultTableModel)tabla2.getModel();
//modelo2.getDataVector().clear();
float precio_venta6=Float.parseFloat(precio_venta.getText());
float cantidad2=Float.parseFloat(cantidad.getText());
float import3=cantidad2*precio_venta6;
float t_itbis=18f/100f;
float t_itbis2=(import3*18)/100;



//float itbis_total=cantidad2*t_itbis2;
float total_precio_venta=cantidad2*precio_venta6;
float importeS=total_precio_venta;

Object [] registros = new Object[8];


        registros[0] = buscar_articulo.getText();
        registros[1] = descripcion.getText();
        registros[2] = String.valueOf(cantidad2);
        registros[3] = precio_compra5;
        registros[4] = precio_venta.getText();
        registros[5] = String.valueOf(t_itbis2);
        registros[6] = String.valueOf(importeS);
        
        modelo2.addRow(registros);
    
    tabla2.setModel(modelo2); 
buscar_articulo.setText("");
descripcion.setText("");
cantidad.setText("");
precio_venta.setText("");
buscar_articulo.requestFocus();

    
    }
    void buscar_articulo(){
    

String[] registros = new String[8];
String sql = "SELECT codigo,descripcion,cantidad,precio_compra,precio_venta,reorden FROM articulo where codigo='"+buscar_articulo.getText()+"'";

try {
    Statement st = cn.createStatement();
    ResultSet rs = st.executeQuery(sql);
    
    while(rs.next()){
        registros[0] = rs.getString("codigo");
        registros[1] = rs.getString("descripcion");
        registros[2] = rs.getString("cantidad");
        registros[3] = rs.getString("precio_compra");
        registros[4] = rs.getString("precio_venta");
        registros[5] = rs.getString("reorden");
        
    }
    descripcion.setText(registros[1]);
    cantidad.setText("");
    precio_venta.setText(registros[4]);
    reorden5=registros[5];
    precio_compra5=registros[3];
    
    cantidad.requestFocus();
} catch (SQLException ex) {
    JOptionPane.showMessageDialog(null, ex);
}
    }
    
    void cargar_datos(){
DefaultTableModel modelo2 = (DefaultTableModel)tabla2.getModel();
modelo2.getDataVector().clear();

String[] registros = new String[8];
String sql = "SELECT codigo,descripcion,cantidad,precio_compra,precio_venta,reorden FROM articulo";

try {
    Statement st = cn.createStatement();
    ResultSet rs = st.executeQuery(sql);
    
    while(rs.next()){
        registros[0] = rs.getString("codigo");
        registros[1] = rs.getString("descripcion");
        registros[2] = rs.getString("cantidad");
        registros[3] = rs.getString("precio_compra");
        registros[4] = rs.getString("precio_venta");
        registros[5] = rs.getString("reorden");
        modelo2.addRow(registros);
    }
    tabla2.setModel(modelo2);
}catch (SQLException ex) {
    JOptionPane.showMessageDialog(null, ex);
}
    }
    void buscar(){
    String[] registros = new String[6];
    String sql = "SELECT codigo,descripcion,cantidad,precio_compra,precio_venta,reorden FROM articulo WHERE codigo='"+id_factura.getText()+"'";

    try {
        Statement st = cn.createStatement();
        ResultSet rs = st.executeQuery(sql);
        
        if(rs.next()){
            registros[0] = rs.getString("codigo");
            registros[1] = rs.getString("descripcion");
            registros[2] = rs.getString("cantidad");
            registros[3] = rs.getString("precio_compra");
            registros[4] = rs.getString("precio_venta");
            registros[5] = rs.getString("reorden");
        }
        id_factura.setText(registros[0]);
        descripcion.setText(registros[1]);
        cantidad.setText(registros[2]);
        precio_compra.setText(registros[3]);
        precio_venta.setText(registros[4]);
        reorden.setText(registros[5]);
        
    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(null, ex);
    }    
}
    void limpiar(){
        id_factura.setText("");
        descripcion.setText("");
        cantidad.setText("");
        precio_compra.setText("");
        precio_venta.setText("");
        reorden.setText("");
        id_factura.requestFocus();
    }
    void limpiar2(){
       // codigo.setText("");
        descripcion.setText("");
        cantidad.setText("");
        precio_compra.setText("");
        precio_venta.setText("");
        reorden.setText("");
        id_factura.requestFocus();
    }
void guardar(){
 try {
        String sql225 = "";
        sql225 = "INSERT INTO articulo(codigo,descripcion,cantidad,precio_compra,precio_venta,reorden) VALUES('"+id_factura.getText()+"'"
                + ",'"+descripcion.getText()+"','"+cantidad.getText()+"','"+precio_compra.getText()+"','"+precio_venta.getText()+"','"+reorden.getText()+"')";
        PreparedStatement hola = cn.prepareStatement(sql225);

        int n;
        n = hola.executeUpdate();
        if (n > 0) {
            JOptionPane.showMessageDialog(null, "DATOS GRABADOS");
        }

    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(null, ex);
    }
}
    


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        id_factura = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        descripcion = new javax.swing.JTextField();
        Limpiar = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jButton3 = new javax.swing.JButton();
        cantidad = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        precio_compra = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        precio_venta = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        reorden = new javax.swing.JTextField();
        Modificar = new javax.swing.JButton();
        jLabel7 = new javax.swing.JLabel();
        buscar_articulo = new javax.swing.JTextField();
        jButton2 = new javax.swing.JButton();
        jLabel8 = new javax.swing.JLabel();
        reorden1 = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        reorden2 = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        total_factura = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        tabla2 = new javax.swing.JTable();
        Limpiar1 = new javax.swing.JButton();
        codigo1 = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        jButton4 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        id_factura.setEditable(false);
        id_factura.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                id_facturaActionPerformed(evt);
            }
        });

        jLabel6.setText("REORDEN");

        jLabel1.setText("CODIGO ARTICULO");

        jButton1.setText("GRABAR");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        Limpiar.setText("ELIMINAR");
        Limpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LimpiarActionPerformed(evt);
            }
        });

        jLabel2.setText("ARTICULO");

        jButton3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/IMAGENES/OIP.jpg"))); // NOI18N
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        cantidad.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cantidadActionPerformed(evt);
            }
        });

        jLabel3.setText("CANTIDAD");

        jLabel4.setText("PRECIO DE COMPRA");

        jLabel5.setText("PRECIO U");

        Modificar.setText("MODIFICAR");
        Modificar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ModificarActionPerformed(evt);
            }
        });

        jLabel7.setText("BUSCAR");

        buscar_articulo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                buscar_articuloActionPerformed(evt);
            }
        });
        buscar_articulo.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                buscar_articuloKeyReleased(evt);
            }
        });

        jButton2.setText("NUEVO");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        jLabel8.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel8.setText("SUB TOTAL");

        reorden1.setEditable(false);
        reorden1.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N

        jLabel9.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel9.setText("TOTAL ITBIS");

        reorden2.setEditable(false);
        reorden2.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        reorden2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                reorden2ActionPerformed(evt);
            }
        });

        jLabel10.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel10.setText("TOTAL GENERAL");

        total_factura.setEditable(false);
        total_factura.setBackground(new java.awt.Color(0, 0, 0));
        total_factura.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        total_factura.setForeground(new java.awt.Color(255, 255, 0));
        total_factura.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                total_facturaActionPerformed(evt);
            }
        });

        tabla2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "CODIGO", "DESCRIPCION", "CANTIDAD", "PRECIO_COMPRA", "PRECIO_UNIDAD", "ITBIS", "IMPORTE"
            }
        ));
        tabla2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tabla2MouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tabla2);
        if (tabla2.getColumnModel().getColumnCount() > 0) {
            tabla2.getColumnModel().getColumn(0).setMinWidth(80);
            tabla2.getColumnModel().getColumn(0).setMaxWidth(80);
            tabla2.getColumnModel().getColumn(1).setMinWidth(300);
            tabla2.getColumnModel().getColumn(1).setMaxWidth(300);
            tabla2.getColumnModel().getColumn(2).setMinWidth(80);
            tabla2.getColumnModel().getColumn(2).setMaxWidth(80);
            tabla2.getColumnModel().getColumn(3).setMinWidth(80);
            tabla2.getColumnModel().getColumn(3).setMaxWidth(80);
            tabla2.getColumnModel().getColumn(4).setMinWidth(80);
            tabla2.getColumnModel().getColumn(4).setMaxWidth(80);
        }

        Limpiar1.setText("ACTUALIZAR INVENTARIO");
        Limpiar1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Limpiar1ActionPerformed(evt);
            }
        });

        codigo1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                codigo1ActionPerformed(evt);
            }
        });

        jLabel11.setText("#FACTURA");

        jButton4.setText("IMPRIMIR");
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
                    .addGroup(layout.createSequentialGroup()
                        .addGap(30, 30, 30)
                        .addComponent(jLabel6)
                        .addGap(63, 63, 63)
                        .addComponent(reorden, javax.swing.GroupLayout.PREFERRED_SIZE, 209, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(12, 12, 12)
                        .addComponent(jButton1)
                        .addGap(18, 18, 18)
                        .addComponent(Modificar)
                        .addGap(18, 18, 18)
                        .addComponent(Limpiar)
                        .addGap(18, 18, 18)
                        .addComponent(jButton2)
                        .addGap(18, 18, 18)
                        .addComponent(jButton3)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(Limpiar1)
                .addGap(213, 213, 213))
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jButton4)
                        .addGap(104, 104, 104)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel8)
                                .addGap(90, 90, 90)
                                .addComponent(reorden1, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel9)
                                .addGap(77, 77, 77)
                                .addComponent(reorden2, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel10)
                                .addGap(52, 52, 52)
                                .addComponent(total_factura, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                            .addGap(21, 21, 21)
                            .addComponent(jLabel1)
                            .addGap(18, 18, 18)
                            .addComponent(codigo1, javax.swing.GroupLayout.PREFERRED_SIZE, 207, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(97, 97, 97)
                            .addComponent(jLabel11)
                            .addGap(6, 6, 6)
                            .addComponent(id_factura, javax.swing.GroupLayout.PREFERRED_SIZE, 207, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(layout.createSequentialGroup()
                            .addGap(27, 27, 27)
                            .addComponent(jLabel4)
                            .addGap(5, 5, 5)
                            .addComponent(precio_compra, javax.swing.GroupLayout.PREFERRED_SIZE, 209, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(layout.createSequentialGroup()
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(layout.createSequentialGroup()
                                    .addGap(12, 12, 12)
                                    .addComponent(jLabel7))
                                .addComponent(jLabel2))
                            .addGap(5, 5, 5)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(buscar_articulo, javax.swing.GroupLayout.PREFERRED_SIZE, 178, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(descripcion, javax.swing.GroupLayout.PREFERRED_SIZE, 207, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGap(12, 12, 12)
                            .addComponent(jLabel3)
                            .addGap(5, 5, 5)
                            .addComponent(cantidad, javax.swing.GroupLayout.PREFERRED_SIZE, 89, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(5, 5, 5)
                            .addComponent(jLabel5)
                            .addGap(5, 5, 5)
                            .addComponent(precio_venta, javax.swing.GroupLayout.PREFERRED_SIZE, 172, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 780, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(34, 34, 34)
                        .addComponent(jLabel1))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(31, 31, 31)
                        .addComponent(codigo1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel11)
                            .addComponent(id_factura, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(70, 70, 70)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(3, 3, 3)
                        .addComponent(jLabel4))
                    .addComponent(precio_compra, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(41, 41, 41)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(4, 4, 4)
                                .addComponent(jLabel6))
                            .addComponent(reorden, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(7, 7, 7)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jButton3)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(24, 24, 24)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jButton1)
                                    .addComponent(Modificar)
                                    .addComponent(Limpiar)
                                    .addComponent(jButton2)))))
                    .addComponent(Limpiar1, javax.swing.GroupLayout.PREFERRED_SIZE, 59, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(19, 19, 19)
                        .addComponent(jLabel7)
                        .addGap(16, 16, 16)
                        .addComponent(jLabel2))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(13, 13, 13)
                        .addComponent(buscar_articulo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(13, 13, 13)
                        .addComponent(descripcion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(51, 51, 51)
                        .addComponent(jLabel3))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(48, 48, 48)
                        .addComponent(cantidad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(51, 51, 51)
                        .addComponent(jLabel5))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(48, 48, 48)
                        .addComponent(precio_venta, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(4, 4, 4)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 198, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addComponent(jLabel8))
                    .addComponent(reorden1, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(16, 16, 16)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addComponent(jLabel9))
                    .addComponent(reorden2, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton4))
                .addGap(7, 7, 7)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(10, 10, 10)
                        .addComponent(jLabel10))
                    .addComponent(total_factura, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void id_facturaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_id_facturaActionPerformed
if(id_factura.getText().equals("")){
JOptionPane.showMessageDialog(null,"EL CODIGO ESTA EN BLANCO");
id_factura.requestFocus();
        }
        limpiar2();
        buscar();
    }//GEN-LAST:event_id_facturaActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        if(id_factura.getText().equals("")){
            JOptionPane.showMessageDialog(null,"EL CODIGO ESTA EN BLANCO");
            id_factura.requestFocus();
            return;
        }
        if(descripcion.getText().equals("")){
            JOptionPane.showMessageDialog(null,"EL CODIGO ESTA EN BLANCO");
            descripcion.requestFocus();
            return;
        }
        if(cantidad.getText().equals("")){
            JOptionPane.showMessageDialog(null,"EL CODIGO ESTA EN BLANCO");
            cantidad.requestFocus();
            return;
        }
        if(precio_compra.getText().equals("")){
            JOptionPane.showMessageDialog(null,"EL CODIGO ESTA EN BLANCO");
            precio_compra.requestFocus();
            return;
        }
        if(precio_venta.getText().equals("")){
            JOptionPane.showMessageDialog(null,"EL CODIGO ESTA EN BLANCO");
            precio_venta.requestFocus();
            return;
        }
        if(reorden.getText().equals("")){
            JOptionPane.showMessageDialog(null,"EL CODIGO ESTA EN BLANCO");
            reorden.requestFocus();
            return;
        }
        
        guardar();
        cargar_datos();
        limpiar();
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
this.dispose();        // TODO add your handling code here:
    }//GEN-LAST:event_jButton3ActionPerformed

    private void LimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LimpiarActionPerformed
if(id_factura.getText().equals("")){
            JOptionPane.showMessageDialog(null,"EL CODIGO ESTA EN BLANCO");
            id_factura.requestFocus();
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
            JOptionPane.showMessageDialog(null,"EL PRECIO_COMPRA ESTA EN BLANCO");
            precio_compra.requestFocus();
            return;
        }
        if(precio_venta.getText().equals("")){
            JOptionPane.showMessageDialog(null,"EL PRECIO_VENTA ESTA EN BLANCO");
            precio_venta.requestFocus();
            return;
        }
        if(reorden.getText().equals("")){
            JOptionPane.showMessageDialog(null,"EL REORDEN ESTA EN BLANCO");
            reorden.requestFocus();
            return;
        }
       try {
        PreparedStatement psU = cn.prepareStatement("delete from articulo where  codigo='"+id_factura.getText()+"'");
        psU.executeUpdate();
        
        JOptionPane.showMessageDialog(null,"DATOS ELIMINADOS."); // <-- DENTRO del try
        
    } catch (SQLException ex) {
        Logger.getLogger(factura.class.getName()).log(Level.SEVERE, null, ex);
    }
    
    limpiar();    
    }//GEN-LAST:event_LimpiarActionPerformed

    private void ModificarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ModificarActionPerformed
 if(id_factura.getText().equals("")){
            JOptionPane.showMessageDialog(null,"EL CODIGO ESTA EN BLANCO");
            id_factura.requestFocus();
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
            JOptionPane.showMessageDialog(null,"EL PRECIO_COMPRA ESTA EN BLANCO");
            precio_compra.requestFocus();
            return;
        }
        if(precio_venta.getText().equals("")){
            JOptionPane.showMessageDialog(null,"EL PRECIO_VENTA ESTA EN BLANCO");
            precio_venta.requestFocus();
            return;
        }
        if(reorden.getText().equals("")){
            JOptionPane.showMessageDialog(null,"EL REORDEN ESTA EN BLANCO");
            reorden.requestFocus();
            return;
        }
       try {
        PreparedStatement psU = cn.prepareStatement("UPDATE articulo SET descripcion='"+descripcion.getText()+"', cantidad='"+cantidad.getText()+"', "
+ "precio_compra='"+precio_compra.getText()+"', precio_venta='"+precio_venta.getText()+"', reorden='"+reorden.getText()+"' WHERE codigo='"+id_factura.getText()+"'");
        psU.executeUpdate();
        
        JOptionPane.showMessageDialog(null,"DATOS MODIFICADOS."); // <-- DENTRO del try
        
    } catch (SQLException ex) {
        Logger.getLogger(factura.class.getName()).log(Level.SEVERE, null, ex);
    }
    cargar_datos();
    limpiar();
    }//GEN-LAST:event_ModificarActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton2ActionPerformed

    private void buscar_articuloKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_buscar_articuloKeyReleased
int tecla = evt.getKeyCode();
int nk27 = 112;
if (tecla == nk27) {
    if(total_factura.getText().equals("")){
        JOptionPane.showMessageDialog(null,"DEBES FACTURAR AL MENOS UN PRODUCTO");
        buscar_articulo.requestFocus();
        return;
    }
}

    int nk123 = 123;
    if (tecla == nk123) {
        registro_articulo2 window=new registro_articulo2();
    
    window.setVisible(true); //para llamar un form y que me vea
    window.setLocationRelativeTo(null);
}
    }//GEN-LAST:event_buscar_articuloKeyReleased

    private void buscar_articuloActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_buscar_articuloActionPerformed
if (buscar_articulo.getText().equals("")){
    JOptionPane.showMessageDialog(null,"POR FAVOR DIGITE UN CODIGO PARA EL ARTICULO");
    buscar_articulo.requestFocus();
    return;
}
        buscar_articulo();   
        
    }//GEN-LAST:event_buscar_articuloActionPerformed

    private void reorden2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_reorden2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_reorden2ActionPerformed

    private void tabla2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tabla2MouseClicked
        int fila = tabla2.getSelectedRow();
        if(fila >= 0){
            id_factura.setText(tabla2.getValueAt(fila, 0).toString());
            descripcion.setText(tabla2.getValueAt(fila, 1).toString());
            cantidad.setText(tabla2.getValueAt(fila, 2).toString());
            precio_compra.setText(tabla2.getValueAt(fila, 3).toString());
            reorden.setText(tabla2.getValueAt(fila, 4).toString());
            precio_venta.setText(tabla2.getValueAt(fila, 5).toString());

        }
    }//GEN-LAST:event_tabla2MouseClicked

    private void cantidadActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cantidadActionPerformed
if (cantidad.getText().equals("")){
    JOptionPane.showMessageDialog(null,"DEBES ESPECIFICAR LA CANTIDAD");
    cantidad.requestFocus();
    return;
}
        
        llenar();  
        sumar_productos();// TODO add your handling code here:
    }//GEN-LAST:event_cantidadActionPerformed

    private void total_facturaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_total_facturaActionPerformed

    }//GEN-LAST:event_total_facturaActionPerformed

    private void Limpiar1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Limpiar1ActionPerformed
if(total_factura.getText().equals("")){
    JOptionPane.showMessageDialog(null,"NO HA FACTURADO NADA");
    return;
}
subir_num_factura();
actualizar_inventario(); 
grabar_factura();
grabar_detalle();
try {
        PreparedStatement psU = cn.prepareStatement("UPDATE contador SET id_factura=id_factura+1");
        psU.executeUpdate();
      
        
    } catch (SQLException ex) {
        Logger.getLogger(factura.class.getName()).log(Level.SEVERE, null, ex);
    }
this.dispose();
factura window=new factura();
    
    window.setVisible(true); //para llamar un form y que me vea
    window.setLocationRelativeTo(null);
        
    }//GEN-LAST:event_Limpiar1ActionPerformed

    private void codigo1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_codigo1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_codigo1ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
imprimir();        // TODO add your handling code here:
    }//GEN-LAST:event_jButton4ActionPerformed

    
    public static void main(String args[]) {
       

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new factura().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Limpiar;
    private javax.swing.JButton Limpiar1;
    private javax.swing.JButton Modificar;
    public static javax.swing.JTextField buscar_articulo;
    private javax.swing.JTextField cantidad;
    private javax.swing.JTextField codigo1;
    private javax.swing.JTextField descripcion;
    private javax.swing.JTextField id_factura;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField precio_compra;
    private javax.swing.JTextField precio_venta;
    private javax.swing.JTextField reorden;
    private javax.swing.JTextField reorden1;
    private javax.swing.JTextField reorden2;
    private javax.swing.JTable tabla2;
    private javax.swing.JTextField total_factura;
    // End of variables declaration//GEN-END:variables
String reorden5="",precio_compra5="";
    conectar cc= new conectar();
    Connection cn = cc.conexion();
}
