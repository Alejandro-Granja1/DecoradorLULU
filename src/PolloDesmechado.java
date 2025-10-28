package src;

public class PolloDesmechado extends HamburguesaDecorador {

    public PolloDesmechado(Hamburguesa hamburguesa) {
        super(hamburguesa);
    }

    @Override
    public String getDescripcion() {
        return hamburguesa.getDescripcion() + ", con pollo desmechado";
    }

    @Override
    public double getPrecio() {
        return hamburguesa.getPrecio() + 3000;
    }
}
