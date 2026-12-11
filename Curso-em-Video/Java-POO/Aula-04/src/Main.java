public class Main {
    public static void main(String[] args) {

        Caneta canetaAzul = new Caneta();
        canetaAzul.setModelo("Bic");
        canetaAzul.setCor("Azul");
        canetaAzul.setPonta(0.5d);
        canetaAzul.setCarga(true);
        // canetaAzul.setTampada(false);
        // canetaAzul.destampar();
        canetaAzul.status();
        canetaAzul.rabiscar();

        System.out.println("###################");

        Caneta canetaVermelha = new Caneta();
        canetaVermelha.setModelo("NIC");
        canetaVermelha.setCor("Vermelho");
        canetaVermelha.setPonta(1.0d);
        canetaVermelha.setCarga(true);
        // canetaVermelha.setTampada(false);
        canetaVermelha.destampar();
        canetaVermelha.status();
        canetaVermelha.rabiscar();
    }
}