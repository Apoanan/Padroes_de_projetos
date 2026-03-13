public class Main {
    public static void main(String[] args) {
        Carro carro = new Carro(10, 150);

        System.out.println("=== Encapsulamento com composicao ===");
        carro.ligarCarro();
        carro.acelerar();
        carro.frear();
        carro.desligarCarro();

        System.out.println("\n=== Tell, Don't Ask: exemplo incorreto ===");
        if (carro.temCombustivel() && carro.estaLigado()) {
            System.out.println("Main decidiu que o carro pode acelerar.");
        } else {
            System.out.println("Main perguntou demais ao objeto antes de agir.");
        }

        System.out.println("\n=== Tell, Don't Ask: exemplo correto ===");
        carro.abastecer(5);
        carro.ligarCarro();
        carro.acelerar();
    }
}
