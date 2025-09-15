package Classes;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Venda{
    private Cliente cliente;
    private List<Produto> produtos;
    private List<Integer> quantidades;
    private double total;
    private LocalDate dataVenda;

    private static List<Venda> historicoVendas= new ArrayList<>();

    public Venda(Cliente cliente){
        this.cliente=cliente;
        this.produtos=new ArrayList<>();
        this.quantidades=new ArrayList<>();
        this.total=0;
        this.dataVenda=LocalDate.now();
    }

    public void adicionarProduto(Produto p, int quantidade, double desconto){
        if (p.getQuantidadeEstoque() < quantidade) {
        System.out.println("❌ Estoque insuficiente para o produto: " + p.getNome());
        return;
        }
        
        p.vender(quantidade);
        produtos.add(p);
        quantidades.add(quantidade);

        total += p.precoComDesconto(desconto) * quantidade;
    }

    public void finalizarVenda(){
        System.out.println("\n✅ Venda finalizada para o cliente: " + cliente.getNome());
        System.out.println("Produtos comprados:");
        for(int i = 0; i <produtos.size(); i++){
            Produto p= produtos.get(i);
            int qtd=quantidades.get(i);
            System.out.println("- " + p.getNome() + " x" + qtd + 
            " | Subtotal: R$" + (p.getPreco() * qtd));
        }
        System.out.println("Total da venda: R$" + total + "\n");

        historicoVendas.add(this);
    }

    // ============================ RELATÓRIOS ============================= //

    public static void relatorioTrimestral(){
        LocalDate hoje = LocalDate.now();
        int trimestreAtual = (hoje.getMonthValue()-1)/3+1;

        double soma=0;
        for(Venda v: historicoVendas){
            int trimestreVenda=(v.dataVenda.getMonthValue()-1)/3+1;
            if(v.dataVenda.getYear()==hoje.getYear()&&trimestreVenda==trimestreAtual){
                soma += v.total;
            }
        }
        System.out.println("📊 Relatório Trimestral (" + trimestreAtual + "º trimestre " + hoje.getYear() + "): R$ " + soma);
    }

    public static void relatorioSemestral(){
        LocalDate hoje = LocalDate.now();
        int semestreAtual=(hoje.getMonthValue()<=6)?1:2;

        double soma=0;
        for(Venda v: historicoVendas){
            int semestreVenda=(v.dataVenda.getMonthValue()<=6)?1:2;
            if(v.dataVenda.getYear()==hoje.getYear()&&semestreVenda==semestreAtual){
                soma += v.total;
            }
        }
        System.out.println("📊 Relatório Semestral (" + semestreAtual + "º semestre " + hoje.getYear() + "): R$ " + soma);
    }

    public static void relatorioAnual(){
        LocalDate hoje = LocalDate.now();
        double soma=0;

        for(Venda v : historicoVendas){
            if(v.dataVenda.getYear()==hoje.getYear()){
                soma+= v.total;
            }
        }
        System.out.println("📊 Relatório Anual (" + hoje.getYear() + "): R$ " + soma);
    }











}
