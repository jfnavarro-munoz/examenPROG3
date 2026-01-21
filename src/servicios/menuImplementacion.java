package servicios;

import controladores.Inicio;


/**
 * 
 */	

public class menuImplementacion implements menuInterfaz{
	

//menu principal que se muestra en nuestra applicación
	@Override
	public void mostrarMenu() {
		
		System.out.println("########");
		System.out.println("0. Cerrar aplicación");
		System.out.println("1. Alta vehiculo");
		System.out.println("2. Listar vehiculos");
		System.out.println("3. Acesso administración");
		System.out.println("########");
		
	}

	@Override
	public byte seleccionarOpcionMenu() {
		byte opcionUsuario;
		
		System.out.println("Seleccioner una opción: ");
		opcionUsuario = Inicio.sc.nextByte();
		
		return opcionUsuario;
	}

}