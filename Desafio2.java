package utilizarIF;

import java.util.Scanner;

public class Desafio2 {
public static void main(String[] args) {
	int dia;
	Scanner ler = new Scanner(System.in);
	System.out.println("informe o dia da semana");
	dia = ler.nextInt();
	ler.close();
	
	if(dia == 1) {
		System.out.println("Hoje é domingo ");
	} 
	else if (dia == 2 ) {
		System.out.println("Hoje é segunda ");
		}else if (dia == 3 ) {
			System.out.println("Hoje é terça ");
		}else if (dia == 4 ) {
				System.out.println("Hoje é quarta ");
		}else if (dia == 5 ) {
				System.out.println("Hoje é quinta ");
		}else if (dia == 6 ) {
				System.out.println("Hoje é sexta ");
		}else if (dia == 7 ) {
				System.out.println("Hoje é sabado ");
				
		} else {
			System.out.println("Dia Invalido!!!");}
}
}

		
	