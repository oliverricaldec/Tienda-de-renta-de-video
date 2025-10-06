package Controlador;
import java.sql.*;
import java.util.*;
import Modelo.*;
import util.SQLConexion;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

public class Adm {
    //METODOS DE ORDENAMIENTO     
       
        //METODO DE ORDENAMIENTO DE LA BURBUJA MEJORADA NOMBRE
         public List<Socio> OBurbuja(){
         List<Socio> Oburbuja=new ArrayList();
         Connection cn=SQLConexion.getConexion();
         int i,j;
         Socio soc;
         try{
         String sql="SELECT IDSOC, NOMSOC, APESOC, TELFSOC, DIRECSOC from SOCIO";
         PreparedStatement st=cn.prepareStatement(sql);
         ResultSet rs=st.executeQuery();
         while(rs.next()){
            Socio c=new Socio();
            c.setIDSO(rs.getString(1));
            c.setNOSO(rs.getString(2));
            c.setAPESO(rs.getString(3));
            c.setTELSO(rs.getInt(4));
            c.setDISO(rs.getString(5));
            Oburbuja.add(c);
        }
        for(i=0;i<Oburbuja.size()-1;i++){
            for(j=i+1;j<Oburbuja.size();j++){
                if(Oburbuja.get(i).getNOSO().compareToIgnoreCase(Oburbuja.get(j).getNOSO())>0){
                    soc=Oburbuja.get(i);
                    Oburbuja.set(i, Oburbuja.get(j));
                    Oburbuja.set(j, soc);
                }
            }
         }
         }catch(Exception ex){
          ex.printStackTrace();
        }
        return Oburbuja;
       }  
     
        //METODO DE ORDENAMIENTO DE LA BURBUJA MEJORADA APELLIDO
         public List<Socio> OBurbuja2(){
         List<Socio> Oburbuja2=new ArrayList();
         Connection cn=SQLConexion.getConexion();
         int i,j;
         Socio soc;
         try{
         String sql="SELECT IDSOC, NOMSOC, APESOC, TELFSOC, DIRECSOC from SOCIO";
         PreparedStatement st=cn.prepareStatement(sql);
         ResultSet rs=st.executeQuery();
         while(rs.next()){
            Socio c=new Socio();
            c.setIDSO(rs.getString(1));
            c.setNOSO(rs.getString(2));
            c.setAPESO(rs.getString(3));
            c.setTELSO(rs.getInt(4));
            c.setDISO(rs.getString(5));
            Oburbuja2.add(c);
        }
         for(i=0;i<Oburbuja2.size()-1;i++){
            for(j=i+1;j<Oburbuja2.size();j++){
                if(Oburbuja2.get(i).getAPESO().compareToIgnoreCase(Oburbuja2.get(j).getAPESO())>0){
                    soc=Oburbuja2.get(i);
                    Oburbuja2.set(i, Oburbuja2.get(j));
                    Oburbuja2.set(j, soc);
                }
            }
        }
         }catch(Exception ex){
          ex.printStackTrace();
        }
        return Oburbuja2;
        }  
     
     
        //METODO DE ORDENAMIENTO POR QUICK SORT
           //METODO QUICK SORT 
         private void quickSort(ArrayList<Trabajador> lista, int primero, int ultimo) {
         int i, j, tem, pivot;
         i = primero;
         j = ultimo;
         pivot = lista.get((primero + ultimo) / 2).getTeltra();
         do {
        while (lista.get(i).getTeltra() < pivot) {
            i++;
        }
        while (lista.get(j).getTeltra() > pivot) {
            j--;
        }
        if (i <= j) {
            tem = lista.get(i).getTeltra();
            lista.get(i).setTeltra(lista.get(j).getTeltra());
            lista.get(j).setTeltra(tem);
            i++;
            j--;
        }
        } while (i <= j);

        if (primero < j) {
            quickSort(lista, primero, j);
        }
        if (i < ultimo) {
            quickSort(lista, i, ultimo);
        }
    }
        //METODO DE ORDENAMIENTO POR QUICK SORT Tel
         public ArrayList<Trabajador> OQuickTel(){
         ArrayList<Trabajador> OQuicktel=new ArrayList();
         Connection cn=SQLConexion.getConexion();
         Trabajador tra;
         try{
         String sql="SELECT IDTRAB, NOMBRETRAB, APETRAB, TELFTRAB, DIRECCTRAB from TRABAJADOR";
         PreparedStatement st=cn.prepareStatement(sql);
         ResultSet rs=st.executeQuery();
         while(rs.next()){
            Trabajador c =new Trabajador();
            c.setIdtr(rs.getString(1));
            c.setNomtra(rs.getString(2));
            c.setApetra(rs.getString(3));
            c.setTeltra(rs.getInt(4));
            c.setDitra(rs.getString(5));
            OQuicktel.add(c);
        }
        //Se usa metodo afuera porque se cambian los datos al último
        quickSort(OQuicktel, 0, OQuicktel.size() - 1);
        
         }catch(Exception ex){
          ex.printStackTrace();
        }
          return OQuicktel;
        }  
       
        //METODO DE ORDENAMIENTO DE SHELL PARA PRECIO
        public List<Pelicula> OShellPre(){
        Connection cn=SQLConexion.getConexion();
        List<Pelicula> listapre=new ArrayList();
        try{
        String sql="SELECT IDPELI, NOMPELI, PRECPELI, ANIOPELI, IDGEN, IDPRODU from PELICULA";
        //se pone prepare statement porque es una simple consulta y prepare call cuando llama procedimientos
        PreparedStatement st=cn.prepareStatement(sql);
        ResultSet rs=st.executeQuery();
        while(rs.next()){
            Pelicula p=new Pelicula();
            p.setIDPE(rs.getString(1));
            p.setNOPE(rs.getString(2));
            p.setPRECPE(rs.getInt(3));
            p.setANPE(rs.getInt(4));
            p.setGen(rs.getString(5));
            p.setIDPRO(rs.getString(6));
            listapre.add(p);
        }
        int salto = listapre.size() / 2;
        while (salto > 0) {
        for (int i = salto; i < listapre.size(); i++) {
            Pelicula temp = listapre.get(i);
        int j = i - salto;
        while (j >= 0) {
            int k = j + salto;
            if (listapre.get(j).getPRECPE() >= listapre.get(k).getPRECPE()) {
                Pelicula tem = listapre.get(j);
                listapre.set(j, listapre.get(k));
                listapre.set(k, tem);
                j -= salto;
            } else {
                j = -1;
            } } }
            salto /= 2;
        }
        }catch(Exception ex){
          ex.printStackTrace();
        }
        
        return listapre; 
              } 
       
        //METODO DE ORDENAMIENTO DE SELECCION PARA ESTRELLAS
           public List<Calificacion> OSelCal(){
           Connection cn=SQLConexion.getConexion();
           List<Calificacion> listacal=new ArrayList();
           try{
          String sql="SELECT IDCALI, COMENTCALI, ESTRELLASCALI, FECHACALI, IDSOC, IDPELI from CALIFICACION";
          PreparedStatement st=cn.prepareStatement(sql);
          ResultSet rs=st.executeQuery();
          while(rs.next()){
            Calificacion c=new Calificacion();
            c.setIdcal(rs.getString(1));
            c.setCocali(rs.getString(2));
            c.setEstcali(rs.getInt(3));
            c.setFecali(rs.getString(4));
            c.setIdso(rs.getString(5));
            c.setIdpeli(rs.getString(6));
            listacal.add(c);
        }
         int min, k;
        Calificacion cal;
        for (int i = 0; i < listacal.size() - 1; i++) {
        min = i;
        cal = listacal.get(i);
        for (int j = i + 1; j < listacal.size(); j++) {
            //ORDENA DE MENOR A MAYOR
            if (listacal.get(j).getEstcali() < cal.getEstcali()) {
                min = j;
                cal = listacal.get(j);
            }
        }
        //INTERCAMBIO
        listacal.set(min, listacal.get(i));
        listacal.set(i, cal);
        }
        }catch(Exception ex){
            ex.printStackTrace();
        }
         return listacal; 
      }  
       
        //METODO DE ORDENAMIENTO DE INSERCION PARA AÑO
        public List<Pelicula> OInsAn(){
        Connection cn=SQLConexion.getConexion();
        List<Pelicula> listain=new ArrayList();
        try{
         String sql="SELECT IDPELI, NOMPELI, PRECPELI, ANIOPELI, IDGEN, IDPRODU from PELICULA";
        //se pone prepare statement porque es una simple consulta y prepare call cuando llama procedimientos
        PreparedStatement st=cn.prepareStatement(sql);
        ResultSet rs=st.executeQuery();
        while(rs.next()){
            Pelicula p=new Pelicula();
            p.setIDPE(rs.getString(1));
            p.setNOPE(rs.getString(2));
            p.setPRECPE(rs.getInt(3));
            p.setANPE(rs.getInt(4));
            p.setGen(rs.getString(5));
            p.setIDPRO(rs.getString(6));
            listain.add(p);
        }
        Pelicula temp;
        for (int i = 1; i < listain.size(); i++) {
        temp = listain.get(i);
        int k = i - 1;
        while (k >= 0 && temp.getANPE() < listain.get(k).getANPE()) {
            listain.set(k + 1, listain.get(k));
            k--;
        }
        listain.set(k + 1, temp);
        }
          }catch(Exception ex){
              ex.printStackTrace();
          }

           return listain; 
        } 

  //METODOS DE BUSQUEDA 
        //METODO DE BUSQUEDA SECUENCIAL TRABAJADOR
        public List<Trabajador> Bsectra(String cod) {
        Connection cn = SQLConexion.getConexion();
        List<Trabajador> listast = new ArrayList<>();
        Trabajador c = new Trabajador();
        try {
        String sql = "SELECT IDTRAB, NOMBRETRAB, APETRAB, TELFTRAB, DIRECCTRAB from TRABAJADOR";
        PreparedStatement st = cn.prepareStatement(sql);
        ResultSet rs = st.executeQuery();
        while (rs.next()) {
            c.setIdtr(rs.getString(1));
            c.setNomtra(rs.getString(2));
            c.setApetra(rs.getString(3));
            c.setTeltra(rs.getInt(4));
            c.setDitra(rs.getString(5));
            listast.add(c);
            //Se agrega uno nuevo por la misma razon del arrayList para no jugar con los datos
            //originales y que estos puedan ser comparados, guardando los resultados en uno nuevo
            c = new Trabajador();
        }
        Trabajador refC = null;
        boolean estado = false;
        int i = 0;
        while (i < listast.size() && estado==false) {
            if (listast.get(i).getIdtr().equals(cod)) {
                refC = listast.get(i);
                estado = true;
            } else {
                i++;
            }
        }
        //DEPENDIENDO DEL ESTADO ME DA LA LISTA CON UN SOLO RESULTADO O TODA LA LISTA Y UN MENSAJE
        if (estado) {
            List<Trabajador> resultados = new ArrayList<>();
            resultados.add(refC);
            return resultados;
        } else {
            JOptionPane.showMessageDialog(null, "Trabajador no existe");
            return listast;
        }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return listast;
    }

        //METODO DE BUSQUEDA SECUENCIAL CALIFICACION
        public List<Calificacion> Bseccal(String cod){
        Connection cn=SQLConexion.getConexion();
        List<Calificacion> listaca=new ArrayList();
        Calificacion c=new Calificacion();
        try{
         String sql="SELECT IDCALI, COMENTCALI, ESTRELLASCALI, FECHACALI, IDSOC, IDPELI from CALIFICACION";
         PreparedStatement st=cn.prepareStatement(sql);
         ResultSet rs=st.executeQuery();
         while(rs.next()){
            c.setIdcal(rs.getString(1));
            c.setCocali(rs.getString(2));
            c.setEstcali(rs.getInt(3));
            c.setFecali(rs.getString(4));
            c.setIdso(rs.getString(5));
            c.setIdpeli(rs.getString(6));
            listaca.add(c);
            c= new Calificacion();
        }
        Calificacion refC = null;
        boolean estado = false;
        int i = 0;
        while (i < listaca.size() && estado==false) {
            if (listaca.get(i).getIdcal().equals(cod)) {
                refC = listaca.get(i);
                estado = true;
            } else {
                i++;
            }
        }
        if (estado) {
            List<Calificacion> resultados = new ArrayList<>();
            resultados.add(refC);
            return resultados;
        } else {
            JOptionPane.showMessageDialog(null, "Calificacion no existe");
            return listaca;
        }        
        }catch(Exception ex){
            ex.printStackTrace();
        }
         return listaca; 
      }  
       
        //METODO DE BUSQUEDA BINARIA PRESTAMO
        public List<Prestamo> Bbinpres(String cod){
        Connection cn=SQLConexion.getConexion();
        List<Prestamo> listapr=new ArrayList();
        try{
        String sql="SELECT IDPREST, FECHAPREST, FECHADEVO, IDSOC, IDTRAB, IDPELI from PRESTAMO";
        PreparedStatement st=cn.prepareStatement(sql);
        ResultSet rs=st.executeQuery();
        while(rs.next()){
            Prestamo c =new Prestamo();
            c.setIDPRE(rs.getString(1));
            c.setFECPRE(rs.getString(2));
            c.setFECDEV(rs.getString(3));
            c.setIDSO(rs.getString(4));
            c.setIDTR(rs.getString(5));
            c.setIDP(rs.getString(6));
            listapr.add(c);
        }
        Prestamo pre;
        int izq = 0;
        int der = listapr.size() - 1;
        boolean estado = false;
        while (izq <= der && estado==false) {
            int cen = (izq + der) / 2;
            pre = listapr.get(cen);
              if (cod.compareTo(pre.getIDPRE()) == 0) {
                List<Prestamo> resultados = new ArrayList<>();
                resultados.add(pre);
                estado=true;
                return resultados;
            } else if (cod.compareTo(pre.getIDPRE()) < 0) {
                der = cen - 1;
            } else {
                izq = cen + 1;
            }
        }
        if(estado==false) {
            JOptionPane.showMessageDialog(null, "Prestamo no existe");
            return listapr;
        }
        }catch(Exception ex){
            ex.printStackTrace();
        }
         return listapr; 
      }   
       
        //METODO DE BUSQUEDA BINARIA SOCIO
        public List<Socio> Bbinsoc(String cod){
        Connection cn=SQLConexion.getConexion();
        List<Socio> listaso=new ArrayList();
        Socio soc;
        try{
        String sql="SELECT IDSOC, NOMSOC, APESOC, TELFSOC, DIRECSOC from SOCIO";
        //se pone prepare statement porque es una simple consulta y prepare call cuando llama procedimientos
        PreparedStatement st=cn.prepareStatement(sql);
        ResultSet rs=st.executeQuery();
        while(rs.next()){
            Socio c=new Socio();
            c.setIDSO(rs.getString(1));
            c.setNOSO(rs.getString(2));
            c.setAPESO(rs.getString(3));
            c.setTELSO(rs.getInt(4));
            c.setDISO(rs.getString(5));
            listaso.add(c);
        }
        int izq = 0;
        int der = listaso.size() - 1;
        boolean estado = false;
        while (izq <= der && estado==false) {
            int cen = (izq + der) / 2;
            soc = listaso.get(cen);
              if (cod.compareTo(soc.getIDSO()) == 0) {
                List<Socio> resultados = new ArrayList<>();
                resultados.add(soc);
                estado=true;
                return resultados;
            } else if (cod.compareTo(soc.getIDSO()) < 0) {
                der = cen - 1;
            } else {
                izq = cen + 1;
            }
        }
        if(estado==false) {
            JOptionPane.showMessageDialog(null, "Socio no existe");
            return listaso;
        }
        }catch(Exception ex){
            ex.printStackTrace();
        }
         return listaso; 
      } 
        
//LISTAS ENLAZADAS
        //BUSQUEDA EN LISTA
        
        //MOSTRAR/RECORRIDO EN LISTA
        
        //INSERCION INICIO
        
        //INSERCION MEDIO
        
        //INSERCION FINAL
        
        //ELIMINAR INICIO
        
        //ELIMINAR MEDIO
        
        //ELIMINAR FINAL
        
        
//COLAS
        //INSERTAR
        
        //ELIMINAR
        
        //COLAS CON LISTAS
        

//PILAS
        //INSERTAR
        
        //ELIMINAR
        
        //PILAS CON LISTAS
}
