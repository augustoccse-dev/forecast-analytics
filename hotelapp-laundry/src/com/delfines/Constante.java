package com.delfines;

public class Constante {
	public static final int ESTADO_ACTIVO = 1;
	public static final int ESTADO_ELIMINADO = 0;
	
	public static final int TIPO_CLIENTE_PERSONA_NATURAL = 1;
	public static final int TIPO_CLIENTE_PERSONA_JURIDICA = 2;
	
	public static final String TERMINAL = "127.0.0.1";
	
	public static final int ID_INICIAL = -1;
	
	public static final int ID_PRIORIDAD_NORMAL = 1;
	public static final int ID_PRIORIDAD_URGENTE = 2;
	
	public static final int ID_DESCUENTO_CERO = 1;
	public static final int ID_DESCUENTO_PRONTO_PAGO = 2;
	public static final int ID_DESCUENTO_PERSONAL = 3;
	public static final int ID_DESCUENTO_CLIENTE_VIP = 4;
	public static final int ID_DESCUENTO_PRONTO_PAGO_EDREFRAZ = 5;//Solo edredones y frazas 22/02/2021
	
	public static final String ESTADO_INVOICE_REGISTRADO = "1";
	public static final String ESTADO_INVOICE_COMPLETO = "2";
	
	public static final String ESTADO_GUIDE_REGISTRADO = "1";
	public static final String ESTADO_GUIDE_COMPLETO = "2";

	public static final int ID_TIPO_COMPROBANTE_FACTURA = 1;
	public static final int ID_TIPO_COMPROBANTE_BOLETA = 2;
	public static final int ID_TIPO_GUIA_RECEPCION = 3;
	
	public static final int ID_CLASIF_VALET_EXT = 1;
	public static final int ID_CLASIF_ADREDOMERO = 2;
	public static final String DEN_CLASIF_VALET_EXT = "VALET_EXT";
	public static final String DEN_CLASIF_ADREDOMERO = "EDREDONERO";
	
	public static final int TIPO_DOCUMENTO_DNI = 1;
	public static final int TIPO_DOCUMENTO_RUC = 2;
	
}
