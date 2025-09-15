package Classes;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        GerenciadorMercado g = new GerenciadorMercado();
        Scanner sc = new Scanner(System.in);

        g.cadastrarProduto(new Produto("Arroz", "001", 20.0, 50, "Alimentos", 10));
        g.cadastrarProduto(new Produto("Feijão", "002", 10.0, 30, "Alimentos", 5));
        g.cadastrarProduto(new Produto("Detergente", "003", 5.0, 20, "Limpeza", 5));

        // Cadastrar alguns clientes iniciais
        g.cadastrarCliente(new Cliente("João", "12345678901", "joao@email.com"));
        g.cadastrarCliente(new Cliente("Maria", "98765432100", "maria@email.com"));


        boolean continuar = true;
        boolean voltar = false;

        while(continuar){
            System.out.println("\n=== Sistema Supermercado ===");
            System.out.println("1- Listar Produtos");
            System.out.println("2- Listar Clientes");
            System.out.println("3- Cadastrar Produto");
            System.out.println("4- Cadastrar cliente");
            System.out.println("5- Realizar venda");
            System.out.println("6- Relatórios de Vendas");
            System.out.println("0- Sair");
            System.out.println("Escolha uma opção:");
            int opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    g.listarProdutos();
                break;

                case 2:
                    g.listarClientes();
                break;

                case 3:
                    System.out.println("Nome do Produto: ");
                    String nome = sc.nextLine();
                    System.out.println("Código: ");
                    String codigo = sc.nextLine();
                    System.out.println("Preço:");
                    double preco = sc.nextDouble();
                    System.out.println("Quantidade em estoque: ");
                    int estoque = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Categoria: ");
                    String categoria= sc.nextLine();
                    System.out.println("Estoque mínimo: ");
                    int estoqueMinimo = sc.nextInt();
                    g.cadastrarProduto(new Produto(nome, codigo, preco, estoque, categoria, estoqueMinimo));
                break;

                case 4:
                    System.out.println("Nome do cliente: ");
                    String nomeC = sc.nextLine();
                    System.out.println("CPF: ");
                    String cpf = sc.nextLine();
                    System.out.println("Email: ");
                    String email = sc.nextLine();
                    g.cadastrarCliente(new Cliente(nomeC, cpf, email));
                break;

                case 5:
                    System.out.println("CPF do cliente: ");
                    String cpfCliente = sc.nextLine();
                    Cliente c = g.buscarCliente(cpfCliente);
                    if (c == null) {
                        System.out.println("Cliente não encontrado!");
                    break;
                    }
                    Venda v = new Venda(c);

                    boolean adicionarProduto = true;
                    while(adicionarProduto){
                        System.out.println("Código do produto: ");
                        String codProduto = sc.nextLine();
                        Produto p= g.buscarProduto(codProduto);
                        if (p == null) {
                            System.out.println("Produto não encontrado!");
                            continue;
                        }
                        System.out.println("Quantidade: ");
                        int qtd = sc.nextInt();
                        System.out.println("Desconto (%): ");
                        double desconto = sc.nextDouble();
                        sc.nextLine();
                        v.adicionarProduto(p, qtd, desconto);

                        System.out.print("Adicionar mais produtos? (s/n): ");
                        String resp = sc.nextLine();
                        if (resp.equalsIgnoreCase("n")) {
                            adicionarProduto = false;
                        }
                    }
                    v.finalizarVenda();
                break;

                case 6:
                    System.out.println("\n=== Relatórios de Vendas ===");
                    System.out.println("1- Relatório Trimestral");
                    System.out.println("2- Relatório Semestral");
                    System.out.println("3- Relatório Anual");
                    System.out.println("0- Voltar");
                    System.out.println("Escolha uma opção: ");
                    int opRel = sc.nextInt();
                    sc.nextLine();

                    switch (opRel) {
                        case 1:
                            Venda.relatorioTrimestral();
                        break;

                        case 2:
                            Venda.relatorioSemestral();
                        break;
                        
                        case 3:
                            Venda.relatorioAnual();
                        break;

                        case 0: 
                            continuar=true;
                        break;
                        
                        default:
                            System.out.println("⚠️ Opção inválida!");
                    }
                break;

                case 0: 
                    continuar=false;
                    break;
                default:
                    System.out.println("⚠️ Opção inválida!");
            }
        }

        sc.close();
        System.out.println("Sistema encerrado. Até mais!");
    }
    
}
