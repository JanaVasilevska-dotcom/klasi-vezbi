package Klasi_Vezbi;

public class Klasi_Vezbi {
	static void Presmetaj(int a, int b) { //	static void Presmetaj(int a, int b, int z)
		int z=a+b; //mozhe i z da se stavi z vo parametar i koga ja povikuvame vo main metodot da stavime 0 na nejzino mesto.
		System.out.println(z);
	}
	public static void main(String[] args) {
		Presmetaj(3,4); //Presmetaj(3,4,0);
	}
}
