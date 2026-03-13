public class Motor {
    private boolean ligado;
    private int temperatura;
    private int giro;
    private final int potencia;

    public Motor(int potencia) {
        this.ligado = false;
        this.temperatura = 25;
        this.giro = 0;
        this.potencia = potencia;
    }

    public void ligar() {
        ligado = true;
        System.out.println("Motor ligado.");
    }

    public void desligar() {
        ligado = false;
        esfriar();
        giro = 0;
        System.out.println("Motor desligado.");
    }

    public void acelerarMotor() {
        giro += 1000;
        temperatura += 10;
    }

    public void reduzirGiro() {
        if (giro >= 1000) {
            giro -= 1000;
        } else {
            giro = 0;
        }
    }

    public void aquecer() {
        temperatura += 5;
    }

    public void esfriar() {
        temperatura = 25;
    }

    public boolean estaLigado() {
        return ligado;
    }

    public int getGiro() {
        return giro;
    }
}
