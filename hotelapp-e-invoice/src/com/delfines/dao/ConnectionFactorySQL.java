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

public final class ConnectionFactorySQL {
	/**desarrollo**/
	//public static final String URL = "jdbc:sqlserver://efacturedb.cqnxthnn57cm.us-west-1.rds.amazonaws.com:1433;databaseName=dbfacture;user=sa;password=19980679";
	public static final String URL = "jdbc:sqlserver://10.0.0.190:1433;databaseName=db_signature;user=sa;password=20136957253";
	
	private static ConnectionFactorySQL instance;
    private Connection connection;

    private ConnectionFactorySQL() {
        this.connect();
    }
	
	public static ConnectionFactorySQL getInstance() {
        if (ConnectionFactorySQL.instance == null) {
        	ConnectionFactorySQL.instance = new ConnectionFactorySQL();
        }
        return ConnectionFactorySQL.instance;
    }
	
	private void connect() {
        try {
        	System.out.println("Connect...");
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
	        Connection connection = ConnectionFactorySQL.getInstance().getConnection();
	        String SQL = "select * from area";  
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
