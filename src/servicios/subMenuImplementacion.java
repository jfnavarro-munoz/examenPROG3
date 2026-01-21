package servicios;

import controladores.Inicio;
import servicios.menuImplementacion;

/**
 * 
 */
public class subMenuImplementacion implements menuInterfaz {
	//Submenu que se muestra en nuestra applicación

	@Override
	public void mostrarMenu() {
		System.out.println("########");
		System.out.println("0. Volver al menu principal");
		System.out.println("1. Baja de vehículo");
		System.out.println("########");

	}

	@Override
	public byte seleccionarOpcionMenu() {
		byte opcionUsuario;
		
		System.out.println("Seleccioner una opción: ");
		opcionUsuario = Inicio.sc.nextByte();
		
		return opcionUsuario;
	}
	 
	// do-while nos permite elegir la opcion

		public void accionarSubMenuCoche() {
			
			cochesImplementacion ci = new cochesImplementacion();
			
			boolean esCerradoSubMenuCoche = false;
			byte opcionSubMenuCoche;
			
			do {
				
				mostrarMenu();
				opcionSubMenuCoche = seleccionarOpcionMenu();
				
				switch(opcionSubMenuCoche) {
				case 0:
					mi.mostrarMenu();
					opcionMenuPrincipal = mi.seleccionarOpcionMenu();
					break;
				case 1:
					ci.bajaCochesXMatricula();
					break;
				default:
					System.out.println("No exite la opción elegida.");
				}
				
			}while(!esCerradoSubMenuCoche);
		}

	}

	
