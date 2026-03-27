public class Main {
    public static void main(String[] args) {
        Carro meuCarro = new Carro();
        Moto minhaMoto = new Moto();


        meuCarro.ligar();
        meuCarro.ligar(true);


        minhaMoto.ligar();
        minhaMoto.ligar(false);
    }
}