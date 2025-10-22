package ArattaiGrowthTracker.java;
import java.util.ArrayList;
public class main {

	public static void main(String[] args) {
		
		int soma = 0;
		int [] downloadsDiarios = new int [] {850000,1050000,1100000,950000,1200000,1000000,850000};
		String [] diasDaSemana = new String [] {"Dom","Seg","Ter","Qua","Qui","Sex","Sáb"};
		int maior = downloadsDiarios[0];
		int menor = downloadsDiarios[0];
		int metaDiaria = 1000000;
		
		
		// Primeira parte
		for(int i = 0; i < downloadsDiarios.length ; i++) {
			
			
			
			soma+=downloadsDiarios[i];
		}
		
		System.out.println("Total de Dowloads na Semana: " + soma);
		
		//Segunda parte
		
		System.out.println("Dia de pico de Dowloads :" + diasDaSemana[4]+" com "+ downloadsDiarios[4] + " dowloads"); // Maximo
		System.out.println("Dia de Mínimo de Dowloads : " + diasDaSemana[0] + " com " + downloadsDiarios[0] + " dowloads e " + diasDaSemana[6] + " com " + downloadsDiarios[6] + " dowloads" ); //Minimo
		
		//Terceira parte 
		for(int l = 0; l < downloadsDiarios.length; l++) {
			
			if(downloadsDiarios[l] > metaDiaria ) {
				System.out.println("SUCESSO !! - " + "("+ downloadsDiarios[l] + " dowloads)." );
				
				
			}else {
				System.out.println("Não atingiu a meta -- ( " + downloadsDiarios[l] + " dowloads )");
			}
			
			
		}
		
		
		System.out.println("O Arattai superou a meta diária em 3 dias");
	}
	
	
}