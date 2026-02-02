package br.edu.ifpb.padroes.atv2.menu;

public interface MenuComponente {

    void adicionar(MenuComponente componente);
    void remover(MenuComponente componente);

    double getPreco();
    void detalhes(String indentacao);
}