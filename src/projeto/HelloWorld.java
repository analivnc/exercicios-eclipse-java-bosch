package projeto;

import java.util.*;

import Classes.Pessoa;

public class HelloWorld {

	public static void main(String[] args) {
		System.out.println("Hello World!");
		
		Scanner scanner = new Scanner(System.in);
		Pessoa p1 = new Pessoa("Ana livia", 17);
		
		
		System.out.println("Nome: "+p1.getNome());
		System.out.println("Idade: "+p1.getIdade());
		
		
	

	}

}
