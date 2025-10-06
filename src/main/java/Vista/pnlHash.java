package Vista;
import Modelo.*;
import java.util.HashMap;
import java.util.Map;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import Controlador.*;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Locale;
import javax.swing.JDialog;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;


public class pnlHash extends javax.swing.JPanel {
 private Map<String, PeliculaPrueba> tablaHash;
    private DefaultTableModel tableModel;
    private DefaultComboBoxModel<String> cmbPeliculaModel;
    private DefaultComboBoxModel<String> cmbDirectorModel;
    private DefaultComboBoxModel<String> cmbAñoModel;
    private int hashValue;
    private int indexCount = 1; // Contador para el índice inicial
    Administrador obj = new Administrador();
    
    
     int ConNumMov = 0;
    PilaHanoi PilaTorreA;
    PilaHanoi PilaTorreB;
    PilaHanoi PilaTorreC;
    
    DefaultTableModel ModeloTablaTorreA, ModeloTablaTorreB, ModeloTablaTorreC;

    int Objetivo = 0;

    double NumMinMov = 0;

    boolean Stop = false;
    private int ContNumMov;
    
    
    public pnlHash() {
        initComponents();
         //combobox de pelicula director y año de pelicula
        tablaHash = new HashMap<>();
        tableModel = new DefaultTableModel(new Object[]{"Index","Título", "Director", "Año","Clave","Numero"}, 0);
        tbPeli.setModel(tableModel);
        cmbPeliculaModel = new DefaultComboBoxModel<>();
        cmbPelicula.setModel(cmbPeliculaModel);
        cmbDirectorModel = new DefaultComboBoxModel<>();
        cmbDirector.setModel(cmbDirectorModel);
        cmbAñoModel = new DefaultComboBoxModel<>();
        cmbAño.setModel(cmbAñoModel);
        cargarCombo();
        
        ModeloTablaTorreA = (DefaultTableModel) TorreA.getModel();
        ModeloTablaTorreA.setRowCount(10);

        ModeloTablaTorreB = (DefaultTableModel) TorreB.getModel();
        ModeloTablaTorreB.setRowCount(10);

        ModeloTablaTorreC = (DefaultTableModel) TorreC.getModel();
        ModeloTablaTorreC.setRowCount(10);

        DefaultTableCellRenderer renderA = new DefaultTableCellRenderer();
        renderA.setHorizontalAlignment(SwingConstants.CENTER);
        TorreA.getColumnModel().getColumn(0).setCellRenderer(renderA);

        DefaultTableCellRenderer renderB = new DefaultTableCellRenderer();
        renderB.setHorizontalAlignment(SwingConstants.CENTER);
        TorreB.getColumnModel().getColumn(0).setCellRenderer(renderB);

        DefaultTableCellRenderer renderC = new DefaultTableCellRenderer();
        renderC.setHorizontalAlignment(SwingConstants.CENTER);
        TorreC.getColumnModel().getColumn(0).setCellRenderer(renderC);
    }

    void cargarCombo(){
        cmbPelicula.removeAllItems();
        cmbPelicula.addItem("Elegir");
        for(Pelicula x:obj.lisPel()){
            cmbPelicula.addItem(x.getNOPE());
        }
        cmbDirector.removeAllItems();
        cmbDirector.addItem("Elegir");
        for(Director x:obj.lisDic()){
            cmbDirector.addItem(x.getNOMDIRE());
        }
        cmbAño.removeAllItems();
        cmbAño.addItem("Elegir");
        for(Pelicula x:obj.lisPel()){
            cmbAño.addItem(Integer.toString(x.getANPE()));
        }
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jTabbedPane1 = new javax.swing.JTabbedPane();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        cmbDirector = new javax.swing.JComboBox<>();
        cmbPelicula = new javax.swing.JComboBox<>();
        jLabel3 = new javax.swing.JLabel();
        cmbAño = new javax.swing.JComboBox<>();
        btnEliminar = new javax.swing.JButton();
        btnBuscar = new javax.swing.JButton();
        btnAgregar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbPeli = new javax.swing.JTable();
        jLabel6 = new javax.swing.JLabel();
        txtM = new javax.swing.JTextField();
        btnGenerar = new javax.swing.JButton();
        txtClave = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        txtNum = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        btnArreglar = new javax.swing.JButton();
        btnAritmetica = new javax.swing.JButton();
        btnPlegamiento = new javax.swing.JButton();
        btnMitad = new javax.swing.JButton();
        btnMultiplicacion = new javax.swing.JButton();
        btnArreCuadrado = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        jScrollPane3 = new javax.swing.JScrollPane();
        TorreA = new javax.swing.JTable();
        jScrollPane5 = new javax.swing.JScrollPane();
        TorreB = new javax.swing.JTable();
        jScrollPane2 = new javax.swing.JScrollPane();
        TorreC = new javax.swing.JTable();
        BtnC_B = new javax.swing.JButton();
        BtnC_A = new javax.swing.JButton();
        BtnB_C = new javax.swing.JButton();
        BtnB_A = new javax.swing.JButton();
        BtnA_C = new javax.swing.JButton();
        BtnA_B = new javax.swing.JButton();
        jLabel7 = new javax.swing.JLabel();
        CbNumDiscos = new javax.swing.JComboBox<>();
        LblMinMov = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        LblNumMov = new javax.swing.JLabel();
        BtnResolver = new javax.swing.JButton();
        BtnReiniciar = new javax.swing.JButton();
        BtnIniciar = new javax.swing.JButton();

        jTabbedPane1.setBackground(new java.awt.Color(255, 255, 0));
        jTabbedPane1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jTabbedPane1.setPreferredSize(new java.awt.Dimension(590, 485));

        jPanel1.setBackground(new java.awt.Color(153, 153, 255));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel1.setText("Pelicula:");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel2.setText("Director:");

        cmbDirector.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbDirectorActionPerformed(evt);
            }
        });

        cmbPelicula.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbPeliculaActionPerformed(evt);
            }
        });

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel3.setText("Año");

        btnEliminar.setBackground(new java.awt.Color(255, 0, 255));
        btnEliminar.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnEliminar.setForeground(new java.awt.Color(255, 255, 255));
        btnEliminar.setText("Eliminar");
        btnEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarActionPerformed(evt);
            }
        });

        btnBuscar.setBackground(new java.awt.Color(255, 0, 255));
        btnBuscar.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnBuscar.setForeground(new java.awt.Color(255, 255, 255));
        btnBuscar.setText("Buscar");
        btnBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarActionPerformed(evt);
            }
        });

        btnAgregar.setBackground(new java.awt.Color(255, 0, 255));
        btnAgregar.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnAgregar.setForeground(new java.awt.Color(255, 255, 255));
        btnAgregar.setText("Agregar");
        btnAgregar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarActionPerformed(evt);
            }
        });

        tbPeli.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        tbPeli.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "Index", "Pelicula", "Director", "Año", "Clave", "Numero"
            }
        ));
        jScrollPane1.setViewportView(tbPeli);

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel6.setText("Tamaño de Tabla:");

        btnGenerar.setBackground(new java.awt.Color(255, 0, 255));
        btnGenerar.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnGenerar.setForeground(new java.awt.Color(255, 255, 255));
        btnGenerar.setText("Generar T.");
        btnGenerar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGenerarActionPerformed(evt);
            }
        });

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel8.setText("Clave");

        txtNum.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtNumActionPerformed(evt);
            }
        });

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel9.setText("Numero");

        btnArreglar.setBackground(new java.awt.Color(255, 0, 255));
        btnArreglar.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnArreglar.setForeground(new java.awt.Color(255, 255, 255));
        btnArreglar.setText("A. Lineal");
        btnArreglar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnArreglarActionPerformed(evt);
            }
        });

        btnAritmetica.setBackground(new java.awt.Color(255, 0, 255));
        btnAritmetica.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnAritmetica.setForeground(new java.awt.Color(255, 255, 255));
        btnAritmetica.setText("Aritmetica");
        btnAritmetica.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAritmeticaActionPerformed(evt);
            }
        });

        btnPlegamiento.setBackground(new java.awt.Color(255, 0, 255));
        btnPlegamiento.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnPlegamiento.setForeground(new java.awt.Color(255, 255, 255));
        btnPlegamiento.setText("Plegamiento");
        btnPlegamiento.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPlegamientoActionPerformed(evt);
            }
        });

        btnMitad.setBackground(new java.awt.Color(255, 0, 255));
        btnMitad.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnMitad.setForeground(new java.awt.Color(255, 255, 255));
        btnMitad.setText("Mitad 2");
        btnMitad.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMitadActionPerformed(evt);
            }
        });

        btnMultiplicacion.setBackground(new java.awt.Color(255, 0, 255));
        btnMultiplicacion.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnMultiplicacion.setForeground(new java.awt.Color(255, 255, 255));
        btnMultiplicacion.setText("Multi");
        btnMultiplicacion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMultiplicacionActionPerformed(evt);
            }
        });

        btnArreCuadrado.setBackground(new java.awt.Color(255, 0, 255));
        btnArreCuadrado.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnArreCuadrado.setForeground(new java.awt.Color(255, 255, 255));
        btnArreCuadrado.setText("A. Cuadrado");
        btnArreCuadrado.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnArreCuadradoActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(23, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 553, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(24, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(33, 33, 33)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel1)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(cmbPelicula, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel2)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(cmbDirector, javax.swing.GroupLayout.PREFERRED_SIZE, 86, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(28, 28, 28)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3)
                            .addComponent(jLabel8))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtClave)
                            .addComponent(cmbAño, 0, 99, Short.MAX_VALUE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel6)
                            .addComponent(jLabel9))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtM, javax.swing.GroupLayout.DEFAULT_SIZE, 98, Short.MAX_VALUE)
                            .addComponent(txtNum)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(btnAritmetica, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnPlegamiento)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnMitad, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnMultiplicacion, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnArreCuadrado))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(btnAgregar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnBuscar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 104, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnGenerar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnArreglar)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(jLabel3)
                    .addComponent(cmbPelicula, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbAño, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel6)
                    .addComponent(txtM, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(21, 21, 21)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(cmbDirector, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtClave, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel8)
                            .addComponent(txtNum, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel9))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnGenerar, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnAgregar)
                    .addComponent(btnBuscar)
                    .addComponent(btnEliminar)
                    .addComponent(btnArreglar))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAritmetica)
                    .addComponent(btnPlegamiento)
                    .addComponent(btnMitad)
                    .addComponent(btnMultiplicacion)
                    .addComponent(btnArreCuadrado, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(5, 5, 5)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 265, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(23, Short.MAX_VALUE))
        );

        jTabbedPane1.addTab("TablaHash", jPanel1);

        jPanel2.setBackground(new java.awt.Color(153, 153, 255));

        jScrollPane3.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(153, 0, 153), 2, true));
        jScrollPane3.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N

        TorreA.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(153, 0, 153), 2, true));
        TorreA.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        TorreA.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "TorreA"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        TorreA.setAutoscrolls(false);
        TorreA.setFocusable(false);
        TorreA.setRowSelectionAllowed(false);
        jScrollPane3.setViewportView(TorreA);

        jScrollPane5.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(153, 0, 153), 2, true));
        jScrollPane5.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N

        TorreB.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(153, 0, 153), 2, true));
        TorreB.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        TorreB.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "TorreB"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        TorreB.setAutoscrolls(false);
        TorreB.setFocusable(false);
        TorreB.setRowSelectionAllowed(false);
        jScrollPane5.setViewportView(TorreB);

        jScrollPane2.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(153, 0, 153), 2, true));
        jScrollPane2.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N

        TorreC.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(153, 0, 153), 2, true));
        TorreC.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        TorreC.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "TorreC"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        TorreC.setAutoscrolls(false);
        TorreC.setFocusable(false);
        TorreC.setRowSelectionAllowed(false);
        jScrollPane2.setViewportView(TorreC);

        BtnC_B.setBackground(new java.awt.Color(255, 0, 153));
        BtnC_B.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        BtnC_B.setForeground(new java.awt.Color(255, 255, 255));
        BtnC_B.setText("B");
        BtnC_B.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnC_BActionPerformed(evt);
            }
        });

        BtnC_A.setBackground(new java.awt.Color(255, 0, 153));
        BtnC_A.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        BtnC_A.setForeground(new java.awt.Color(255, 255, 255));
        BtnC_A.setText("A");
        BtnC_A.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnC_AActionPerformed(evt);
            }
        });

        BtnB_C.setBackground(new java.awt.Color(255, 0, 153));
        BtnB_C.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        BtnB_C.setForeground(new java.awt.Color(255, 255, 255));
        BtnB_C.setText("C");
        BtnB_C.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnB_CActionPerformed(evt);
            }
        });

        BtnB_A.setBackground(new java.awt.Color(255, 0, 153));
        BtnB_A.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        BtnB_A.setForeground(new java.awt.Color(255, 255, 255));
        BtnB_A.setText("A");
        BtnB_A.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnB_AActionPerformed(evt);
            }
        });

        BtnA_C.setBackground(new java.awt.Color(255, 0, 153));
        BtnA_C.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        BtnA_C.setForeground(new java.awt.Color(255, 255, 255));
        BtnA_C.setText("C");
        BtnA_C.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnA_CActionPerformed(evt);
            }
        });

        BtnA_B.setBackground(new java.awt.Color(255, 0, 153));
        BtnA_B.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        BtnA_B.setForeground(new java.awt.Color(255, 255, 255));
        BtnA_B.setText("B");
        BtnA_B.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnA_BActionPerformed(evt);
            }
        });

        jLabel7.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel7.setText("Numero de disco:");

        CbNumDiscos.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "3", "4", "5", "6", "7", "8", "9", "10" }));

        LblMinMov.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        LblMinMov.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel4.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel4.setText("Numero min de mov:");

        jLabel5.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel5.setText("Numero de movimientos");

        LblNumMov.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        LblNumMov.setForeground(new java.awt.Color(255, 102, 51));
        LblNumMov.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        LblNumMov.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        BtnResolver.setBackground(new java.awt.Color(255, 0, 255));
        BtnResolver.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        BtnResolver.setForeground(new java.awt.Color(255, 255, 255));
        BtnResolver.setText("Resolver");
        BtnResolver.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnResolverActionPerformed(evt);
            }
        });

        BtnReiniciar.setBackground(new java.awt.Color(255, 0, 255));
        BtnReiniciar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        BtnReiniciar.setForeground(new java.awt.Color(255, 255, 255));
        BtnReiniciar.setText("Reiniciar");
        BtnReiniciar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnReiniciarActionPerformed(evt);
            }
        });

        BtnIniciar.setBackground(new java.awt.Color(255, 0, 255));
        BtnIniciar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        BtnIniciar.setForeground(new java.awt.Color(255, 255, 255));
        BtnIniciar.setText("Iniciar");
        BtnIniciar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnIniciarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(100, 100, 100)
                        .addComponent(BtnIniciar)
                        .addGap(63, 63, 63)
                        .addComponent(BtnReiniciar)
                        .addGap(71, 71, 71)
                        .addComponent(BtnResolver))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(72, 72, 72)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(10, 10, 10)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel7)
                                    .addComponent(jLabel4)
                                    .addComponent(jLabel5)))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(BtnA_B, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(BtnA_C, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(11, 11, 11)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(LblMinMov, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(CbNumDiscos, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(LblNumMov, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(4, 4, 4)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jScrollPane5, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addComponent(BtnB_A, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(BtnB_C, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGap(43, 43, 43)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addComponent(BtnC_A, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(BtnC_B, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE))))))
                .addContainerGap(81, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 216, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane5, javax.swing.GroupLayout.PREFERRED_SIZE, 216, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 216, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(BtnA_B)
                        .addComponent(BtnA_C)
                        .addComponent(BtnB_A)
                        .addComponent(BtnB_C))
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(BtnC_A)
                        .addComponent(BtnC_B)))
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(28, 28, 28)
                        .addComponent(jLabel7))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(CbNumDiscos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel4)
                    .addComponent(LblMinMov, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(LblNumMov, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5, javax.swing.GroupLayout.Alignment.TRAILING))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(BtnReiniciar)
                    .addComponent(BtnIniciar)
                    .addComponent(BtnResolver))
                .addContainerGap(28, Short.MAX_VALUE))
        );

        jTabbedPane1.addTab("Recursividad", jPanel2);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jTabbedPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 600, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jTabbedPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 493, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents

    private void cmbPeliculaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbPeliculaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbPeliculaActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed

            // Obtener el título seleccionado en cmbPelicula
    String titulo = cmbPelicula.getSelectedItem().toString();

    // Verificar si el campo título está vacío
    if (titulo.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Seleccione una película para eliminar", "Error", JOptionPane.ERROR_MESSAGE);
        return;
    }

    // Obtener el modelo de la tabla
    DefaultTableModel tableModel = (DefaultTableModel) tbPeli.getModel();
    boolean encontrado = false;

    // Buscar la fila que contiene el título en la columna 1
    for (int i = 0; i < tableModel.getRowCount(); i++) {
        if (tableModel.getValueAt(i, 1) != null && tableModel.getValueAt(i, 1).equals(titulo)) {
            // Eliminar los datos de la fila encontrada
            tableModel.setValueAt("", i, 1); // Limpiar el título
            tableModel.setValueAt("", i, 2); // Limpiar el director
            tableModel.setValueAt("", i, 3); // Limpiar el año
            tableModel.setValueAt("", i, 4); // Limpiar la clave
            tableModel.setValueAt("", i, 5); // Limpiar el número
            encontrado = true;
            break;
        }
    }

    // Mostrar mensaje dependiendo si se encontró o no la película
    if (encontrado) {
        JOptionPane.showMessageDialog(this, "Los datos de la película han sido eliminados correctamente", "Eliminación Exitosa", JOptionPane.INFORMATION_MESSAGE);
    } else {
        JOptionPane.showMessageDialog(this, "La película no existe en la tabla", "Error", JOptionPane.ERROR_MESSAGE);
    }

    // Limpiar selección después de eliminar la película
    cmbPelicula.setSelectedIndex(0);
    cmbDirector.setSelectedIndex(0);
    cmbAño.setSelectedIndex(0);
        
    }//GEN-LAST:event_btnEliminarActionPerformed

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed

            // Obtener el título seleccionado en cmbPelicula
    String titulo = cmbPelicula.getSelectedItem().toString();

    // Obtener el modelo de la tabla
    DefaultTableModel tableModel = (DefaultTableModel) tbPeli.getModel();

    // Recorrer la tabla para encontrar la fila que contiene el título
    boolean encontrado = false;
    for (int i = 0; i < tableModel.getRowCount(); i++) {
        if (titulo.equals(tableModel.getValueAt(i, 1))) { // Columna 1 es donde se guarda el título
            // Obtener datos de la fila encontrada
            String director = tableModel.getValueAt(i, 2).toString(); // Columna 2 es donde se guarda el director
            int año = Integer.parseInt(tableModel.getValueAt(i, 3).toString()); // Columna 3 es donde se guarda el año
            String clave = tableModel.getValueAt(i, 4).toString(); // Columna 4 es donde se guarda la clave
            String numero = tableModel.getValueAt(i, 5).toString(); // Columna 5 es donde se guarda el número

            // Mostrar información de la película encontrada
            JOptionPane.showMessageDialog(this,
                "Título: " + titulo +
                "\nDirector: " + director +
                "\nAño: " + año +
                "\nClave: " + clave +
                "\nNúmero: " + numero,
                "Información de la Película",
                JOptionPane.INFORMATION_MESSAGE);
            encontrado = true;
            break;
        }
    }

    if (!encontrado) {
        // Mostrar mensaje si la película no fue encontrada
        JOptionPane.showMessageDialog(this, "La película no fue encontrada", "Error", JOptionPane.ERROR_MESSAGE);
        // Seleccionar el primer ítem del JComboBox
        cmbPelicula.setSelectedIndex(0);
    }
    
            if (titulo.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Seleccione una película para buscar", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        
    }//GEN-LAST:event_btnBuscarActionPerformed

    private void btnAgregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarActionPerformed

    // Obtener la clave y el número desde los campos de texto
    String clave = txtClave.getText().trim();
    String numero = txtNum.getText().trim();
    String titulo = cmbPelicula.getSelectedItem().toString();
    String director = cmbDirector.getSelectedItem().toString();
    int año = Integer.parseInt(cmbAño.getSelectedItem().toString());

    // Validar que ambos campos no estén vacíos
    if (clave.isEmpty() || numero.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Ingrese una clave y un número válidos", "Error", JOptionPane.ERROR_MESSAGE);
        return;
    }

    // Obtener el modelo de la tabla
    DefaultTableModel tableModel = (DefaultTableModel) tbPeli.getModel();

    // Obtener el tamaño de la tabla (número de filas)
    int size = tableModel.getRowCount();

    // Calcular el índice usando la función hash
    int index = hashFunction(clave, size);

    // Verificar si hay colisión en el índice calculado
    Object existingData = tableModel.getValueAt(index, 4); // Verificar la clave en la columna 4
    if (existingData != null && !existingData.toString().isEmpty()) {
        // Mostrar mensaje de colisión
        JOptionPane.showMessageDialog(this, "Se encontró una colisión en el índice " + index + ". La linea ya está ocupada.", "Colisión Detectada", JOptionPane.WARNING_MESSAGE);
        return; // Salir del método sin insertar
    }

    // Insertar los datos en la tabla en la posición calculada
    tableModel.setValueAt(clave, index, 4);  // Columna 4 para clave
    tableModel.setValueAt(numero, index, 5); // Columna 5 para número
    tableModel.setValueAt(titulo, index, 1); // Columna 1 para título
    tableModel.setValueAt(director, index, 2); // Columna 2 para director
    tableModel.setValueAt(año, index, 3); // Columna 3 para año
    
        // Limpiar selección después de agregar la película
    cmbPelicula.setSelectedIndex(0);
    cmbDirector.setSelectedIndex(0);
    cmbAño.setSelectedIndex(0);
    
}
    
// Función hash de ejemplo (debes reemplazarla con tu propia implementación)
private int hashFunction(String key, int size) {
    // Ejemplo simple: utilizar el hashCode de la clave y el módulo del tamaño de la tabla
    int hash = key.hashCode();
    int index = Math.abs(hash % size); // Usar Math.abs para asegurar índice positivo
    return index;
    
        
    }//GEN-LAST:event_btnAgregarActionPerformed

    private void cmbDirectorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbDirectorActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbDirectorActionPerformed

    private void BtnC_BActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnC_BActionPerformed
        MoverDeC_B();
    }//GEN-LAST:event_BtnC_BActionPerformed

    private void BtnC_AActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnC_AActionPerformed
        MoverDeC_A();
    }//GEN-LAST:event_BtnC_AActionPerformed

    private void BtnB_CActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnB_CActionPerformed
        MoverDeB_C();
    }//GEN-LAST:event_BtnB_CActionPerformed

    private void BtnB_AActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnB_AActionPerformed
        MoverDeB_A();
    }//GEN-LAST:event_BtnB_AActionPerformed

    private void BtnA_CActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnA_CActionPerformed
        MoverDeA_C();
    }//GEN-LAST:event_BtnA_CActionPerformed

    private void BtnA_BActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnA_BActionPerformed
        MoverDeA_B();
    }//GEN-LAST:event_BtnA_BActionPerformed

    private void BtnResolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnResolverActionPerformed

        if(!LblMinMov.getText().equals("") && PilaTorreC.getContNodoHanoi() != Objetivo){

            Reiniciar();
            Stop=false;

            ResolverHanoiRecursivo(Objetivo, PilaTorreA, PilaTorreB, PilaTorreC);

        }

    }//GEN-LAST:event_BtnResolverActionPerformed

    private void BtnReiniciarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnReiniciarActionPerformed
        Reiniciar();
    }//GEN-LAST:event_BtnReiniciarActionPerformed

    private void BtnIniciarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnIniciarActionPerformed

        ContNumMov = 0;
        Iniciar();
    }//GEN-LAST:event_BtnIniciarActionPerformed

    private void btnGenerarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGenerarActionPerformed
        
            int size;
    try {
        size = Integer.parseInt(txtM.getText().trim());
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "Ingrese un número válido para el tamaño de la tabla", "Error", JOptionPane.ERROR_MESSAGE);
        return;
    }

    // Limpiar el modelo de la tabla antes de llenarlo
    DefaultTableModel tableModel = (DefaultTableModel) tbPeli.getModel();
    tableModel.setRowCount(0); // Elimina todas las filas actuales

    // Llenar la tabla con índices del 0 al tamaño - 1
    for (int i = 0; i < size; i++) {
        tableModel.addRow(new Object[]{i, "", "", "", "", ""}); // Ajustar el número de columnas si es necesario
    }
        
    }//GEN-LAST:event_btnGenerarActionPerformed

    private void btnArreglarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnArreglarActionPerformed

    // Obtener la clave y el número desde los campos de texto
    String clave = txtClave.getText().trim();
    String numero = txtNum.getText().trim();
    String titulo = cmbPelicula.getSelectedItem().toString();
    String director = cmbDirector.getSelectedItem().toString();
    int año = Integer.parseInt(cmbAño.getSelectedItem().toString());

    // Obtener el modelo de la tabla
    DefaultTableModel tableModel = (DefaultTableModel) tbPeli.getModel();

    // Obtener el tamaño de la tabla (número de filas)
    int size = tableModel.getRowCount();

    // Calcular el índice usando la función hash
    int index = hashFunction(clave, size);

    // Buscar la siguiente posición disponible después de la colisión
    while (tableModel.getValueAt(index, 4) != null && !tableModel.getValueAt(index, 4).toString().isEmpty()) {
        index = (index + 1) % size; // Avanzar al siguiente índice circularmente
    }

    // Insertar los datos en la tabla en la nueva posición encontrada
    tableModel.setValueAt(clave, index, 4);  // Columna 4 para clave
    tableModel.setValueAt(numero, index, 5); // Columna 5 para número
    tableModel.setValueAt(titulo, index, 1); // Columna 1 para título
    tableModel.setValueAt(director, index, 2); // Columna 2 para director
    tableModel.setValueAt(año, index, 3); // Columna 3 para año

    // Mostrar mensaje de éxito
    JOptionPane.showMessageDialog(this, "Se ha resuelto la colisión en el índice " + index + ". El dato se ha insertado correctamente.", "Colisión Resuelta", JOptionPane.INFORMATION_MESSAGE);

    // Habilitar el botón agregar y deshabilitar el botón arreglar
    btnAgregar.setEnabled(true);
    btnArreglar.setEnabled(true);

    }//GEN-LAST:event_btnArreglarActionPerformed

    private void btnAritmeticaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAritmeticaActionPerformed
        try {
        // Obtener los valores de los campos de texto y combo boxes
        int clave = Integer.parseInt(txtClave.getText());
        int m = Integer.parseInt(txtM.getText());

        // Validar que el tamaño de la tabla no sea cero
        if (m <= 0) {
            JOptionPane.showMessageDialog(null, "Error: El tamaño de la tabla (M) debe ser mayor que cero.");
            return;
        }

        // Obtener los valores de los JComboBox
        String pelicula = (String) cmbPelicula.getSelectedItem();
        String director = (String) cmbDirector.getSelectedItem();
        String año = (String) cmbAño.getSelectedItem();

        // Obtener el modelo de la tabla
        DefaultTableModel tableModel = (DefaultTableModel) tbPeli.getModel();
        int size = tableModel.getRowCount();

        // Calcular el índice
        int index = clave % size;

        // Verificar si la posición ya está ocupada
        if (tableModel.getValueAt(index, 4) != null && !tableModel.getValueAt(index, 4).toString().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Colisión: La posición ya está ocupada. No se puede insertar el dato.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Insertar los datos en la tabla en la posición encontrada
        tableModel.setValueAt(index, index, 0); // Columna 0 para índice
        tableModel.setValueAt(pelicula, index, 1); // Columna 1 para película
        tableModel.setValueAt(director, index, 2); // Columna 2 para director
        tableModel.setValueAt(año, index, 3); // Columna 3 para año
        tableModel.setValueAt(clave, index, 4); // Columna 4 para clave

        // Mostrar mensaje de éxito
        JOptionPane.showMessageDialog(this, "El dato se ha insertado correctamente en el índice " + index, "Éxito", JOptionPane.INFORMATION_MESSAGE);

        // Limpiar los campos de texto después de agregar
        txtClave.setText("");
        txtM.setText("");
    } catch (NumberFormatException ex) {
        JOptionPane.showMessageDialog(null, "Error: Por favor ingrese números válidos.");
    }
    }//GEN-LAST:event_btnAritmeticaActionPerformed

    private void btnPlegamientoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPlegamientoActionPerformed
        try {
        // Obtener los valores de los campos de texto
        int clave = Integer.parseInt(txtClave.getText());
        int m = Integer.parseInt(txtM.getText());

        // Validar que el tamaño de la tabla no sea cero
        if (m <= 0) {
            JOptionPane.showMessageDialog(null, "Error: El tamaño de la tabla (M) debe ser mayor que cero.");
            return;
        }

        // Obtener los valores de los JComboBox
        String pelicula = (String) cmbPelicula.getSelectedItem();
        String director = (String) cmbDirector.getSelectedItem();
        String año = (String) cmbAño.getSelectedItem();

        // Aplicar el método de plegamiento para calcular el índice
        String claveStr = String.valueOf(clave);
        int sum = 0;
        int length = claveStr.length();

        // Dividir la clave en partes
        for (int i = 0; i < length; i += 2) {
            String part = claveStr.substring(i, Math.min(i + 2, length));
            sum += Integer.parseInt(part);
        }

        int index = sum % m;

        // Obtener el modelo de la tabla
        DefaultTableModel tableModel = (DefaultTableModel) tbPeli.getModel();
        int size = tableModel.getRowCount();

        // Verificar si la posición ya está ocupada
        if (tableModel.getValueAt(index, 4) != null && !tableModel.getValueAt(index, 4).toString().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Colisión: La posición ya está ocupada. No se puede insertar el dato.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Insertar los datos en la tabla en la posición encontrada
        tableModel.setValueAt(index, index, 0); // Columna 0 para índice
        tableModel.setValueAt(pelicula, index, 1); // Columna 1 para película
        tableModel.setValueAt(director, index, 2); // Columna 2 para director
        tableModel.setValueAt(año, index, 3); // Columna 3 para año
        tableModel.setValueAt(clave, index, 4); // Columna 4 para clave

        // Mostrar mensaje de éxito
        JOptionPane.showMessageDialog(this, "El dato se ha insertado correctamente en el índice " + index, "Éxito", JOptionPane.INFORMATION_MESSAGE);

        // Limpiar los campos de texto después de agregar
        txtClave.setText("");
        txtM.setText("");
    } catch (NumberFormatException ex) {
        JOptionPane.showMessageDialog(null, "Error: Por favor ingrese números válidos.");
    }
    }//GEN-LAST:event_btnPlegamientoActionPerformed

    private void btnMitadActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMitadActionPerformed
        try {
        // Obtener los valores de los campos de texto
        int clave = Integer.parseInt(txtClave.getText());
        int m = Integer.parseInt(txtM.getText());

        // Validar que el tamaño de la tabla no sea cero
        if (m <= 0) {
            JOptionPane.showMessageDialog(null, "Error: El tamaño de la tabla (M) debe ser mayor que cero.");
            return;
        }

        // Obtener los valores de los JComboBox
        String pelicula = (String) cmbPelicula.getSelectedItem();
        String director = (String) cmbDirector.getSelectedItem();
        String año = (String) cmbAño.getSelectedItem();

        // Calcular el índice utilizando el método de mitad cuadrado
        String claveStr = String.valueOf(clave);
        long cuadrado = (long) clave * clave;
        String cuadradoStr = String.valueOf(cuadrado);

        // Determinar el número de dígitos a tomar de acuerdo con el tamaño de la tabla
        int numDigitos = Integer.toString(m).length();
        int startIndex = (cuadradoStr.length() - numDigitos) / 2;
        int endIndex = startIndex + numDigitos;

        // Asegurarse de que el índice está dentro del rango
        if (startIndex < 0) startIndex = 0;
        if (endIndex > cuadradoStr.length()) endIndex = cuadradoStr.length();

        // Obtener los dígitos centrales
        String midDigitsStr = cuadradoStr.substring(startIndex, endIndex);
        int index = Integer.parseInt(midDigitsStr) % m;

        // Obtener el modelo de la tabla
        DefaultTableModel tableModel = (DefaultTableModel) tbPeli.getModel();
        int size = tableModel.getRowCount();

        // Verificar si la posición ya está ocupada
        if (tableModel.getValueAt(index, 4) != null && !tableModel.getValueAt(index, 4).toString().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Colisión: La posición ya está ocupada. No se puede insertar el dato.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Insertar los datos en la tabla en la posición encontrada
        tableModel.setValueAt(index, index, 0); // Columna 0 para índice
        tableModel.setValueAt(pelicula, index, 1); // Columna 1 para película
        tableModel.setValueAt(director, index, 2); // Columna 2 para director
        tableModel.setValueAt(año, index, 3); // Columna 3 para año
        tableModel.setValueAt(clave, index, 4); // Columna 4 para clave

        // Mostrar mensaje de éxito
        JOptionPane.showMessageDialog(this, "El dato se ha insertado correctamente en el índice " + index, "Éxito", JOptionPane.INFORMATION_MESSAGE);

        // Limpiar los campos de texto después de agregar
        txtClave.setText("");
        txtM.setText("");
    } catch (NumberFormatException ex) {
        JOptionPane.showMessageDialog(null, "Error: Por favor ingrese números válidos.");
    }
    }//GEN-LAST:event_btnMitadActionPerformed

    private void btnMultiplicacionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMultiplicacionActionPerformed
        try {
        // Obtener los valores de los campos de texto
        int clave = Integer.parseInt(txtClave.getText());
        int m = Integer.parseInt(txtM.getText());

        // Validar que el tamaño de la tabla no sea cero
        if (m <= 0) {
            JOptionPane.showMessageDialog(null, "Error: El tamaño de la tabla (M) debe ser mayor que cero.");
            return;
        }

        // Obtener los valores de los JComboBox
        String pelicula = (String) cmbPelicula.getSelectedItem();
        String director = (String) cmbDirector.getSelectedItem();
        String año = (String) cmbAño.getSelectedItem();

        // Constante real R
        double R = 0.6180334;

        // Calcular el índice utilizando el método de multiplicación
        double resultadoMultiplicacion = clave * R;
        double parteDecimal = resultadoMultiplicacion - Math.floor(resultadoMultiplicacion);
        int index = (int) (parteDecimal * m);

        // Obtener el modelo de la tabla
        DefaultTableModel tableModel = (DefaultTableModel) tbPeli.getModel();
        int size = tableModel.getRowCount();

        // Verificar si la posición ya está ocupada
        if (tableModel.getValueAt(index, 4) != null && !tableModel.getValueAt(index, 4).toString().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Colisión: La posición ya está ocupada. No se puede insertar el dato.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Insertar los datos en la tabla en la posición encontrada
        tableModel.setValueAt(index, index, 0); // Columna 0 para índice
        tableModel.setValueAt(pelicula, index, 1); // Columna 1 para película
        tableModel.setValueAt(director, index, 2); // Columna 2 para director
        tableModel.setValueAt(año, index, 3); // Columna 3 para año
        tableModel.setValueAt(clave, index, 4); // Columna 4 para clave

        // Mostrar mensaje de éxito
        JOptionPane.showMessageDialog(this, "El dato se ha insertado correctamente en el índice " + index, "Éxito", JOptionPane.INFORMATION_MESSAGE);

        // Limpiar los campos de texto después de agregar
        txtClave.setText("");
        txtM.setText("");
    } catch (NumberFormatException ex) {
        JOptionPane.showMessageDialog(null, "Error: Por favor ingrese números válidos.");
    }
    }//GEN-LAST:event_btnMultiplicacionActionPerformed

    private void btnArreCuadradoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnArreCuadradoActionPerformed
        try {
        // Obtener los valores de los campos de texto
        int clave = Integer.parseInt(txtClave.getText());
        int m = Integer.parseInt(txtM.getText());

        // Validar que el tamaño de la tabla no sea cero
        if (m <= 0) {
            JOptionPane.showMessageDialog(null, "Error: El tamaño de la tabla (M) debe ser mayor que cero.");
            return;
        }

        // Obtener los valores de los JComboBox
        String pelicula = (String) cmbPelicula.getSelectedItem();
        String director = (String) cmbDirector.getSelectedItem();
        String año = (String) cmbAño.getSelectedItem();

        // Obtener el modelo de la tabla
        DefaultTableModel tableModel = (DefaultTableModel) tbPeli.getModel();
        int size = tableModel.getRowCount();

        // Asegurarse de que el tamaño de la tabla sea correcto
        if (size == 0) {
            JOptionPane.showMessageDialog(this, "Error: La tabla está vacía. Por favor genere la tabla primero.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Calcular el índice inicial usando la función hash
        int index = hashFunction(String.valueOf(clave), size);

        // Variable para la prueba cuadrática
        int i = 0;
        boolean inserted = false;

        // Buscar la siguiente posición disponible utilizando exploración cuadrática
        while (i < size) {
            // Calcular el índice con la fórmula de exploración cuadrática
            int quadraticIndex = (index + (i * i)) % size;

            // Verificar si la posición está libre
            if (tableModel.getValueAt(quadraticIndex, 4) == null || tableModel.getValueAt(quadraticIndex, 4).toString().isEmpty()) {
                // Insertar los datos en la tabla en la nueva posición encontrada
                tableModel.setValueAt(clave, quadraticIndex, 4);  // Columna 4 para clave
                tableModel.setValueAt("", quadraticIndex, 5); // Columna 5 para número (vacío para este caso)
                tableModel.setValueAt(pelicula, quadraticIndex, 1); // Columna 1 para título
                tableModel.setValueAt(director, quadraticIndex, 2); // Columna 2 para director
                tableModel.setValueAt(año, quadraticIndex, 3); // Columna 3 para año

                inserted = true;
                break; // Salir del bucle una vez insertado el dato
            }

            // Incrementar i para el próximo cuadrado
            i++;
        }

        if (inserted) {
            // Mostrar mensaje de éxito
            JOptionPane.showMessageDialog(this, "El dato se ha insertado correctamente en el índice " + ((index + (i * i)) % size), "Éxito", JOptionPane.INFORMATION_MESSAGE);
        } else {
            // Mostrar mensaje de error si no se encontró una posición libre
            JOptionPane.showMessageDialog(this, "Error: No se pudo insertar el dato. La tabla está llena.", "Error", JOptionPane.ERROR_MESSAGE);
        }

        // Limpiar los campos de texto después de agregar
        txtClave.setText("");
        txtM.setText("");
    } catch (NumberFormatException ex) {
        JOptionPane.showMessageDialog(null, "Error: Por favor ingrese números válidos.");
    }
    }//GEN-LAST:event_btnArreCuadradoActionPerformed

    private void txtNumActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNumActionPerformed
        // TODO add your handling code here:btye
    }//GEN-LAST:event_txtNumActionPerformed

    
    
    private void Limpiar() {
        ContNumMov = 0;
        NumMinMov = 0;
        CbNumDiscos.setSelectedItem(String.valueOf(Objetivo));
    }
    
    private void PresentarCantMov() {
        ContNumMov++;
        LblNumMov.setText(String.valueOf(ContNumMov));
    }
    
    private void Reiniciar() {
        try {
            if (!LblMinMov.getText().equals("")) {
                Limpiar();
                Iniciar();
            }
        } catch (Exception E) {
            System.out.println("Error: " + E.getMessage());
        }
    }
    
    private void Iniciar() {
        try {
            PilaTorreA = new PilaHanoi();
            PilaTorreB = new PilaHanoi();
            PilaTorreC = new PilaHanoi();

            Objetivo = Integer.parseInt(CbNumDiscos.getSelectedItem().toString());

            NumMinMov = Math.pow(2, Objetivo) - 1;

            LblNumMov.setText(String.valueOf(ContNumMov));
            LblMinMov.setText(String.valueOf((int) NumMinMov));

            for (int x = Objetivo; x >= 1; x--) {
                NodoHanoi Plataforma = new NodoHanoi();
                String Disco = "";

                for (int y = x; y > 0; y--) {
                    Disco += "▢";
                }
                
                // Aplicar color al disco basado en su tamaño
                String color = getColorForSize(x, Objetivo);
                Disco = "<html><span style='color:" + color + "'>" + Disco + "</span></html>";

                Plataforma.setDato(Disco);
                PilaTorreA.Push(Plataforma);
            }

            PresentarTorreA();
            PresentarTorreB();
            PresentarTorreC();

        } catch (Exception E) {
            System.out.println("Error: " + E.getMessage());
        }
    }
    
    private String getColorForSize(int size, int totalSize) {
    // Ajusta los colores según el tamaño del disco
    // Puedes personalizar estos colores según tus preferencias
    String[] colors = {"#FF0000", "#FF7F00", "#FFFF00", "#00FF00", "#0000FF", "#4B0082", "#8B00FF"};
    return colors[(size - 1) % colors.length];
}
    
    private void PresentarTorreA() {
        ((DefaultTableModel) TorreA.getModel()).setRowCount(0);
        ModeloTablaTorreA.setRowCount(10);

        NodoHanoi K;
        int RowDisco = (10 - PilaTorreA.getContNodoHanoi());

        if (PilaTorreA.getContNodoHanoi() > 0) {
            for (K = PilaTorreA.getCabeza(); K.getAbajo() != null; K = K.getAbajo()) {
                String[] VectorNormal = { K.getDato() };
                ModeloTablaTorreA.insertRow(RowDisco, VectorNormal);
                RowDisco++;
            }

            if (K.getAbajo() == null) {
                String[] VectorNormal = { K.getDato() };
                ModeloTablaTorreA.insertRow(RowDisco, VectorNormal);
            }
        }

        TorreA.setModel(ModeloTablaTorreA);
        ModeloTablaTorreA.setRowCount(10);
    }
    
        private void PresentarTorreB() {
        ((DefaultTableModel) TorreB.getModel()).setRowCount(0);
        ModeloTablaTorreB.setRowCount(10);

        NodoHanoi K;
        int RowDisco = (10 - PilaTorreB.getContNodoHanoi());

        if (PilaTorreB.getContNodoHanoi() > 0) {
            for (K = PilaTorreB.getCabeza(); K.getAbajo() != null; K = K.getAbajo()) {
                String[] VectorNormal = { K.getDato() };
                ModeloTablaTorreB.insertRow(RowDisco, VectorNormal);
                RowDisco++;
            }

            if (K.getAbajo() == null) {
                String[] VectorNormal = { K.getDato() };
                ModeloTablaTorreB.insertRow(RowDisco, VectorNormal);
            }
        }

        TorreB.setModel(ModeloTablaTorreB);
        ModeloTablaTorreB.setRowCount(10);
    }
        
            private void PresentarTorreC() {
        ((DefaultTableModel) TorreC.getModel()).setRowCount(0);
        ModeloTablaTorreC.setRowCount(10);

        NodoHanoi K;
        int RowDisco = (10 - PilaTorreC.getContNodoHanoi());

        if (PilaTorreC.getContNodoHanoi() > 0) {
            for (K = PilaTorreC.getCabeza(); K.getAbajo() != null; K = K.getAbajo()) {
                String[] VectorNormal = { K.getDato() };
                ModeloTablaTorreC.insertRow(RowDisco, VectorNormal);
                RowDisco++;
            }

            if (K.getAbajo() == null) {
                String[] VectorNormal = { K.getDato() };
                ModeloTablaTorreC.insertRow(RowDisco, VectorNormal);
            }
        }

        TorreC.setModel(ModeloTablaTorreC);
        ModeloTablaTorreC.setRowCount(10);
    }
  private void MoverDeA_B(){
        
        try{
            
            if(PilaTorreA.getContNodoHanoi() > 0){
                
                NodoHanoi Plataforma = new NodoHanoi();
                
                Plataforma.setDato(PilaTorreA.Peek());
                
                if(PilaTorreB.getContNodoHanoi() > 0){
                    
                    if(Plataforma.getDato().compareTo(PilaTorreB.Peek()) > 0){
                        
                        return;
                    }
                    
                }
                
                PilaTorreA.POP();
                PilaTorreB.Push(Plataforma);
                
                PresentarTorreA();
                PresentarTorreB();
                PresentarCantMov();
                
            }
            
        }catch(Exception E){
            System.out.println("Error: "+E.getMessage());
        }
        
    }
     private void MoverDeA_C(){
                
        try{
            
            if(PilaTorreA.getContNodoHanoi() > 0){
                
                NodoHanoi Plataforma = new NodoHanoi();
                
                Plataforma.setDato(PilaTorreA.Peek());
                
                if(PilaTorreC.getContNodoHanoi() > 0){
                    
                    if(Plataforma.getDato().compareTo(PilaTorreC.Peek()) > 0){
                        
                        return;
                    }
                    
                }
                
                PilaTorreA.POP();
                PilaTorreC.Push(Plataforma);
                
                PresentarTorreA();
                PresentarTorreC();
                PresentarCantMov();
                
                if(PilaTorreC.getContNodoHanoi() == Objetivo && ContNumMov == NumMinMov){
                    JOptionPane.showMessageDialog(null, "Felicidades has alcanzado el objetivo de minimo de movimientos\n\nFelicidades has ganado 10% de descuento","Felicitaciones", JOptionPane.WARNING_MESSAGE);
                }else if(PilaTorreC.getContNodoHanoi() == Objetivo && ContNumMov != NumMinMov){
                    JOptionPane.showMessageDialog(null, "Felicidades lo has resuelto\n\nIntenta superar el objetivo minimo de movimientos","Felicitaciones", JOptionPane.INFORMATION_MESSAGE);
                }
                
            }
            
        }catch(Exception E){
            System.out.println("Error: "+E.getMessage());
        }   
        
    }
     private void MoverDeB_A(){
                
        try{
            
            if(PilaTorreB.getContNodoHanoi() > 0){
                
                NodoHanoi Plataforma = new NodoHanoi();
                
                Plataforma.setDato(PilaTorreB.Peek());
                
                if(PilaTorreA.getContNodoHanoi() > 0){
                    
                    if(Plataforma.getDato().compareTo(PilaTorreA.Peek()) > 0){
                        
                        return;
                    }
                    
                }
                
                PilaTorreB.POP();
                PilaTorreA.Push(Plataforma);
                
                PresentarTorreA();
                PresentarTorreB();
                PresentarCantMov();
                
            }
            
        }catch(Exception E){
            System.out.println("Error: "+E.getMessage());
        }
        
    }
     
    private void MoverDeB_C(){
                        
        try{
            
            if(PilaTorreB.getContNodoHanoi() > 0){
                
                NodoHanoi Plataforma = new NodoHanoi();
                
                Plataforma.setDato(PilaTorreB.Peek());
                
                if(PilaTorreC.getContNodoHanoi() > 0){
                    
                    if(Plataforma.getDato().compareTo(PilaTorreC.Peek()) > 0){
                        
                        return;
                    }
                    
                }
                
                PilaTorreB.POP();
                PilaTorreC.Push(Plataforma);
                
                PresentarTorreB();
                PresentarTorreC();
                PresentarCantMov();
                
                if(PilaTorreC.getContNodoHanoi() == Objetivo && ContNumMov == NumMinMov){
                    JOptionPane.showMessageDialog(null, "Felicidades has alcanzado el objetivo de minimo de movimientos\n\nHAS OBTENIDO UN 25% DE DESCUENTO EN TU SEGUNDA PELICULA","Felicitaciones", JOptionPane.WARNING_MESSAGE);
                }else if(PilaTorreC.getContNodoHanoi() == Objetivo && ContNumMov != NumMinMov){
                    JOptionPane.showMessageDialog(null, "Felicidades lo has resuelto\n\nIntenta superar el objetivo minimo de movimientos","Felicitaciones", JOptionPane.INFORMATION_MESSAGE);
                }
                
            }
            
        }catch(Exception E){
            System.out.println("Error: "+E.getMessage());
        }   
        
    }
      private void MoverDeC_A(){
                     
        try{
            
            if(PilaTorreC.getContNodoHanoi() > 0){
                
                NodoHanoi Plataforma = new NodoHanoi();
                
                Plataforma.setDato(PilaTorreC.Peek());
                
                if(PilaTorreA.getContNodoHanoi() > 0){
                    
                    if(Plataforma.getDato().compareTo(PilaTorreA.Peek()) > 0){
                        
                        return;
                    }
                    
                }
                
                PilaTorreC.POP();
                PilaTorreA.Push(Plataforma);
                
                PresentarTorreA();
                PresentarTorreC();
                PresentarCantMov();
                
            }
            
        }catch(Exception E){
            System.out.println("Error: "+E.getMessage());
        }
        
    }
    private void MoverDeC_B(){
                             
        try{
            
            if(PilaTorreC.getContNodoHanoi() > 0){
                
                NodoHanoi Plataforma = new NodoHanoi();
                
                Plataforma.setDato(PilaTorreC.Peek());
                
                if(PilaTorreB.getContNodoHanoi() > 0){
                    
                    if(Plataforma.getDato().compareTo(PilaTorreB.Peek()) > 0){
                        
                        return;
                    }
                    
                }
                
                PilaTorreC.POP();
                PilaTorreB.Push(Plataforma);
                
                PresentarTorreB();
                PresentarTorreC();
                PresentarCantMov();
                
            }
            
        }catch(Exception E){
            System.out.println("Error: "+E.getMessage());
        }
        
    }
    private void MoverPlataforma(PilaHanoi Origen, PilaHanoi Destino){
        
        if(Stop== false){
            NodoHanoi Plataforma = new NodoHanoi();
            
            Plataforma.setDato(Origen.Peek());
            
            Origen.POP();
            
            Destino.Push(Plataforma);
            
            PresentarTorreA();
            PresentarTorreB();
            PresentarTorreC();
            PresentarCantMov();
            
            JOptionPane pane = new JOptionPane("Paso #"+LblNumMov.getText()+"\n\n¿continuar?",JOptionPane.QUESTION_MESSAGE, JOptionPane.YES_NO_OPTION);
            
            JDialog dialog = pane.createDialog("Numero de pasos");
            
            dialog.setLocation(600,400);
            
            dialog.setVisible(true);
            
            int opt = (int) pane.getValue();
            
            if(opt == JOptionPane.NO_OPTION){
                Stop = true;
            }
            
        }
    }
    
    private void ResolverHanoiRecursivo(int n, PilaHanoi Origen, PilaHanoi Auxiliar, PilaHanoi Destino){
        
        if(n == 1){
            
            MoverPlataforma(Origen, Destino);
            
        }else{
            
            ResolverHanoiRecursivo(n -1, Origen, Destino, Auxiliar);
            
             MoverPlataforma(Origen, Destino);
            
              ResolverHanoiRecursivo(n -1, Auxiliar, Origen, Destino);
            
        }
        
    }
    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BtnA_B;
    private javax.swing.JButton BtnA_C;
    private javax.swing.JButton BtnB_A;
    private javax.swing.JButton BtnB_C;
    private javax.swing.JButton BtnC_A;
    private javax.swing.JButton BtnC_B;
    private javax.swing.JButton BtnIniciar;
    private javax.swing.JButton BtnReiniciar;
    private javax.swing.JButton BtnResolver;
    private javax.swing.JComboBox<String> CbNumDiscos;
    private javax.swing.JLabel LblMinMov;
    private javax.swing.JLabel LblNumMov;
    private javax.swing.JTable TorreA;
    private javax.swing.JTable TorreB;
    private javax.swing.JTable TorreC;
    private javax.swing.JButton btnAgregar;
    private javax.swing.JButton btnAritmetica;
    private javax.swing.JButton btnArreCuadrado;
    private javax.swing.JButton btnArreglar;
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnGenerar;
    private javax.swing.JButton btnMitad;
    private javax.swing.JButton btnMultiplicacion;
    private javax.swing.JButton btnPlegamiento;
    private javax.swing.JComboBox<String> cmbAño;
    private javax.swing.JComboBox<String> cmbDirector;
    private javax.swing.JComboBox<String> cmbPelicula;
    private javax.swing.JLabel jLabel1;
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
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JTable tbPeli;
    private javax.swing.JTextField txtClave;
    private javax.swing.JTextField txtM;
    private javax.swing.JTextField txtNum;
    // End of variables declaration//GEN-END:variables
}
