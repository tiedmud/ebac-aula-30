import java.util.*;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Predicate;
import java.util.stream.Collectors;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws LivroIndisponivelException {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.printf("Boas-vindas ao sistema de gerenciamento de biblioteca!\n\n");

        Scanner scanner = new Scanner(System.in);

        String operacao = "";
        String operacao2 = "";
        String operacao3 = "";
        String operacao4 = "";
        String operacao5 = "";
        String operacao6 = "";
        String operacao7 = "";

        List<Livro> livros = new ArrayList<Livro>();
        Livro livro = null;

        List<Usuario> alunos = new ArrayList<Usuario>();
        Usuario aluno = null;

        boolean achouAluno = false;
        boolean achouLivro = false;

        Operacoes operacoes = new Operacoes();

        do {
            System.out.printf("Digite a operação:\n1 - Livros\n2 - Alunos\n3 - Empréstimo\n4 - Devolução\n5 - Sair\n");
            operacao = scanner.nextLine();

            switch (operacao) {
                case "1":
                    do {
                        System.out.printf("Digite a operação:\n1 - Cadastrar livro\n2 - Exibir livros\n3 - Buscar livro\n4 - Sair\n");
                        operacao2 = scanner.nextLine();

                        switch (operacao2) {
                            case "1":
                                livro = new Livro();
                                livro.setId(UUID.randomUUID().toString());

                                System.out.printf("Digite o título do livro:\n");
                                String titulo = scanner.nextLine();
                                livro.setTitulo(titulo);

                                System.out.printf("Digite o autor do livro:\n");
                                String autor = scanner.nextLine();
                                livro.setAutor(autor);

                                System.out.printf("Digite o ano de publicação:\n");
                                int ano = scanner.nextInt();
                                scanner.nextLine();
                                livro.setAno(ano);
                                livro.setDisponivel(true);

                                livros.add(livro);
                            break;

                            case "2":
                                do {
                                    System.out.printf("Digite a operação:\n1 - Título\n2 - Ano\n3 - Autor\n4 - Sair\n");
                                    operacao7 = scanner.nextLine();

                                    switch (operacao7) {
                                        case "1":
                                            livros.sort(Comparator.comparing(Livro::getTitulo));
                                            System.out.println(livros.toString());
                                        break;

                                        case "2":
                                            livros.sort(Comparator.comparingInt(Livro::getAno));
                                            System.out.println(livros.toString());
                                        break;

                                        case "3":
                                            List<Livro> listaLivros = new ArrayList<Livro>();
                                            listaLivros = livros.stream()
                                                    .sorted((l1, l2) -> l1.getAutor().compareTo(l2.getAutor()))
                                                    .collect(Collectors.toList());
                                            System.out.println(listaLivros.toString());
                                        break;

                                        default:
                                        break;
                                    }
                                } while (operacao7.equals("1") || operacao7.equals("2") || operacao7.equals("3"));
                            break;

                            case "3":
                                do {
                                    System.out.printf("Digite a operação:\n1 - Continuar\n2 - Sair\n");
                                    operacao6 = scanner.nextLine();

                                    switch (operacao6) {
                                        case "1":
                                            System.out.printf("Digite o título do livro:\n");
                                            String tituloBusca = scanner.nextLine();

                                            Predicate<Livro> livrosPredicate = l -> l.getTitulo().toLowerCase().contains(tituloBusca.toLowerCase());
                                            List<Livro> listaLivro = livros.stream().filter(livrosPredicate).collect(Collectors.toList());

                                            System.out.println(listaLivro.toString());
                                        break;
                                        default:
                                        break;
                                    }
                                } while (operacao6.equals("1"));
                            break;

                            default:
                            break;
                        }
                    } while (operacao2.equals("1") || operacao2.equals("2") || operacao2.equals("3"));
                break;

                case "2":
                    do {
                        System.out.printf("Digite a operação:\n1 - Matricular aluno\n2 - Exibir alunos\n3 - Buscar por e-mail\n4 - Sair\n");
                        operacao3 = scanner.nextLine();

                        switch (operacao3) {
                            case "1":
                                aluno = new Usuario();
                                aluno.setMatricula(UUID.randomUUID().toString());

                                System.out.printf("Digite o nome do aluno:\n");
                                String nome = scanner.nextLine();
                                aluno.setNome(nome);

                                System.out.printf("Digite o e-mail do aluno:\n");
                                String email = scanner.nextLine();
                                aluno.setEmail(email);

                                alunos.add(aluno);

                                try {
                                    operacoes.adicionarAluno(aluno);
                                } catch (Exception e) {
                                    e.printStackTrace();
                                }
                            break;

                            case "2":
                                for (Usuario aluno2 : alunos) {
                                    System.out.println(aluno2.toString());
                                }
                            break;

                            case "3":
                                System.out.printf("Digite o e-mail:\n");
                                String emailEscolhido = scanner.nextLine();

                                List<String> listaUsuariosLower = alunos.stream().map(s -> s.getEmail().toLowerCase()).collect(Collectors.toList());

                                Optional<String> result = listaUsuariosLower.stream().filter(u -> u.equals(emailEscolhido.toLowerCase())).findFirst();

                                AtomicReference<List<Usuario>> listaUsuariosEscolhidos = new AtomicReference<>(new ArrayList<Usuario>());

                                result.ifPresentOrElse(
                                        value -> {
                                            listaUsuariosEscolhidos.set(alunos.stream().filter(u -> u.getEmail().equals(value)).collect(Collectors.toList()));
                                        },
                                        () -> System.out.println("Valor não encontrado.")
                                );

                                System.out.println(listaUsuariosEscolhidos.toString());
                            break;

                            default:
                            break;
                        }
                    } while (operacao3.equals("1") || operacao3.equals("2") || operacao3.equals("3"));
                break;

                case "3":
                    do {
                        System.out.printf("Digite a operação:\n1 - Continuar\n2 - Sair\n");
                        operacao4 = scanner.nextLine();

                        switch (operacao4) {
                            case "1":
                                System.out.printf("Digite o nome do aluno:\n");
                                String nome = scanner.nextLine();

                                Usuario alunoEscolhido = new Usuario();
                                achouAluno = false;

                                for (Usuario aluno2 : alunos) {
                                    if (aluno2.getNome().equals(nome)) {
                                        alunoEscolhido = aluno2;
                                    }
                                }

                                System.out.printf("Aluno matriculado.\n");

                                System.out.printf("Digite o título do livro:\n");
                                String titulo = scanner.nextLine();

                                Livro livroEscolhido = new Livro();
                                achouLivro = false;

                                for (Livro livro2 : livros) {
                                    if (livro2.getTitulo().equals(titulo)) {
                                        if (!livro2.isDisponivel()) {
                                            throw new LivroIndisponivelException("Livro indisponível.");
                                        } else {
                                            achouLivro = true;
                                            livroEscolhido = livro2;
                                            livro2.setDisponivel(false);
                                            alunoEscolhido.setLivros(livro2);
                                        }
                                    }
                                }

                                System.out.printf(alunoEscolhido.toString());
                            break;

                            default:
                            break;
                        }
                    } while (operacao4.equals("1"));
                break;

                case "4":
                    do {
                        System.out.printf("Digite a operação:\n1 - Continuar\n2 - Sair\n");
                        operacao5 = scanner.nextLine();

                        switch (operacao5) {
                            case "1":
                                System.out.printf("Digite o nome do aluno:\n");
                                String nome = scanner.nextLine();

                                Usuario alunoEscolhido = new Usuario();
                                achouAluno = false;

                                for (Usuario aluno2 : alunos) {
                                    if (aluno2.getNome().equals(nome)) {
                                        alunoEscolhido = aluno2;
                                    }
                                }

                                System.out.printf("Aluno matriculado.\n");

                                System.out.printf("Digite o título do livro:\n");
                                String titulo = scanner.nextLine();

                                Livro livroEscolhido = new Livro();
                                achouLivro = false;

                                for (Livro livro2 : livros) {
                                    if (livro2.getTitulo().equals(titulo)) {
                                        achouLivro = true;
                                        livroEscolhido = livro2;
                                        livro2.setDisponivel(true);
                                        alunoEscolhido.removerLivro(livro2);
                                    }
                                }

                                System.out.printf(alunoEscolhido.toString() + "\n");
                            break;

                            default:
                            break;
                        }
                    } while (operacao5.equals("1"));
                break;

                default:
                break;
            }
        } while (operacao.equals("1") || operacao.equals("2") || operacao.equals("3") || operacao.equals("4"));
    }
}