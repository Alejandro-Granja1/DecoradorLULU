package src;

public class Main {
    public static void main(String[] args) {

        // Hamburguesa Tradicional
        Hamburguesa tradicional = new Tocineta(new HamburguesaSencilla());
        mostrar(tradicional, "Tradicional");

        // Choriburguer
        Hamburguesa choriburguer = new Chorizo(new Tocineta(new HamburguesaSencilla()));
        mostrar(choriburguer, "Choriburguer");

        // Jumbo
        Hamburguesa jumbo = new PolloDesmechado(new CarneDesmechada(new Tocineta(new HamburguesaSencilla())));
        mostrar(jumbo, "Jumbo");

        // Especial de Pollo
        Hamburguesa especialPollo = new Tocineta(new ReemplazoPorPollo(new HamburguesaSencilla()));
        mostrar(especialPollo, "Especial de Pollo");

        // Choriyumbo
        Hamburguesa choriyumbo = new Chorizo(new PolloDesmechado(new CarneDesmechada(new Tocineta(new HamburguesaSencilla()))));
        mostrar(choriyumbo, "Choriyumbo");
    }

    public static void mostrar(Hamburguesa hamburguesa, String nombre) {
        System.out.println("🍔 " + nombre);
        System.out.println("Descripción: " + hamburguesa.getDescripcion());
        System.out.println("Precio: $" + hamburguesa.getPrecio());
        System.out.println("-----------------------------------");
    }
}
