package com.dao.conexion;

import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.HashMap;

public class ConexionDao {
    
    private final static String user="root";
    private final static String password="";
    private final static String driver="jdbc:mysql://localhost:3306/";
    private final static String nombre_db="veterinaria";
    
    public ConexionDao(){
        super();
    }
    
    public Connection conexionDb(){
        Connection conn = null;
        System.out.println("url: "+driver+nombre_db);
        try {
            conn = DriverManager.getConnection(driver+nombre_db+"?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true", user, password);
            System.out.println("Connected to the mySQL server successfully.");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return conn;
    }
    
    public ResultSet ejecutarConsultaSql(String sql) throws SQLException {
    	Connection conn=null;
    	Statement stmt;
    	ResultSet rs=null;
        try {
                conn=conexionDb();
                conn.setAutoCommit(false);
                stmt = conn.createStatement();
                conn.commit();
                rs = stmt.executeQuery(sql);
        } catch (SQLException e) {
                conn.rollback();
                throw new SQLException("Error conexion: "+e.getMessage());
        }finally {
            if(conn!=null){
                conn.setAutoCommit(true);
            } 
        }
        return rs;
    }
    
    public ResultSet ejecutarConsultaSqlConParametros(String sql,HashMap<Integer,Object> param) throws SQLException {
    	Connection conn=null;
    	PreparedStatement  pstmt;
    	ResultSet rs=null;
        try {
            conn=conexionDb();
            conn.setAutoCommit(false);
            pstmt = conn.prepareStatement(sql);
            for (Integer index : param.keySet()) {
                    Object obj=param.get(index);
                    if(obj instanceof Integer)
                            pstmt.setInt(index+1, (Integer)obj);
                    if(obj instanceof String)
                            pstmt.setString(index+1, (String)obj);
                    if(obj instanceof Float)
                            pstmt.setFloat(index+1, (Float)obj);
                    if(obj instanceof Double)
                            pstmt.setDouble(index+1, (Double)obj);
                    if(obj instanceof Boolean)
                            pstmt.setBoolean(index+1, (Boolean)obj);
                    if(obj instanceof Long)
                            pstmt.setLong(index+1, (Long)obj);
                    if(obj instanceof Date)
                         pstmt.setDate(index+1, (java.sql.Date)obj);
            }
            conn.commit();
            rs = pstmt.executeQuery();
        } catch (SQLException e) {
                conn.rollback();
                System.out.println(e.getMessage());
                throw new SQLException("Error conexion");
        }finally {
            if(conn!=null){
                conn.setAutoCommit(true);
            }
        }
        return rs;
    }
    
    public void ejecutarSqlConParametros(String sql,HashMap<Integer,Object> param) throws SQLException {
    	Connection conn=null;
    	PreparedStatement  pstmt;
        try {
            conn=conexionDb();
            conn.setAutoCommit(false);
            pstmt = conn.prepareStatement(sql);
            
            for (Integer index : param.keySet()) {
                    Object obj=param.get(index);
                    if(obj instanceof Integer)
                            pstmt.setInt(index+1, (Integer)obj);
                    if(obj instanceof String)
                            pstmt.setString(index+1, (String)obj);
                    if(obj instanceof Float)
                            pstmt.setFloat(index+1, (Float)obj);
                    if(obj instanceof Double)
                            pstmt.setDouble(index+1, (Double)obj);
                    if(obj instanceof Boolean)
                            pstmt.setBoolean(index+1, (Boolean)obj);
                    if(obj instanceof Long)
                            pstmt.setLong(index+1, (Long)obj);
                    if(obj instanceof Date)
                         pstmt.setDate(index+1, (java.sql.Date)obj);
            }
            conn.commit();
           int i= pstmt.executeUpdate();
        } catch (SQLException e) {
                conn.rollback();
                System.out.println(e.getSQLState());
                System.out.println(e.getMessage());
                throw new SQLException("Error conexion");
        }finally {
            if(conn!=null){
                conn.setAutoCommit(true);
                conn.close();
            }
        }
    }
    public Integer ejecutarSqlconRetornoDeId(String sql,HashMap<Integer,Object> param) throws SQLException {
    	Connection conn=null;
    	PreparedStatement  pstmt;
        Integer id=-1;
        try {
            conn=conexionDb();
            conn.setAutoCommit(false);
            pstmt = conn.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS);
            
            for (Integer index : param.keySet()) {
                    Object obj=param.get(index);
                    if(obj instanceof Integer)
                            pstmt.setInt(index+1, (Integer)obj);
                    if(obj instanceof String)
                            pstmt.setString(index+1, (String)obj);
                    if(obj instanceof Float)
                            pstmt.setFloat(index+1, (Float)obj);
                    if(obj instanceof Double)
                            pstmt.setDouble(index+1, (Double)obj);
                    if(obj instanceof Boolean)
                            pstmt.setBoolean(index+1, (Boolean)obj);
                    if(obj instanceof Long)
                            pstmt.setLong(index+1, (Long)obj);
                    if(obj instanceof Date)
                         pstmt.setDate(index+1, (java.sql.Date)obj);
            }
           conn.commit();
           pstmt.executeUpdate();
           ResultSet rsId=pstmt.getGeneratedKeys();
           if(rsId!=null){
               while (rsId.next()) {
                   id=rsId.getInt(1);
               }
           }
        } catch (SQLException e) {
                conn.rollback();
                System.out.println(e.getSQLState());
                System.out.println(e.getMessage());
                throw new SQLException("Error conexion");
        }finally {
            if(conn!=null){
                conn.setAutoCommit(true);
                conn.close();
            }
        }
        return id;
    }
}


