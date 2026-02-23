public class Menu {

    public static void main(String[] args) {

        ObjSilla[][] teatro = new ObjSilla[4][4];

        // Llenado manual de ejemplo
        int contador = 1;
        for (int f = 0; f < 4; f++) {
            for (int c = 0; c < 4; c++) {

                double precio = (int)(Math.random() * 100) + 1;
                teatro[f][c] = new ObjSilla(contador, f, precio);
                contador++;
            }
        }

        Metodo m = new Metodo();

        System.out.println("ANTES DE ORDENAR");
        m.mostrarTeatro(teatro);

        m.ordenarPorPrecio(teatro);

        System.out.println("\nDESPUÉS DE ORDENAR");
        m.mostrarTeatro(teatro);
    }
}