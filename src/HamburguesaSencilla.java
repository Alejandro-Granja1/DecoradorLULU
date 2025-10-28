package src;

public class HamburguesaSencilla implements Hamburguesa {

    @Override
    public String getDescripcion() {
        return "Hamburguesa sencilla (pan, carne de burguer, cebolla caramelizada, queso, jamón, lechuga y ripido)";
    }

    @Override
    public double getPrecio() {
        return 12000; // Precio base
    }
}
