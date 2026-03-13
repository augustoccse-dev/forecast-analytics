package com.delfines.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public final class ConnectionFactoryGosocket{
	/**desarrollo**/
	public static final String URL = "jdbc:sqlserver://10.0.0.190:1433;databaseName=db_signature;user=sa;password=20136957253";
	
	private static ConnectionFactoryGosocket instance;
    private Connection connection;

    private ConnectionFactoryGosocket() {
        this.connect();
    }
	
	public static ConnectionFactoryGosocket getInstance() {
        if (ConnectionFactoryGosocket.instance == null) {
        	ConnectionFactoryGosocket.instance = new ConnectionFactoryGosocket();
        }
        return ConnectionFactoryGosocket.instance;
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
	        Connection connection = ConnectionFactoryGosocket.getInstance().getConnection();
	        String SQL = "select * from invoice";  
	        Statement stmt = connection.createStatement();  
	        ResultSet rs = stmt.executeQuery(SQL);
	        while (rs.next()) {  
	            System.out.println(rs.getString(1));  
	         }  
    	}catch(Exception e){
    		e.printStackTrace();
    	}
        
    }
}

