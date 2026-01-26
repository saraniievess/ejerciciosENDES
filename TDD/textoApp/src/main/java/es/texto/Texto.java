package es.texto;
/* #########################
 * #  Notas rápidas para que el alumnado haga TDD “bien”
 * #################
    - Empieza implementando constructores + getters + longitud().
    - Luego anadirFinal(char) y anadirInicio(char).
    - Después anadirFinal(String) y anadirInicio(String) con regla “todo o nada” (si no cabe, no modifica).
    - Finalmente contarVocales().
 */
/**
 * Diseñar la clase Texto que gestione una cadena de caracteres:

La longitud máxima se especifica en el constructor.
Permite añadir un carácter al principio o al final si hay espacio disponible.
Permite añadir una cadena al principio o al final sin rebasar el tamaño máximo.
Debe poder indicar cuántas vocales (mayúsculas y minúsculas) contiene el texto.
 */
public class Texto {

	private int maxLongitud;
	private String contenido;
	
	public Texto(int maxLongitud) {
		if(maxLongitud<=0) {
			throw new IllegalArgumentException("maxLongitud debe ser > 0");
		}
		this.maxLongitud = maxLongitud;
		this.contenido = "";
	}
	
	public Texto(String contenido,int maxLongitud) {
		if(maxLongitud<=0) {
			throw new IllegalArgumentException("maxLongitud debe ser > 0");
		}
		if(contenido==null) {
			throw new IllegalArgumentException("contenidoInicial no puede ser null");
		}
		if (contenido.length()<=maxLongitud) {
			this.maxLongitud = maxLongitud;
			this.contenido = contenido;
		} else {
			throw new IllegalArgumentException("contenidoInicial supera maxLongitud");
		}
		
	}

	public String getContenido() {
		return this.contenido;
	}

	public int longitud() {
		return this.contenido.length();
	}

	public boolean anadirFinal(char letra) {
		if (contenido.length()<maxLongitud) {
			contenido+=letra;
			return true;
		} else {
			return false;
		}
	}

	public boolean anadirInicio(char c) {
		if (contenido.length()<maxLongitud) {
			contenido = c+contenido;
			return true;
		}
		return false;
	}

	public boolean anadirFinal(String c) {
		if (c==null) {
			throw new IllegalArgumentException("cadena no puede ser null");
		} else {
			if (contenido.length()+c.length()<=maxLongitud) {
				contenido+=c;
				return true;
			} else {
				return false;
			}
		}
		
	}

	public boolean anadirInicio(String c) {
		if (c==null) {
			throw new IllegalArgumentException("cadena no puede ser null");
		} else {
			if (contenido.length()+c.length()<=maxLongitud) {
				contenido = c+contenido;
				return true;
			} else {
				return false;
			}
		}
	}

	public int contarVocales() {
	    if (contenido.length()==0) {
	        return 0;
	    }
	    int contador = 0;
	    String vocales = "aeiouAEIOU";
	    for (int i = 0; i < contenido.length(); i++) {
	        if (vocales.indexOf(contenido.charAt(i)) != -1) {
	        	contador++;
	        }
	    }
	    return contador;
	}
	
	public String toString() {
		return contenido;
	}
}
