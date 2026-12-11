// Métodos Getters, Setters e Constructors

public class Caneta {

    // Variáveis ou atributos
    private String modelo;
    private String cor;
    private double ponta;
    private boolean carga;
    private boolean tampada;

    public String getModelo() {
        return modelo;
    }
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getCor() {
        return cor;
    }
    public void setCor(String cor) {
        this.cor = cor;
    }

    public double getPonta() {
        return ponta;
    }
    public void setPonta(double ponta) {
        this.ponta = ponta;
    }

    public boolean isCarga() {
        return carga;
    }
    public void setCarga(boolean carga) {
        this.carga = carga;
    }

    public boolean isTampada() {
        return tampada;
    }
    public void setTampada(boolean tampada) {
        this.tampada = tampada;
    }

    public void status(){
        System.out.println("MODELO: " + getModelo());
        System.out.println("COR: " + getCor());
        System.out.println("PONTA: " + getPonta());
        System.out.println("CARGA: " + isCarga());
        System.out.println("TAMPADA: " + isTampada());
    }
}