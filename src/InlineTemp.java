public class InlineTemp {

    // 1
    public void verificarMaioridade(int idade) {
        if (idade >= 18) {
            System.out.println("Pessoa maior de idade");
        } else {
            System.out.println("Pessoa menor de idade");
        }
    }

    // 2
    public void verificarMedia(double prova1, double prova2) {
        if (((prova1 + prova2) / 2) >= 6.0) {
            System.out.println("Aluno aprovado");
        } else {
            System.out.println("Aluno reprovado");
        }
    }

    // 3
    public void verificarEstoque(int quantidade) {
        if (quantidade < 10) {
            System.out.println("Estoque baixo");
        } else {
            System.out.println("Estoque suficiente");
        }
    }

    // 4
    public void verificarBonus(double salario) {
        if (salario < 2500) {
            System.out.println("Funcionário recebe bônus");
        } else {
            System.out.println("Funcionário não recebe bônus");
        }
    }

    // 5
    public void verificarProjeto(double notaDocumento, double notaApresentacao) {
        if ((notaDocumento * 0.6) + (notaApresentacao * 0.4) >= 7.0) {
            System.out.println("Projeto aprovado");
        } else {
            System.out.println("Projeto precisa de revisão");
        }
    }
}
