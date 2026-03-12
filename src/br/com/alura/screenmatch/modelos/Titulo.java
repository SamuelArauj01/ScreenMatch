package br.com.alura.screenmatch.modelos;

public class Titulo {
    private String nome;
    private int dataLancamento;
    private boolean incluidoNoPlano;
    private double somaDasAvaliacoes;
    private int totalAvaliacoes;
    private int duracaoEmMinutos;

    public String getNome() {
        return nome;
    }

    public int getDataLancamento() {
        return dataLancamento;
    }

    public boolean isIncluidoNoPlano() {
        return incluidoNoPlano;
    }

    public int getDuracaoEmMinutos() {
        return duracaoEmMinutos;
    }

    public int getTotalAvaliacoes(){
        return totalAvaliacoes;
    }

    public void setNome(String nome){
        this.nome = nome;
    }

    public void setIncluidoNoPlano(boolean incluidoNoPlano) {
        this.incluidoNoPlano = incluidoNoPlano;
    }

    public void setDuracaoEmMinutos(int duacaoEmMinutos) {
        this.duracaoEmMinutos = duacaoEmMinutos;
    }

    public void setDataLancamento(int dataLancamento) {
        this.dataLancamento = dataLancamento;
    }

    public void exibeStatus(){
        System.out.println("Nome do filme: " + nome);
        System.out.println("lançamento do filme: " + dataLancamento);
    }

    public void avalia(double nota){
        somaDasAvaliacoes += nota;
        totalAvaliacoes++;
    }

    public double fazMedia(){
        return somaDasAvaliacoes/totalAvaliacoes;
    }
}