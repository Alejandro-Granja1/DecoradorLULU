package src;

public class Tocineta extends HamburguesaDecorador {

    public Tocineta(Hamburguesa hamburguesa) {
        super(hamburguesa);
    }

    @Override
    public String getDescripcion() {
        return hamburguesa.getDescripcion() + ", con tocineta";
    }

    @Override
    public double getPrecio() {
        return hamburguesa.getPrecio() + 2000;
    }
}
