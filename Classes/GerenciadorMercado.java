package Classes;

import java.util.ArrayList;
import java.util.List;

public class GerenciadorMercado {
    private List<Produto>produtos;
    private List<Cliente> clientes;

    public GerenciadorMercado(){
        produtos=new ArrayList<>();
        clientes=new ArrayList<>();
    }

    public void cadastrarProduto(Produto p){
        produtos.add(p);
        System.out.println("Produto cadastrado: " + p.getNome());
    }

    public void cadastrarCliente(Cliente c){
        clientes.add(c);
        System.out.println("Cliente cadastrado: " + c.getNome());
    }

    public Produto buscarProduto(String codigo) {
        for (Produto p : produtos) {
            if (p.getCodigo().equals(codigo)) {
                return p;
            }
        }
        return null;
    }

    public Cliente buscarCliente(String cpf){
        for(Cliente c: clientes){
            if (c.getCpf().equals(cpf)) {
                return c;
            }
        }
        return null;
    }


    public void listarProdutos(){
        System.out.println("\n📦 Lista de produtos disponíveis:");
        for(Produto p : produtos){
            System.out.println(p);
        }
    }

    public void listarClientes(){
        System.out.println("\n👤 Lista de clientes:");
        for(Cliente c : clientes){
            System.out.println(c);
        }
    }
}
