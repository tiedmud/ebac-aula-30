import java.io.BufferedWriter;
import java.io.FileWriter;

public class Operacoes {
    public void adicionarAluno(Usuario aluno) throws Exception {
        BufferedWriter writer = null;

        try {
            writer = new BufferedWriter(new FileWriter("C:\\Users\\ricar\\IdeaProjects\\Aula27\\src\\alunos.dat", true));
            writer.write(aluno.toString());
            writer.newLine();
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
            throw e;
        } finally {
            writer.close();
        }
    }

    public void adicionarLivro(Livro livro) throws Exception {
        BufferedWriter writer = null;

        try {
            writer = new BufferedWriter(new FileWriter("C:\\Users\\ricar\\IdeaProjects\\Aula27\\src\\livros.dat", true));
            writer.write(livro.toString());
            writer.newLine();
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
            throw e;
        } finally {
            writer.close();
        }

    }
}
