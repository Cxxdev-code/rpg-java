package models;
import efects.Efeitos;

public class Inimigo extends Personagem {

    private String somAtacar;

    private String somMorrer;

    private String somDefender;
    
    //construtor
    public Inimigo(String nome, String raca ,String arma, int forca, int defesa, String habilidade, int vida , int agilidade, int inteligencia) {

        setNome(nome);
        setVida(vida);
        setForca(forca);
        setDefesa(defesa);
        setHabilidade(habilidade);
        setRaca(raca);
        setArma(arma);
        setAgilidade(agilidade);
        setInteligencia(inteligencia);
    }

    public void setSom(String atacar , String defender , String morrer){

                //atacar
        this.somAtacar = atacar;

        //morrer
        this.somMorrer = morrer;

        //defender
        this.somDefender = defender;

        
    }



    public void som (String som)throws InterruptedException {
        if (som.equals("atacar")) {
                Efeitos.printSlow(this.getNome() + ": " + Efeitos.VERMELHO + this.somAtacar + "\n" + Efeitos.RESET, 40);
                Thread.sleep(500);
            }

        //morrer
        if (som.equals("morrer")) {
                Efeitos.printSlow(this.getNome() + ": " +Efeitos.CINZA + this.somMorrer + "\n" + Efeitos.RESET, 45);
                Thread.sleep(500);
        }

        //defender
        if (som.equals("defender")) {
                Efeitos.printSlow(this.getNome() + ": " + Efeitos.CIANO + this.somDefender+ "\n" + Efeitos.RESET, 40);
                Thread.sleep(500);
        }
    }
}
