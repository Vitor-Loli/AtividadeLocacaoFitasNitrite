package org.example;

public class Locacao {
    private Cliente cliente;
    private Midia midia;
    private int dias;
    private boolean ativa = true;
    private double valorTotal;

    public Locacao(Cliente cliente, Midia midia, int dias){
        this.cliente = cliente;
        this.midia = midia;
        this.dias = dias;
        this.valorTotal = midia.calcularPreco(dias);
        midia.setAlocado(true);
    }

    public Locacao(){}

    public void finalizarLocacao(){
        midia.setAlocado(false);
        this.ativa = false;
    }

    public Cliente getCliente(){ return cliente; }
    public Midia getMidia(){ return midia; }
    public int getDias(){ return dias; }
    public boolean getAtiva(){ return ativa; }
    public double getValorTotal(){ return valorTotal; }
    public void setValorTotal(double valorTotal){ this.valorTotal = valorTotal; }
}
