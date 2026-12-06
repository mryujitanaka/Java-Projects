public class Caneta {
    String modelo;
    String cor;
    double ponta;
    boolean carga;
    boolean tampada;

    void status(){
        System.out.println("MODELO: " + modelo);
        System.out.println("COR: " + cor);
        System.out.println("PONTA: " + ponta);
        System.out.println("CARGA: " + carga);
        System.out.println("TAMPADA: " + tampada);
    }

    void tampar(){
        tampada = true;
    }

    void destampar(){
        tampada = false;
    }

    void rabiscar(){
        if (tampada){
            System.out.println("Caneta tampada. Não pode rabiscar!");
        } else {
            System.out.println("Caneta destampada. Pode rabiscar! :)");
        }
    }
}