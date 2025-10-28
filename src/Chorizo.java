package src;

public class Chorizo extends HamburguesaDecorador {

    public Chorizo(Hamburguesa hamburguesa) {
        super(hamburguesa);
    }

    @Override
    public String getDescripcion() {
        return hamburguesa.getDescripcion() + ", con chorizo";
    }

    @Override
    public double getPrecio() {
        return hamburguesa.getPrecio() + 2500;
    }
}
