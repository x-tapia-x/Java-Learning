package ejercicios.ejer04;

public abstract class Empleado {
	// nombre, dni, dirección, teléfono.
	protected String nombre, dni, direccion;
	protected int telef, empleId, horas;
	protected double salario, beneficio;
	protected double precioHora;
	private static int numEmpleados = 0;

	public Empleado(String nombre, String dni, String direccion, int telef) {
		this.empleId = ++numEmpleados;
		this.nombre = nombre;
		this.dni = dni;
		this.direccion = direccion;
		this.telef = telef;
	}

	public boolean ficharHoras(int horas) {
		if (horas < 0) {
			return false;
		}
		this.horas += horas;
		return true;
	}

	public String getNombre() {
		return nombre;
	}

	public String getDni() {
		return dni;
	}

	public String getDireccion() {
		return direccion;
	}

	public int getTelef() {
		return telef;
	}

	public int getEmpleId() {
		return empleId;
	}

	public double getSalario() {
		return salario;
	}

	public void setSalario(double salario) {
		this.salario = salario;
	}

	public double getBeneficio() {
		return beneficio;
	}

	public void setBeneficio(double beneficio) {
		this.beneficio = beneficio;
	}

	public double salarioPagar() {
		double salario = (horas * precioHora) + beneficio; 
		horas = 0;
		beneficio = 0;
		return salario;
	}

	public static int getNumEmpleados() {
		return numEmpleados;
	}

	@Override
	public String toString() {
		return "Empleado [nombre=" + nombre + ", dni=" + dni + ", direccion=" + direccion + ", telef=" + telef
				+ ", empleId=" + empleId + "]";
	}

}
