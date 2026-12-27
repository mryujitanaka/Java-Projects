public class Main {
    public static void main(String[] args) {

        // Conta Corrente (CC)
        ContaBanco cc = new ContaBanco();
        // cc.abrirConta();
        cc.setNomeDonoConta("Yoshi");
        cc.setNumeroConta(123);
        cc.tipoContaCorrente();
        cc.abrirConta(); // CC ativada + saldo 50.0
        // cc.abrirConta(); // Aviso de que já está aberta
        cc.depositarDinheiro(500);
        cc.sacarDinheiro(538);
        cc.pagarMensalidadeUsoConta();
        cc.fecharConta();
        cc.informacoesConta();

        // Conta Poupança (CP)
        ContaBanco cp = new ContaBanco();
        // cp.abrirConta();
        cp.setNomeDonoConta("Santiago");
        cp.setNumeroConta(456);
        cp.tipoContaPoupanca();
        cp.abrirConta(); // CP ativada + saldo 150.0
        // cp.abrirConta(); // Aviso de que já está aberta
        cp.depositarDinheiro(300);
        cp.sacarDinheiro(430);
        cp.pagarMensalidadeUsoConta();
        cp.fecharConta();
        cp.informacoesConta();
    }
}