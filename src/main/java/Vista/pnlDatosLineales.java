package Vista;
import Controlador.*;
import Modelo.*;
import java.util.ArrayList;
import java.util.List;

public class pnlDatosLineales extends javax.swing.JPanel {
    private List<Object> datos;
    private TableModel tableModel;
    private List<Object> Peli;
    private TablePeli tablePeli;
    
Administrador obj = new Administrador();
//lista actor
ListaEnlazada lista=new ListaEnlazada();

    public pnlDatosLineales() {
        initComponents();
         cargarCombo5();
        datos = new ArrayList<>();
        tableModel = new TableModel(datos);
        tblCola.setModel(tableModel);
        tblCola1.setModel(tableModel);
        
        Peli = new ArrayList<>();
        tablePeli = new TablePeli(Peli);
        tblPeli.setModel(tablePeli);
    }


    void cargarCombo5(){
    cbxIdSocio.removeAllItems();
    cbxIdSocio.addItem("Elegir");
    for(Socio x:obj.lisSoc()){
        cbxIdSocio.addItem(x.getIDSO());
    }
    cbxNomSocio.removeAllItems();
    cbxNomSocio.addItem("Elegir");
    for(Socio x:obj.lisSoc()){
        cbxNomSocio.addItem(x.getNOSO());
    }
    cbxApeSocio.removeAllItems();
    cbxApeSocio.addItem("Elegir");
    for(Socio x:obj.lisSoc()){
        cbxApeSocio.addItem(x.getAPESO());
    }
    cbxTelSocio.removeAllItems();
    cbxTelSocio.addItem("Elegir");
    for(Socio x:obj.lisSoc()){
        cbxTelSocio.addItem(x.getTELSO()+"");
    }
    cbxDirSoc.removeAllItems();
    cbxDirSoc.addItem("Elegir");
    for(Socio x:obj.lisSoc()){
        cbxDirSoc.addItem(x.getDISO());
    }
}
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jTabbedPane1 = new javax.swing.JTabbedPane();
        jPanel5 = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        jLabel23 = new javax.swing.JLabel();
        jLabel24 = new javax.swing.JLabel();
        jLabel25 = new javax.swing.JLabel();
        cbxNomSocio = new javax.swing.JComboBox<>();
        cbxApeSocio = new javax.swing.JComboBox<>();
        cbxIdSocio = new javax.swing.JComboBox<>();
        jLabel26 = new javax.swing.JLabel();
        jLabel27 = new javax.swing.JLabel();
        cbxDirSoc = new javax.swing.JComboBox<>();
        cbxTelSocio = new javax.swing.JComboBox<>();
        btnInserSocio = new javax.swing.JButton();
        btnQuitarSocio = new javax.swing.JButton();
        jScrollPane8 = new javax.swing.JScrollPane();
        tblCola1 = new javax.swing.JTable();
        jPanel4 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        jLabel22 = new javax.swing.JLabel();
        btnQuitarCli = new javax.swing.JButton();
        btnInserCli = new javax.swing.JButton();
        txtOrdenCli = new javax.swing.JTextField();
        txtNomCli = new javax.swing.JTextField();
        txtApeCli = new javax.swing.JTextField();
        txtDirCli = new javax.swing.JTextField();
        txtTelCli = new javax.swing.JTextField();
        jScrollPane6 = new javax.swing.JScrollPane();
        tblCola = new javax.swing.JTable();
        jPanel1 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        txtIdPeli = new javax.swing.JTextField();
        txtNomPeli = new javax.swing.JTextField();
        IndPeli = new javax.swing.JTextField();
        txtFechPeli = new javax.swing.JTextField();
        cbxGenPeli = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblPeli = new javax.swing.JTable();
        btnEliFin = new javax.swing.JButton();
        btnInserIni = new javax.swing.JButton();
        btnEliIni = new javax.swing.JButton();
        btnInserMed = new javax.swing.JButton();
        btnEliMed = new javax.swing.JButton();
        btnInserFin = new javax.swing.JButton();

        setPreferredSize(new java.awt.Dimension(590, 485));

        jTabbedPane1.setBackground(new java.awt.Color(255, 204, 204));
        jTabbedPane1.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jTabbedPane1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N

        jPanel5.setBackground(new java.awt.Color(255, 255, 153));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel5.setText("SOCIO");

        jLabel23.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel23.setText("ID");

        jLabel24.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel24.setText("NOMBRE");

        jLabel25.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel25.setText("APELLIDO");

        jLabel26.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel26.setText("TELEFONO");

        jLabel27.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel27.setText("DIRECCION");

        btnInserSocio.setBackground(new java.awt.Color(0, 204, 204));
        btnInserSocio.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnInserSocio.setForeground(new java.awt.Color(255, 255, 255));
        btnInserSocio.setText("INSERTAR");
        btnInserSocio.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnInserSocio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnInserSocioActionPerformed(evt);
            }
        });

        btnQuitarSocio.setBackground(new java.awt.Color(0, 204, 204));
        btnQuitarSocio.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnQuitarSocio.setForeground(new java.awt.Color(255, 255, 255));
        btnQuitarSocio.setText("QUITAR");
        btnQuitarSocio.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnQuitarSocio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnQuitarSocioActionPerformed(evt);
            }
        });

        tblCola1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "N° Orden", "Nombre", "Apellido", "Telefono", "Direccion"
            }
        ));
        jScrollPane8.setViewportView(tblCola1);

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addGap(17, 17, 17)
                        .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel26, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel5Layout.createSequentialGroup()
                                .addComponent(jLabel23, javax.swing.GroupLayout.PREFERRED_SIZE, 19, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(cbxIdSocio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel5Layout.createSequentialGroup()
                                .addGap(24, 24, 24)
                                .addComponent(jLabel24, javax.swing.GroupLayout.PREFERRED_SIZE, 59, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(cbxNomSocio, javax.swing.GroupLayout.PREFERRED_SIZE, 106, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jLabel25, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(cbxApeSocio, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel5Layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(cbxTelSocio, javax.swing.GroupLayout.PREFERRED_SIZE, 109, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(61, 61, 61)
                                .addComponent(jLabel27)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(cbxDirSoc, javax.swing.GroupLayout.PREFERRED_SIZE, 118, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(jScrollPane8, javax.swing.GroupLayout.PREFERRED_SIZE, 526, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(42, Short.MAX_VALUE))
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(105, 105, 105)
                .addComponent(btnInserSocio, javax.swing.GroupLayout.PREFERRED_SIZE, 89, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnQuitarSocio, javax.swing.GroupLayout.PREFERRED_SIZE, 76, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(139, 139, 139))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel5)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel23)
                            .addComponent(jLabel24)
                            .addComponent(jLabel25)
                            .addComponent(cbxNomSocio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cbxApeSocio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cbxIdSocio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel26)
                            .addComponent(jLabel27)
                            .addComponent(cbxDirSoc, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cbxTelSocio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addComponent(jScrollPane8, javax.swing.GroupLayout.PREFERRED_SIZE, 256, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(76, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnQuitarSocio, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnInserSocio, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(29, 29, 29))))
        );

        jTabbedPane1.addTab("Pilas con Lista", jPanel5);

        jPanel4.setBackground(new java.awt.Color(255, 255, 153));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel4.setText("CLIENTES NO ASOCIADOS");

        jLabel18.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel18.setText("N° Orden");

        jLabel19.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel19.setText("TELEFONO");

        jLabel20.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel20.setText("NOMBRE");

        jLabel21.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel21.setText("APELLIDO");

        jLabel22.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel22.setText("DIRECCION");

        btnQuitarCli.setBackground(new java.awt.Color(255, 204, 255));
        btnQuitarCli.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnQuitarCli.setText("QUITAR");
        btnQuitarCli.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnQuitarCliActionPerformed(evt);
            }
        });

        btnInserCli.setBackground(new java.awt.Color(255, 204, 255));
        btnInserCli.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnInserCli.setText("INSERTAR");
        btnInserCli.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnInserCliActionPerformed(evt);
            }
        });

        tblCola.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        tblCola.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "N° Orden", "Nombre", "Apellido", "Telefono", "Direccion"
            }
        ));
        jScrollPane6.setViewportView(tblCola);

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(12, 12, 12)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addComponent(jLabel18)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(txtOrdenCli, javax.swing.GroupLayout.PREFERRED_SIZE, 82, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jLabel20, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtNomCli, javax.swing.GroupLayout.PREFERRED_SIZE, 74, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jLabel21, javax.swing.GroupLayout.PREFERRED_SIZE, 73, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtApeCli, javax.swing.GroupLayout.PREFERRED_SIZE, 89, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jScrollPane6, javax.swing.GroupLayout.PREFERRED_SIZE, 547, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(jPanel4Layout.createSequentialGroup()
                                        .addComponent(jLabel19)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(txtTelCli, javax.swing.GroupLayout.PREFERRED_SIZE, 109, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(10, 10, 10)
                                        .addComponent(jLabel22)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(txtDirCli, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE))))))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 196, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(124, 124, 124)
                        .addComponent(btnInserCli)
                        .addGap(99, 99, 99)
                        .addComponent(btnQuitarCli)))
                .addContainerGap(21, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel18)
                    .addComponent(jLabel20)
                    .addComponent(txtOrdenCli, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtNomCli, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel21)
                    .addComponent(txtApeCli, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel19)
                    .addComponent(txtTelCli, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel22)
                    .addComponent(txtDirCli, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane6, javax.swing.GroupLayout.DEFAULT_SIZE, 267, Short.MAX_VALUE)
                .addGap(20, 20, 20)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnQuitarCli)
                    .addComponent(btnInserCli))
                .addGap(24, 24, 24))
        );

        jTabbedPane1.addTab("Colas con Lista", jPanel4);

        jPanel1.setBackground(new java.awt.Color(255, 255, 153));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel6.setText("Fecha de ingreso");
        jPanel1.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 60, -1, -1));

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel7.setText("Lista de peliculas por almacenar");
        jPanel1.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 10, -1, -1));

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel8.setText("ID temporal de pelicula");
        jPanel1.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 60, -1, -1));

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel9.setText("Indice");
        jPanel1.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 90, -1, -1));

        jLabel10.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel10.setText("Nombre");
        jPanel1.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 90, -1, -1));

        jLabel11.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel11.setText("Genero");
        jPanel1.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 90, -1, -1));
        jPanel1.add(txtIdPeli, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 60, 90, -1));

        txtNomPeli.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtNomPeliActionPerformed(evt);
            }
        });
        jPanel1.add(txtNomPeli, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 90, 90, -1));
        jPanel1.add(IndPeli, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 90, 80, -1));
        jPanel1.add(txtFechPeli, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 60, 90, -1));

        cbxGenPeli.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccionar", "Accion", "Terror", "Ciencia ficcion", "Drama" }));
        jPanel1.add(cbxGenPeli, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 90, 90, -1));

        tblPeli.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(tblPeli);

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 130, -1, 220));

        btnEliFin.setBackground(new java.awt.Color(153, 153, 0));
        btnEliFin.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnEliFin.setForeground(new java.awt.Color(255, 255, 255));
        btnEliFin.setText("ELIMINAR FINAL");
        btnEliFin.setBorder(javax.swing.BorderFactory.createMatteBorder(5, 5, 5, 5, new java.awt.Color(204, 204, 0)));
        btnEliFin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliFinActionPerformed(evt);
            }
        });
        jPanel1.add(btnEliFin, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 400, 120, -1));

        btnInserIni.setBackground(new java.awt.Color(153, 153, 0));
        btnInserIni.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnInserIni.setForeground(new java.awt.Color(255, 255, 255));
        btnInserIni.setText("INSERTAR INICIO");
        btnInserIni.setBorder(javax.swing.BorderFactory.createMatteBorder(5, 5, 5, 5, new java.awt.Color(204, 204, 0)));
        btnInserIni.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnInserIniActionPerformed(evt);
            }
        });
        jPanel1.add(btnInserIni, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 360, 120, -1));

        btnEliIni.setBackground(new java.awt.Color(153, 153, 0));
        btnEliIni.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnEliIni.setForeground(new java.awt.Color(255, 255, 255));
        btnEliIni.setText("ELIMINAR INICIO");
        btnEliIni.setBorder(javax.swing.BorderFactory.createMatteBorder(5, 5, 5, 5, new java.awt.Color(204, 204, 0)));
        btnEliIni.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliIniActionPerformed(evt);
            }
        });
        jPanel1.add(btnEliIni, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 400, 120, -1));

        btnInserMed.setBackground(new java.awt.Color(153, 153, 0));
        btnInserMed.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnInserMed.setForeground(new java.awt.Color(255, 255, 255));
        btnInserMed.setText("INSERTAR MEDIO");
        btnInserMed.setBorder(javax.swing.BorderFactory.createMatteBorder(5, 5, 5, 5, new java.awt.Color(204, 204, 0)));
        btnInserMed.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnInserMedActionPerformed(evt);
            }
        });
        jPanel1.add(btnInserMed, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 360, 120, -1));

        btnEliMed.setBackground(new java.awt.Color(153, 153, 0));
        btnEliMed.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnEliMed.setForeground(new java.awt.Color(255, 255, 255));
        btnEliMed.setText("ELIMINAR MEDIO");
        btnEliMed.setBorder(javax.swing.BorderFactory.createMatteBorder(5, 5, 5, 5, new java.awt.Color(204, 204, 0)));
        btnEliMed.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliMedActionPerformed(evt);
            }
        });
        jPanel1.add(btnEliMed, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 400, 120, -1));

        btnInserFin.setBackground(new java.awt.Color(153, 153, 0));
        btnInserFin.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnInserFin.setForeground(new java.awt.Color(255, 255, 255));
        btnInserFin.setText("INSERTAR FINAL");
        btnInserFin.setBorder(javax.swing.BorderFactory.createMatteBorder(5, 5, 5, 5, new java.awt.Color(204, 204, 0)));
        btnInserFin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnInserFinActionPerformed(evt);
            }
        });
        jPanel1.add(btnInserFin, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 360, 120, -1));

        jTabbedPane1.addTab("Listas Enlazadas", jPanel1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jTabbedPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 590, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jTabbedPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 485, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnInserSocioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnInserSocioActionPerformed
        String IdSoc=cbxIdSocio.getSelectedItem().toString();
        String nomSoc=cbxNomSocio.getSelectedItem().toString();
        String apeSoc=cbxApeSocio.getSelectedItem().toString();
        int TelSoc=Integer.parseInt(cbxTelSocio.getSelectedItem().toString());
        String DirSoc=cbxDirSoc.getSelectedItem().toString();

        Socio Obj_Socio=new Socio(IdSoc, nomSoc, apeSoc, TelSoc, DirSoc);
        tableModel.addSocio(Obj_Socio);

        tableModel.fireTableDataChanged();

    }//GEN-LAST:event_btnInserSocioActionPerformed

    private void btnQuitarSocioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnQuitarSocioActionPerformed
        if (!datos.isEmpty()) {
            datos.remove(datos.size() - 1);
            tableModel.fireTableDataChanged();
        }
    }//GEN-LAST:event_btnQuitarSocioActionPerformed

    private void btnQuitarCliActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnQuitarCliActionPerformed
        if (!datos.isEmpty()) {
            datos.remove(0);
            tableModel.fireTableDataChanged();
        }
    }//GEN-LAST:event_btnQuitarCliActionPerformed

    private void btnInserCliActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnInserCliActionPerformed
        // TODO add your handling code here:
        String OrdCli=txtOrdenCli.getText();
        String nomCli=txtNomCli.getText();
        String apeCli=txtApeCli.getText();
        String TelCli=txtTelCli.getText();
        String DirCli=txtDirCli.getText();

        Cliente Obj_Cliente=new Cliente(OrdCli,nomCli,apeCli,TelCli,DirCli);
        datos.add(Obj_Cliente);
        tableModel.fireTableDataChanged();

        txtOrdenCli.setText("");
        txtNomCli.setText("");
        txtApeCli.setText("");
        txtTelCli.setText("");
        txtDirCli.setText("");
    }//GEN-LAST:event_btnInserCliActionPerformed

    private void txtNomPeliActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNomPeliActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNomPeliActionPerformed

    private void btnInserFinActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnInserFinActionPerformed
        // TODO add your handling code here:
         String IdPeli=txtIdPeli.getText();
        String nomPeli=txtNomPeli.getText();
        String fechPeli=txtFechPeli.getText();
        String GenPeli=cbxGenPeli.getSelectedItem().toString();

        PeliLista Obj_PeliLista=new PeliLista(IdPeli, nomPeli, fechPeli, GenPeli);
        Peli.add(Obj_PeliLista);
        tablePeli.fireTableDataChanged();
        

        txtIdPeli.setText("");
        txtNomPeli.setText("");
        txtFechPeli.setText("");
        
    }//GEN-LAST:event_btnInserFinActionPerformed

    private void btnInserIniActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnInserIniActionPerformed
        // TODO add your handling code here:
         String IdPeli=txtIdPeli.getText();
        String nomPeli=txtNomPeli.getText();
        String fechPeli=txtFechPeli.getText();
        String GenPeli=cbxGenPeli.getSelectedItem().toString();

        PeliLista Obj_PeliLista=new PeliLista(IdPeli, nomPeli, fechPeli, GenPeli);
        Peli.add(0,Obj_PeliLista);
        tablePeli.fireTableDataChanged();
        

        txtIdPeli.setText("");
        txtNomPeli.setText("");
        txtFechPeli.setText("");
    }//GEN-LAST:event_btnInserIniActionPerformed

    private void btnEliIniActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliIniActionPerformed
        // TODO add your handling code here:
        if (!Peli.isEmpty()) {
            Peli.remove(0);
            tablePeli.fireTableDataChanged();
        }
    }//GEN-LAST:event_btnEliIniActionPerformed

    private void btnEliFinActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliFinActionPerformed
        // TODO add your handling code here:
        if (!Peli.isEmpty()) {
            Peli.remove(Peli.size() - 1);
            tablePeli.fireTableDataChanged();
        }
    }//GEN-LAST:event_btnEliFinActionPerformed

    private void btnEliMedActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliMedActionPerformed
        // TODO add your handling code here:
        if (!Peli.isEmpty()) {
            Peli.remove(Integer.parseInt(IndPeli.getText()));
            tablePeli.fireTableDataChanged();
        }
    }//GEN-LAST:event_btnEliMedActionPerformed

    private void btnInserMedActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnInserMedActionPerformed
         // TODO add your handling code here:
          String IdPeli=txtIdPeli.getText();
        String nomPeli=txtNomPeli.getText();
        String fechPeli=txtFechPeli.getText();
        String GenPeli=cbxGenPeli.getSelectedItem().toString();

        PeliLista Obj_PeliLista=new PeliLista(IdPeli, nomPeli, fechPeli, GenPeli);
        Peli.add(Integer.parseInt(IndPeli.getText()),Obj_PeliLista);
        tablePeli.fireTableDataChanged();
        

        txtIdPeli.setText("");
        txtNomPeli.setText("");
        txtFechPeli.setText("");
    }//GEN-LAST:event_btnInserMedActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField IndPeli;
    private javax.swing.JButton btnEliFin;
    private javax.swing.JButton btnEliIni;
    private javax.swing.JButton btnEliMed;
    private javax.swing.JButton btnInserCli;
    private javax.swing.JButton btnInserFin;
    private javax.swing.JButton btnInserIni;
    private javax.swing.JButton btnInserMed;
    private javax.swing.JButton btnInserSocio;
    private javax.swing.JButton btnQuitarCli;
    private javax.swing.JButton btnQuitarSocio;
    private javax.swing.JComboBox<String> cbxApeSocio;
    private javax.swing.JComboBox<String> cbxDirSoc;
    private javax.swing.JComboBox<String> cbxGenPeli;
    private javax.swing.JComboBox<String> cbxIdSocio;
    private javax.swing.JComboBox<String> cbxNomSocio;
    private javax.swing.JComboBox<String> cbxTelSocio;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane6;
    private javax.swing.JScrollPane jScrollPane8;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JTable tblCola;
    private javax.swing.JTable tblCola1;
    private javax.swing.JTable tblPeli;
    private javax.swing.JTextField txtApeCli;
    private javax.swing.JTextField txtDirCli;
    private javax.swing.JTextField txtFechPeli;
    private javax.swing.JTextField txtIdPeli;
    private javax.swing.JTextField txtNomCli;
    private javax.swing.JTextField txtNomPeli;
    private javax.swing.JTextField txtOrdenCli;
    private javax.swing.JTextField txtTelCli;
    // End of variables declaration//GEN-END:variables
}
