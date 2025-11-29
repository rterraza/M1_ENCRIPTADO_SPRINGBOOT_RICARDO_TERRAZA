package encriptado.service_handlers;

public interface EncriptadoService {
	
	//Clave interna en el InnerBean
	public String codificar(String mensaje);
	
	public String decodificar(String mensajeCodificado, String clave);

}
