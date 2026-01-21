package controladores;

import java.util.ArrayList;
import java.util.Scanner;

import entidades.coches;
import servicios.cochesImplementacion;
import servicios.menuImplementacion;
import servicios.subMenuImplementacion;
/**
 * 
 */

public class Inicio {

	public static Scanner sc = new Scanner(System.in);
	public static ArrayList<coches> listacoches = new ArrayList<>();
	public static int ultimoIdcoche = 0;
	public static String matricula = "";
	
	/**
	 *jfn
	 * @param args
	 */

	public static void main(String[] args) {
		
		menuImplementacion mi = new menuImplementacion();
		subMenuImplementacion smi = new subMenuImplementacion();
		cochesImplementacion ci = new cochesImplementacion();
		
		// do-while nos permite elegir la opcion
		
		boolean esCerradoMenuPrincipal = false;
		byte opcionMenuPrincipal;
		byte opcionSubMenuPrincipal;
		
		do {
			
			mi.mostrarMenu();
			opcionMenuPrincipal = mi.seleccionarOpcionMenu();
			
			switch(opcionMenuPrincipal) {
			case 0:
				esCerradoMenuPrincipal = true;
				break;
			case 1:
				ci.registrocoche();
				break;
			case 2:
				ci.listarCoches();
				break;
			case 3:
				smi.mostrarMenu();
				opcionSubMenuPrincipal = mi.seleccionarOpcionMenu();
				break;
			default:
				System.out.println("No exite la opción elegida, vuelva a intetarlo.");
			}
			
		}while(!esCerradoMenuPrincipal);
		
		sc.close();
	}

}




























