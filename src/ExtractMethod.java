public class ExtractMethod {
    // 1
    public void emitirRecibo(String cliente, int quantidade, double precoUnitario) {
        double total = calcularTotal(quantidade, precoUnitario);
        imprimirDetalhes(cliente, quantidade, precoUnitario, total);
        validarValorCompra(total);
    }

    private double calcularTotal(int quantidade, double precoUnitario) {
        double subtotal = quantidade * precoUnitario;
        return subtotal + (subtotal * 0.10);
    }

    private void imprimirDetalhes(String cliente, int qte, double preco, double total) {
        System.out.println("Cliente: " + cliente);
        System.out.println("Total: R$ " + total);
    }

    private void validarValorCompra(double total) {
        System.out.println(total > 500 ? "Compra de alto valor" : "Compra comum");
    }

    // 2
    public void processarMatricula(String aluno, int disciplinas, boolean bolsista) {
        double valorBase = disciplinas * 120.0;
        double desconto = calcularDesconto(valorBase, bolsista);
        double valorFinal = valorBase - desconto;

        imprimirDadosMatricula(aluno, disciplinas, valorBase, desconto, valorFinal);
        verificarNecessidadePagamento(valorFinal);
    }

    private double calcularDesconto(double base, boolean bolsista) {
        return bolsista ? base * 0.4 : 0;
    }

    private void imprimirDadosMatricula(String a, int d, double vB, double desc, double vF) {
        System.out.println("Aluno: " + a + "\nValor final: R$ " + vF); // Resumo para brevidade
    }

    private void verificarNecessidadePagamento(double valor) {
        System.out.println(valor == 0 ? "Matrícula gratuita" : "Pagamento necessário");
    }


    // 3
    public void gerarRelatorioFuncionario(String nome, int horas, double valorHora) {
        double bruto = horas * valorHora;
        double desconto = bruto * 0.08;
        double liquido = bruto - desconto;

        imprimirRelatorio(nome, horas, valorHora, bruto, desconto, liquido);
        classificarFaixaSalarial(liquido);
    }

    private void classificarFaixaSalarial(double liquido) {
        System.out.println(liquido >= 3000 ? "Faixa salarial alta" : "Faixa salarial comum");
    }

    private void imprimirRelatorio(String n, int h, double v, double b, double d, double l) {
        System.out.println("Funcionário: " + n + " | Salário Líquido: R$ " + l);
    }

    // 4
    public void finalizarVenda(String produto, int quantidade, double preco, boolean entregaExpressa) {
        double subtotal = quantidade * preco;
        double frete = calcularFrete(entregaExpressa);
        double total = subtotal + frete;

        imprimirVenda(produto, quantidade, preco, frete, total);
        exibirTipoEntrega(entregaExpressa);
    }

    private double calcularFrete(boolean expressa) {
        return expressa ? 40 : 20;
    }

    private void exibirTipoEntrega(boolean expressa) {
        System.out.println(expressa ? "Entrega expressa selecionada" : "Entrega comum selecionada");
    }

    private void imprimirVenda(String p, int q, double pr, double f, double t) {
        System.out.println("Produto: " + p + " | Total: R$ " + t);
    }

    // 5
    public void avaliarEmprestimo(String cliente, double renda, double valorSolicitado) {
        double limite = renda * 0.3;
        double parcela = valorSolicitado / 12;

        imprimirDadosEmprestimo(cliente, renda, valorSolicitado, parcela, limite);
        decidirAprovacao(parcela, limite);
    }

    private void decidirAprovacao(double parcela, double limite) {
        System.out.println(parcela <= limite ? "Empréstimo aprovado" : "Empréstimo negado");
    }

    private void imprimirDadosEmprestimo(String c, double r, double v, double p, double l) {
        System.out.println("Cliente: " + c + " | Parcela: R$ " + p);
    }
}
