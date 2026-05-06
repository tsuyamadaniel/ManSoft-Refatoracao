public class InlineMethod {

    // 1
    public void cadastrarParticipante(int idade) {
        if (idade >= 18) {
            System.out.println("Cadastro permitido");
        } else {
            System.out.println("Cadastro negado");
        }
    }

    // 2
    public void confirmarPedido(double total) {
        if (total >= 50) {
            System.out.println("Pedido confirmado");
        } else {
            System.out.println("Valor mínimo não atingido");
        }
    }

    // 3
    public void publicarResultado(double nota) {
        if (nota >= 6.0) {
            System.out.println("Resultado: aprovado");
        } else {
            System.out.println("Resultado: reprovado");
        }
    }

    // 4
    public void inscreverEmEvento(int participantes) {
        if (participantes <= 100) {
            System.out.println("Inscrição realizada");
        } else {
            System.out.println("Evento lotado");
        }
    }

    // 5
    public void exibirTipoFrete(double totalCompra) {
        if (totalCompra >= 200) {
            System.out.println("Frete grátis");
        } else {
            System.out.println("Frete pago");
        }
    }
}
