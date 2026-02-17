package trimestre_2.Exam_2024_ColecHerencias;

import java.util.Objects;

public class Empleado {
	private String codEmple;
	private int arreglosAsignados;
	private int arreglosFinalizados;

	public Empleado(String codEmple) {
		this.codEmple = codEmple;
	}

	@Override
	public String toString() {
		return "Empleado [codEmple=" + codEmple + ", arreglosAsignados=" + arreglosAsignados + ", arreglosFinalizados="
				+ arreglosFinalizados + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(codEmple);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Empleado other = (Empleado) obj;
		return Objects.equals(codEmple, other.codEmple);
	}
	
	

}
