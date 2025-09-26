public class EditorVideo {

    public void exportar(String formato, Proyecto proyecto) {
        Render render = new Render(formato, proyecto); // Se crea pero no se guarda
        System.out.println("Proyecto exportado: " + proyecto.getNombre() +
                           " en formato " + render.getFormato());
    }
}
