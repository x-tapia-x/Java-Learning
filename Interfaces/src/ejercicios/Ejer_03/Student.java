package ejercicios.Ejer_03;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Student {
	private int number;
	private String name;
	private int age;
	private LocalDate fecha;


	public Student(int number, String name, int age, String fechaS) {
		super();
		this.number = number;
		this.name = name;
		this.age = age;
		DateTimeFormatter patron = DateTimeFormatter.ofPattern("dd/LL/yyyy");
		this.fecha= LocalDate.parse(fechaS, patron);
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public LocalDate getFecha() {
		return fecha;
	}

	@Override
	public String toString() {
		return "Student [number=" + number + ", name=" + name + ", age=" + age + ", fecha=" + fecha + "]";
	}



}
