package Vista;

import java.awt.Color;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import Modelo.*;

public class pnlGrafo extends javax.swing.JPanel {
  Grafo grafo = new Grafo();
    NodoGrafo nodoInicio = null;
    NodoGrafo nodoFin = null;
   
    public pnlGrafo() {
        initComponents();
    }

   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        btneliminar = new javax.swing.JButton();
        btncorta = new javax.swing.JButton();
        btnlarga = new javax.swing.JButton();

        setPreferredSize(new java.awt.Dimension(590, 485));

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setPreferredSize(new java.awt.Dimension(590, 485));

        jPanel1.setBackground(new java.awt.Color(0, 102, 102));
        jPanel1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jPanel1.setPreferredSize(new java.awt.Dimension(589, 485));
        jPanel1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jPanel1MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 424, Short.MAX_VALUE)
        );

        btneliminar.setBackground(new java.awt.Color(102, 0, 0));
        btneliminar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btneliminar.setForeground(new java.awt.Color(255, 255, 255));
        btneliminar.setText("Eliminar");
        btneliminar.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btneliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btneliminarActionPerformed(evt);
            }
        });

        btncorta.setBackground(new java.awt.Color(102, 0, 0));
        btncorta.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btncorta.setForeground(new java.awt.Color(255, 255, 255));
        btncorta.setText("Ruta Corta");
        btncorta.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btncorta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btncortaActionPerformed(evt);
            }
        });

        btnlarga.setBackground(new java.awt.Color(102, 0, 0));
        btnlarga.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnlarga.setForeground(new java.awt.Color(255, 255, 255));
        btnlarga.setText("Ruta Larga");
        btnlarga.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnlarga.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnlargaActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addComponent(btneliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 94, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btncorta, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnlarga)
                .addGap(262, 279, Short.MAX_VALUE))
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 599, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 426, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btneliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(btnlarga, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btncorta, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(15, 15, 15))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, 611, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents
 public void dibujarGrafo(){
        jPanel1.paint(jPanel1.getGraphics());
        dibujarArista();
        dibujarNodos();
    }
    public void dibujarNodos(){
        ArrayList<NodoGrafo> listaNodo = grafo.getListaNodos();
        for(NodoGrafo nodo:listaNodo){            
            nodo.getCirculo().dibujarCirculo(jPanel1.getGraphics());
        }
    }
    public void dibujarArista(){
        ArrayList<NodoGrafo> listaNodo = grafo.getListaNodos();
        for(NodoGrafo nodo:listaNodo){            
            ArrayList<Enlace> listaEnlace = nodo.getListaNodoAdyacente();
            if(listaEnlace != null){
                for(Enlace enlace:listaEnlace){
                    enlace.getArista().getLineaQuebrada().dibujarLineaQuebrada(jPanel1.getGraphics());
                }
            }            
        }
    }
    private int ingresarPeso(){
        String peso = JOptionPane.showInputDialog("Digite la distancia entre puntos");
        int intPeso = 0;
        try{
            intPeso = Integer.parseInt(peso);            
        }catch(Exception ex){
            intPeso = ingresarPeso();
        }
        return intPeso;
    }
public void repintarELiminar(){
    jPanel1.paint(jPanel1.getGraphics());
}
    private void jPanel1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel1MouseClicked
        int x = evt.getX();
        int y = evt.getY();

        if (evt.isMetaDown()) { // Si se hace clic derecho
            if (grafo.buscarNodo(x, y) != null) { // Si se hace clic sobre un nodo
                if (nodoInicio == null) {
                    grafo.reiniciarGrafoParaDisjktra();
                    grafo.reiniciarColores();
                    nodoInicio = grafo.buscarNodo(x, y); // nodoInicio lo pongo a apuntar al nodo donde hice clic
                    nodoInicio.getCirculo().setColor(Color.BLUE); // Lo hago cambiar de color
                } else { // si nodoInicio ya estaba apuntando a un nodo, lo preparo para seleccionar nodoFin
                    nodoFin = grafo.buscarNodo(x, y);
                    nodoFin.getCirculo().setColor(Color.BLUE); // Lo hago cambiar de color también
                }
            }
        } else { // Si se hace clic izquierdo
            if (grafo.buscarNodo(x, y) != null) { // Si se hace clic sobre un nodo
                if (nodoInicio == null) {
                    nodoInicio = grafo.buscarNodo(x, y); // nodoInicio lo pongo a apuntar al nodo donde hice clic
                    nodoInicio.getCirculo().setColor(Color.RED); // Lo hago cambiar de color
                } else { // si nodoInicio ya estaba apuntando a un nodo, lo preparo para crear arista
                    nodoFin = grafo.buscarNodo(x, y);
                    crearArista();
                    nodoInicio.getCirculo().setColor(Color.CYAN); // lo regreso a su color original
                    nodoInicio = null; // null para poder crear más aristas
                    nodoFin = null; // null para poder crear más aristas
                }
            } else { // Si no he hecho clic sobre un nodo
                crearNodo(x, y); // creo un nodo a partir de unas coordenadas
            }
        }
        dibujarGrafo();
    }//GEN-LAST:event_jPanel1MouseClicked

    private void btneliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btneliminarActionPerformed
      repintarELiminar();
      JOptionPane.showMessageDialog(null, "Grafo Eliminado");
   
    }//GEN-LAST:event_btneliminarActionPerformed

    private void btncortaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btncortaActionPerformed
        if (nodoInicio != null && nodoFin != null) {
            Disjktra disjktra = new Disjktra(grafo);
            disjktra.ejecutar(nodoInicio);
            disjktra.marcarRutaCorta(nodoFin, Color.GREEN);
            nodoInicio = null; // reseteo nodoInicio después de encontrar la ruta más corta
            nodoFin = null; // reseteo nodoFin después de encontrar la ruta más corta
            dibujarGrafo();
        } else {
            JOptionPane.showMessageDialog(null, "Seleccione dos nodos con clic derecho para encontrar la ruta más corta");
        }
    }//GEN-LAST:event_btncortaActionPerformed

    private void btnlargaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnlargaActionPerformed
        if (nodoInicio != null && nodoFin != null) {
            RLargo rlarga = new RLargo(grafo);
            rlarga.ejecutar(nodoInicio);
            rlarga.marcarRutaLarga(nodoFin, Color.RED);
            nodoInicio = null; // reseteo nodoInicio después de encontrar la ruta más larga
            nodoFin = null; // reseteo nodoFin después de encontrar la ruta más larga
            dibujarGrafo();
        } else {
            JOptionPane.showMessageDialog(null, "Seleccione dos nodos con clic derecho para encontrar la ruta más larga");
        }
    }//GEN-LAST:event_btnlargaActionPerformed

    private void crearArista(){
        int intPeso = ingresarPeso();
        Arista arista = new Arista();
        arista.setPeso(intPeso);
        Coordenadas c = new Coordenadas(100000,100000);
        c.addCoordenada(nodoInicio.getCirculo().getX() + (nodoInicio.getCirculo().getDiametro()/2),nodoInicio.getCirculo().getY() + (nodoInicio.getCirculo().getDiametro()/2));
        c.addCoordenada(nodoFin.getCirculo().getX() + (nodoInicio.getCirculo().getDiametro()/2),nodoFin.getCirculo().getY() + (nodoInicio.getCirculo().getDiametro()/2));
        LineaQuebrada lq = new LineaQuebrada(c);
        arista.setLineaQuebrada(lq);               
        grafo.crearEnlacesNoDirigido(nodoInicio, nodoFin,arista);       
       
    }
    
    private void crearNodo(int x, int y){
    Coordenadas c = new Coordenadas(100000,100000, x, y);
    String dato = null;
    String titulo = JOptionPane.showInputDialog("Digite un número del 1 al 15:\n"
        + "1 --> El Hobbit\n" + "2 --> Interestelar\n" + "3 --> Harry Potter\n"
        + "4 --> Rapidos y Furiosos\n" + "5 --> El Rey Leon\n" + "6 --> El Mago de Oz\n"
        + "7 --> Avatar\n" + "8 --> Mi Pobre Angelito\n" + "9 --> ¿Y donde estan las Rubias?\n"
        + "10 --> El Padrino\n" + "11 --> Toy Story\n" + "12 --> Kung Fu Panda\n"
        + "13 --> Jurassic Park\n" + "14 --> Liga de la Justicia\n" + "15 --> Puente hasta Terabithia");
try {
    int num = Integer.parseInt(titulo);
    switch (num) {
        case 1: dato = "El Hobbit";  break;
        case 2: dato = "Interestelar"; break;
        case 3:  dato = "Harry Potter";  break;
        case 4: dato = "Rapidos y Furiosos"; break;
        case 5: dato = "El Rey Leon"; break;
        case 6: dato = "El Mago de Oz"; break;
        case 7: dato = "Avatar"; break;
        case 8: dato = "Mi Pobre Angelito"; break;
        case 9: dato = "¿Y donde estan las Rubias?";break;
        case 10: dato = "El Padrino";break;
        case 11: dato = "Toy Story";break;
        case 12: dato = "Kung Fu Panda";break;
        case 13: dato = "Jurassic Park"; break;
        case 14: dato = "Liga de la Justicia";break;
        case 15: dato = "Puente hasta Terabithia";  break;
        default:
            JOptionPane.showMessageDialog(null, "Número fuera del rango válido (1-15)");
            return; 
    }
} catch (NumberFormatException e) {
    JOptionPane.showMessageDialog(null, "Debe ingresar un número válido del 1 al 15.");
}
            if(dato != null){
                dato = dato.toUpperCase();//por que lo quiero todo en mayusculas
                NodoGrafo nodo = new NodoGrafo(dato,c);
                nodo.getCirculo().setDiametro(12);
                nodo.getCirculo().setEtiqueta(nodo.getDato()+"");
                if(grafo.adjuntarNodo(nodo)){
                    nodo.getCirculo().dibujarCirculo(jPanel1.getGraphics());
                }else{
                }
                nodoInicio = null;
                nodoFin = null; 
            }
    }
    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btncorta;
    private javax.swing.JButton btneliminar;
    private javax.swing.JButton btnlarga;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    // End of variables declaration//GEN-END:variables
}
