package br.edu.ifpb.padroes.atv2.menu;

import java.util.ArrayList;
import java.util.List;

public class ComboMenu implements MenuComponente {

    private String nome;
    private double desconto;
    private List<MenuComponente> componentes = new ArrayList<>();

    public ComboMenu(String nome, double desconto) {
        this.nome = nome;
        this.desconto = desconto;
    }

    @Override
    public void adicionar(MenuComponente componente) {
        componentes.add(componente);
    }

    @Override
    public void remover(MenuComponente componente) {
        componentes.remove(componente);
    }

    @Override
    public double getPreco() {
        double total = 0;
        for (MenuComponente c : componentes) {
            total += c.getPreco();
        }
        return total * (1 - desconto);
    }

    @Override
    public void detalhes(String indentacao) {
        System.out.println(indentacao + "+ " + nome +
                " (R$ " + getPreco() + ", desconto: " + (desconto * 100) + "%)");

        for (MenuComponente c : componentes) {
            c.detalhes(indentacao + "   ");
        }
    }
}
