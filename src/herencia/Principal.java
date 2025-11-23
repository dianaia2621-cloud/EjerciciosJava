package herencia;

public class Principal {

	public static void main(String[] args) {
		Perro p = new Perro("Kayser", 3, "Pitbull-Terrier");
		System.out.println(p.sonido()); // Guau
		System.out.println(p.toString()); // Animal
	}
}