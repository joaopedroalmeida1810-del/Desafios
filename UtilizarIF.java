package utilizarIF;

import java.util.Scanner;

public class UtilizarIF {

	public static void main(String[] args) {
		// ENTRADA
		double N1, N2, N3, N4;
		Scanner ler = new Scanner(System.in);
		System.out.println("informe a primeira nota: ");
		N1 = ler.nextDouble();
		System.out.println("informe o segunda nota: ");
		N2 = ler.nextDouble();
		System.out.println("informe o terceira nota: ");
		N3 = ler.nextDouble();
		System.out.println("informe o quarta nota: ");
		N4 = ler.nextDouble();

		ler.close();
		// TERMINOU A ENTRADA
		// PROCESSAMENTO
		double media = (N1 + N2 + N3 + N4) / 4;

		if (media >= 6) {
			System.out.println("A media é: " + media + " Aprovado");
		} else {
			System.out.println("A media é: " + media + " Reprovado");
		}
	}
}
