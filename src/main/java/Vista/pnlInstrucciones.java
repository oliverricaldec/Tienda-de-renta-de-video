package Vista;

import Controlador.Administrador;
import Modelo.*;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
public class pnlInstrucciones extends javax.swing.JPanel {
Administrador obj = new Administrador();
    public pnlInstrucciones() {
        initComponents();
        cargarCombo();
        cargarCombo2();
    }
void cargarCombo(){
    //limpiar el combo
    CBXIDSOCI1.removeAllItems();
    CBXIDSOCI1.addItem("Elegir");
    for(Socio x:obj.lisSoc()){
        CBXIDSOCI1.addItem(x.getIDSO());
    }
}
void cargarCombo2(){
    //limpiar el combo
    CBXIDPELI1.removeAllItems();
    CBXIDPELI1.addItem("Elegir");
    for(Pelicula x:obj.lisPel()){
        CBXIDPELI1.addItem(x.getIDPE());
    }
}
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jTabbedPane1 = new javax.swing.JTabbedPane();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        TXTCALII1 = new javax.swing.JTextField();
        TXTCOMI1 = new javax.swing.JTextField();
        TXTESI1 = new javax.swing.JTextField();
        TXTFECI1 = new javax.swing.JTextField();
        CBXIDSOCI1 = new javax.swing.JComboBox<>();
        CBXIDPELI1 = new javax.swing.JComboBox<>();
        jLabel7 = new javax.swing.JLabel();
        BTNINSEI1 = new javax.swing.JButton();
        jLabel8 = new javax.swing.JLabel();
        BTNCERRAI1 = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        BTNINSERTI2 = new javax.swing.JButton();
        TXTIDGENI2 = new javax.swing.JTextField();
        TXTNOMGI2 = new javax.swing.JTextField();
        BTNCERRARI2 = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        BTNACTI3 = new javax.swing.JButton();
        BTNCERRARI3 = new javax.swing.JButton();
        jScrollPane4 = new javax.swing.JScrollPane();
        TBLDATRA = new javax.swing.JTable();
        jLabel12 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        BTNLISTI4 = new javax.swing.JButton();
        BTNCERRARI4 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        TBLCALII4 = new javax.swing.JTable();
        jPanel5 = new javax.swing.JPanel();
        BTNLISTARI5 = new javax.swing.JButton();
        BTNCERRARI5 = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        TBLGENI5 = new javax.swing.JTable();
        jPanel6 = new javax.swing.JPanel();
        BTNLISTARI6 = new javax.swing.JButton();
        BTNCERRARI6 = new javax.swing.JButton();
        jScrollPane5 = new javax.swing.JScrollPane();
        TBLDATRA1I6 = new javax.swing.JTable();

        jTabbedPane1.setBackground(new java.awt.Color(224, 228, 206));
        jTabbedPane1.setFont(new java.awt.Font("Segoe UI Historic", 1, 12)); // NOI18N

        jPanel1.setBackground(new java.awt.Color(255, 204, 102));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel1.setText("ID Calificacion");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 58, 93, -1));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel2.setText("Comentario");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 92, 93, -1));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel3.setText("Estrellas");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 132, 93, -1));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel4.setText("Fecha");
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 199, 37, -1));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel5.setText("ID Socio");
        jPanel1.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(281, 58, 61, -1));

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel6.setText("ID Pelicula");
        jPanel1.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 132, 61, -1));
        jPanel1.add(TXTCALII1, new org.netbeans.lib.awtextra.AbsoluteConstraints(119, 55, 106, -1));
        jPanel1.add(TXTCOMI1, new org.netbeans.lib.awtextra.AbsoluteConstraints(119, 89, 355, -1));
        jPanel1.add(TXTESI1, new org.netbeans.lib.awtextra.AbsoluteConstraints(119, 129, 103, -1));
        jPanel1.add(TXTFECI1, new org.netbeans.lib.awtextra.AbsoluteConstraints(119, 196, 103, -1));

        jPanel1.add(CBXIDSOCI1, new org.netbeans.lib.awtextra.AbsoluteConstraints(348, 55, 126, -1));

        jPanel1.add(CBXIDPELI1, new org.netbeans.lib.awtextra.AbsoluteConstraints(347, 129, 127, -1));

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel7.setText("Insertar Calificacion");
        jPanel1.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, 230, -1));

        BTNINSEI1.setBackground(new java.awt.Color(0, 0, 0));
        BTNINSEI1.setFont(new java.awt.Font("NSimSun", 1, 18)); // NOI18N
        BTNINSEI1.setForeground(new java.awt.Color(255, 255, 255));
        BTNINSEI1.setText("INSERTAR");
        BTNINSEI1.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 3, true));
        BTNINSEI1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTNINSEI1ActionPerformed(evt);
            }
        });
        jPanel1.add(BTNINSEI1, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 310, 100, -1));

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        jLabel8.setText("Insertar la fecha en este formato: YYYY-MM-DD");
        jPanel1.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 169, 340, -1));

        BTNCERRAI1.setBackground(new java.awt.Color(0, 0, 0));
        BTNCERRAI1.setFont(new java.awt.Font("NSimSun", 1, 18)); // NOI18N
        BTNCERRAI1.setForeground(new java.awt.Color(255, 255, 255));
        BTNCERRAI1.setText("CERRAR");
        BTNCERRAI1.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 3, true));
        BTNCERRAI1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTNCERRAI1ActionPerformed(evt);
            }
        });
        jPanel1.add(BTNCERRAI1, new org.netbeans.lib.awtextra.AbsoluteConstraints(418, 310, 90, -1));

        jTabbedPane1.addTab("Instruccion 1", jPanel1);

        jPanel2.setBackground(new java.awt.Color(255, 204, 102));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel9.setText("Insertar un nuevo genero");
        jPanel2.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 30, 180, -1));

        jLabel10.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel10.setText("ID Genero");
        jPanel2.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 80, 90, -1));

        jLabel11.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel11.setText("Nombre");
        jPanel2.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 70, 63, -1));

        BTNINSERTI2.setBackground(new java.awt.Color(0, 0, 0));
        BTNINSERTI2.setFont(new java.awt.Font("NSimSun", 1, 18)); // NOI18N
        BTNINSERTI2.setForeground(new java.awt.Color(255, 255, 255));
        BTNINSERTI2.setText("INSERTAR");
        BTNINSERTI2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTNINSERTI2ActionPerformed(evt);
            }
        });
        jPanel2.add(BTNINSERTI2, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 190, -1, -1));
        jPanel2.add(TXTIDGENI2, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 130, 126, -1));
        jPanel2.add(TXTNOMGI2, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 130, 126, -1));

        BTNCERRARI2.setBackground(new java.awt.Color(0, 0, 0));
        BTNCERRARI2.setFont(new java.awt.Font("NSimSun", 1, 36)); // NOI18N
        BTNCERRARI2.setForeground(new java.awt.Color(255, 255, 255));
        BTNCERRARI2.setText("CERRAR");
        BTNCERRARI2.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 3, true));
        BTNCERRARI2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTNCERRARI2ActionPerformed(evt);
            }
        });
        jPanel2.add(BTNCERRARI2, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 310, -1, -1));

        jTabbedPane1.addTab("Instruccion 2", jPanel2);

        jPanel3.setBackground(new java.awt.Color(255, 204, 102));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        BTNACTI3.setBackground(new java.awt.Color(0, 0, 0));
        BTNACTI3.setFont(new java.awt.Font("NSimSun", 1, 18)); // NOI18N
        BTNACTI3.setForeground(new java.awt.Color(255, 255, 255));
        BTNACTI3.setText("Mostrar");
        BTNACTI3.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 3, true));
        BTNACTI3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTNACTI3ActionPerformed(evt);
            }
        });
        jPanel3.add(BTNACTI3, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 52, 80, -1));

        BTNCERRARI3.setBackground(new java.awt.Color(0, 0, 0));
        BTNCERRARI3.setFont(new java.awt.Font("NSimSun", 1, 18)); // NOI18N
        BTNCERRARI3.setForeground(new java.awt.Color(255, 255, 255));
        BTNCERRARI3.setText("Cerrar");
        BTNCERRARI3.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 3, true));
        BTNCERRARI3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTNCERRARI3ActionPerformed(evt);
            }
        });
        jPanel3.add(BTNCERRARI3, new org.netbeans.lib.awtextra.AbsoluteConstraints(383, 50, 70, -1));

        TBLDATRA.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "IDTrab", "Nombre", "Apellido", "Telefono", "Direccion"
            }
        ));
        jScrollPane4.setViewportView(TBLDATRA);

        jPanel3.add(jScrollPane4, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 93, 610, 300));

        jLabel12.setBackground(new java.awt.Color(255, 204, 102));
        jLabel12.setFont(new java.awt.Font("Sitka Text", 1, 14)); // NOI18N
        jLabel12.setText("Mostrar todos los trabajadores con un nombre que empiece con S");
        jPanel3.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 20, 464, 30));

        jTabbedPane1.addTab("Instruccion 3", jPanel3);

        jPanel4.setBackground(new java.awt.Color(255, 204, 102));
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        BTNLISTI4.setBackground(new java.awt.Color(0, 0, 0));
        BTNLISTI4.setFont(new java.awt.Font("NSimSun", 1, 18)); // NOI18N
        BTNLISTI4.setForeground(new java.awt.Color(255, 255, 255));
        BTNLISTI4.setText("LISTAR");
        BTNLISTI4.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 3, true));
        BTNLISTI4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTNLISTI4ActionPerformed(evt);
            }
        });
        jPanel4.add(BTNLISTI4, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 20, 100, -1));

        BTNCERRARI4.setBackground(new java.awt.Color(0, 0, 0));
        BTNCERRARI4.setFont(new java.awt.Font("NSimSun", 1, 18)); // NOI18N
        BTNCERRARI4.setForeground(new java.awt.Color(255, 255, 255));
        BTNCERRARI4.setText("CERRAR");
        BTNCERRARI4.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 3, true));
        BTNCERRARI4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTNCERRARI4ActionPerformed(evt);
            }
        });
        jPanel4.add(BTNCERRARI4, new org.netbeans.lib.awtextra.AbsoluteConstraints(413, 20, 90, -1));

        TBLCALII4.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "IDCalificacion", "Estrellas", "Fecha", "IDSocio", "IDPelicula"
            }
        ));
        jScrollPane1.setViewportView(TBLCALII4);

        jPanel4.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 60, 507, 330));

        jTabbedPane1.addTab("ListaCalificaciones", jPanel4);

        jPanel5.setBackground(new java.awt.Color(255, 204, 102));
        jPanel5.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        BTNLISTARI5.setBackground(new java.awt.Color(0, 0, 0));
        BTNLISTARI5.setFont(new java.awt.Font("NSimSun", 1, 18)); // NOI18N
        BTNLISTARI5.setForeground(new java.awt.Color(255, 255, 255));
        BTNLISTARI5.setText("LISTAR");
        BTNLISTARI5.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 3, true));
        BTNLISTARI5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTNLISTARI5ActionPerformed(evt);
            }
        });
        jPanel5.add(BTNLISTARI5, new org.netbeans.lib.awtextra.AbsoluteConstraints(111, 19, 90, -1));

        BTNCERRARI5.setBackground(new java.awt.Color(0, 0, 0));
        BTNCERRARI5.setFont(new java.awt.Font("NSimSun", 1, 18)); // NOI18N
        BTNCERRARI5.setForeground(new java.awt.Color(255, 255, 255));
        BTNCERRARI5.setText("CERRAR");
        BTNCERRARI5.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 3, true));
        BTNCERRARI5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTNCERRARI5ActionPerformed(evt);
            }
        });
        jPanel5.add(BTNCERRARI5, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 20, 110, -1));

        TBLGENI5.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null}
            },
            new String [] {
                "IDGenero", "Nombre"
            }
        ));
        jScrollPane2.setViewportView(TBLGENI5);

        jPanel5.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(16, 69, 508, 302));

        jTabbedPane1.addTab("ListaGenero", jPanel5);

        jPanel6.setBackground(new java.awt.Color(255, 204, 102));
        jPanel6.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        BTNLISTARI6.setBackground(new java.awt.Color(0, 0, 0));
        BTNLISTARI6.setFont(new java.awt.Font("NSimSun", 1, 18)); // NOI18N
        BTNLISTARI6.setForeground(new java.awt.Color(255, 255, 255));
        BTNLISTARI6.setText("LISTAR");
        BTNLISTARI6.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 3, true));
        BTNLISTARI6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTNLISTARI6ActionPerformed(evt);
            }
        });
        jPanel6.add(BTNLISTARI6, new org.netbeans.lib.awtextra.AbsoluteConstraints(153, 16, 80, -1));

        BTNCERRARI6.setBackground(new java.awt.Color(0, 0, 0));
        BTNCERRARI6.setFont(new java.awt.Font("NSimSun", 1, 18)); // NOI18N
        BTNCERRARI6.setForeground(new java.awt.Color(255, 255, 255));
        BTNCERRARI6.setText("CERRAR");
        BTNCERRARI6.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 3, true));
        BTNCERRARI6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTNCERRARI6ActionPerformed(evt);
            }
        });
        jPanel6.add(BTNCERRARI6, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 16, 100, -1));

        TBLDATRA1I6.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "IDTrab", "Nombre", "Apellido", "Telefono", "Direccion"
            }
        ));
        jScrollPane5.setViewportView(TBLDATRA1I6);

        jPanel6.add(jScrollPane5, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 51, 597, 351));

        jTabbedPane1.addTab("ListaTrabajadores", jPanel6);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jTabbedPane1)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jTabbedPane1)
        );
    }// </editor-fold>//GEN-END:initComponents

    private void BTNINSEI1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTNINSEI1ActionPerformed
        Calificacion ca = new Calificacion();
        if(TXTCALII1.getText().isEmpty() || TXTCOMI1.getText().isEmpty() ||
            TXTESI1.getText().isEmpty() || TXTFECI1.getText().isEmpty())
        {
            JOptionPane.showMessageDialog(null, "No puede dejar los campos vacios"
                , "Campos Vacios", HEIGHT);
        }else{
            ca.setIdcal(TXTCALII1.getText());
            ca.setCocali(TXTCOMI1.getText());
            ca.setEstcali(Integer.parseInt(TXTESI1.getText()));
            ca.setFecali(TXTFECI1.getText());
            ca.setIdso(CBXIDSOCI1.getSelectedItem().toString());
            ca.setIdpeli(CBXIDPELI1.getSelectedItem().toString());
            obj.InsertCali(ca);
            JOptionPane.showMessageDialog(null, "Calificacion Ingresada Exitosamente"
                , "Ingreso Exitoso", JOptionPane.INFORMATION_MESSAGE);
        }
    }//GEN-LAST:event_BTNINSEI1ActionPerformed

    private void BTNCERRAI1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTNCERRAI1ActionPerformed
        cerrarInicio();
    }//GEN-LAST:event_BTNCERRAI1ActionPerformed

    private void BTNINSERTI2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTNINSERTI2ActionPerformed
        Genero ge = new Genero();
        if(TXTIDGENI2.getText().isEmpty() || TXTNOMGI2.getText().isEmpty() )
        {
            JOptionPane.showMessageDialog(null, "No puede dejar los campos vacios"
                , "Campos Vacios", HEIGHT);
        }else{
            ge.setIDGE(TXTIDGENI2.getText());
            ge.setNOMGE(TXTNOMGI2.getText());
            obj.InsertNewGen(ge);
            JOptionPane.showMessageDialog(null, "Genero Agregado Exitosamente"
                , "Ingreso Exitoso", JOptionPane.INFORMATION_MESSAGE);
        }
    }//GEN-LAST:event_BTNINSERTI2ActionPerformed

    private void BTNCERRARI2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTNCERRARI2ActionPerformed
        cerrarInicio();
    }//GEN-LAST:event_BTNCERRARI2ActionPerformed

    private void BTNACTI3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTNACTI3ActionPerformed
        DefaultTableModel dt =(DefaultTableModel)TBLDATRA.getModel();
        dt.setRowCount(0);
        for(Trabajador x:obj.lisTraWS()){
            Object v[]={x.getIdtr(), x.getNomtra(), x.getApetra(), x.getTeltra(), x.getDitra()};
            dt.addRow(v);
        }
    }//GEN-LAST:event_BTNACTI3ActionPerformed

    private void BTNCERRARI3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTNCERRARI3ActionPerformed
        cerrarInicio();
    }//GEN-LAST:event_BTNCERRARI3ActionPerformed

    private void BTNLISTI4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTNLISTI4ActionPerformed
        listarCali();
    }//GEN-LAST:event_BTNLISTI4ActionPerformed

    private void BTNCERRARI4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTNCERRARI4ActionPerformed
        cerrarInicio();
    }//GEN-LAST:event_BTNCERRARI4ActionPerformed

    private void BTNLISTARI5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTNLISTARI5ActionPerformed
        listarGenero();
    }//GEN-LAST:event_BTNLISTARI5ActionPerformed

    private void BTNCERRARI5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTNCERRARI5ActionPerformed
        cerrarInicio();
    }//GEN-LAST:event_BTNCERRARI5ActionPerformed

    private void BTNLISTARI6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTNLISTARI6ActionPerformed
        listarTrabajadores();
    }//GEN-LAST:event_BTNLISTARI6ActionPerformed

    private void BTNCERRARI6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTNCERRARI6ActionPerformed
        cerrarInicio();
    }//GEN-LAST:event_BTNCERRARI6ActionPerformed
public void listarCali(){
    DefaultTableModel dt =(DefaultTableModel)TBLCALII4.getModel();
    dt.setRowCount(0);
    for(Calificacion x:obj.lisCal()){
        Object v[]={x.getIdcal(), x.getEstcali(), x.getFecali(), x.getIdso(), x.getIdpeli()};
        dt.addRow(v);
    }
    }
public void listarGenero(){
    DefaultTableModel dt =(DefaultTableModel)TBLGENI5.getModel();
    dt.setRowCount(0);
    for(Genero x:obj.lisGen()){
        Object v[]={x.getIDGE(), x.getNOMGE()};
        dt.addRow(v);
    }
    }
public void listarTrabajadores(){
    DefaultTableModel dt =(DefaultTableModel)TBLDATRA1I6.getModel();
    dt.setRowCount(0);
    for(Trabajador x:obj.lisTra()){
        Object v[]={x.getIdtr(), x.getNomtra(), x.getApetra(), x.getTeltra(), x.getDitra()};
        dt.addRow(v);
    }
    }
public void cerrarInicio(){
    frmInicio newframe = new frmInicio();
        newframe.setVisible(true);
        setVisible(false);
}

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BTNACTI3;
    private javax.swing.JButton BTNCERRAI1;
    private javax.swing.JButton BTNCERRARI2;
    private javax.swing.JButton BTNCERRARI3;
    private javax.swing.JButton BTNCERRARI4;
    private javax.swing.JButton BTNCERRARI5;
    private javax.swing.JButton BTNCERRARI6;
    private javax.swing.JButton BTNINSEI1;
    private javax.swing.JButton BTNINSERTI2;
    private javax.swing.JButton BTNLISTARI5;
    private javax.swing.JButton BTNLISTARI6;
    private javax.swing.JButton BTNLISTI4;
    private javax.swing.JComboBox<String> CBXIDPELI1;
    private javax.swing.JComboBox<String> CBXIDSOCI1;
    private javax.swing.JTable TBLCALII4;
    private javax.swing.JTable TBLDATRA;
    private javax.swing.JTable TBLDATRA1I6;
    private javax.swing.JTable TBLGENI5;
    private javax.swing.JTextField TXTCALII1;
    private javax.swing.JTextField TXTCOMI1;
    private javax.swing.JTextField TXTESI1;
    private javax.swing.JTextField TXTFECI1;
    private javax.swing.JTextField TXTIDGENI2;
    private javax.swing.JTextField TXTNOMGI2;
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
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JTabbedPane jTabbedPane1;
    // End of variables declaration//GEN-END:variables
}
