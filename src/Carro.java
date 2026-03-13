public class Carro {
    private int velocidade;
    private double combustivel;
    private final Motor motor;

    public Carro(double combustivelInicial, int potenciaMotor) {
        this.velocidade = 0;
        this.combustivel = combustivelInicial;
        this.motor = new Motor(potenciaMotor);
    }

    public void ligarCarro() {
        if (combustivel > 0) {
            motor.ligar();
        } else {
            System.out.println("Tanque vazio. Nao foi possivel ligar o carro.");
        }
    }

    public void acelerar() {
        if (!motor.estaLigado()) {
            System.out.println("O carro precisa estar ligado para acelerar.");
            return;
        }

        if (combustivel <= 0) {
            System.out.println("Sem combustivel para acelerar.");
            return;
        }

        velocidade += 10;
        combustivel -= 1;
        motor.acelerarMotor();
        System.out.println("Carro acelerou. Velocidade atual: " + velocidade + " km/h.");
    }

    public void frear() {
        if (velocidade > 0) {
            velocidade -= 10;
            if (velocidade < 0) {
                velocidade = 0;
            }
            motor.reduzirGiro();
            System.out.println("Carro freou. Velocidade atual: " + velocidade + " km/h.");
        } else {
            System.out.println("O carro ja esta parado.");
        }
    }

    public void desligarCarro() {
        if (velocidade == 0) {
            motor.desligar();
            System.out.println("Carro desligado.");
        } else {
            System.out.println("Pare o carro antes de desligar.");
        }
    }

    public void abastecer(double litros) {
        if (litros > 0) {
            combustivel += litros;
            System.out.println("Abastecimento realizado. Combustivel atual: " + combustivel + " litros.");
        } else {
            System.out.println("Informe uma quantidade valida para abastecer.");
        }
    }

    public boolean estaLigado() {
        return motor.estaLigado();
    }

    public boolean temCombustivel() {
        return combustivel > 0;
    }
}
