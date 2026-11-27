public class Dinossauro {

    int energia = 100;
    int velocidade = 50;
    int temperatura = 25;
    String humor = "Feliz";

    void pular() {
        energia -= 10;
        velocidade -= 5;
        humor = "Feliz";
    }

    void correr() {
        energia -= 20;
        velocidade -= 10;
        humor = "Feliz";
    }

    void comer() {
        energia += 20;
        velocidade -= 5;
        humor = "Feliz";
    }

    void cantar() {
        energia -= 10;
        humor = "Feliz";
    }

    void tomarSol() {
        velocidade += 10;
        temperatura += 5;
        humor = "Feliz";
    }

    void ficarNaSombra() {
        energia += 10;
        temperatura -= 5;
        humor = "Triste";
    }
}