package servicios;

import java.time.LocalDate;
import java.time.LocalDateTime;

import controladores.Inicio;
import entidades.coches;

public class cochesImplementacion {

//metodo que nos permite registrar el coche
	public void registrocoche () {
		
	coches nuevoCoche = new coches();
	

		System.out.println("Escriba su marca: ");
		nuevoCoche.setMarca(Inicio.sc.next());
		
		System.out.println("Escriba su tipo de vehiculo: ");
		nuevoCoche.setTipo(Inicio.sc.next());
		
		System.out.println("Escriba su matrícula del vehiculo: ");
		nuevoCoche.setMatricula(Inicio.sc.next());
		
		System.out.println("Escriba su fecha de alta del vehiculo: ");
		String fechaFormato = Inicio.sc.next();
		
		Inicio.listacoches.add(nuevoCoche);
		System.out.println("El vehiculo se ha dado de alta correctamente.");
		
		
	}

				
	
	//metodo que nos permite listar los vehiculos

	public void listarCoches() {
		
		for(coches c : Inicio.listacoches) {
			System.out.println(c.toString());
		}
		
	}

//metodo para dar de baja un vehiculo
	public void bajaCochesXMatricula() {
		
			System.out.println("Escriba su matricula para confirmar que quiere dar de baja el vehiculo: ");
			String matricula = Inicio.sc.next();
			if(Inicio.matricula.equals(matricula)) {
				for(coches c : Inicio.listacoches) {
					if(c.getMatricula().equals(matricula)) {
						Inicio.listacoches.remove(c);
					
						System.out.println("La baja del vehiculo se ha hecho correctamente.");
						break;
					}
				}
			}else {
				System.out.println("No puede realizarse la baja de un vehiculo no existente.");
			}
		}		
		
	}
	
	

	

