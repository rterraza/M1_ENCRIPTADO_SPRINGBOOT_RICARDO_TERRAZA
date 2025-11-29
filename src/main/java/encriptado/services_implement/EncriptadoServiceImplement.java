package encriptado.services_implement;

import encriptado.service_handlers.Codec;
import encriptado.service_handlers.EncriptadoService;

public class EncriptadoServiceImplement implements EncriptadoService {
	
	private static final String CLAVE;
	
	//Clave 
	static {	
		CLAVE = "VCG-JAVA@12@2025";
	}
	
	private final Codec codec;
	
	
	//Inyección implicita
	public EncriptadoServiceImplement (Codec codec) {
		this.codec = codec;
	}

	@Override
	public String codificar(String mensaje) {
		
		
		String  mensajeCodificado = null;
		
		//Delegado sobre el innerbean
		try {
			mensajeCodificado = codec.encrypt(mensaje, CLAVE);
		}catch (Exception e) {
			System.out.println("\n Error de codificado." + e);
		}		
		return mensajeCodificado;
	}
	
	@Override
	public String decodificar(String mensajeCodificado, String clave) {
		
		String mensaje = null;
	
		try {
			mensaje = codec.decrypt(mensajeCodificado, clave);
		} catch (Exception e) {
			if(!CLAVE.equals(clave)) {
				System.out.println("\n\t\t Clave Incorrecta.");
				return mensaje;
			}
			System.out.println("\n\t Error al decodificar. \n" + e);		
		} 		
		return mensaje;
	}
	
	@Override
	public String toString() {
		return "Enigma " + hashCode();
	}
}
