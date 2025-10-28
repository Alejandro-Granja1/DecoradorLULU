package src;

public class CarneDesmechada extends HamburguesaDecorador {

    public CarneDesmechada(Hamburguesa hamburguesa) {
        super(hamburguesa);
    }

    @Override
    public String getDescripcion() {
        return hamburguesa.getDescripcion() + ", con carne desmechada";
    }

    @Override
    public double getPrecio() {
        return hamburguesa.getPrecio() + 3500;
    }
}
