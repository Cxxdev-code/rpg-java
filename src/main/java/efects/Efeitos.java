package efects;



public class Efeitos {
    // Códigos de cores ANSI para estilização
    public static final String RESET = "\u001B[0m";
    public static final String VERMELHO = "\u001B[31m";
    public static final String VERDE = "\u001B[32m";
    public static final String AMARELO = "\u001B[33m";
    public static final String AZUL = "\u001B[34m";
    public static final String ROXO = "\u001B[35m";
    public static final String CIANO = "\u001B[36m";
    public static final String CINZA = "\u001B[38;5;242m"; 
    public static final String APAGADO = "\u001B[2m";
    public static final String MARROM = "\u001B[38;5;94m";
    public static final String NOME_BRANCO = "\u001B[1;37m";

    // Método: Impressão lenta para criar suspense
    public static void printSlow(String text, int delay) throws InterruptedException {
        for (char c : text.toCharArray()) {
            System.out.print(c);
            Thread.sleep(delay);
        }
    }
    // Método: Barra de carregamento estilizada
    public static void loadingBar(int delay , int tamanho) throws InterruptedException {
        System.out.print("[");
        for (int i = 0; i < tamanho; i++) {
            Thread.sleep(delay);
            System.out.print("@");
        }
        System.out.println("]");
    }
    // Método: Limpar tela (funciona na maioria dos terminais)
    public static void limparTela() {
    try {
        if (System.getProperty("os.name").contains("Windows")) {
            new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
        } else {
            System.out.print("\033[H\033[2J");
            System.out.flush();
        }
    } catch (Exception e) {
        // Se falhar, apenas pula linhas
        for(int i = 0; i < 50; i++) System.out.println();
    }
}
    // Método: Pausa personalizada para controle de tempo
    public static void pause(int ms) {
    try {
        Thread.sleep(ms);
    } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
    }
}

}

