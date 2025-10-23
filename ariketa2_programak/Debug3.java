//package ariketa2;

import java.util.Scanner;

/**
 * Akatsak aurkitu
 */
public class Debug3 {

	public static void main(String[] args) {

		double aukera = 0;
		double oper1 = 0;
		double oper2 = 0;
		double emaitza = 0;
		Scanner sc = new Scanner(System.in);

		boolean funtzionatzen= true;
while(funtzionatzen){
			System.out.println(
					"Operazioak: Batu (1), Kendu (2), Biderkatu (3), Zatitu (4), Hondarra (5), Irten (6)");
			System.out.print("Aukera: ");
			aukera = sc.nextInt();

			if (aukera == 6) {
				System.out.println("Programa AMAIERA");
			} else {

				System.out.print("Oper1: ");
				oper1 = sc.nextDouble();

				System.out.print("Oper2: ");
				oper2 = sc.nextDouble();

				if (aukera == 1) {
					emaitza = oper1 + oper2;
					System.out.println("Emaitza = " + emaitza);
				} else if (aukera == 2) {
					emaitza = oper1 - oper2;
					System.out.println("Emaitza = " + emaitza);

				}else if (aukera == 3) {
					emaitza = oper1 * oper2;
					System.out.println("Emaitza = " + emaitza);
				} else if (aukera == 4) {
					if (oper2 == 0) {
						System.out.println("0 bidez ezin da zatitu");
						emaitza = 0; 
					} else {
						emaitza = oper1 / oper2;	
					}
					System.out.println("Emaitza = " + emaitza);
				} else if (aukera == 4) {
					emaitza = oper1 * oper2;
					System.out.println("Emaitza = " + emaitza);
				} else if (aukera == 5) {
					emaitza = oper1 % oper1;
					System.out.println("Emaitza = " + emaitza);
				}else if(aukera==6){
					funtzionatzen=false;
					System.out.println("Programa ixten");
				}
			
			}

		} 
		sc.close();
	}
}
