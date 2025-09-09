package fag;

import java.util.Scanner;

public class Media {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		for(int i=1; i<=3;i++) {
			
			//pergunta e le o nome do aluno
			System.out.println("insira o nome do aluno " + i + ": \n");
			String nome = scanner.nextLine();
			
			//insere as 3 notas dos alunos
			System.out.println("insira as notas do aluno " + nome +": \n");
			double notaA = scanner.nextDouble();
			double notaB = scanner.nextDouble();
			double notaC = scanner.nextDouble();
			scanner.nextLine(); // pra nao ler espaço vazio
			
			//chama e imprime o calculo da media
			double media = calcularMedia(notaA, notaB, notaC);	
			
			//cria variavel status que mostra se o aluno esta ou não aprovado
			String status = verificarAprovacao(media);
			
			//vai imprimi o nome, a media e se ta aprovado ou n
			exibirResultado(nome, media, status); 


		}

	}
	
	public static double calcularMedia(double A, double B, double C){	
		double media = (A + B + C) / 3;
		return media;	 
	}
	
	public static String verificarAprovacao(double media) {
		if (media >= 7.0){
			return "esta aprovado";
		}
		else {
			return "reprovado";
		}
	}
	
	public static void exibirResultado(String nome, double media, String status) {
		
		System.out.println("o aluno: "+ nome);
		System.out.printf("media: %.2f \n", media );
		System.out.println("status:"+ status); 	
		System.out.println("\n"); 
	}
	
	
	
	
	
	
	
	
	
	
	
	
	

}
