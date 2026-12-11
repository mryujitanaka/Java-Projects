// Métodos Getters, Setters e Constructors

public class Caneta {

    // Variáveis ou atributos
    private String modelo;
    private String cor;
    private double ponta;
    private boolean carga;
    private boolean tampada;

    // Constructor - valores / ações padrões para inicialização do programa
    public Caneta() {
        this.tampar();
    }

    // Getters & Setters - modelo
    public String getModelo() {
        return modelo;
    }
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    // Getters & Setters - cor
    public String getCor() {
        return cor;
    }
    public void setCor(String cor) {
        this.cor = cor;
    }

    // Getters & Setters - ponta
    public double getPonta() {
        return ponta;
    }
    public void setPonta(double ponta) {
        this.ponta = ponta;
    }

    // Getters & Setters - carga
    public boolean isCarga() {
        return carga;
    }
    public void setCarga(boolean carga) {
        this.carga = carga;
    }

    // Getters & Setters - tampada
    public boolean isTampada() {
        return tampada;
    }
    public void setTampada(boolean tampada) {
        this.tampada = tampada;
    }

    public void tampar(){
        this.tampada = true;
    }
    public void destampar(){
        this.tampada = false;
    }

    public void status(){
        System.out.println("MODELO: " + getModelo());
        System.out.println("COR: " + getCor());
        System.out.println("PONTA: " + getPonta());
        System.out.println("CARGA: " + isCarga());
        System.out.println("TAMPADA: " + isTampada());
    }

    public void rabiscar() {
        if (tampada) {
            System.out.println("Caneta tampada. Não pode rabiscar! :(");
        } else {
            System.out.println("Caneta destampada. Pode rabiscar! :)");
        }
    }
}