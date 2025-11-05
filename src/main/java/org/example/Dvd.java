package org.example;

public class Dvd extends Midia {
    public Dvd(String tituloObra, double preco, boolean alocado) {
        super(tituloObra, preco, "DVD", alocado);
    }

    public Dvd(){}

    @Override
    public double calcularPreco(int dias) {
        return this.getPreco() * dias;
    }

    @Override
    public String exibirInfo(){
        return "Título: " + getTituloObra() + ", Preço base: R$" + getPreco() + ", Tipo: " + getTipo() + ", Disponível: " + (getAlocado()? "Não": "Sim");
    }
}
