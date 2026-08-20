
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
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    
    public factura() {
        initComponents();
        rnc.setText("130543219");
        rnc.setEditable(false);
        
      //  cargar_datos();
      buscar_articulo.getText();
      subir_num_factura();
      factura_contado.setSelected(true);
        cargar_ncf(); 
        
    }
    public void setNcf(String id, String descripcion){        
    nom_cliente1.setText(id);
    jComboBox2.setSelectedItem(id + "-" + descripcion);
}
    void guardar_factura() {
  
     
            try {
                String sql2 = "";
                sql2 = "INSERT INTO factura2(num_factura,tipo_factura,fecha,sub_total,itbis,total,id_cliente,nom_cliente"
                + ")VALUES('" + id_factura.getText() + "','" + tipo_factura+ "',now(),'" + sub_total23+ "','" + total_itbis2+ "','" + total_general2+ "','" + id_cliente.getText() + "','" +nom_cliente.getText()+ "')";
                PreparedStatement psz2 = cn.prepareStatement(sql2);

                int n;
                n = psz2.executeUpdate();
                if (n > 0) {

                }
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null, ex);
            }
        
       
    
}
    void combo_subir_ncf() {
    int contador = 0;
    int i = 0;

    jComboBox2.removeAllItems();
    try {
        conectar cc = new conectar();
        Connection cn = cc.conexion();
        Statement sq = cn.createStatement();
        ResultSet rq = sq.executeQuery("select id_ncf,des_ncf from tipo_ncf order by id_ncf desc");
        while (rq.next()) {
            jComboBox2.addItem(rq.getString("des_ncf"));
        }
        cn.close();
    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(null, ex);
    }
}
    void imprimir() {

    ArrayList lista = new ArrayList();

    for (int i = 0; i < tabla2.getRowCount(); i++) {

        lista_articulo mortizar = new lista_articulo(
                tabla2.getValueAt(i, 2) + "",
                tabla2.getValueAt(i, 1) + "",
                tabla2.getValueAt(i, 4) + "",
                tabla2.getValueAt(i, 5) + "",
                tabla2.getValueAt(i, 6) + ""
        );

        lista.add(mortizar);
    }

    try {

        // OBTENER DATOS
        String nombreCliente = nom_cliente.getText().trim();
        String numeroFactura = id_factura.getText().trim();

        // VERIFICAR CLIENTE
        if (nombreCliente.isEmpty()) {
            JOptionPane.showMessageDialog(
                    null,
                    "EL NOMBRE DEL CLIENTE ESTA VACIO"
            );
            return;
        }

        
        if (factura_credito.isSelected()) {
            tipo_factura = "A CREDITO";
        }

        if (factura_contado.isSelected()) {
            tipo_factura = "A CONTADO";
        }

        
        JasperReport jr = (JasperReport) JRLoader.loadObjectFromFile(
                "src/reporte/imprimir_factura.jasper"
        );

        
        HashMap parametro = new HashMap();

        parametro.put("empresa", "EMPRESA DE PROGRAMACION DE MIGUEL LOPEZ");

       
        parametro.put("id_factura", numeroFactura);

      
        parametro.put("nom_cliente", nombreCliente);

        
        parametro.put("tipo_factura", tipo_factura);

        
        parametro.put("sub_total", sub_total.getText());
        parametro.put("itbis", total_itbis.getText());
        parametro.put("total", total_general.getText());

        
        parametro.put("rnc", rnc.getText());

        
        JasperPrint jp = JasperFillManager.fillReport(
                jr,
                parametro,
                new JRBeanCollectionDataSource(lista)
        );

        
        JasperViewer jv = new JasperViewer(jp, false);
        jv.setVisible(true);

    } catch (JRException ex) {

        ex.printStackTrace();

        JOptionPane.showMessageDialog(
                null,
                "ERROR\n" + ex.getMessage()
        );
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
     
    void grabar_detalle(){
    for (int i = 0; i < tabla2.getRowCount(); i++) {
        try {
            String sql225 = "INSERT INTO detalle_factura(id_factura,id_articulo,des_articulo, " +
                    "cant,precio,itbis,importe2) VALUES(" +
                    "'" + id_factura.getText() + "', " +           
                    "'" + tabla2.getValueAt(i, 0).toString() + "', " +
                    "'" + tabla2.getValueAt(i, 1).toString() + "', " +
                    "'" + tabla2.getValueAt(i, 2).toString() + "', " +
                    "'" + tabla2.getValueAt(i, 4).toString() + "', " +
                    "'" + tabla2.getValueAt(i, 5).toString() + "', " +
                    "'" + tabla2.getValueAt(i, 6).toString() + "')";
                           

            PreparedStatement psz2 = cn.prepareStatement(sql225);
            
            int n;
            n = psz2.executeUpdate();
            if (n > 0) {
            }

        } catch(SQLException ex){
            JOptionPane.showMessageDialog(null, ex);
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
    DecimalFormat formateador = new DecimalFormat("###,###,###.##");
DecimalFormat formateador2 = new DecimalFormat("########.##");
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

    sub_total.setText(formateador.format(sub_total2));       
    total_itbis.setText(formateador.format(itbis_total2));     
    total_general.setText(formateador.format(gran_total2)); 
    
    sub_total23=(formateador2.format(sub_total2)); 
     total_itbis2=(formateador2.format(itbis_total2));
     total_general2=(formateador2.format(gran_total2));
     
}
    void llenar(){
    DefaultTableModel modelo2 = (DefaultTableModel)tabla2.getModel();
    float precio_venta6=Float.parseFloat(precio_venta.getText());
    float cantidad2=Float.parseFloat(cantidad.getText());
    float import3=cantidad2*precio_venta6;
    
    float porcentaje_itbis = Float.parseFloat(itbis5);      
    float t_itbis2=(import3*porcentaje_itbis)/100;           
    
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
String sql = "SELECT codigo,descripcion,cantidad,precio_compra,precio_venta,reorden,itbis FROM articulo where codigo='"+buscar_articulo.getText()+"'";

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
        registros[6] = rs.getString("itbis");
        
    }
    descripcion.setText(registros[1]);
    cantidad.setText("");
    precio_venta.setText(registros[4]);
    reorden5=registros[5];
    precio_compra5=registros[3];
    itbis5=registros[6];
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
        
        precio_venta.setText(registros[4]);
       
        
    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(null, ex);
    }    
}
    void limpiar(){
        id_factura.setText("");
        descripcion.setText("");
        cantidad.setText("");
        
        precio_venta.setText("");
        
        id_factura.requestFocus();
    }
    void limpiar2(){
       // codigo.setText("");
        descripcion.setText("");
        cantidad.setText("");
        
        precio_venta.setText("");
        
        id_factura.requestFocus();
    }
void guardar(){
 try {
        String sql225 = "";
        sql225 = "INSERT INTO articulo(codigo,descripcion,cantidad,precio_compra,precio_venta,reorden) VALUES('"+id_factura.getText()+"'"
                + ",'"+descripcion.getText()+"','"+cantidad.getText()+"','"+precio_venta.getText()+"')";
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
    

void cargar_ncf() {
    try {
        jComboBox2.removeAllItems();
        String sql = "SELECT id_ncf,des_ncf FROM tipo_ncf";
        Statement st = cn.createStatement();
        ResultSet rs = st.executeQuery(sql);
        while (rs.next()) {
            jComboBox2.addItem(rs.getString("id_ncf") + "-" + rs.getString("des_ncf"));
        }
    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(null, ex);
    }
}
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        id_factura = new javax.swing.JTextField();
        descripcion = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jButton3 = new javax.swing.JButton();
        cantidad = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        precio_venta = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        buscar_articulo = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        sub_total = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        total_itbis = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        total_general = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        tabla2 = new javax.swing.JTable();
        Limpiar1 = new javax.swing.JButton();
        jLabel11 = new javax.swing.JLabel();
        jButton4 = new javax.swing.JButton();
        factura_credito = new javax.swing.JRadioButton();
        factura_contado = new javax.swing.JRadioButton();
        jButton5 = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        id_cliente = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        nom_cliente = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        jComboBox2 = new javax.swing.JComboBox<>();
        nom_cliente1 = new javax.swing.JTextField();
        Limpiar2 = new javax.swing.JButton();
        jLabel12 = new javax.swing.JLabel();
        rnc = new javax.swing.JTextField();
        Limpiar3 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        id_factura.setEditable(false);
        id_factura.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                id_facturaActionPerformed(evt);
            }
        });

        descripcion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                descripcionActionPerformed(evt);
            }
        });

        jLabel2.setForeground(new java.awt.Color(0, 153, 153));
        jLabel2.setText("ARTICULO");

        jButton3.setBackground(new java.awt.Color(0, 153, 153));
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

        jLabel3.setForeground(new java.awt.Color(0, 153, 153));
        jLabel3.setText("CANTIDAD");

        jLabel5.setForeground(new java.awt.Color(0, 153, 153));
        jLabel5.setText("PRECIO U");

        jLabel7.setForeground(new java.awt.Color(0, 153, 153));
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

        jLabel8.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(0, 153, 153));
        jLabel8.setText("SUB TOTAL");

        sub_total.setEditable(false);
        sub_total.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N

        jLabel9.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(0, 153, 153));
        jLabel9.setText("TOTAL ITBIS");

        total_itbis.setEditable(false);
        total_itbis.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        total_itbis.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                total_itbisActionPerformed(evt);
            }
        });

        jLabel10.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(0, 153, 153));
        jLabel10.setText("TOTAL GENERAL");

        total_general.setEditable(false);
        total_general.setBackground(new java.awt.Color(204, 255, 255));
        total_general.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        total_general.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                total_generalActionPerformed(evt);
            }
        });

        tabla2.setBackground(new java.awt.Color(0, 153, 153));
        tabla2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "CODIGO", "DESCRIPCION", "CANTIDAD", "PRECIO_COMPRA", "PRECIO_UNIDAD", "ITBIS", "IMPORTE"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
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

        Limpiar1.setBackground(new java.awt.Color(0, 153, 153));
        Limpiar1.setText("ACTUALIZAR INVENTARIO");
        Limpiar1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Limpiar1ActionPerformed(evt);
            }
        });

        jLabel11.setForeground(new java.awt.Color(0, 153, 153));
        jLabel11.setText("#FACTURA");

        jButton4.setBackground(new java.awt.Color(0, 153, 153));
        jButton4.setText("IMPRIMIR");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });

        factura_credito.setBackground(new java.awt.Color(0, 153, 153));
        buttonGroup1.add(factura_credito);
        factura_credito.setText("FACTURA A CREDITO");

        factura_contado.setBackground(new java.awt.Color(0, 153, 153));
        buttonGroup1.add(factura_contado);
        factura_contado.setText("FACTURA A CONTADO");

        jButton5.setBackground(new java.awt.Color(0, 153, 153));
        jButton5.setText("GUARDAR FACTURA");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });

        jLabel1.setForeground(new java.awt.Color(0, 153, 153));
        jLabel1.setText("id_cliente");

        id_cliente.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                id_clienteMouseClicked(evt);
            }
        });
        id_cliente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                id_clienteActionPerformed(evt);
            }
        });
        id_cliente.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                id_clienteKeyReleased(evt);
            }
        });

        jLabel4.setForeground(new java.awt.Color(0, 153, 153));
        jLabel4.setText("cliente");

        nom_cliente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                nom_clienteActionPerformed(evt);
            }
        });
        nom_cliente.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                nom_clienteKeyReleased(evt);
            }
        });

        jLabel6.setForeground(new java.awt.Color(0, 153, 153));
        jLabel6.setText("NCF");

        jComboBox2.setForeground(new java.awt.Color(0, 153, 153));
        jComboBox2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBox2ActionPerformed(evt);
            }
        });

        nom_cliente1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                nom_cliente1ActionPerformed(evt);
            }
        });
        nom_cliente1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                nom_cliente1KeyReleased(evt);
            }
        });

        Limpiar2.setBackground(new java.awt.Color(0, 153, 153));
        Limpiar2.setText("MANTENIMIENTO NCF");
        Limpiar2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Limpiar2ActionPerformed(evt);
            }
        });

        jLabel12.setForeground(new java.awt.Color(0, 153, 153));
        jLabel12.setText("RNC");

        rnc.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rncActionPerformed(evt);
            }
        });
        rnc.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                rncKeyReleased(evt);
            }
        });

        Limpiar3.setBackground(new java.awt.Color(0, 153, 153));
        Limpiar3.setText("LLAMAR CAJA");
        Limpiar3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                Limpiar3MouseClicked(evt);
            }
        });
        Limpiar3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Limpiar3ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(12, 12, 12)
                        .addComponent(jLabel11)
                        .addGap(18, 18, 18)
                        .addComponent(id_factura, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(12, 12, 12)
                        .addComponent(jLabel7)
                        .addGap(15, 15, 15)
                        .addComponent(buscar_articulo, javax.swing.GroupLayout.PREFERRED_SIZE, 209, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(100, 100, 100)
                        .addComponent(jLabel2)
                        .addGap(11, 11, 11)
                        .addComponent(descripcion, javax.swing.GroupLayout.PREFERRED_SIZE, 207, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(13, 13, 13)
                        .addComponent(jLabel3)
                        .addGap(0, 0, 0)
                        .addComponent(cantidad, javax.swing.GroupLayout.PREFERRED_SIZE, 89, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(1, 1, 1)
                        .addComponent(jLabel5)
                        .addGap(5, 5, 5)
                        .addComponent(precio_venta, javax.swing.GroupLayout.PREFERRED_SIZE, 172, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(100, 100, 100)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 780, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(12, 12, 12)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 65, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGap(18, 18, 18)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(id_cliente, javax.swing.GroupLayout.PREFERRED_SIZE, 164, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(nom_cliente, javax.swing.GroupLayout.PREFERRED_SIZE, 161, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(rnc, javax.swing.GroupLayout.PREFERRED_SIZE, 161, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(48, 48, 48)
                                        .addComponent(nom_cliente1, javax.swing.GroupLayout.PREFERRED_SIZE, 164, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(7, 7, 7)
                                        .addComponent(jComboBox2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                            .addGroup(layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(jLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(461, 461, 461)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(Limpiar1, javax.swing.GroupLayout.PREFERRED_SIZE, 241, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(Limpiar2, javax.swing.GroupLayout.PREFERRED_SIZE, 241, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(Limpiar3, javax.swing.GroupLayout.PREFERRED_SIZE, 241, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(123, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jButton4)
                        .addGap(18, 18, 18)
                        .addComponent(jButton5)
                        .addGap(18, 18, 18)
                        .addComponent(jButton3))
                    .addComponent(factura_credito)
                    .addComponent(factura_contado))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                            .addGap(40, 40, 40)
                            .addComponent(jLabel8)
                            .addGap(40, 40, 40)
                            .addComponent(sub_total, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(layout.createSequentialGroup()
                            .addComponent(jLabel10)
                            .addGap(42, 42, 42)
                            .addComponent(total_general, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jLabel9)
                        .addGap(37, 37, 37)
                        .addComponent(total_itbis, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(120, 120, 120))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(13, 13, 13)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(3, 3, 3)
                        .addComponent(jLabel11))
                    .addComponent(id_factura, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(11, 11, 11)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(7, 7, 7)
                                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(1, 1, 1)
                                .addComponent(id_cliente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(10, 10, 10)
                                .addComponent(nom_cliente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(51, 51, 51)
                                .addComponent(jComboBox2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(jLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(11, 11, 11)
                                        .addComponent(rnc, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(14, 14, 14)
                                        .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(15, 15, 15)
                                        .addComponent(nom_cliente1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(3, 3, 3)
                                .addComponent(jLabel7))
                            .addComponent(buscar_articulo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(14, 14, 14)
                        .addComponent(Limpiar1, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(Limpiar2)
                        .addGap(18, 18, 18)
                        .addComponent(Limpiar3)))
                .addGap(84, 84, 84)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2)
                    .addComponent(descripcion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3)
                    .addComponent(cantidad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5)
                    .addComponent(precio_venta, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 198, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(89, 89, 89)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jButton4, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jButton5, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jButton3))
                        .addGap(40, 40, 40)
                        .addComponent(factura_credito)
                        .addGap(0, 0, 0)
                        .addComponent(factura_contado))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(10, 10, 10)
                                .addComponent(jLabel8))
                            .addComponent(sub_total, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(20, 20, 20)
                                .addComponent(jLabel9))
                            .addComponent(total_itbis, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(12, 12, 12)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(20, 20, 20)
                                .addComponent(jLabel10))
                            .addComponent(total_general, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(59, Short.MAX_VALUE))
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

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
this.dispose();        // TODO add your handling code here:
    }//GEN-LAST:event_jButton3ActionPerformed

    private void buscar_articuloKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_buscar_articuloKeyReleased

    int tecla = evt.getKeyCode();
    int nk27 = 112;
    if (tecla == nk27) {
        if(total_general.getText().equals("")){
            JOptionPane.showMessageDialog(null,"DEBES FACTURAR AL MENOS UN PRODUCTO");
            buscar_articulo.requestFocus();
            return;
        }
    }

    int nk123 = 123;
    if (tecla == nk123) {
        registro_articulo2 window = new registro_articulo2(this);  
        window.setVisible(true);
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

    private void total_itbisActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_total_itbisActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_total_itbisActionPerformed

    private void tabla2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tabla2MouseClicked
       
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

    private void total_generalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_total_generalActionPerformed

    }//GEN-LAST:event_total_generalActionPerformed

    private void Limpiar1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Limpiar1ActionPerformed
if(total_general.getText().equals("")){
        JOptionPane.showMessageDialog(null,"NO HA FACTURADO NADA");
        return;
    }
if(factura_credito.isSelected()){
        tipo_factura="CREDITO";
    }
    if(factura_contado.isSelected()){
        tipo_factura="CONTADO";
    }
    subir_num_factura();
    actualizar_inventario();
    guardar_factura();      
    grabar_detalle();
    try {
        PreparedStatement psU = cn.prepareStatement("UPDATE contador SET id_factura=id_factura+1");
        psU.executeUpdate();

    } catch (SQLException ex) {
        Logger.getLogger(factura.class.getName()).log(Level.SEVERE, null, ex);
    }
    this.dispose();
    factura window=new factura();

    window.setVisible(true);
    window.setLocationRelativeTo(null);

        
    }//GEN-LAST:event_Limpiar1ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
imprimir();        // TODO add your handling code here:
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
if(factura_credito.isSelected()){
tipo_factura="CREDITO";
}
if(factura_contado.isSelected()){
tipo_factura="CONTADO";
    } 
guardar_factura();
grabar_detalle();
 
        
        
    
   
    try {
        PreparedStatement psU = cn.prepareStatement("UPDATE contador SET id_factura=id_factura+1");
        psU.executeUpdate();
      
        
    } catch (SQLException ex) {
        Logger.getLogger(factura.class.getName()).log(Level.SEVERE, null, ex);
    }
    
        
      JOptionPane.showMessageDialog(null,"FACTURA REGISTRADA CON EXITO");
      this.dispose();
      new factura().setVisible(true);
        
    
    
    }//GEN-LAST:event_jButton5ActionPerformed

    private void id_clienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_id_clienteActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_id_clienteActionPerformed

    private void id_clienteKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_id_clienteKeyReleased
        // TODO add your handling code here:
    }//GEN-LAST:event_id_clienteKeyReleased

    private void nom_clienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nom_clienteActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_nom_clienteActionPerformed

    private void nom_clienteKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_nom_clienteKeyReleased
        // TODO add your handling code here:
    }//GEN-LAST:event_nom_clienteKeyReleased

    private void id_clienteMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_id_clienteMouseClicked
new cliente().setVisible(true);        // TODO add your handling code here:
    }//GEN-LAST:event_id_clienteMouseClicked

    private void descripcionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_descripcionActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_descripcionActionPerformed

    private void jComboBox2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBox2ActionPerformed
/*try {
    conectar cc = new conectar();
    Connection cn = cc.conexion();
    Statement sq = cn.createStatement();
    ResultSet rq = sq.executeQuery("select id_ncf from tipo_ncf "
            + " where des_ncf= '" + jComboBox2.getSelectedItem() + "'");
    rq.next();
    id_fiscal = (String.valueOf(rq.getString("id_ncf")));
    nom_cliente1.setText(id_fiscal);
    cn.close();
} catch (SQLException ex) {
    JOptionPane.showMessageDialog(null, ex);
}

//codigo_articulo.requestFocus();

  */      // TODO add your handling code here:
    }//GEN-LAST:event_jComboBox2ActionPerformed

    private void nom_cliente1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nom_cliente1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_nom_cliente1ActionPerformed

    private void nom_cliente1KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_nom_cliente1KeyReleased
        // TODO add your handling code here:
    }//GEN-LAST:event_nom_cliente1KeyReleased

    private void Limpiar2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Limpiar2ActionPerformed
  mantenimiento_ncf ventana = new mantenimiento_ncf(this);
    ventana.setVisible(true);
    ventana.setLocationRelativeTo(null);        // TODO add your handling code here:
    }//GEN-LAST:event_Limpiar2ActionPerformed

    private void rncActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rncActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_rncActionPerformed

    private void rncKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_rncKeyReleased
        // TODO add your handling code here:
    }//GEN-LAST:event_rncKeyReleased

    private void Limpiar3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Limpiar3ActionPerformed
         // TODO add your handling code here:
    }//GEN-LAST:event_Limpiar3ActionPerformed

    private void Limpiar3MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_Limpiar3MouseClicked
new cuadre_de_caja().setVisible(true);            // TODO add your handling code here:
    }//GEN-LAST:event_Limpiar3MouseClicked
    


    public static void main(String args[]) {
       

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new factura().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Limpiar1;
    private javax.swing.JButton Limpiar2;
    private javax.swing.JButton Limpiar3;
    public static javax.swing.JTextField buscar_articulo;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JTextField cantidad;
    private javax.swing.JTextField descripcion;
    private javax.swing.JRadioButton factura_contado;
    private javax.swing.JRadioButton factura_credito;
    public static javax.swing.JTextField id_cliente;
    private javax.swing.JTextField id_factura;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JComboBox<String> jComboBox2;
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
    private javax.swing.JScrollPane jScrollPane1;
    public static javax.swing.JTextField nom_cliente;
    public static javax.swing.JTextField nom_cliente1;
    private javax.swing.JTextField precio_venta;
    public static javax.swing.JTextField rnc;
    private javax.swing.JTextField sub_total;
    private javax.swing.JTable tabla2;
    private javax.swing.JTextField total_general;
    private javax.swing.JTextField total_itbis;
    // End of variables declaration//GEN-END:variables
String reorden5="",precio_compra5="",itbis5="";
    conectar cc= new conectar();
    Connection cn = cc.conexion();
    String tipo_factura="";
     String total_itbis2="",sub_total23="", total_general2="";
     String num_usuario = "", id_fiscal = "";
}
