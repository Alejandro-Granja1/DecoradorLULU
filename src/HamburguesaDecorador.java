package src;

public abstract class HamburguesaDecorador implements Hamburguesa {
    protected Hamburguesa hamburguesa;

    public HamburguesaDecorador(Hamburguesa hamburguesa) {
        this.hamburguesa = hamburguesa;
    }

    @Override
    public String getDescripcion() {
        return hamburguesa.getDescripcion();
    }

    @Override
    public double getPrecio() {
        return hamburguesa.getPrecio();
    }
}
