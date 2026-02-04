package br.edu.ifpb.padroes.atv2.menu;

public class Loader {
    public static void main(String[] args) {

        MenuComponente pizza = new ItemMenu("Pizza", 30.0, 1);
        MenuComponente refrigerante = new ItemMenu("Refrigerante", 8.0, 2);
        MenuComponente sobremesa = new ItemMenu("Sorvete", 12.0, 3);

        ComboMenu comboBasico = new ComboMenu("Combo Básico", 0.1);
        comboBasico.adicionar(pizza);
        comboBasico.adicionar(refrigerante);

        ComboMenu comboCompleto = new ComboMenu("Combo Completo", 0.15);
        comboCompleto.adicionar(comboBasico);
        comboCompleto.adicionar(sobremesa);

        comboCompleto.detalhes("");
    }
}

