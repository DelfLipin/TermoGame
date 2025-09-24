import java.util.*;

public class TermoGame {
    static String[] palavras = {
        "carta", "fazer", "piano", "amigo", "viver", "caixa", "pedra", "sonho", "plano", "certo",
        "carro", "livro", "gente", "tempo", "linha", "mundo", "porta", "terra", "nuvem", "preto",
        "verde", "casal", "amora", "perto", "luzir", "grito", "vento", "folha", "couro", "perna",
        "poder", "saber", "tocar", "olhar", "andar", "riram", "chora", "falar", "pedir",
        "nobre", "natal", "torre", "papel", "rural", "bicho", "pinto", "navio", "beber",
        "dança", "samba", "metal", "trono", "doido", "sorte", "firme", "abriu", "moeda", "festa",
        "vazio", "fraco", "forte", "rocha", "chuva", "fruto", "plena", "norte", "oeste",
        "leste", "ceder", "abrir", "morar", "ficar", "citar", "tomar", "volta", "gosta", "dente",
        "casco", "matar", "calar", "pisar", "velho", "novos", "seiva", "areia", "brisa",
        "cacto", "cobra", "selva", "flore", "campo", "rosto", "bolsa",
        "lente", "gruta", "sopro", "rumor", "troca", "pavio", "cervo", "tigre", "zebra",
        "galho", "sabor", "salas", "canto", "girar", "rodar",
        "fixar", "pular", "nadar", "cavar", "vagar", "beijo", "fruta", "corpo",
        "bando", "touro", "bravo", "ferro", "poema", "verso", "prosa", "autor",
        "notas", "claro", "fatos", "pente", "marca", "manta", "fundo", "frase",
        "chave", "coral", "lindo", "malas", "trapo", "tecer", "mocho",
        "lento", "rapaz", "massa", "lucro", "banho", "praia", "ondas", "costa", "porto", "passe",
        "farol", "ruina", "casar", "corte", "sobra", "tarde", "manha", "noite",
        "folga", "ritmo", "banda", "almas", "risos", "temor",
        "medos", "força", "cansa", "parar", "virar", "vozes", "ecoam", "sinos",
        "pátio", "ramos", "flores", "olhos", "dedos",
        "perna", "manto", "sábio", "lenda", "mitos", "conta",
        "trama", "conto", "seres", "faixa", "somar",
        "temas", "ideia", "raiva", "dores", "calor"

    };

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        String palavraSecreta = palavras[rand.nextInt(palavras.length)].toUpperCase();
        int tentativas = 6;
        int tamanho = palavraSecreta.length();

        System.out.println("🎯 Bem-vindo ao TERMO!");
        System.out.println("Adivinhe a palavra de " + tamanho + " letras. Você tem " + tentativas + " tentativas.");

        for (int t = 1; t <= tentativas; t++) {
            System.out.print("\nTentativa " + t + ": ");
            String chute = sc.nextLine().toUpperCase();

            if (chute.length() != tamanho) {
                System.out.println("⚠️ Digite exatamente " + tamanho + " letras.");
                t--; // não conta tentativa inválida
                continue;
            }

            // verifica acertos
            StringBuilder feedback = new StringBuilder();
            boolean[] usadas = new boolean[tamanho];

            for (int i = 0; i < tamanho; i++) {
                char c = chute.charAt(i);
                if (c == palavraSecreta.charAt(i)) {
                    feedback.append("[" + c + "]"); // verde
                    usadas[i] = true;
                } else if (palavraSecreta.contains(String.valueOf(c))) {
                    // verifica se já não foi usada
                    boolean marcou = false;
                    for (int j = 0; j < tamanho; j++) {
                        if (palavraSecreta.charAt(j) == c && !usadas[j]) {
                            feedback.append("(" + c + ")"); // amarelo
                            usadas[j] = true;
                            marcou = true;
                            break;
                        }
                    }
                    if (!marcou) feedback.append(" " + c + " "); // letra não conta
                } else {
                    feedback.append(" " + c + " "); // cinza (aqui só normal)
                }
            }

            System.out.println(feedback);

            if (chute.equals(palavraSecreta)) {
                System.out.println("\n🎉 Parabéns! Você acertou em " + t + " tentativas!");
                return;
            }
        }

        System.out.println("\n💀 Fim de jogo! A palavra era: " + palavraSecreta);

        
    }
}
