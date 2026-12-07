public class Caneta {
    public String modelo;
    public String cor;
    private double ponta;
    protected boolean carga;
    private boolean tampada;

    protected void tampar(){
        this.tampada = true;
    }

    protected void destampar(){
        this.tampada = false;
    }

    public void status(){
        System.out.println("MODELO: " + modelo);
        System.out.println("COR: " + cor);
        System.out.println("PONTA: " + ponta);
        System.out.println("CARGA: " + carga);
        System.out.println("TAMPADA: " + this.tampada);
    }

    public void rabiscar(){
        if (tampada){
            System.out.println("Caneta tampada. Não pode rabiscar! :(");
        } else {
            System.out.println("Caneta destampada. Pode rabiscar! :)");
        }
    }
}