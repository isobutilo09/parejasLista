package tema6_parejasLista;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Palabra {
	String termino;
	String definicion;
	
	public Palabra(String termino, String definicion) {
		super();
		this.termino = termino;
		this.definicion = definicion;
	}

	String getTermino() {
		return termino;
	}

	String getDefinicion() {
		return definicion;
	}

	void setTermino(String termino) {
		this.termino = termino;
	}

	void setDefinicion(String definicion) {
		this.definicion = definicion;
	}
	
	
}

public class ParejasLista {
	
	static void imprimirMenu() {
		System.out.println("Seleccione una opción: ");
		System.out.println("1) introducir un término y su definición en el diccionario");
		System.out.println("2) mostrar todos los términos (sin definiciones)");
		System.out.println("3) obtener la definición de un término que el usuario introduzca");
		System.out.println("4) eliminar un término y su definición");
		System.out.println("0) Salir");
	}

	public static void main(String[] args) {
		List<Palabra> diccionario = new ArrayList<>();
		Scanner sc = new Scanner(System.in);
		int op;
		
		do {
			imprimirMenu();
			op = sc.nextInt();
			switch(op) {
			case 1:
				System.out.println("Dime un termino: ");
				String termino = sc.nextLine();
				System.out.println("Dime su definición");
				String def = sc.nextLine();
				diccionario.add(new Palabra(termino, def));
				break;
			case 2:
				for(Palabra p: diccionario) {
					System.out.println(p.getTermino());
				}
				break;
			}
			
			
		}while(op!=0);
		
		

	}

}
