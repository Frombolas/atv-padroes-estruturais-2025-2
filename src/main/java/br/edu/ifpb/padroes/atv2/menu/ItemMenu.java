package br.edu.ifpb.padroes.atv2.menu;

public class ItemMenu implements MenuComponente {

    private int id;
    private double preco;
    private String nome;

    public ItemMenu(String nome, double preco, int id) {
        this.nome = nome;
        this.preco = preco;
        this.id = id;
    }

    @Override
    public void adicionar(MenuComponente componente) {
        throw new UnsupportedOperationException("Item não pode conter outros itens");
    }

    @Override
    public void remover(MenuComponente componente) {
        throw new UnsupportedOperationException("Item não pode conter outros itens");
    }

    @Override
    public double getPreco() {
        return preco;
    }

    @Override
    public void detalhes(String indentacao) {
        System.out.println(indentacao + "- " + nome + " (R$ " + preco + ")");
    }
}
