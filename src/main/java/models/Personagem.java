package models;
import efects.Efeitos;


public class Personagem {
    
    //Dados
    private String nome;
    private String raca;
    private String arma = "Punhos";

    //Stats
    private int vida = 50;
    private int forca = 15;
    private int defesa = 6;
    private int agilidade = 5;
    private int inteligencia = 10;
    private String habilidade = "Golpe Forte";
    
    //Método: Exibição da ficha do personagem
    public void fichaPersonagem() {

        System.out.println("=================================");
        System.out.println("        FICHA DO PERSONAGEM      ");
        System.out.println("=================================");

        System.out.println(" Nome: " + this.nome);
        System.out.println(" Raça: " + this.raca);
        System.out.println(" Arma: " + this.arma);
        System.err.println("\n");

        System.out.println("----------- ATRIBUTOS -----------");
        System.out.println(" Vida         : " + this.vida);
        System.out.println(" Força        : " + this.forca);
        System.out.println(" Defesa       : " + this.defesa);
        System.out.println(" Agilidade    : " + this.agilidade);
        System.out.println(" Inteligência : " + this.inteligencia);

        System.out.println("\n------ HABILIDADE ESPECIAL ------");
        System.out.println(" " + this.habilidade);

        System.out.println("\n=================================");
    }

    // Método: Aplicação de bônus de raça
    public void bonusDeRaca(){
        switch(this.raca){
            case "Humano":
                this.agilidade += 5;
                this.inteligencia += 8;
                break;
            case "Elfo":
                this.agilidade += 10;
                this.inteligencia += 10;
                break;
            case "Anão":
                this.forca += 5;
                this.defesa += 15;
                break;
            case "Orc":
                this.forca += 15;
                this.vida += 10;
                this.inteligencia -= 8;
                break;
            default:
                break;
        }
    }

    public int arma(String arma) {
        switch (arma) {
            case "Galho":
                return 5;
            case "Espada":
                return 10;
            case "Machado":
                return 12;
            case "punhos":
                return 3;
            case "Arco":
                return 8;
            case "Garras":
                return 7;
            case null:
                return 0;
                
            default:
                return 0; // Sem arma ou arma desconhecida
        }
    }

    public int atacar(Personagem alvo, int dado , String tipo) throws InterruptedException {

        int dano = 0;
        String modo = tipo.equals("D") ? "defesa" : "ataque";
      

        if (dado == 20) {
            dano = (this.forca * 2 + arma(this.arma)) - alvo.getDefesa();
            Efeitos.printSlow(this.getNome() + " acerta um GOLPE CRÍTICO!\n", 50);
            Thread.sleep(500);

        } else if (dado >= 17) {
            dano = (this.forca + 6 + arma(this.arma)) - alvo.getDefesa();
            Efeitos.printSlow(this.getNome() + " ataca no ponto cego do " + alvo.getNome() + "!\n", 50);
            Thread.sleep(500);

        } else if (dado >= 14) {
            dano = (this.forca + 3 + arma(this.arma)) - alvo.getDefesa();
            Efeitos.printSlow(this.getNome() + " ataca com precisão em " + alvo.getNome() + "!\n", 50);
            Thread.sleep(500);

        } else if (dado >= 7) {
            dano = (this.forca + arma(this.arma) - alvo.getDefesa());
            Efeitos.printSlow(this.getNome() + " ataca!\n", 50);
            Thread.sleep(500);

        } else if (dado >= 5) {
            dano = (this.forca + arma(this.arma) - (this.forca / 2)) - alvo.getDefesa();
            Efeitos.printSlow(this.getNome() + " acerta por pouco!\n", 50);
            Thread.sleep(500);


        } else {
            int danoAuto = 5;
            Efeitos.printSlow(this.getNome() + " falha e se fere!\n", 50);
            this.vida -= danoAuto;
            Thread.sleep(500);

        }

        if (dano < 0) dano = 0;

        // 💥 aplica dano
        if (modo.equals("defesa")) {
            return dano;
        } else {
            alvo.setVida(alvo.getVida() - dano);
        }

        
        return dano;
    }


    public String barraDeVida(int vidaAtual, int vidaMaxima) {
    int tamanhoBarra = 20; // Define o tamanho da barra com base na vida máxima
    int vidaConvertida = (vidaAtual * tamanhoBarra) / vidaMaxima;

    StringBuilder barra = new StringBuilder();

    for (int i = 0; i < tamanhoBarra; i++) {
        if (i < vidaConvertida) {
            barra.append("█");
        } else {
            barra.append("-");
        }
    }

    return barra.toString();
    }


    public String estadoVida(int vidaAtual, int vidaMaxima) {
    double porcentagem = (double) vidaAtual / vidaMaxima;

    if (porcentagem > 0.7) {
        return Efeitos.VERDE + "Saudável" + Efeitos.RESET;
    } else if (porcentagem > 0.3) {
        return Efeitos.AMARELO + "Ferido" + Efeitos.RESET;
    } else {
        return Efeitos.VERMELHO + "Crítico" + Efeitos.RESET;
    }
    }

    public int usarHabilidade(Personagem alvo, int dado) throws InterruptedException {
        int dano = 0;
        String talento = this.habilidade != null ? this.habilidade : "Golpe Forte";

        switch (talento) {
            case "Corte Rápido":
                Efeitos.printSlow(this.getNome() + " usa Corte Rápido!\n", 50);
                Thread.sleep(500);
                dano = (this.forca + arma(this.arma) + 5) - alvo.getDefesa();
                break;
            case "Golpe Forte":
                Efeitos.printSlow(this.getNome() + " usa Golpe Forte!\n", 50);
                Thread.sleep(500);
                dano = (this.forca * 2 + arma(this.arma)) - alvo.getDefesa();
                break;
            case "Fúria Orc":
                Efeitos.printSlow(this.getNome() + " irrompe em Fúria Orc!\n", 50);
                Thread.sleep(500);
                dano = (this.forca * 2 + arma(this.arma) + (dado >= 15 ? 15 : 8)) - alvo.getDefesa();
                this.vida += 5;
                break;
            case "Chuva de Flechas":
                Efeitos.printSlow(this.getNome() + " lança uma Chuva de Flechas!\n", 50);
                Thread.sleep(500);
                dano = (this.forca + arma(this.arma) + 4) - alvo.getDefesa();
                if (dado >= 16) {
                    dano += 4;
                }
                break;
            case "Surto Arcano":
                Efeitos.printSlow(this.getNome() + " desencadeia um Surto Arcano!\n", 50);
                Thread.sleep(500);
                dano = (this.inteligencia + arma(this.arma) + 3) - alvo.getDefesa();
                if (dado >= 15) {
                    dano += this.inteligencia / 2;
                }
                break;
            case "Curar":
                Efeitos.printSlow(this.getNome() + " canaliza energia e se cura!\n", 50);
                Thread.sleep(500);
                int cura = 10 + (this.inteligencia / 2);
                this.vida += cura;
                dano = 0;
                break;
            case "Investida Bestial":
                Efeitos.printSlow(this.getNome() + " avança com uma Investida Bestial!\n", 50);
                Thread.sleep(500);
                dano = (this.forca + arma(this.arma) + 10) - alvo.getDefesa();
                if (dado < 8) {
                    this.vida -= 3;
                }
                break;
            default:
                Efeitos.printSlow(this.getNome() + " usa " + talento + "!\n", 50);
                Thread.sleep(500);
                dano = (this.forca + arma(this.arma) + (dado >= 15 ? 4 : 2)) - alvo.getDefesa();
                break;
        }

        if (dano < 0) {
            dano = 0;
        }

        alvo.setVida(alvo.getVida() - dano);
        return dano;
    }

    public boolean fugir(int dado) throws InterruptedException {
    Efeitos.printSlow(this.getNome() + " tenta bater em retirada!\n", 50);
    Thread.sleep(500);

    // Dificuldade para fugir: 12 ou mais no dado (ajustado pela agilidade)
    int testeFuga = dado + (this.agilidade / 2);

    if (dado == 20 || testeFuga >= 15) {
        Efeitos.printSlow(Efeitos.VERDE + this.getNome() + " conseguiu escapar com maestria!\n" + Efeitos.RESET, 50);
        return true;
    } else if (testeFuga >= 10) {
        Efeitos.printSlow(Efeitos.AMARELO + this.getNome() + " escapou por pouco, mas está exausto.\n" + Efeitos.RESET, 50);
        return true;
    } else {
        Efeitos.printSlow(Efeitos.VERMELHO + "Falha na fuga! " + this.getNome() + " tropeçou e continua no combate!\n" + Efeitos.RESET, 50);
        return false;
    }
    }


    public int defender(Personagem jogador ,Personagem inimigo , int dado) throws InterruptedException {
        int dano = inimigo.atacar(jogador, dado, "D");
        int danoReduzido = dano - this.defesa;
        if (danoReduzido < 0) danoReduzido = 0;
        jogador.setVida(jogador.getVida() - danoReduzido);
        Efeitos.printSlow(inimigo.getNome() + " deu " + dano + " de dano\n", 50);
        
        return danoReduzido;


    }




    // Getters e Setters
    public String getArma() {
        return arma;
    }


    public void setArma(String arma) {
        this.arma = arma;
    }

    public void setForca(int forca){
        this.forca = forca;
    }   
    
    public void setDefesa(int defesa){
        this.defesa = defesa;
    }
    
    public void setAgilidade(int agilidade){
        this.agilidade = agilidade;
    }
    
    public void setInteligencia(int inteligencia){
        this.inteligencia = inteligencia;
    }
 
    public void setVida(int vida){
        this.vida = vida;
    }
    
    public void setNome(String nome){
        this.nome = nome;
    }

    public void setRaca(String raca) {
        this.raca = raca;
        if (raca != null) {
            bonusDeRaca();
        }
    }

    public void setHabilidade(String habilidade){
        this.habilidade = habilidade;
    }

    public int getVida() {
        return vida;
    }

    public int getForca() {
        return forca;
    }
    
    public int getDefesa() {
        return defesa;
    }

    public int getAgilidade() {
        return agilidade;
    }

    public int getInteligencia() {
        return inteligencia;
    }

    public String getNome(){
        return nome;
    }

    public String getRaca(){
        return raca;
    }

    public String getHabilidade(){
        return habilidade;
    }

}