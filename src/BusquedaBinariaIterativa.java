public class BusquedaBinariaIterativa {
    public ResultadoBusqueda buscar(int[] datos, int objetivo) {
        long inicioTiempo = System.nanoTime();
        int comparaciones = 0;
        int inicio = 0;
        int fin = datos.length - 1;

        while (inicio <= fin) {
            int medio = inicio + (fin - inicio) / 2;
            comparaciones++;
            if (datos[medio] == objetivo) {
                return new ResultadoBusqueda(medio, comparaciones, System.nanoTime() - inicioTiempo);
            } else if (datos[medio] < objetivo) {
                inicio = medio + 1;
            } else {
                fin = medio - 1;
            }
        }
        return new ResultadoBusqueda(-1, comparaciones, System.nanoTime() - inicioTiempo);
    }
}
