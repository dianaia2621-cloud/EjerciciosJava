package herencia;

public class Perro extends Animal {

	private String raza;

	public Perro(String nombre, int edad, String raza) {
		super(nombre, edad); // Llama al constructor de Animal
		this.raza = raza;
	}

	
	@Override
	public String toString() {
		return super.toString() + ", raza=" + raza;
	}

	@Override
	public String sonido() {
		return "Guau";
}
}