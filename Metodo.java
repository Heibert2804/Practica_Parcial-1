public class Metodo {

    public void ordenarPorPrecio(ObjSilla[][] teatro) {

        for (int f = 0; f < teatro.length; f++) {

            // Burbuja en cada fila
            for (int i = 0; i < teatro[f].length - 1; i++) {
                for (int j = 0; j < teatro[f].length - 1 - i; j++) {

                    if (teatro[f][j].getPrecio() > teatro[f][j + 1].getPrecio()) {

                        ObjSilla temp = teatro[f][j];
                        teatro[f][j] = teatro[f][j + 1];
                        teatro[f][j + 1] = temp;
                    }
                }
            }
        }
    }

    public void mostrarTeatro(ObjSilla[][] teatro) {

        for (int f = 0; f < teatro.length; f++) {
            System.out.println("------ FILA " + f + " ------");

            for (int c = 0; c < teatro[f].length; c++) {
                teatro[f][c].mostrar();
            }
        }
    }
}
