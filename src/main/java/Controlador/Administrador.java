package Controlador;
import java.sql.*;
import java.util.*;
import Modelo.*;
import util.SQLConexion;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

public class Administrador {
//PROCEDIMIENTOS
    //INSERTAR SOCIO
   public void AdicionSoc(Socio s){
      Connection cn=SQLConexion.getConexion();
      try{
        String sql="{call dbo.insertarsocio(?, ?, ?, ?, ?)}";
        CallableStatement st=cn.prepareCall(sql);
        st.setString(1, s.getIDSO());
        st.setString(2, s.getNOSO());
        st.setString(3, s.getAPESO());
        st.setInt(4, s.getTELSO());
        st.setString(5, s.getDISO());
        st.executeUpdate();
      }catch(Exception ex){
          ex.printStackTrace();
      }
    }  
   
   //ACTUALIZAR SOCIO
    public void ActualizarSoc(Socio s){
      Connection cn=SQLConexion.getConexion();
      try{
        String sql="{call dbo.actualizarsocio(?, ?, ?, ?, ?)}";
        CallableStatement st=cn.prepareCall(sql);
        st.setString(1, s.getIDSO());
        st.setString(2, s.getNOSO());
        st.setString(3, s.getAPESO());
        st.setInt(4, s.getTELSO());
        st.setString(5, s.getDISO());
        st.executeUpdate();
      }catch(Exception ex){
          ex.printStackTrace();
      }
    } 
    //INSERTAR PRESTAMO
    public void AdicionPres(Prestamo p){
      Connection cn=SQLConexion.getConexion();
      try{
        String sql="{call SP_PREST_PE(?, ?, ?, ?, ?, ?)}";
        CallableStatement st=cn.prepareCall(sql);
        st.setString(1, p.getIDPRE());
        st.setString(2, p.getFECPRE());
        st.setString(3, p.getFECDEV());
        st.setString(4, p.getIDSO());
        st.setString(5, p.getIDTR());
        st.setString(6, p.getIDP());
        st.executeUpdate();
      }catch(Exception ex){
          ex.printStackTrace();
      }
    }  
    
    
//FIN PROCEDIMIENTOS
     
//INSTRUCCIONES
    //INSERTAR UNA NUEVA CALIFICACION   
      public void InsertCali(Calificacion c){
      Connection cn=SQLConexion.getConexion();
      try{
        String sql="insert into calificacion (idcali, comentcali, estrellascali, fechacali, "
                + "idsoc, idpeli) values (?, ?, ?, ?, ?, ?)";
        CallableStatement st=cn.prepareCall(sql);
        st.setString(1, c.getIdcal());
        st.setString(2, c.getCocali());
        st.setInt(3, c.getEstcali());
        st.setString(4, c.getFecali());
        st.setString(5, c.getIdso());
        st.setString(6, c.getIdpeli());
        st.executeUpdate();
      }catch(Exception ex){
          ex.printStackTrace();
      }
    }  
      
     //INSERTAR UN NUEVO GENERO
     public void InsertNewGen(Genero g){
      Connection cn=SQLConexion.getConexion();
      try{
        String sql="insert into genero (idgen, nomgen) values (?, ?)";
        CallableStatement st=cn.prepareCall(sql);
        st.setString(1, g.getIDGE());
        st.setString(2, g.getNOMGE());
        st.executeUpdate();
      }catch(Exception ex){
          ex.printStackTrace();
      }
    }  
     
     //BUSCAR TRABAJADORES QUE TENGAN EN SU NOMBRE UNA S
      public List<Trabajador> lisTraWS(){
      Connection cn=SQLConexion.getConexion();
      List<Trabajador> lista=new ArrayList();
      try{
        String sql="select * from trabajador where nombretrab like 'S%'";
        PreparedStatement st=cn.prepareStatement(sql);
        ResultSet rs=st.executeQuery();
        while(rs.next()){
            Trabajador p=new Trabajador();
            p.setIdtr(rs.getString(1));
            p.setNomtra(rs.getString(2));
            p.setApetra(rs.getString(3));
            p.setTeltra(rs.getInt(4));
            p.setDitra(rs.getString(5));
            lista.add(p);
        }
      }catch(Exception ex){
          ex.printStackTrace();
      }
       return lista; 
    }  
//FIN DE INSTRUCCIONES
  
//LLAMADO A GRAFICAS
    //CANTIDAD DE PELICULAS POR GENERO
       public List<Genero> lisPeliGenCant(){
      Connection cn=SQLConexion.getConexion();
      List<Genero> lista=new ArrayList();
      try{
        String sql="{call dbo.cantpeli}";
        PreparedStatement st=cn.prepareStatement(sql);
        ResultSet rs=st.executeQuery();
        while(rs.next()){
            Genero g=new Genero();
            g.setNOMGE(rs.getString(1));
            g.setCANTP(rs.getInt(2));
            lista.add(g);
        }
      }catch(Exception ex){
          ex.printStackTrace();
      }
        
       return lista; 
    }  
  
    //LISTA DE PELICULAS QUE SE HAN PRESTADO
        public List<Prestamo> lisPeliPresCant(){
      Connection cn=SQLConexion.getConexion();
      List<Prestamo> lista=new ArrayList();
      try{
        String sql="{call SP_CANTPELAL}";
        PreparedStatement st=cn.prepareStatement(sql);
        ResultSet rs=st.executeQuery();
        while(rs.next()){
            Prestamo p=new Prestamo();
            p.setNOMPEL(rs.getString(1));
            p.setCANTPRE(rs.getInt(2));
            lista.add(p);
        }
      }catch(Exception ex){
          ex.printStackTrace();
      }
        
       return lista; 
    }  
      
    //CANTIDAD PRESTAMO POR SOCIO
       public List<Socio> lisPresSoc(){
      Connection cn=SQLConexion.getConexion();
      List<Socio> lista=new ArrayList();
      try{
        String sql="{call SP_CANTPRE_SOC}";
        PreparedStatement st=cn.prepareStatement(sql);
        ResultSet rs=st.executeQuery();
        while(rs.next()){
            Socio s=new Socio();
            s.setNOSO(rs.getString(1));
            s.setCANTPRES(rs.getInt(2));
            lista.add(s);
        }
      }catch(Exception ex){
          ex.printStackTrace();
      }
        
       return lista; 
    }
      
//FIN GRAFICAS
        
  
    //INICIAR SESION 
    public int Log(String us, String pass){
    Integer res = 0;
    Connection cn=SQLConexion.getConexion();
    try{
        String sql="SELECT*FROM USUARIO WHERE USU='"+us+"' AND PASU='"+pass+"'";
        PreparedStatement st=cn.prepareStatement(sql);
        ResultSet rs=st.executeQuery();
        if(rs.next()){
            res=1;
        }else{
            res=0;
        }
    } catch(Exception e){
        JOptionPane.showMessageDialog(null,"Error al Conectar","No se pudo"
                + " iniciar sesion", JOptionPane.ERROR_MESSAGE);
    }
        return res;
    }
        
//LISTAS GENERALES 
          
    //LISTAR TODOS LOS SOCIOS
     public List<Socio> lisSoc(){
      Connection cn=SQLConexion.getConexion();
      List<Socio> lista=new ArrayList();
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
            lista.add(c);
        }
      }catch(Exception ex){
          ex.printStackTrace();
      }
        
       return lista; 
    } 
    
    //LISTAR TODAS LAS PELICULAS
       public List<Pelicula> lisPel(){
      Connection cn=SQLConexion.getConexion();
      List<Pelicula> lista=new ArrayList();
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
            lista.add(p);
        }
      }catch(Exception ex){
          ex.printStackTrace();
      }
        
       return lista; 
    } 
      
    //LISTAR TODOS LOS GENEROS
      public List<Genero> lisGen(){
      Connection cn=SQLConexion.getConexion();
      List<Genero> lista=new ArrayList();
      try{
        String sql="SELECT IDGEN, NOMGEN from GENERO";
        //se pone prepare statement porque es una simple consulta y prepare call cuando llama procedimientos
        PreparedStatement st=cn.prepareStatement(sql);
        ResultSet rs=st.executeQuery();
        while(rs.next()){
            Genero g=new Genero();
            g.setIDGE(rs.getString(1));
            g.setNOMGE(rs.getString(2));
            lista.add(g);
        }
      }catch(Exception ex){
          ex.printStackTrace();
      }
        
       return lista; 
    }  
     
     //LISTAR TODOS LAS CALIFICACIONES
     public List<Calificacion> lisCal(){
      Connection cn=SQLConexion.getConexion();
      List<Calificacion> lista=new ArrayList();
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
            lista.add(c);
        }
      }catch(Exception ex){
          ex.printStackTrace();
      }
       return lista; 
    }  
      
     //LISTAR TRABAJADORES
        public List<Trabajador> lisTra(){
      Connection cn=SQLConexion.getConexion();
      List<Trabajador> lista=new ArrayList();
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
            lista.add(c);
        }
      }catch(Exception ex){
          ex.printStackTrace();
      }
       return lista; 
    }  
     
     //LISTAR PRESTAMOS
       public List<Prestamo> lisPre(){
      Connection cn=SQLConexion.getConexion();
      List<Prestamo> lista=new ArrayList();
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
            lista.add(c);
        }
      }catch(Exception ex){
          ex.printStackTrace();
      }
       return lista; 
    }   
       
      //LISTAR ACTORES
       public List<Actor> lisAct(){
      Connection cn=SQLConexion.getConexion();
      List<Actor> lista=new ArrayList();
      try{
        String sql="SELECT IDACT, NOMACT, APEACT, IDPELI from ACTOR";
        PreparedStatement st=cn.prepareStatement(sql);
        ResultSet rs=st.executeQuery();
        while(rs.next()){
            Actor c =new Actor();
            c.setIDACT(rs.getString(1));
            c.setNOMACT(rs.getString(2));
            c.setAPEACT(rs.getString(3));
            c.setIDPELI(rs.getString(4));
            lista.add(c);
        }
      }catch(Exception ex){
          ex.printStackTrace();
      }
       return lista; 
    }   
  
       //LISTAR DIRECTORES
       public List<Director> lisDic(){
      Connection cn=SQLConexion.getConexion();
      List<Director> lista=new ArrayList();
      try{
        String sql="SELECT IDDIRE, NOMDIRE, APEDIRE, IDPRODU from DIRECTOR";
        PreparedStatement st=cn.prepareStatement(sql);
        ResultSet rs=st.executeQuery();
        while(rs.next()){
            Director c =new Director();
            c.setIDDIRE(rs.getString(1));
            c.setNOMDIRE(rs.getString(2));
            c.setAPEDIRE(rs.getString(3));
            c.setIDPRODU(rs.getString(4));
            lista.add(c);
        }
      }catch(Exception ex){
          ex.printStackTrace();
      }
       return lista; 
    }   
       
       //LISTAR PRODUCTORAS
       public List<Productora> lisProdu(){
      Connection cn=SQLConexion.getConexion();
      List<Productora> lista=new ArrayList();
      try{
        String sql="SELECT IDPRODU, NOMPRODU, CORREOPRODU, TELFPRODU from PRODUCTORA";
        PreparedStatement st=cn.prepareStatement(sql);
        ResultSet rs=st.executeQuery();
        while(rs.next()){
            Productora c =new Productora();
            c.setIDPRODU(rs.getString(1));
            c.setNOMPRODU(rs.getString(2));
            c.setCORPRODU(rs.getString(3));
            c.setTELFPRODU(rs.getInt(4));
            lista.add(c);
        }
      }catch(Exception ex){
          ex.printStackTrace();
      }
       return lista; 
    }    
       
       //LISTAR UBICACION PELICULA
       public List<UbiPeli> lisUbPe(){
      Connection cn=SQLConexion.getConexion();
      List<UbiPeli> lista=new ArrayList();
      try{
        String sql="SELECT IDUBI, SECCIONUBI, NCOLUMUBI, NFILAUBI, IDPELI from UBICACIONPELI";
        PreparedStatement st=cn.prepareStatement(sql);
        ResultSet rs=st.executeQuery();
        while(rs.next()){
            UbiPeli c =new UbiPeli();
            c.setIDUBI(rs.getString(1));
            c.setSECUBI(rs.getString(2));
            c.setNCOLUBI(rs.getInt(3));
            c.setNFILUBI(rs.getInt(4));
            c.setIDPELI(rs.getString(5));
            lista.add(c);
        }
      }catch(Exception ex){
          ex.printStackTrace();
      }
       return lista; 
    } 
}
