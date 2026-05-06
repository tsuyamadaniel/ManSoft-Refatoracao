public class ExtractVariable {
    // 1
    public void verificarAprovacao(double notaFinal, int frequencia, boolean fezRecuperacao) {
        boolean aprovadoPorNotaEFrequencia = notaFinal >= 6.0 && frequencia >= 75;
        boolean aprovadoPelaRecuperacao = fezRecuperacao && notaFinal >= 5.0 && frequencia >= 80;

        if (aprovadoPorNotaEFrequencia || aprovadoPelaRecuperacao) {
            System.out.println("Aluno aprovado");
        } else {
            System.out.println("Aluno reprovado");
        }
    }

    // 2
    public void verificarAcesso(boolean usuarioAtivo, boolean senhaCorreta, boolean admin, boolean bloqueado) {
        boolean usuarioComumValido = usuarioAtivo && senhaCorreta && !bloqueado;
        boolean adminValido = admin && senhaCorreta;

        if (usuarioComumValido || adminValido) {
            System.out.println("Acesso liberado");
        } else {
            System.out.println("Acesso negado");
        }
    }

    // 3
    public void avaliarEntrega(boolean entregouNoPrazo, double nota, boolean justificativaAceita) {
        boolean aprovadoNoPrazo = entregouNoPrazo && nota >= 6.0;
        boolean aprovadoComJustificativa = !entregouNoPrazo && justificativaAceita && nota >= 7.0;

        if (aprovadoNoPrazo || aprovadoComJustificativa) {
            System.out.println("Trabalho aceito");
        } else {
            System.out.println("Trabalho recusado");
        }
    }

    // 4
    public void verificarDesconto(double totalCompra, boolean clientePremium, int quantidadeItens) {
        boolean descontoPorVolume = totalCompra >= 300 && quantidadeItens >= 3;
        boolean descontoFidelidade = clientePremium && totalCompra >= 150;

        if (descontoPorVolume || descontoFidelidade) {
            System.out.println("Desconto aplicado");
        } else {
            System.out.println("Sem desconto");
        }
    }

    // 5
    public void verificarReserva(boolean salaDisponivel, int participantes, boolean eventoInstitucional) {
        boolean reservaNormalPossivel = salaDisponivel && participantes <= 40;
        boolean reservaEventoEspecial = eventoInstitucional && participantes <= 60;

        if (reservaNormalPossivel || reservaEventoEspecial) {
            System.out.println("Reserva permitida");
        } else {
            System.out.println("Reserva recusada");
        }
    }
}
