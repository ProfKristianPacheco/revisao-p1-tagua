import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ContaStreaming minhaConta = new ContaStreaming();
        Filme filme1 = new Filme();
        Filme filme2 = new Filme();
        Filme filme3 = new Filme();
        Scanner teclado = new Scanner(System.in);
        boolean continua;

        //chamando métodos para preencher as informações de conta e filmes
        preencheDadosConta("José da Silva", "Básico", minhaConta);
        preencheDadosFilme("Matrix", "Ação", 18, "Básico", filme1);
        preencheDadosFilme("Interestelar", "Ficção", 16, "Básico", filme2);
        preencheDadosFilme("Velozes e Furiosos Desafio em Tokyo", "Corrida", 16, "Premium", filme3);

        //exibindo as informações de conta do usuário e catálogo de filmes somente se a conta estiver ativa
        if(minhaConta.isContaAtiva()){
            System.out.println(minhaConta.exibirDadosConta());
            System.out.println(filme1.exibirInformacaoesFilme());
            System.out.println(filme2.exibirInformacaoesFilme());
            System.out.println(filme3.exibirInformacaoesFilme());
        }

        //ESTRUTURA DE REPETIÇÃO PARA VALIDAR O FILME INFORMADO
        do{
            System.out.print("Informe o filme que deseja assistir: ");
            String opcao = teclado.nextLine();
            //verifica se o usuário digitou um filme válido
            if(opcao.equalsIgnoreCase(filme1.getTitulo()) || opcao.equalsIgnoreCase(filme2.getTitulo()) || opcao.equalsIgnoreCase(filme3.getTitulo())){
                //agora que o filme é válido, verifica se foi o 1
                if(opcao.equalsIgnoreCase(filme1.getTitulo())){
                    //verifica se o filme pode ser assistido
                    if(validaFilmeEscolhido(filme1,minhaConta)){
                        System.out.println("Iniciando filme " + filme1.getTitulo());
                        continua = false;
                    }else{
                        System.out.println("Filme indisponível no seu catálogo!");
                        continua = true;
                    }
                    //agora que o filme é válido, verifica se foi o 2
                }else if(opcao.equalsIgnoreCase(filme2.getTitulo())){
                    //verifica se o filme pode ser assistido
                    if(validaFilmeEscolhido(filme2,minhaConta)){
                        System.out.println("Iniciando filme " + filme2.getTitulo());
                        continua = false;
                    }else{
                        System.out.println("Filme indisponível no seu catálogo!");
                        continua = true;
                    }
                    //se o filme é válido e não foi o 1 nem o 2, só pode ter sido o 3
                }else{
                    //verifica se o filme pode ser assistido
                    if(validaFilmeEscolhido(filme3,minhaConta)){
                        System.out.println("Iniciando filme " + filme3.getTitulo());
                        continua = false;
                    }else{
                        System.out.println("Filme indisponível no seu catálogo!");
                        continua = true;
                    }
                }
            }else{
                System.out.println("Filme inválido!");
                continua = true;
            }
        }while(continua);

    }

    //método para preencher os dados da conta
    public static void preencheDadosConta(String nomeTitular, String plano, ContaStreaming conta){
        conta.ativarConta();
        conta.setNomeTitular(nomeTitular);
        conta.setPlano(plano);
    }

    //método para preencher os dados de cada filme
    public static void preencheDadosFilme(String titulo, String genero, int classificacao, String plano, Filme filme){
        filme.setGenero(genero);
        filme.setTitulo(titulo);
        filme.setClassificacaoIndicativa(classificacao);
        filme.setPlano(plano);
    }

    //método para validar se cada filme pode ou não ser asssistido
    public static boolean validaFilmeEscolhido(Filme filme, ContaStreaming conta){
        if(conta.getPlano().equalsIgnoreCase("Premium")){
            return true;
        }else if(conta.getPlano().equalsIgnoreCase(filme.getPlano())){
            return true;
        }
        return false;
    }
}