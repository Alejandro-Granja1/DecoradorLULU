package src;

public class ReemplazoPorPollo extends HamburguesaDecorador {

    public ReemplazoPorPollo(Hamburguesa hamburguesa) {
        super(hamburguesa);
    }

    @Override
    public String getDescripcion() {
        return hamburguesa.getDescripcion().replace("carne de burguer", "pollo");
    }

    @Override
    public double getPrecio() {
        // Supongamos que reemplazar la carne por pollo no cambia mucho el precio
        return hamburguesa.getPrecio() + 1000;
    }
}
