package controlegastos.view;

import controlegastos.app.Gerenciador;
import controlegastos.servico.Leitor;
import controlegastos.servico.Menu;
import controlegastos.servico.Validador;
import java.util.HashMap;
import java.util.Scanner;

public class MenuPrincipal implements Menu{
    private int opcaoSelecionada;
    private Scanner s;
    private Gerenciador g;

    public MenuPrincipal(Scanner s) {
        this.s = s;
        this.g = new Gerenciador(new HashMap<>(), s);
    }
    
    @Override 
    public void imprimir() {
        System.out.println("O que deseja fazer?\r\n"
                + "1 - Criar uma conta/titular\r\n"
                + "2 - Transação (criar, editar, remover)\r\n"
                + "3 - Imprimir extrato de uma conta\r\n"
                + "4 - Sair");
    }
    
    @Override 
    public void menu() {
        imprimir();
        do{
            opcaoSelecionada = Leitor.ler(null, s, Validador::validarOpcao);
            switch(this.opcaoSelecionada) {
				case 1:
                    this.g.criarConta();
					imprimir();
					break;
					
				case 2:
					// Transações, menuTransações/gerenciadorTransações
					imprimir();
					break;
					
				case 3:
                    this.g.exibirExtrato();
                    imprimir();
					break;
			
				case 4:
					break;
					
				default:
					System.out.println("Digite uma opção válida!");
					break;
			}
        } while (opcaoSelecionada != 4);
    }
}
