package trimestre_2.controlFicheros;

import java.time.LocalDate;

public class Auto {
	String matricula;
	LocalDate fechaCompra;
	double precio;
	String DNIpropietario;

	public Auto() {
	}

	public Auto(String matricula, LocalDate fechaCompra, double precio, String DNIpropietario) {
		this.matricula = matricula;
		this.fechaCompra = fechaCompra;
		this.precio = precio;
		this.DNIpropietario = DNIpropietario;
	}

	public LocalDate getFechaCompra() {
		return fechaCompra;
	}

	public String getMatricula() {
		return matricula;
	}

	public String getDNIpropietario() {
		return DNIpropietario;
	}

	public double getPrecio() {
		return precio;
	}

	public String fechaPecioMatricula() {
		return fechaCompra + "," + precio + "," + matricula;
	}

	@Override
	public String toString() {
		return "Auto [matricula=" + matricula + ", fechaCompra=" + fechaCompra + ", precio=" + precio
				+ ", DNIpropietario=" + DNIpropietario + "]";
	}

}
