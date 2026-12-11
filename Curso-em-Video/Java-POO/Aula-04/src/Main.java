public class Main {
    public static void main(String[] args) {

        Caneta canetaAzul = new Caneta();

        canetaAzul.setModelo("Bic");
        canetaAzul.setCor("Azul");
        canetaAzul.setPonta(0.5d);
        canetaAzul.setCarga(true);
        canetaAzul.setTampada(false);

        canetaAzul.status();
    }
}