package entidades;

import java.time.LocalDate;
import java.time.LocalDateTime;

import controladores.Inicio;

public class coches {
	
	public coches() {
		super();
		this.idcoche = Inicio.ultimoIdcoche + 1;
		Inicio.ultimoIdcoche = this.idcoche;
	}

	//atributos
	private String matricula;
	private String tipo;
	private int idcoche;
	private LocalDateTime fechaAltacoche = LocalDateTime.now();
	private String marca;
	 
	//get y setters
	public String getMarca() {
		return marca;
	}

	
	public void setMarca(String marca) {
		this.marca = marca;
	}
	public String getMatricula() {
		return matricula;
	}
	public void setMatricula(String matricula) {
		this.matricula = matricula;
	}
	public String getTipo() {
		return tipo;
	}
	public void setTipo(String tipo) {
		this.tipo = tipo;
	}
	public int getIdcoche() {
		return idcoche;
	}
	public void setIdcoche(int idcoche) {
		this.idcoche = idcoche;
	}
	public LocalDateTime getFechaAltacoche() {
		return fechaAltacoche;
	}
	public void setFechaAltacoche(LocalDateTime fechaAltacoche) {
		this.fechaAltacoche = fechaAltacoche;
	}


	@Override
	public String toString() {
		return "coches [matricula=" + matricula + ", tipo=" + tipo + ", idcoche=" + idcoche + ", fechaAltacoche="
				+ fechaAltacoche + ", marca=" + marca + "]";
	
}
	}
