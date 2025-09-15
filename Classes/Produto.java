package Classes;

class Produto{
    private String nome;
    private String codigo;
    private double preco;
    private int quantidadeEstoque;
    private String categoria;
    private int estoqueMinimo;

    public Produto(String nome, String codigo, double preco, int quantidadeEstoque, String categoria, int estoqueMinimo){
        this.nome=nome;
        this.codigo=codigo;
        this.preco=preco;
        this.quantidadeEstoque=quantidadeEstoque;
        this.categoria=categoria;
        this.estoqueMinimo=estoqueMinimo;
    }

    //==============Getters e Setters===============//
    public String getNome(){return nome;}
    public String getCodigo(){return codigo;}
    public double getPreco(){return preco;}
    public int getQuantidadeEstoque(){return quantidadeEstoque;}
    public String getCategoria(){return categoria;}

    public void vender(int quantidade){
        if (quantidade <= quantidadeEstoque) {
            quantidadeEstoque -= quantidade;
            if (quantidadeEstoque < estoqueMinimo) {
                System.out.println("⚠️ Atenção! Estoque baixo do produto: " + nome);
            }
        } else {
            System.out.println("❌ Estoque insuficiente do produto: " + nome);
        }
    }
    // Preço com desconto percentual
    public double precoComDesconto(double descontoPercentual){
        return preco * (1-descontoPercentual/100.0);
    }

    @Override
    public String toString(){
        return codigo + " - " + nome + " | Categoria: " + categoria + " | Preço: R$" + preco + " | Estoque: " + quantidadeEstoque;
    }
}








