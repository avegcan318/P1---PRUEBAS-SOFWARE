package dam2526.pruebas;

public class Main {

	public static void main(String[] args) {
		EvaluadorNotas en = new EvaluadorNotas();

		System.out.println(en.clasificarNota(5));
		System.out.println(en.clasificarNota(1));
		System.out.println(en.clasificarNota(7));
		System.out.println(en.clasificarNota(9));
		System.out.println(en.clasificarNota(6));
		// System.out.println(en.clasificarNota(11));
		// System.out.println(en.clasificarNota(-5));
	}
}
