package Vista;
import Controlador.*;
import Modelo.*;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
public class pnlbusqueda extends javax.swing.JPanel {
Administrador obj = new Administrador();
Adm a = new Adm();
    public pnlbusqueda() {
        initComponents();
        OrdenarQuickTEL();
        listarCalificacion();
        listarPrestamo();
        OrdenarBur();
    }
//LISTAS ORDENADAS 
    public void OrdenarQuickTEL(){
    DefaultTableModel dt =(DefaultTableModel)tbltra.getModel();
    dt.setRowCount(0);
    for(Trabajador x:a.OQuickTel()){
        Object v[]={x.getIdtr(), x.getNomtra(), x.getApetra(), x.getTeltra(), x.getDitra()};
        dt.addRow(v);
    }
    } 
    public void listarCalificacion(){
    DefaultTableModel dt =(DefaultTableModel)tblcal.getModel();
    dt.setRowCount(0);
    for(Calificacion x:obj.lisCal()){
        Object v[]={x.getIdcal(), x.getCocali(), x.getEstcali(), x.getFecali(), x.getIdso(), x.getIdpeli()};
        dt.addRow(v);
    }
    } 
      public void OrdenarBur(){
    DefaultTableModel dt =(DefaultTableModel)tblsoc.getModel();
    dt.setRowCount(0);
    for(Socio x:a.OBurbuja()){
        Object v[]={x.getIDSO(), x.getNOSO(), x.getAPESO(), x.getTELSO(), x.getDISO()};
        dt.addRow(v);
    }
    }   
       public void listarPrestamo(){
    DefaultTableModel dt =(DefaultTableModel)tblpre.getModel();
    dt.setRowCount(0);
    for(Prestamo x:obj.lisPre()){
        Object v[]={x.getIDPRE(), x.getFECPRE(), x.getFECDEV(), x.getIDSO(), x.getIDTR()};
        dt.addRow(v);
    }
    }   
    
  
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jTabbedPane1 = new javax.swing.JTabbedPane();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        txtidtra = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbltra = new javax.swing.JTable();
        jLabel5 = new javax.swing.JLabel();
        btntra = new javax.swing.JButton();
        btncer1 = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        txtidcal = new javax.swing.JTextField();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblcal = new javax.swing.JTable();
        btncal = new javax.swing.JButton();
        btncer2 = new javax.swing.JButton();
        jLabel8 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        txtidpre = new javax.swing.JTextField();
        jScrollPane3 = new javax.swing.JScrollPane();
        tblpre = new javax.swing.JTable();
        jLabel6 = new javax.swing.JLabel();
        btnpres = new javax.swing.JButton();
        btncer3 = new javax.swing.JButton();
        jPanel4 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        txtidsoc = new javax.swing.JTextField();
        jScrollPane4 = new javax.swing.JScrollPane();
        tblsoc = new javax.swing.JTable();
        btnsoc = new javax.swing.JButton();
        btncer4 = new javax.swing.JButton();
        jLabel7 = new javax.swing.JLabel();

        jTabbedPane1.setBackground(new java.awt.Color(0, 153, 204));
        jTabbedPane1.setForeground(new java.awt.Color(255, 255, 255));
        jTabbedPane1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N

        jPanel1.setBackground(new java.awt.Color(0, 102, 102));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Ingrese el ID del Trabajador");

        tbltra.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "ID", "Nombre", "Apellido", "Telefono", "Direccion"
            }
        ));
        jScrollPane1.setViewportView(tbltra);

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("Ejemplo: XXXX");

        btntra.setBackground(new java.awt.Color(0, 0, 0));
        btntra.setFont(new java.awt.Font("NSimSun", 1, 18)); // NOI18N
        btntra.setForeground(new java.awt.Color(255, 255, 255));
        btntra.setText("Buscar");
        btntra.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 3, true));
        btntra.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btntraActionPerformed(evt);
            }
        });

        btncer1.setBackground(new java.awt.Color(0, 0, 0));
        btncer1.setFont(new java.awt.Font("NSimSun", 1, 18)); // NOI18N
        btncer1.setForeground(new java.awt.Color(255, 255, 255));
        btncer1.setText("Cerrar");
        btncer1.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 3, true));
        btncer1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btncer1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(148, 148, 148)
                .addComponent(btntra)
                .addGap(106, 106, 106)
                .addComponent(btncer1)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 523, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 182, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 40, Short.MAX_VALUE)
                        .addComponent(txtidtra, javax.swing.GroupLayout.PREFERRED_SIZE, 86, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(52, 52, 52)
                        .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(92, 92, 92))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(txtidtra, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 303, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 30, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btntra)
                    .addComponent(btncer1))
                .addGap(31, 31, 31))
        );

        jTabbedPane1.addTab("Sec.Trabajador", jPanel1);

        jPanel3.setBackground(new java.awt.Color(0, 102, 102));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Ingrese el ID de la Calificacion");

        tblcal.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "ID", "Comentario", "Estrellas", "Fecha", "IDSocio", "IDPelicula"
            }
        ));
        jScrollPane2.setViewportView(tblcal);

        btncal.setBackground(new java.awt.Color(0, 0, 0));
        btncal.setFont(new java.awt.Font("NSimSun", 1, 18)); // NOI18N
        btncal.setForeground(new java.awt.Color(255, 255, 255));
        btncal.setText("Buscar");
        btncal.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 3, true));
        btncal.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btncalActionPerformed(evt);
            }
        });

        btncer2.setBackground(new java.awt.Color(0, 0, 0));
        btncer2.setFont(new java.awt.Font("NSimSun", 1, 18)); // NOI18N
        btncer2.setForeground(new java.awt.Color(255, 255, 255));
        btncer2.setText("Cerrar");
        btncer2.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 3, true));
        btncer2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btncer2ActionPerformed(evt);
            }
        });

        jLabel8.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setText("Ejemplo: I00X");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(129, 129, 129)
                        .addComponent(btncal, javax.swing.GroupLayout.PREFERRED_SIZE, 86, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(118, 118, 118)
                        .addComponent(btncer2, javax.swing.GroupLayout.PREFERRED_SIZE, 74, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(23, 23, 23)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 542, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 195, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(33, 33, 33)
                                .addComponent(txtidcal, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 86, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addContainerGap(25, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(13, 13, 13)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtidcal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel8))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 313, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 26, Short.MAX_VALUE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btncal)
                    .addComponent(btncer2))
                .addGap(34, 34, 34))
        );

        jTabbedPane1.addTab("Sec.Calificacion", jPanel3);

        jPanel2.setBackground(new java.awt.Color(0, 102, 102));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("Ingresar ID del Prestamo");

        tblpre.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "ID", "F.Prestamos", "F.Devolucion", "IDSocio", "IDTrabajador", "IDPeli"
            }
        ));
        jScrollPane3.setViewportView(tblpre);

        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("Ejemplo: D00X");

        btnpres.setBackground(new java.awt.Color(0, 0, 0));
        btnpres.setFont(new java.awt.Font("NSimSun", 1, 18)); // NOI18N
        btnpres.setForeground(new java.awt.Color(255, 255, 255));
        btnpres.setText("Buscar");
        btnpres.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 3, true));
        btnpres.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnpresActionPerformed(evt);
            }
        });

        btncer3.setBackground(new java.awt.Color(0, 0, 0));
        btncer3.setFont(new java.awt.Font("NSimSun", 1, 18)); // NOI18N
        btncer3.setForeground(new java.awt.Color(255, 255, 255));
        btncer3.setText("Cerrar");
        btncer3.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 3, true));
        btncer3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btncer3ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(23, 23, 23)
                        .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 167, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(27, 27, 27)
                        .addComponent(txtidpre, javax.swing.GroupLayout.PREFERRED_SIZE, 122, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(38, 38, 38)
                        .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(14, 14, 14)
                        .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 545, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(142, 142, 142)
                        .addComponent(btnpres, javax.swing.GroupLayout.PREFERRED_SIZE, 82, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(95, 95, 95)
                        .addComponent(btncer3, javax.swing.GroupLayout.PREFERRED_SIZE, 84, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(31, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtidpre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel6))
                .addGap(27, 27, 27)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.DEFAULT_SIZE, 299, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnpres)
                    .addComponent(btncer3))
                .addGap(48, 48, 48))
        );

        jTabbedPane1.addTab("Bin.Prestamo", jPanel2);

        jPanel4.setBackground(new java.awt.Color(0, 102, 102));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("Ingresar ID del Socio");

        tblsoc.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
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
                "IDSOCIO", "Nombre", "Apellido", "Telefono", "Direccion"
            }
        ));
        jScrollPane4.setViewportView(tblsoc);

        btnsoc.setBackground(new java.awt.Color(0, 0, 0));
        btnsoc.setFont(new java.awt.Font("NSimSun", 1, 18)); // NOI18N
        btnsoc.setForeground(new java.awt.Color(255, 255, 255));
        btnsoc.setText("Buscar");
        btnsoc.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 3, true));
        btnsoc.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnsocActionPerformed(evt);
            }
        });

        btncer4.setBackground(new java.awt.Color(0, 0, 0));
        btncer4.setFont(new java.awt.Font("NSimSun", 1, 18)); // NOI18N
        btncer4.setForeground(new java.awt.Color(255, 255, 255));
        btncer4.setText("Cerrar");
        btncer4.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 3, true));
        btncer4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btncer4ActionPerformed(evt);
            }
        });

        jLabel7.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("Ejemplo: A00X");

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(19, 19, 19)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 547, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(38, 38, 38)
                                .addComponent(txtidsoc, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(62, 62, 62)
                                .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(150, 150, 150)
                        .addComponent(btnsoc, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(84, 84, 84)
                        .addComponent(btncer4, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(24, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(txtidsoc, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel7))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane4, javax.swing.GroupLayout.DEFAULT_SIZE, 328, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnsoc)
                    .addComponent(btncer4))
                .addGap(24, 24, 24))
        );

        jTabbedPane1.addTab("Bin.Socio", jPanel4);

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

    private void btntraActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btntraActionPerformed
        BusSecTra();
    }//GEN-LAST:event_btntraActionPerformed

    private void btncer1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btncer1ActionPerformed
        cerrarInicio();
    }//GEN-LAST:event_btncer1ActionPerformed

    private void btncalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btncalActionPerformed
        BusSecCal();
    }//GEN-LAST:event_btncalActionPerformed

    private void btncer2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btncer2ActionPerformed
        cerrarInicio();
    }//GEN-LAST:event_btncer2ActionPerformed

    private void btnpresActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnpresActionPerformed
        BusBinPrest();
    }//GEN-LAST:event_btnpresActionPerformed

    private void btncer3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btncer3ActionPerformed
        cerrarInicio();
    }//GEN-LAST:event_btncer3ActionPerformed

    private void btnsocActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnsocActionPerformed
        BusBinSocio();
    }//GEN-LAST:event_btnsocActionPerformed

    private void btncer4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btncer4ActionPerformed
        cerrarInicio();
    }//GEN-LAST:event_btncer4ActionPerformed
 public void BusSecTra(){
    DefaultTableModel dt =(DefaultTableModel)tbltra.getModel();
    dt.setRowCount(0);
    for(Trabajador x:a.Bsectra(txtidtra.getText())){
        Object v[]={x.getIdtr(), x.getNomtra(), x.getApetra(), x.getTeltra(), x.getDitra()};
        dt.addRow(v);
    }
    } 
    
     public void BusSecCal(){
    DefaultTableModel dt =(DefaultTableModel)tblcal.getModel();
    dt.setRowCount(0);
    for(Calificacion x:a.Bseccal(txtidcal.getText())){
        Object v[]={x.getIdcal(), x.getCocali(), x.getEstcali(), x.getFecali(), x.getIdso(), x.getIdpeli()};
        dt.addRow(v);
    }
    } 

    public void BusBinPrest(){
    DefaultTableModel dt =(DefaultTableModel)tblpre.getModel();
    dt.setRowCount(0);
    for(Prestamo x:a.Bbinpres(txtidpre.getText())){
        Object v[]={x.getIDPRE(), x.getFECPRE(), x.getFECDEV(), x.getIDSO(), x.getIDTR(), x.getIDP()};
        dt.addRow(v);
    }
    } 
   public void BusBinSocio(){
    DefaultTableModel dt =(DefaultTableModel)tblsoc.getModel();
    dt.setRowCount(0);
    for(Socio x:a.Bbinsoc(txtidsoc.getText())){
        Object v[]={x.getIDSO(), x.getNOSO(), x.getAPESO(), x.getTELSO(), x.getDISO()};
        dt.addRow(v);
    }
    } 
    
    
    public void cerrarInicio(){
    frmInicio newframe = new frmInicio();
        newframe.setVisible(true);
        setVisible(false);
    }
   

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btncal;
    private javax.swing.JButton btncer1;
    private javax.swing.JButton btncer2;
    private javax.swing.JButton btncer3;
    private javax.swing.JButton btncer4;
    private javax.swing.JButton btnpres;
    private javax.swing.JButton btnsoc;
    private javax.swing.JButton btntra;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JTable tblcal;
    private javax.swing.JTable tblpre;
    private javax.swing.JTable tblsoc;
    private javax.swing.JTable tbltra;
    private javax.swing.JTextField txtidcal;
    private javax.swing.JTextField txtidpre;
    private javax.swing.JTextField txtidsoc;
    private javax.swing.JTextField txtidtra;
    // End of variables declaration//GEN-END:variables
}
