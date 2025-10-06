package util;
import java.sql.*;
public class SQLConexion
 { 
public static Connection getConexion(){ 
Connection con = null;
 try { Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver"); 
String url ="jdbc:sqlserver://DESKTOP-KARLITO\\SQLEXPRESS:1433;database=TIENDAVIDEO"; 
String usr = "sa"; 
String psw = "Badatitos"; 
con = DriverManager.getConnection(url,usr,psw); 
System.out.println("Coneccion correcta"); 
 }
catch (ClassNotFoundException ex) { System.out.println("No hay Driver!!"); } 
catch (SQLException ex) 
{ System.out.println("Error con la BD"); }
 return con; }
 } 