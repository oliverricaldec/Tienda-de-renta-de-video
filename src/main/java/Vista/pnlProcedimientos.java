package Vista;
import Controlador.Administrador;
import Modelo.*;
import java.awt.BorderLayout;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class pnlProcedimientos extends javax.swing.JPanel {
Administrador obj = new Administrador();
    public pnlProcedimientos() {
        initComponents();
        cargarCombo();
    }
void cargarCombo(){
    //limpiar el combo
    CBXIDSOCP2.removeAllItems();
    CBXIDSOCP2.addItem("Elegir");
    for(Socio x:obj.lisSoc()){
        CBXIDSOCP2.addItem(x.getIDSO());
    }
    CBXIDSOCP3.removeAllItems();
    CBXIDSOCP3.addItem("Elegir");
    for(Socio x:obj.lisSoc()){
        CBXIDSOCP3.addItem(x.getIDSO());
    }
    CBXIDTRAP3.removeAllItems();
    CBXIDTRAP3.addItem("Elegir");
    for(Trabajador x:obj.lisTra()){
        CBXIDTRAP3.addItem(x.getIdtr());
    }
     CBXIDPEP3.removeAllItems();
    CBXIDPEP3.addItem("Elegir");
    for(Pelicula x:obj.lisPel()){
        CBXIDPEP3.addItem(x.getIDPE());
    }
}  
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jTabbedPane1 = new javax.swing.JTabbedPane();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        TXTIDSOP1 = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        TXTAPEP1 = new javax.swing.JTextField();
        TXTNOP1 = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        TXTDIP1 = new javax.swing.JTextField();
        TXTTELP1 = new javax.swing.JTextField();
        BTNACEPTARP1 = new javax.swing.JButton();
        BTNCEP1 = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();
        BTNCEP2 = new javax.swing.JButton();
        BTNACTP2 = new javax.swing.JButton();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        TXTAPEP2 = new javax.swing.JTextField();
        TXTNOMP2 = new javax.swing.JTextField();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        TXTDIP2 = new javax.swing.JTextField();
        TXTTELP2 = new javax.swing.JTextField();
        CBXIDSOCP2 = new javax.swing.JComboBox<>();
        jPanel1 = new javax.swing.JPanel();
        jLabel8 = new javax.swing.JLabel();
        BTNCEP3 = new javax.swing.JButton();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        TXTFECPRE = new javax.swing.JTextField();
        BTNINSERTARP3 = new javax.swing.JButton();
        jLabel16 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        TXTFECDEV = new javax.swing.JTextField();
        TXTIDPRE = new javax.swing.JTextField();
        jLabel18 = new javax.swing.JLabel();
        CBXIDSOCP3 = new javax.swing.JComboBox<>();
        jLabel19 = new javax.swing.JLabel();
        CBXIDTRAP3 = new javax.swing.JComboBox<>();
        jLabel20 = new javax.swing.JLabel();
        CBXIDPEP3 = new javax.swing.JComboBox<>();
        jPanel4 = new javax.swing.JPanel();
        BTNLISP4 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        TBLDAP4 = new javax.swing.JTable();
        BTNCEP4 = new javax.swing.JButton();
        jPanel5 = new javax.swing.JPanel();
        BTNLISTARP5 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        TBLP5 = new javax.swing.JTable();

        jTabbedPane1.setBackground(new java.awt.Color(255, 51, 0));
        jTabbedPane1.setFont(new java.awt.Font("Serif", 1, 12)); // NOI18N

        jPanel2.setBackground(new java.awt.Color(204, 0, 0));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Snap ITC", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Ingresar Nuevo Socio");
        jPanel2.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 20, 320, -1));
        jPanel2.add(TXTIDSOP1, new org.netbeans.lib.awtextra.AbsoluteConstraints(101, 80, 100, -1));

        jLabel4.setBackground(new java.awt.Color(255, 255, 255));
        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("ID socio");
        jPanel2.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 80, 56, -1));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Nombre");
        jPanel2.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 130, 56, -1));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("Apellido");
        jPanel2.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 170, 60, -1));
        jPanel2.add(TXTAPEP1, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 170, 104, -1));
        jPanel2.add(TXTNOP1, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 130, 104, -1));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("Telefono");
        jPanel2.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 90, 63, -1));

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("Direccion");
        jPanel2.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 150, 80, -1));
        jPanel2.add(TXTDIP1, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 150, 185, -1));
        jPanel2.add(TXTTELP1, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 90, 185, -1));

        BTNACEPTARP1.setBackground(new java.awt.Color(0, 0, 0));
        BTNACEPTARP1.setFont(new java.awt.Font("NSimSun", 1, 18)); // NOI18N
        BTNACEPTARP1.setForeground(new java.awt.Color(255, 255, 255));
        BTNACEPTARP1.setText("INGRESAR");
        BTNACEPTARP1.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 3, true));
        BTNACEPTARP1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTNACEPTARP1ActionPerformed(evt);
            }
        });
        jPanel2.add(BTNACEPTARP1, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 230, 120, 40));

        BTNCEP1.setBackground(new java.awt.Color(0, 0, 0));
        BTNCEP1.setFont(new java.awt.Font("NSimSun", 1, 18)); // NOI18N
        BTNCEP1.setForeground(new java.awt.Color(255, 255, 255));
        BTNCEP1.setText("CERRAR");
        BTNCEP1.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 3, true));
        BTNCEP1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTNCEP1ActionPerformed(evt);
            }
        });
        jPanel2.add(BTNCEP1, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 230, 100, 40));

        jTabbedPane1.addTab("Procedimiento 1", jPanel2);

        jPanel3.setBackground(new java.awt.Color(204, 0, 0));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel7.setFont(new java.awt.Font("Snap ITC", 0, 24)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("Actualizar Datos de un Socio");
        jPanel3.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 20, 430, -1));

        BTNCEP2.setBackground(new java.awt.Color(0, 0, 0));
        BTNCEP2.setFont(new java.awt.Font("NSimSun", 1, 18)); // NOI18N
        BTNCEP2.setForeground(new java.awt.Color(255, 255, 255));
        BTNCEP2.setText("CERRAR");
        BTNCEP2.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 3, true));
        BTNCEP2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTNCEP2ActionPerformed(evt);
            }
        });
        jPanel3.add(BTNCEP2, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 80, 80, 30));

        BTNACTP2.setBackground(new java.awt.Color(0, 0, 0));
        BTNACTP2.setFont(new java.awt.Font("NSimSun", 1, 18)); // NOI18N
        BTNACTP2.setForeground(new java.awt.Color(255, 255, 255));
        BTNACTP2.setText("ACTUALIZAR");
        BTNACTP2.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 3, true));
        BTNACTP2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTNACTP2ActionPerformed(evt);
            }
        });
        jPanel3.add(BTNACTP2, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 80, 120, 30));

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(255, 255, 255));
        jLabel9.setText("ID socio");
        jPanel3.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 140, 56, -1));

        jLabel10.setBackground(new java.awt.Color(255, 255, 255));
        jLabel10.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(255, 255, 255));
        jLabel10.setText("Nombre");
        jPanel3.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 190, 56, -1));

        jLabel11.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(255, 255, 255));
        jLabel11.setText("Apellido");
        jPanel3.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 230, 60, -1));
        jPanel3.add(TXTAPEP2, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 230, 104, -1));
        jPanel3.add(TXTNOMP2, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 190, 104, -1));

        jLabel12.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(255, 255, 255));
        jLabel12.setText("Telefono");
        jPanel3.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 160, 63, -1));

        jLabel13.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(255, 255, 255));
        jLabel13.setText("Direccion");
        jPanel3.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 210, 90, -1));
        jPanel3.add(TXTDIP2, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 210, 114, -1));
        jPanel3.add(TXTTELP2, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 160, 114, -1));

        jPanel3.add(CBXIDSOCP2, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 140, 110, -1));

        jTabbedPane1.addTab("Procedimiento 2", jPanel3);

        jPanel1.setBackground(new java.awt.Color(204, 0, 0));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setText("Ingresar Prestamos");
        jPanel1.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(26, 18, 190, -1));

        BTNCEP3.setBackground(new java.awt.Color(0, 0, 0));
        BTNCEP3.setFont(new java.awt.Font("NSimSun", 1, 18)); // NOI18N
        BTNCEP3.setForeground(new java.awt.Color(255, 255, 255));
        BTNCEP3.setText("CERRAR");
        BTNCEP3.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 3, true));
        BTNCEP3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTNCEP3ActionPerformed(evt);
            }
        });
        jPanel1.add(BTNCEP3, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 250, 80, 30));

        jLabel14.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel14.setForeground(new java.awt.Color(255, 255, 255));
        jLabel14.setText("Insertar la fecha en este formato: YYYY-MM-DD");
        jPanel1.add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 150, 370, -1));

        jLabel15.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel15.setForeground(new java.awt.Color(255, 255, 255));
        jLabel15.setText("Fecha Prestamo");
        jPanel1.add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 190, 89, -1));
        jPanel1.add(TXTFECPRE, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 190, 103, -1));

        BTNINSERTARP3.setBackground(new java.awt.Color(0, 0, 0));
        BTNINSERTARP3.setFont(new java.awt.Font("NSimSun", 1, 18)); // NOI18N
        BTNINSERTARP3.setForeground(new java.awt.Color(255, 255, 255));
        BTNINSERTARP3.setText("INSERTAR");
        BTNINSERTARP3.setAutoscrolls(true);
        BTNINSERTARP3.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 3, true));
        BTNINSERTARP3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTNINSERTARP3ActionPerformed(evt);
            }
        });
        jPanel1.add(BTNINSERTARP3, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 250, 100, 30));

        jLabel16.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel16.setForeground(new java.awt.Color(255, 255, 255));
        jLabel16.setText("IDPrestamo");
        jPanel1.add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 70, -1, -1));

        jLabel17.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel17.setForeground(new java.awt.Color(255, 255, 255));
        jLabel17.setText("Fecha Devolucion");
        jPanel1.add(jLabel17, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 190, 102, -1));
        jPanel1.add(TXTFECDEV, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 190, 121, -1));
        jPanel1.add(TXTIDPRE, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 70, 93, -1));

        jLabel18.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel18.setForeground(new java.awt.Color(255, 255, 255));
        jLabel18.setText("IDSocio");
        jPanel1.add(jLabel18, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 110, 62, -1));

        jPanel1.add(CBXIDSOCP3, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 110, 110, -1));

        jLabel19.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel19.setForeground(new java.awt.Color(255, 255, 255));
        jLabel19.setText("IDTrabajador");
        jPanel1.add(jLabel19, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 70, 80, -1));

        jPanel1.add(CBXIDTRAP3, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 70, 119, -1));

        jLabel20.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel20.setForeground(new java.awt.Color(255, 255, 255));
        jLabel20.setText("IDPelicula");
        jPanel1.add(jLabel20, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 110, 64, -1));

        jPanel1.add(CBXIDPEP3, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 110, 118, -1));

        jTabbedPane1.addTab("Procedimiento 3", jPanel1);

        jPanel4.setBackground(new java.awt.Color(204, 0, 0));
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        BTNLISP4.setBackground(new java.awt.Color(0, 0, 0));
        BTNLISP4.setFont(new java.awt.Font("NSimSun", 1, 18)); // NOI18N
        BTNLISP4.setForeground(new java.awt.Color(255, 255, 255));
        BTNLISP4.setText("LISTAR");
        BTNLISP4.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 3, true));
        BTNLISP4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTNLISP4ActionPerformed(evt);
            }
        });
        jPanel4.add(BTNLISP4, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 20, 80, 30));

        TBLDAP4.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(TBLDAP4);

        jPanel4.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 70, 510, 276));

        BTNCEP4.setBackground(new java.awt.Color(0, 0, 0));
        BTNCEP4.setFont(new java.awt.Font("NSimSun", 1, 18)); // NOI18N
        BTNCEP4.setForeground(new java.awt.Color(255, 255, 255));
        BTNCEP4.setText("CERRAR");
        BTNCEP4.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 3, true));
        BTNCEP4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTNCEP4ActionPerformed(evt);
            }
        });
        jPanel4.add(BTNCEP4, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 20, 80, 30));

        jTabbedPane1.addTab("Listar Socios", jPanel4);

        jPanel5.setBackground(new java.awt.Color(204, 0, 0));
        jPanel5.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        BTNLISTARP5.setBackground(new java.awt.Color(0, 0, 0));
        BTNLISTARP5.setFont(new java.awt.Font("NSimSun", 1, 18)); // NOI18N
        BTNLISTARP5.setForeground(new java.awt.Color(255, 255, 255));
        BTNLISTARP5.setText("Listar");
        BTNLISTARP5.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 3, true));
        BTNLISTARP5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTNLISTARP5ActionPerformed(evt);
            }
        });
        jPanel5.add(BTNLISTARP5, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, 80, -1));

        jButton2.setBackground(new java.awt.Color(0, 0, 0));
        jButton2.setFont(new java.awt.Font("NSimSun", 1, 18)); // NOI18N
        jButton2.setForeground(new java.awt.Color(255, 255, 255));
        jButton2.setText("Cerrar");
        jButton2.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 3, true));
        jPanel5.add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 20, -1, -1));

        TBLP5.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "ID", "FechaPrest", "FechaDevo", "Socio", "Trabajador", "Pelicula"
            }
        ));
        jScrollPane2.setViewportView(TBLP5);

        jPanel5.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(21, 57, 511, 364));

        jTabbedPane1.addTab("Listar Prestamos", jPanel5);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jTabbedPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 590, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jTabbedPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 485, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void BTNACEPTARP1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTNACEPTARP1ActionPerformed
        Socio so = new Socio();
        if(TXTIDSOP1.getText().isEmpty() || TXTNOP1.getText().isEmpty() ||
            TXTAPEP1.getText().isEmpty() || TXTTELP1.getText().isEmpty() || TXTDIP1.getText().isEmpty())
        {
            JOptionPane.showMessageDialog(null, "No puede dejar los campos vacios"
                , "Campos Vacios", HEIGHT);
        }else{
            so.setIDSO(TXTIDSOP1.getText());
            so.setNOSO(TXTNOP1.getText());
            so.setAPESO(TXTAPEP1.getText());
            so.setTELSO(Integer.parseInt(TXTTELP1.getText()));
            so.setDISO(TXTDIP1.getText());
            obj.AdicionSoc(so);
            JOptionPane.showMessageDialog(null, "Socio Ingresado Exitosamente"
                , "Ingreso Exitoso", JOptionPane.INFORMATION_MESSAGE);
        }
    }//GEN-LAST:event_BTNACEPTARP1ActionPerformed

    private void BTNCEP1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTNCEP1ActionPerformed
        cerrarInicio();
    }//GEN-LAST:event_BTNCEP1ActionPerformed

    private void BTNCEP2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTNCEP2ActionPerformed
        cerrarInicio();
    }//GEN-LAST:event_BTNCEP2ActionPerformed

    private void BTNACTP2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTNACTP2ActionPerformed
        Socio so = new Socio();
        if(CBXIDSOCP2.getSelectedItem().toString()==null || TXTNOMP2.getText().isEmpty() ||
            TXTAPEP2.getText().isEmpty() || TXTTELP2.getText().isEmpty() || TXTDIP2.getText().isEmpty())
        {
            JOptionPane.showMessageDialog(null, "No puede dejar los campos vacios"
                , "Campos Vacios", HEIGHT);
        }else{
            so.setIDSO(CBXIDSOCP2.getSelectedItem().toString());
            so.setNOSO(TXTNOMP2.getText());
            so.setAPESO(TXTAPEP2.getText());
            so.setTELSO(Integer.parseInt(TXTTELP2.getText()));
            so.setDISO(TXTDIP2.getText());
            obj.ActualizarSoc(so);
            JOptionPane.showMessageDialog(null, "Socio Actualizado Exitosamente"
                , "Actualizacion Exitosa", JOptionPane.INFORMATION_MESSAGE);
        }
    }//GEN-LAST:event_BTNACTP2ActionPerformed

    private void BTNCEP3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTNCEP3ActionPerformed
        cerrarInicio();
    }//GEN-LAST:event_BTNCEP3ActionPerformed

    private void BTNINSERTARP3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTNINSERTARP3ActionPerformed
        Prestamo p = new Prestamo();
        if(TXTIDPRE.getText().isEmpty() || TXTFECPRE.getText().isEmpty() ||
            TXTFECDEV.getText().isEmpty())
        {
            JOptionPane.showMessageDialog(null, "No puede dejar los campos vacios"
                , "Campos Vacios", HEIGHT);
        }else{
            p.setIDPRE(TXTIDPRE.getText());
            p.setFECPRE(TXTNOP1.getText());
            p.setFECDEV(TXTAPEP1.getText());
            p.setIDSO(CBXIDSOCP3.getSelectedItem().toString());
            p.setIDTR(CBXIDTRAP3.getSelectedItem().toString());
            p.setIDP(CBXIDPEP3.getSelectedItem().toString());
            obj.AdicionPres(p);
            JOptionPane.showMessageDialog(null, "Prestamo Ingresado Exitosamente"
                , "Ingreso Exitoso", JOptionPane.INFORMATION_MESSAGE);
        }
    }//GEN-LAST:event_BTNINSERTARP3ActionPerformed

    private void BTNLISP4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTNLISP4ActionPerformed
        listarSocios();
    }//GEN-LAST:event_BTNLISP4ActionPerformed

    private void BTNCEP4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTNCEP4ActionPerformed
        cerrarInicio();
    }//GEN-LAST:event_BTNCEP4ActionPerformed

    private void BTNLISTARP5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTNLISTARP5ActionPerformed
        listarPrestamos();
    }//GEN-LAST:event_BTNLISTARP5ActionPerformed
 public void listarSocios(){
    DefaultTableModel dt =(DefaultTableModel)TBLDAP4.getModel();
    dt.setRowCount(0);
    for(Socio x:obj.lisSoc()){
        Object v[]={x.getIDSO(), x.getNOSO(), x.getAPESO(), x.getTELSO(), x.getDISO()};
        dt.addRow(v);
    }
    }
    
     public void listarPrestamos(){
    DefaultTableModel dt =(DefaultTableModel)TBLP5.getModel();
    dt.setRowCount(0);
    for(Prestamo x:obj.lisPre()){
        Object v[]={x.getIDPRE(), x.getFECPRE(), x.getFECDEV(), x.getIDSO(), x.getIDTR()
        ,x.getIDP()};
        dt.addRow(v);
    }
    }
    public void cerrarInicio(){
    frmInicio newframe = new frmInicio();
        newframe.setVisible(true);
        setVisible(false);
    }
    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BTNACEPTARP1;
    private javax.swing.JButton BTNACTP2;
    private javax.swing.JButton BTNCEP1;
    private javax.swing.JButton BTNCEP2;
    private javax.swing.JButton BTNCEP3;
    private javax.swing.JButton BTNCEP4;
    private javax.swing.JButton BTNINSERTARP3;
    private javax.swing.JButton BTNLISP4;
    private javax.swing.JButton BTNLISTARP5;
    private javax.swing.JComboBox<String> CBXIDPEP3;
    private javax.swing.JComboBox<String> CBXIDSOCP2;
    private javax.swing.JComboBox<String> CBXIDSOCP3;
    private javax.swing.JComboBox<String> CBXIDTRAP3;
    private javax.swing.JTable TBLDAP4;
    private javax.swing.JTable TBLP5;
    private javax.swing.JTextField TXTAPEP1;
    private javax.swing.JTextField TXTAPEP2;
    private javax.swing.JTextField TXTDIP1;
    private javax.swing.JTextField TXTDIP2;
    private javax.swing.JTextField TXTFECDEV;
    private javax.swing.JTextField TXTFECPRE;
    private javax.swing.JTextField TXTIDPRE;
    private javax.swing.JTextField TXTIDSOP1;
    private javax.swing.JTextField TXTNOMP2;
    private javax.swing.JTextField TXTNOP1;
    private javax.swing.JTextField TXTTELP1;
    private javax.swing.JTextField TXTTELP2;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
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
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTabbedPane jTabbedPane1;
    // End of variables declaration//GEN-END:variables
}
