
package formularios;
//aqui se colocan las librerias.

import javax.swing.ButtonModel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;


public class calculo_matematico extends javax.swing.JFrame {
//variables publicas.
    String operacion="";
    
    public calculo_matematico() {
        initComponents();
        //inicia.
        Sumar.setSelected(true);
                
        n1.requestFocus();
                                }
  void agregar_datos() {
    DefaultTableModel maria = (DefaultTableModel)migue.getModel();
    //maria.getDataVector().clear();
        String [] registros = new String[4];
        registros[0]=n1.getText(); 
        registros[1]=n2.getText();
        registros[2]=operacion;
        registros[3]=Total.getText();
        maria.addRow(registros);
        migue.setModel(maria);
                        }  
    

// las funciones.
  void sumar_numero(){
float a=Float.parseFloat(n1.getText());
float b=Float.parseFloat(n2.getText());
float c=a+b;
Total.setText(String.valueOf(c)); 
operacion="suma";
                          }
  void restar_numero(){
float a=Float.parseFloat(n1.getText());
float b=Float.parseFloat(n2.getText());
float c=a-b;
Total.setText(String.valueOf(c));
operacion="resta";
                          }
    void multiplicar_numero(){
float a=Float.parseFloat(n1.getText());
float b=Float.parseFloat(n2.getText());
float c=a*b;
Total.setText(String.valueOf(c));
operacion="multiplicacion";
                          }
    void dividir_numero(){
float a=Float.parseFloat(n1.getText());
float b=Float.parseFloat(n2.getText());
float c=a/b;
Total.setText(String.valueOf(c));
operacion="division";
                          }
    
    void limpiar_datos()
    {
     n1.setText("");
n2.setText("");
Total.setText("");
n1.requestFocus();   
    }
 

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        jPanel1 = new javax.swing.JPanel();
        Calcular = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        Limpiar = new javax.swing.JButton();
        n1 = new javax.swing.JTextField();
        n2 = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        Total = new javax.swing.JTextField();
        Sumar = new javax.swing.JRadioButton();
        jRadioButton2 = new javax.swing.JRadioButton();
        Restar = new javax.swing.JRadioButton();
        Multiplicar = new javax.swing.JRadioButton();
        Dividir = new javax.swing.JRadioButton();
        t_numeros = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        migue = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Bienvenido, ingresa los valores");

        jPanel1.setBackground(new java.awt.Color(153, 153, 153));
        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder(" Bienvenido, ingresa los valores"));
        jPanel1.setForeground(new java.awt.Color(0, 153, 153));
        jPanel1.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N

        Calcular.setForeground(new java.awt.Color(0, 153, 153));
        Calcular.setText("Calcular");
        Calcular.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CalcularActionPerformed(evt);
            }
        });

        jButton2.setForeground(new java.awt.Color(0, 153, 153));
        jButton2.setText("Salir");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        Limpiar.setForeground(new java.awt.Color(0, 153, 153));
        Limpiar.setText("Limpiar");
        Limpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LimpiarActionPerformed(evt);
            }
        });

        n1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                n1ActionPerformed(evt);
            }
        });

        n2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                n2ActionPerformed(evt);
            }
        });

        jLabel1.setForeground(new java.awt.Color(0, 153, 153));
        jLabel1.setText("Numero 1");

        jLabel2.setForeground(new java.awt.Color(0, 153, 153));
        jLabel2.setText("Numero 2");

        jLabel3.setForeground(new java.awt.Color(0, 153, 153));
        jLabel3.setText("Total");

        Total.setEditable(false);

        buttonGroup1.add(Sumar);
        Sumar.setForeground(new java.awt.Color(0, 153, 153));
        Sumar.setText("Sumar");

        jRadioButton2.setText("Sumar");

        buttonGroup1.add(Restar);
        Restar.setForeground(new java.awt.Color(0, 153, 153));
        Restar.setText("Restar");

        buttonGroup1.add(Multiplicar);
        Multiplicar.setForeground(new java.awt.Color(0, 153, 153));
        Multiplicar.setText("Mult");
        Multiplicar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MultiplicarActionPerformed(evt);
            }
        });

        buttonGroup1.add(Dividir);
        Dividir.setForeground(new java.awt.Color(0, 153, 153));
        Dividir.setText("Dividir");

        t_numeros.setForeground(new java.awt.Color(0, 153, 153));
        t_numeros.setText("Agrergar");
        t_numeros.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                t_numerosActionPerformed(evt);
            }
        });

        migue.setBackground(new java.awt.Color(0, 153, 153));
        migue.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "N1", "N2", "OPERACION", "Total"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        migue.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                migueMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(migue);
        if (migue.getColumnModel().getColumnCount() > 0) {
            migue.getColumnModel().getColumn(0).setMinWidth(100);
            migue.getColumnModel().getColumn(0).setMaxWidth(100);
            migue.getColumnModel().getColumn(1).setMinWidth(100);
            migue.getColumnModel().getColumn(1).setMaxWidth(100);
            migue.getColumnModel().getColumn(2).setMinWidth(100);
            migue.getColumnModel().getColumn(2).setMaxWidth(100);
            migue.getColumnModel().getColumn(3).setMinWidth(100);
            migue.getColumnModel().getColumn(3).setMaxWidth(100);
        }

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(37, 37, 37)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel1)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(n1, javax.swing.GroupLayout.PREFERRED_SIZE, 122, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(jLabel2)
                                    .addComponent(jLabel3))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(n2, javax.swing.GroupLayout.PREFERRED_SIZE, 122, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(Total, javax.swing.GroupLayout.PREFERRED_SIZE, 122, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(51, 51, 51)
                        .addComponent(Calcular)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 73, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(Limpiar)))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(jRadioButton2))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(Restar)
                            .addComponent(Sumar, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(Multiplicar)
                            .addComponent(Dividir))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 3, Short.MAX_VALUE)))
                .addGap(77, 77, 77)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(t_numeros)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 401, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(73, 73, 73))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(53, 53, 53)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(t_numeros)
                        .addGap(18, 18, 18)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 274, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addGroup(jPanel1Layout.createSequentialGroup()
                            .addGap(63, 63, 63)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(n1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel1))
                            .addGap(18, 18, 18)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(n2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel2))
                            .addGap(11, 11, 11)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(Total, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel3))
                            .addGap(59, 59, 59)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(Calcular)
                                .addComponent(jButton2)
                                .addComponent(Limpiar)))
                        .addGroup(jPanel1Layout.createSequentialGroup()
                            .addComponent(jRadioButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 0, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(Sumar, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(13, 13, 13)
                            .addComponent(Restar)
                            .addGap(30, 30, 30)
                            .addComponent(Multiplicar)
                            .addGap(28, 28, 28)
                            .addComponent(Dividir))))
                .addContainerGap(52, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void CalcularActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CalcularActionPerformed

   if(Sumar.isSelected()){
   sumar_numero();
                      }
if(Restar.isSelected()){
    restar_numero();
                       }
if(Multiplicar.isSelected()){
    multiplicar_numero();
                       }
if(Dividir.isSelected()){
    dividir_numero();
                       }

        
    }//GEN-LAST:event_CalcularActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
this.dispose();        // TODO add your handling code here:
    }//GEN-LAST:event_jButton2ActionPerformed

    private void n1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_n1ActionPerformed
if(n1.getText().equals("")){
JOptionPane.showMessageDialog(null,"EL NUMERO 1 ESTA EN BLANCO");
n1.requestFocus();
return;
                           }
        n2.requestFocus();        // TODO add your handling code here:
    }//GEN-LAST:event_n1ActionPerformed

    private void n2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_n2ActionPerformed
if(n2.getText().equals("")){
JOptionPane.showMessageDialog(null,"EL NUMERO 2 ESTA EN BLANCO");
n2.requestFocus();
return;
                           }        // TODO add your handling code here:
    }//GEN-LAST:event_n2ActionPerformed

    private void LimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LimpiarActionPerformed
limpiar_datos();

// TODO add your handling code here:
    }//GEN-LAST:event_LimpiarActionPerformed

    private void MultiplicarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MultiplicarActionPerformed
       // TODO add your handling code here:
    }//GEN-LAST:event_MultiplicarActionPerformed

    private void t_numerosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_t_numerosActionPerformed
agregar_datos();       // TODO add your handling code here:;
    }//GEN-LAST:event_t_numerosActionPerformed

    private void migueMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_migueMouseClicked
       int fila = migue.getSelectedRow();
        if (fila >= 0) {

    n1.setText(migue.getValueAt(fila, 0).toString());
    n2.setText(migue.getValueAt(fila, 1).toString());
    if (migue.getValueAt(fila, 2).toString().equals("suma")){
    Sumar.setSelected(true);
                                                             }
    if (migue.getValueAt(fila, 2).toString().equals("resta")){
    Restar.setSelected(true);
                                                             }
    if (migue.getValueAt(fila, 2).toString().equals("multiplicacion")){
    Multiplicar.setSelected(true);
                                                                       }
    if (migue.getValueAt(fila, 2).toString().equals("division")){
    Dividir.setSelected(true); 
                                                                 }
    
    
                                                                  
    Total.setText(migue.getValueAt(fila, 3).toString());
    
              }

    }//GEN-LAST:event_migueMouseClicked

    
    public static void main(String args[]) {
        
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new calculo_matematico().setVisible(true);
                              }
                                                       });
                                           }
//variables publicas.
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Calcular;
    private javax.swing.JRadioButton Dividir;
    private javax.swing.JButton Limpiar;
    private javax.swing.JRadioButton Multiplicar;
    private javax.swing.JRadioButton Restar;
    private javax.swing.JRadioButton Sumar;
    private javax.swing.JTextField Total;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JRadioButton jRadioButton2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable migue;
    private javax.swing.JTextField n1;
    private javax.swing.JTextField n2;
    private javax.swing.JButton t_numeros;
    // End of variables declaration//GEN-END:variables
                                                             }
