public class Moto extends Veiculo {

    @Override
    public void ligar() {
        System.out.println("Moto: Dando a partida no pedal ou botão.");
    }

    public void ligar(boolean chavePresencial) {
        if (chavePresencial) {
            System.out.println("Moto: Sensor de presença ativo. Moto pronta para rodar!");
        } else {
            System.out.println("Moto: Sensor não detectado. Painel bloqueado.");
        }
    }
}