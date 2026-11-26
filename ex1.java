import java.util.Scanner;

public class ex1 {
	
	public static void main (String [] args) {
		
	Scanner entrada = new Scanner(System.in);
	double n1,n2,n3,n4, media;
	String nome, disciplina;
	int quantidade, contador;
	System.out.print("Informe a quantidade de alunos: ");
	quantidade = entrada.nextInt();
	entrada.nextLine();	
		contador = 1;
			while (contador < quantidade) {
				System.out.print("Digite o nome do aluno: ");
				nome = entrada.nextLine();

				System.out.print("Informe sua disciplina: ");
				disciplina = entrada.nextLine();

				System.out.print("Digite a primeira nota do aluno: ");
				n1 = entrada.nextDouble();
				System.out.print("Digite a segunda nota do aluno: ");
				n2 = entrada.nextDouble();
				System.out.print("Digite a terceira nota do aluno: ");
				n3 = entrada.nextDouble();
				System.out.print("Digite a quarta nota do aluno: ");
				n4 = entrada.nextDouble();
				entrada.nextLine();				

				media = (n1 + n2 + n3 + n4) / 4.0;
				System.out.print("\nNome do aluno: "+ nome);
				System.out.print("Disciplina: "+ disciplina);
				System.out.print("Média: "+ media);
				
				if (media >= 6.0) {
					System.out.println("Aluno aprovado!");
				} else {
					System.out.println("Aluno reprovado");
				}
			}
	 
	}
}