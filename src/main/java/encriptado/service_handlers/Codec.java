package encriptado.service_handlers;

// Interfaz para que la factoría la maneje como clase interna.

public interface Codec {

	public String encrypt(String mensaje, String clave) throws Exception;
	
	public String decrypt(String mensajeCodificado, String clave) throws Exception;
	
}
