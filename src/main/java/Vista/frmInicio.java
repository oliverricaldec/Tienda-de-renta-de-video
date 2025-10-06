package Vista;

public class frmInicio extends javax.swing.JFrame {

    public frmInicio() {
        initComponents();
        this.setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        BTNCERRAR = new javax.swing.JButton();
        BTNPRO = new javax.swing.JButton();
        BTNINS = new javax.swing.JButton();
        BTNHASH = new javax.swing.JButton();
        BTNGRAFOS = new javax.swing.JButton();
        BTNBUS = new javax.swing.JButton();
        pnlvista = new javax.swing.JPanel();
        BTNORD = new javax.swing.JButton();
        BTNDATLIN = new javax.swing.JButton();
        BTNARBBIN1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setPreferredSize(new java.awt.Dimension(630, 605));
        setSize(new java.awt.Dimension(631, 606));

        jPanel1.setBackground(new java.awt.Color(255, 255, 0));
        jPanel1.setBorder(javax.swing.BorderFactory.createMatteBorder(4, 4, 4, 4, new java.awt.Color(0, 0, 0)));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        BTNCERRAR.setFont(new java.awt.Font("Rockwell Condensed", 1, 18)); // NOI18N
        BTNCERRAR.setText("X");
        BTNCERRAR.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        BTNCERRAR.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTNCERRARActionPerformed(evt);
            }
        });
        jPanel1.add(BTNCERRAR, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 10, 50, 40));

        BTNPRO.setFont(new java.awt.Font("Poor Richard", 0, 16)); // NOI18N
        BTNPRO.setText("Procedimientos");
        BTNPRO.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED, java.awt.Color.yellow, java.awt.Color.black, java.awt.Color.black, java.awt.Color.yellow));
        BTNPRO.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTNPROActionPerformed(evt);
            }
        });
        jPanel1.add(BTNPRO, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 10, 120, -1));

        BTNINS.setFont(new java.awt.Font("Poor Richard", 0, 16)); // NOI18N
        BTNINS.setText("Instrucciones");
        BTNINS.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED, java.awt.Color.yellow, java.awt.Color.black, java.awt.Color.black, java.awt.Color.yellow));
        BTNINS.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTNINSActionPerformed(evt);
            }
        });
        jPanel1.add(BTNINS, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 10, 110, -1));

        BTNHASH.setFont(new java.awt.Font("Poor Richard", 0, 16)); // NOI18N
        BTNHASH.setText("Tabla Hash");
        BTNHASH.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED, java.awt.Color.yellow, new java.awt.Color(0, 0, 0), java.awt.Color.black, java.awt.Color.yellow));
        BTNHASH.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTNHASHActionPerformed(evt);
            }
        });
        jPanel1.add(BTNHASH, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 10, 80, -1));

        BTNGRAFOS.setFont(new java.awt.Font("Poor Richard", 0, 16)); // NOI18N
        BTNGRAFOS.setText("Grafos");
        BTNGRAFOS.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED, new java.awt.Color(255, 255, 0), new java.awt.Color(0, 0, 0), java.awt.Color.black, new java.awt.Color(255, 255, 0)));
        BTNGRAFOS.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTNGRAFOSActionPerformed(evt);
            }
        });
        jPanel1.add(BTNGRAFOS, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 40, 80, -1));

        BTNBUS.setFont(new java.awt.Font("Poor Richard", 0, 16)); // NOI18N
        BTNBUS.setText("Busqueda");
        BTNBUS.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED, new java.awt.Color(255, 255, 0), new java.awt.Color(0, 0, 0), java.awt.Color.black, new java.awt.Color(255, 255, 51)));
        BTNBUS.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTNBUSActionPerformed(evt);
            }
        });
        jPanel1.add(BTNBUS, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 10, 110, -1));

        pnlvista.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        pnlvista.setPreferredSize(new java.awt.Dimension(590, 485));

        javax.swing.GroupLayout pnlvistaLayout = new javax.swing.GroupLayout(pnlvista);
        pnlvista.setLayout(pnlvistaLayout);
        pnlvistaLayout.setHorizontalGroup(
            pnlvistaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 586, Short.MAX_VALUE)
        );
        pnlvistaLayout.setVerticalGroup(
            pnlvistaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 481, Short.MAX_VALUE)
        );

        jPanel1.add(pnlvista, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 70, 590, 485));

        BTNORD.setFont(new java.awt.Font("Poor Richard", 0, 16)); // NOI18N
        BTNORD.setText("Ordenamiento");
        BTNORD.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED, new java.awt.Color(255, 255, 0), new java.awt.Color(0, 0, 0), java.awt.Color.black, new java.awt.Color(255, 255, 0)));
        BTNORD.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTNORDActionPerformed(evt);
            }
        });
        jPanel1.add(BTNORD, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 40, 110, -1));

        BTNDATLIN.setFont(new java.awt.Font("Poor Richard", 0, 16)); // NOI18N
        BTNDATLIN.setText("Datos Lineales");
        BTNDATLIN.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED, new java.awt.Color(255, 255, 0), new java.awt.Color(0, 0, 0), java.awt.Color.black, new java.awt.Color(255, 255, 0)));
        BTNDATLIN.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTNDATLINActionPerformed(evt);
            }
        });
        jPanel1.add(BTNDATLIN, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 40, 110, -1));

        BTNARBBIN1.setFont(new java.awt.Font("Poor Richard", 0, 16)); // NOI18N
        BTNARBBIN1.setText("ArbolBinario");
        BTNARBBIN1.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED, new java.awt.Color(255, 255, 0), new java.awt.Color(0, 0, 0), java.awt.Color.black, new java.awt.Color(255, 255, 0)));
        BTNARBBIN1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTNARBBIN1ActionPerformed(evt);
            }
        });
        jPanel1.add(BTNARBBIN1, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 40, 110, -1));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 612, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 563, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BTNPROActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTNPROActionPerformed
    pnlProcedimientos PNLP = new pnlProcedimientos();
    javax.swing.JPanel pnlVista = this.pnlvista; 
    pnlVista.removeAll();
    pnlVista.setLayout(new java.awt.BorderLayout());
    pnlVista.add(PNLP, java.awt.BorderLayout.CENTER);
    pnlVista.revalidate();
    pnlVista.repaint();
    }//GEN-LAST:event_BTNPROActionPerformed

    private void BTNHASHActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTNHASHActionPerformed
    pnlHash PNLH = new pnlHash();
    javax.swing.JPanel pnlVista = this.pnlvista; 
    pnlVista.removeAll();
    pnlVista.setLayout(new java.awt.BorderLayout());
    pnlVista.add(PNLH, java.awt.BorderLayout.CENTER);
    pnlVista.revalidate();
    pnlVista.repaint();
    }//GEN-LAST:event_BTNHASHActionPerformed

    private void BTNINSActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTNINSActionPerformed
    pnlInstrucciones PNLI = new pnlInstrucciones();
    javax.swing.JPanel pnlVista = this.pnlvista; 
    pnlVista.removeAll();
    pnlVista.setLayout(new java.awt.BorderLayout());
    pnlVista.add(PNLI, java.awt.BorderLayout.CENTER);
    pnlVista.revalidate();
    pnlVista.repaint();
    }//GEN-LAST:event_BTNINSActionPerformed

    private void BTNCERRARActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTNCERRARActionPerformed
        Logging l = new Logging();
        l.setVisible(true);
        setVisible(false);
    }//GEN-LAST:event_BTNCERRARActionPerformed

    private void BTNGRAFOSActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTNGRAFOSActionPerformed
    pnlGrafo PNLG = new pnlGrafo();
    javax.swing.JPanel pnlVista = this.pnlvista; 
    pnlVista.removeAll();
    pnlVista.setLayout(new java.awt.BorderLayout());
    pnlVista.add(PNLG, java.awt.BorderLayout.CENTER);
    pnlVista.revalidate();
    pnlVista.repaint();
    }//GEN-LAST:event_BTNGRAFOSActionPerformed

    private void BTNBUSActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTNBUSActionPerformed
    pnlbusqueda PNLB = new pnlbusqueda();
    javax.swing.JPanel pnlVista = this.pnlvista; 
    pnlVista.removeAll();
    pnlVista.setLayout(new java.awt.BorderLayout());
    pnlVista.add(PNLB, java.awt.BorderLayout.CENTER);
    pnlVista.revalidate();
    pnlVista.repaint();
    }//GEN-LAST:event_BTNBUSActionPerformed

    private void BTNORDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTNORDActionPerformed
    pnlOrdenamiento PNLO = new pnlOrdenamiento();
    javax.swing.JPanel pnlVista = this.pnlvista; 
    pnlVista.removeAll();
    pnlVista.setLayout(new java.awt.BorderLayout());
    pnlVista.add(PNLO, java.awt.BorderLayout.CENTER);
    pnlVista.revalidate();
    pnlVista.repaint();
    }//GEN-LAST:event_BTNORDActionPerformed

    private void BTNDATLINActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTNDATLINActionPerformed
    pnlDatosLineales PNLD = new pnlDatosLineales();
    javax.swing.JPanel pnlVista = this.pnlvista; 
    pnlVista.removeAll();
    pnlVista.setLayout(new java.awt.BorderLayout());
    pnlVista.add(PNLD, java.awt.BorderLayout.CENTER);
    pnlVista.revalidate();
    pnlVista.repaint();
    }//GEN-LAST:event_BTNDATLINActionPerformed

    private void BTNARBBIN1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTNARBBIN1ActionPerformed
    pnlArbolBinario PNLB = new pnlArbolBinario();
    javax.swing.JPanel pnlVista = this.pnlvista; 
    pnlVista.removeAll();
    pnlVista.setLayout(new java.awt.BorderLayout());
    pnlVista.add(PNLB, java.awt.BorderLayout.CENTER);
    pnlVista.revalidate();
    pnlVista.repaint();
    }//GEN-LAST:event_BTNARBBIN1ActionPerformed

   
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
            java.util.logging.Logger.getLogger(frmInicio.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(frmInicio.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(frmInicio.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(frmInicio.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new frmInicio().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BTNARBBIN1;
    private javax.swing.JButton BTNBUS;
    private javax.swing.JButton BTNCERRAR;
    private javax.swing.JButton BTNDATLIN;
    private javax.swing.JButton BTNGRAFOS;
    private javax.swing.JButton BTNHASH;
    private javax.swing.JButton BTNINS;
    private javax.swing.JButton BTNORD;
    private javax.swing.JButton BTNPRO;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel pnlvista;
    // End of variables declaration//GEN-END:variables
}
