package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Item item1 = new Item(1, "Misto quente", 15.99);
        Item item2 = new Item(2, "Trakinas ", 4.99);
        Item item3 = new Item(3, "Suco de laranja ", 7.99);

        Carrinho c = new Carrinho();

        c.adicionarItem(item2);
        c.adicionarItem(item1);
        c.adicionarItem(item1);


        c.calcularPreco();
    }
}