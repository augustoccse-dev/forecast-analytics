package com.delfines.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

import javax.naming.InitialContext;

import org.apache.tomcat.jdbc.pool.DataSource;
import org.apache.tomcat.jdbc.pool.PoolProperties;

public final class ConnectionFactorySQLAWS {
	/**desarrollo**/
	
	public static final String URL = "jdbc:sqlserver://delfinesdb.csvouviienjb.us-east-2.rds.amazonaws.com:1433;databaseName=db_availability;user=sa;password=20136957253";
	//public static final String URL = "jdbc:sqlserver://10.0.0.160:1433;databaseName=db_availability;user=sa;password=admin";
	
	private static ConnectionFactorySQLAWS instance;
    private Connection connection;

    private ConnectionFactorySQLAWS() {
        this.connect();
    }
	
	public static ConnectionFactorySQLAWS getInstance() {
        if (ConnectionFactorySQLAWS.instance == null) {
        	ConnectionFactorySQLAWS.instance = new ConnectionFactorySQLAWS();
        }
        return ConnectionFactorySQLAWS.instance;
    }
	
	private void connect() {
        try {
        	Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");  
			this.connection=DriverManager.getConnection(URL);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
	
	public Connection getConnection() {
		try {
			this.connection=DriverManager.getConnection(URL);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return this.connection;
    }
    /**
     * Test Connection
     */
    public static void main(String[] args) {
    	
    	try{
	    	System.out.println("conecct...");
	        Connection connection = ConnectionFactorySQLAWS.getInstance().getConnection();
	        String SQL = "select * from dbo.usuario";  
	        Statement stmt = connection.createStatement();  
	        ResultSet rs = stmt.executeQuery(SQL);
	        while (rs.next()) {
	            System.out.println(rs.getString(1) + " " + rs.getString(2));  
	         }
    	}catch(Exception e){
    		e.printStackTrace();
    	}
        
    }
}
