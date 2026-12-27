public class ContaBanco {

    private boolean statusConta;
    protected String tipoConta;
    private String nomeDonoConta;
    public int numeroConta;
    private double saldoConta;

    // Constructor
    public ContaBanco() {
        this.statusConta = false;
        this.saldoConta = 0.0;
    }

    // Status da Conta
    public boolean isStatusConta() {
        return statusConta;
    }
    public void setStatusConta(boolean statusConta) {
        this.statusConta = statusConta;
    }

    // Tipo de Conta
    public String getTipoConta() {
        return tipoConta;
    }
    public void setTipoConta(String tipoConta) {
        this.tipoConta = tipoConta;
    }

    // Nome do Dono da Conta
    public String getNomeDonoConta() {
        return nomeDonoConta;
    }
    public void setNomeDonoConta(String nomeDonoConta) {
        this.nomeDonoConta = nomeDonoConta;
    }

    // Número da Conta
    public int getNumeroConta() {
        return numeroConta;
    }
    public void setNumeroConta(int numeroConta) {
        this.numeroConta = numeroConta;
    }

    // Saldo da Conta
    public double getSaldoConta() {
        return saldoConta;
    }
    public void setSaldoConta(double saldoConta) {
        this.saldoConta = saldoConta;
    }

    // Tipos de Conta
    public void tipoContaCorrente() {
        this.tipoConta = "CC";
    }
    public void tipoContaPoupanca() {
        this.tipoConta = "CP";
    }

    // abrirConta()
    public void abrirConta() {
        if (this.isStatusConta()) {
            System.out.println("Esta conta já está aberta.");
            return;
        }
        if (this.getTipoConta() == null) {
            System.out.println("Defina o tipo da conta (CC ou CP) antes de abrir.");
            return;
        }
        switch (this.getTipoConta()) {
            case "CC":
                this.setStatusConta(true);
                this.setSaldoConta(this.getSaldoConta() + 50.0);
                System.out.println("Conta Corrente aberta com sucesso! Bônus de R$ 50,00 aplicado.");
                break;
            case "CP":
                this.setStatusConta(true);
                this.setSaldoConta(this.getSaldoConta() + 150.0);
                System.out.println("Conta Poupança aberta com sucesso! Bônus de R$ 150,00 aplicado.");
                break;
            default:
                System.out.println("Tipo de conta inválido. Use CC ou CP.");
                break;
        }
    }

    // depositarDinheiro()
    public void depositarDinheiro(double valorDepositado) {
        if (!this.isStatusConta()) {
            System.out.println("Não é possível depositar, pois a conta está fechada.");
            return;
        }
        if (valorDepositado <= 0) {
            System.out.println("Informe um valor positivo para depósito.");
            return;
        }
        this.setSaldoConta(this.getSaldoConta() + valorDepositado);
        System.out.println("Depósito de R$ " + valorDepositado + " realizado com sucesso.");
    }

    // sacarDinheiro()
    public void sacarDinheiro(double valorSacado) {
        if (!this.isStatusConta()) {
            System.out.println("Não é possível sacar, pois a conta está fechada.");
            return;
        }
        if (valorSacado <= 0) {
            System.out.println("Informe um valor positivo para saque.");
            return;
        }
        if (valorSacado > this.getSaldoConta()) {
            System.out.println("Saldo insuficiente para saque.");
            return;
        }
        this.setSaldoConta(this.getSaldoConta() - valorSacado);
        System.out.println("Saque de R$ " + valorSacado + " realizado com sucesso.");
    }

    // pagarMensalidadeUsoConta()
    public void pagarMensalidadeUsoConta() {
        if (!this.isStatusConta()) {
            System.out.println("Não é possível pagar a mensalidade, pois a conta está fechada.");
            return;
        }
        if (this.getTipoConta() == null) {
            System.out.println("Tipo de conta não definido.");
            return;
        }
        double valorMensalidade;
        switch (this.getTipoConta()) {
            case "CC":
                valorMensalidade = 12.0;
                break;
            case "CP":
                valorMensalidade = 20.0;
                break;
            default:
                System.out.println("Tipo de conta inválido. Use CC ou CP.");
                return;
        }
        if (valorMensalidade > this.getSaldoConta()) {
            System.out.println("Saldo insuficiente para pagar a mensalidade.");
            return;
        }
        this.setSaldoConta(this.getSaldoConta() - valorMensalidade);
        System.out.println("Mensalidade de R$ " + valorMensalidade + " paga com sucesso.");
    }

    // fecharConta()
    public void fecharConta() {
        if (!this.isStatusConta()) {
            System.out.println("Esta conta já está fechada.");
            return;
        }
        if (this.getSaldoConta() > 0) {
            System.out.println("Não é possível fechar a conta. Ainda há saldo disponível: R$ " + this.getSaldoConta() + ".");
            return;
        }
        if (this.getSaldoConta() < 0) {
            System.out.println("Não é possível fechar a conta: há débito pendente (R$ " + this.getSaldoConta() + ").");
            return;
        }
        this.setStatusConta(false);
        System.out.println("Conta encerrada com sucesso.");
    }

    // Informações da Conta do Usuário
    public void informacoesConta(){
        System.out.println("Conta ativada: " + this.isStatusConta());
        System.out.println("Tipo de conta: " + this.getTipoConta());
        System.out.println("Nome do dono da conta: " + this.getNomeDonoConta());
        System.out.println("Nº da conta: " + this.getNumeroConta());
        System.out.println("Saldo da conta: R$ " + this.getSaldoConta());
        System.out.println("-----------------------------------------------------------");
        System.out.println();
    }
}