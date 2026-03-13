package com.delfines;

public class Empresa {
	
	private static Empresa instance = null; 
	  
    // variable of type String 
    public Integer ID_EMPRESA; 
  
    // private constructor restricted to this class itself 
    private Empresa(){ 
        //EMPTY
    } 
  
    // static method to create instance of Singleton class 
    public static Empresa getInstance() 
    { 
        if (instance == null) 
        	instance = new Empresa(); 
        return instance; 
    }
    
}
