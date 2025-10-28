package src;

public class CarneAdicional extends HamburguesaDecorador {

    public CarneAdicional(Hamburguesa hamburguesa) {
        super(hamburguesa);
    }

    @Override
    public String getDescripcion() {
        return hamburguesa.getDescripcion() + ", doble carne";
    }

    @Override
    public double getPrecio() {
        return hamburguesa.getPrecio() + 3000;
    }
}
