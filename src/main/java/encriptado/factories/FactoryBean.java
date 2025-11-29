package encriptado.factories;

import java.util.Base64;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

import encriptado.service_handlers.Codec;
import encriptado.services_implement.EncriptadoServiceImplement;

//Based Factory  Metodos que devuelven objetos

@Configuration
public class FactoryBean {
	
	//InnerBean
	private CodecImplement obtenerCodec() {
		return new FactoryBean().new CodecImplement();
	} 
	
	
	//Delegación de funcionalidad
	@Bean
	@Scope("singleton")
	public EncriptadoServiceImplement obtenerEncriptadoService() {
		
		return new EncriptadoServiceImplement(obtenerCodec());
	}
	
	public class CodecImplement implements Codec {

	    private static final String ALGORITMO = "AES";
	    private static final String ALGORITMO_MODO_RELLENO = "AES/ECB/PKCS5Padding";

	    public String encrypt(String texto, String clave) throws Exception {
	        
	    	SecretKeySpec secretKey = new SecretKeySpec(clave.getBytes(), ALGORITMO);
	        
	        Cipher cipher = Cipher.getInstance(ALGORITMO_MODO_RELLENO);
	        
	        cipher.init(Cipher.ENCRYPT_MODE, secretKey);
	        
	        byte[] textoCifradoBytes = cipher.doFinal(texto.getBytes());
	        
	        // Codificar a Base64 para que sea una cadena legible
	        return Base64.getEncoder().encodeToString(textoCifradoBytes);   
	    }

	    
	    public String decrypt(String textoCifradoBase64, String clave) throws Exception {
	    
	    	byte[] textoCifradoBytes = Base64.getDecoder().decode(textoCifradoBase64);
	        
	    	SecretKeySpec secretKey = new SecretKeySpec(clave.getBytes(), ALGORITMO);
	        
	    	Cipher cipher = Cipher.getInstance(ALGORITMO_MODO_RELLENO);
	        
	    	cipher.init(Cipher.DECRYPT_MODE, secretKey);
	        
	    	byte[] textoDescifradoBytes = cipher.doFinal(textoCifradoBytes);
	        
	    	return new String(textoDescifradoBytes);
	    
	    }
	}
}

