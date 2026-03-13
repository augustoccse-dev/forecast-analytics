package com.delfines.dao;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

import javax.naming.InitialContext;

import org.apache.tomcat.jdbc.pool.DataSource;
import org.apache.tomcat.jdbc.pool.PoolProperties;

public final class ConnectionFactory {
	
	/**fichas**/
	//public static final String URL = "jdbc:jtds:sqlserver://10.0.0.160:1433;databaseName=db_cheque_close;user=sa;password=admin";
	/**cheques**/
	//SSL-CONCAR
	public static final String URL = "jdbc:jtds:sqlserver://10.0.0.154:1433/db_cheque;database=db_cheque;user=sa;password=20136957253;encrypt=false;trustServerCertificate=false;hostNameInCertificate=*.database.windows.net;loginTimeout=30;";
	
	private static ConnectionFactory instance;
    private static DataSource dataSource = null;
    private Connection connection;

    private ConnectionFactory() {
        this.connect();
    }
	
	public static ConnectionFactory getInstance() {
        if (ConnectionFactory.instance == null) {
        	ConnectionFactory.instance = new ConnectionFactory();
        }
        return ConnectionFactory.instance;
    }
	
	private void connect() {
        Connection connection = null;
        if (this.dataSource == null) {
            try {
            	
                //InitialContext initialContext = new InitialContext();
                //dataSource = (DataSource)initialContext.lookup(
                //        Constant.DEPLOYED ? Constant.PROD_JNDINAME : Constant.TEST_JNDINAME);
             System.out.println("create data source :: "+ZonedDateTime.now().format(DateTimeFormatter.RFC_1123_DATE_TIME));
              PoolProperties p = new PoolProperties();
  	          p.setUrl(URL);
  	          //p.setDriverClassName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
  	          p.setDriverClassName("net.sourceforge.jtds.jdbc.Driver");
  	          p.setJmxEnabled(true);
  	          p.setTestWhileIdle(false);
  	          p.setTestOnBorrow(true);
  	          p.setValidationQuery("SELECT 1");
  	          p.setTestOnReturn(false);
  	          p.setValidationInterval(30000);
  	          p.setTimeBetweenEvictionRunsMillis(30000);
  	          p.setMaxActive(100);
  	          p.setInitialSize(20);
  	          p.setMaxWait(10000);
  	          p.setRemoveAbandonedTimeout(60);
  	          p.setMinEvictableIdleTimeMillis(30000);
  	          p.setMinIdle(10);
  	          p.setLogAbandoned(false);
  	          p.setRemoveAbandoned(true);
  	          p.setJdbcInterceptors(
  	            "org.apache.tomcat.jdbc.pool.interceptor.ConnectionState;"+
  	            "org.apache.tomcat.jdbc.pool.interceptor.StatementFinalizer");
  	          this.dataSource = new org.apache.tomcat.jdbc.pool.DataSource();
  	          this.dataSource.setPoolProperties(p);
  	          
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        try {
        	System.out.println("get connection :: "+ZonedDateTime.now().format(DateTimeFormatter.RFC_1123_DATE_TIME));
            connection = this.dataSource.getConnection();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        this.connection = connection;
    }
	
	public Connection getConnection() {
		try {
			if(this.connection==null||this.connection.isClosed()){
				System.out.println("get connection :: "+ZonedDateTime.now().format(DateTimeFormatter.RFC_1123_DATE_TIME));
				this.connection = this.dataSource.getConnection();
			}
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return this.connection;
    }
    /**
     * Test Connection
     */
	
	static public void customFormat(String pattern, double value ) {
        DecimalFormat myFormatter = new DecimalFormat(pattern);
        String output = myFormatter.format(value);
        System.out.println(value + "  " + pattern + "  " + output);
    }
	
    public static void main(String[] args) {
    	
    	try{
    		
	    	System.out.println("conecct...");
	        Connection connection = ConnectionFactory.getInstance().getConnection();
	        String SQL = "select * from dbo.usuario";  
	        Statement stmt = connection.createStatement();  
	        ResultSet rs = stmt.executeQuery(SQL);
	        while (rs.next()) {  
	            System.out.println(rs.getString(1) + " prueba ssl " + rs.getString(2));  
	        }
    		
    		NumberFormat nf = NumberFormat.getInstance(new Locale("en", "US"));
            String val = nf.format(123123456.789);
            
            System.out.println(val);
            
    	}catch(Exception e){
    		e.printStackTrace();
    	}
    }
    
	/*
	public static void main(String[] args) {
        Connection conn = null;
 
        try {
        	//jdbc:sqlserver://10.0.0.154:1433;database=db_cheque;user=sa;password=20136957253;EncryptionMethod=ssl
        	
            //String dbURL = "jdbc:sqlserver://10.0.0.154;database=db_cheque;encrypt=true;trustServerCertificate=false;hostNameInCertificate=10.0.0.154";
        	//String dbURL = "jdbc:jtds:sqlserver://10.0.0.154/db_cheque;instance=SQL;ssl=authenticate";
        	String dbURL = "jdbc:jtds:sqlserver://10.0.0.154:1433/db_cheque;database=db_cheque;user=sa;password=20136957253;encrypt=false;trustServerCertificate=false;hostNameInCertificate=*.database.windows.net;loginTimeout=30;";
            
        	conn = DriverManager.getConnection(dbURL);
        	
        	String SQL = "select * from dbo.usuario";
	        Statement stmt = conn.createStatement();  
	        ResultSet rs = stmt.executeQuery(SQL);
	        while (rs.next()) {  
	            System.out.println(rs.getString(1) + " " + rs.getString(2));  
	        }
 
        } catch (SQLException ex) {
            ex.printStackTrace();
        } finally {
            try {
                if (conn != null && !conn.isClosed()) {
                    conn.close();
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }
    }*/
	
}





