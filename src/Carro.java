public class Carro extends Veiculo {

    @Override
    public void ligar() {
        System.out.println("Carro: Girando a chave e ligando o motor V8.");
    }

    public void ligar(boolean chavePresencial) {
        if (chavePresencial) {
            System.out.println("Carro: Chave detectada! Ligando pelo botão Start/Stop.");
        } else {
            System.out.println("Carro: Chave não encontrada. Aproxime a chave.");
        }
    }
}