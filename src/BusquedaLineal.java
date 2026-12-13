public class BusquedaLineal {
    public ResultadoBusqueda buscar(int[] datos, int objetivo) {
        long inicioTiempo = System.nanoTime();
        int comparaciones = 0;
        for (int i = 0; i < datos.length; i++) {
            comparaciones++;
            if (datos[i] == objetivo) {
                return new ResultadoBusqueda(i, comparaciones, System.nanoTime() - inicioTiempo);
            }
        }
        return new ResultadoBusqueda(-1, comparaciones, System.nanoTime() - inicioTiempo);
    }
}
