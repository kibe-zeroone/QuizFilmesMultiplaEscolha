import java.util.Scanner;

public class QuizFilmesMultiplaEscolha {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        int score = 0;
        String resposta;

        System.out.println("===== QUIZ: FILMES QUE MARCARAM GERAÇÕES =====");
        System.out.println("Responda digitando a letra (A, B, C ou D)");
        System.out.println();

        // 1
        System.out.println("1) De qual filme é a frase: “Luke, eu sou seu pai”?");
        System.out.println("A) Star Wars: O Império Contra-Ataca");
        System.out.println("B) Star Wars: Uma Nova Esperança");
        System.out.println("C) Rogue One");
        System.out.println("D) Star Wars: A Ameaça Fantasma");
        resposta = input.nextLine();
        if(resposta.equalsIgnoreCase("A")) score++;

        // 2
        System.out.println("2) Qual foi o primeiro longa totalmente feito em animação CGI?");
        System.out.println("A) Vida de Inseto");
        System.out.println("B) Toy Story");
        System.out.println("C) Procurando Nemo");
        System.out.println("D) Shrek");
        resposta = input.nextLine();
        if(resposta.equalsIgnoreCase("B")) score++;

        // 3
        System.out.println("3) Qual o nome do personagem de Leonardo DiCaprio em Titanic?");
        System.out.println("A) Jack Dawson");
        System.out.println("B) William Thorne");
        System.out.println("C) Henry Collins");
        System.out.println("D) John Carter");
        resposta = input.nextLine();
        if(resposta.equalsIgnoreCase("A")) score++;

        // 4
        System.out.println("4) Qual filme ganhou o Oscar de Melhor Filme em 1998?");
        System.out.println("A) Gladiador");
        System.out.println("B) Forrest Gump");
        System.out.println("C) Titanic");
        System.out.println("D) O Paciente Inglês");
        resposta = input.nextLine();
        if(resposta.equalsIgnoreCase("C")) score++;

        // 5
        System.out.println("5) Em qual filme Heath Ledger interpretou o Coringa?");
        System.out.println("A) Batman Begins");
        System.out.println("B) Esquadrão Suicida");
        System.out.println("C) Batman: O Cavaleiro das Trevas");
        System.out.println("D) Coringa");
        resposta = input.nextLine();
        if(resposta.equalsIgnoreCase("C")) score++;

        // 6
        System.out.println("6) Qual é a franquia de maior bilheteria da história?");
        System.out.println("A) Harry Potter");
        System.out.println("B) Universo Cinematográfico da Marvel");
        System.out.println("C) Star Wars");
        System.out.println("D) Velozes e Furiosos");
        resposta = input.nextLine();
        if(resposta.equalsIgnoreCase("B")) score++;

        // 7
        System.out.println("7) Quem dirigiu a trilogia O Senhor dos Anéis?");
        System.out.println("A) George Lucas");
        System.out.println("B) Christopher Nolan");
        System.out.println("C) Peter Jackson");
        System.out.println("D) Quentin Tarantino");
        resposta = input.nextLine();
        if(resposta.equalsIgnoreCase("C")) score++;

        // RESULTADO FINAL
        System.out.println("\n===== RESULTADO FINAL =====");
        System.out.println("Você fez " + score + " pontos de 7 possíveis.");

        if(score == 7) System.out.println("🎉 Perfeito! Você é um verdadeiro mestre do cinema!");
        else if(score >= 4) System.out.println("👍 Mandou bem! Mas dá pra melhorar!");
        else System.out.println("📚 Hora de maratonar alguns filmes clássicos!");

        input.close();
    }
}
