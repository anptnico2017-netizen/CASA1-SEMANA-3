package casa1;

public class Main {
    public static void main(String[] args) {
        Usuario u = new Usuario();
        u.setUsername("alexpazmino");
        u.setCorreo("alex@udla.edu.ec");
        u.setNivel(2);
        u.activar();

        u.setUsername("   ");
        u.setNivel(-4);

        System.out.println(u.getUsername() + " | " + u.getCorreo() + " | Nvl: " + u.getNivel() + " | Activo: " + u.isActivo());

        u.desactivar();
        System.out.println("Activo tras desactivar: " + u.isActivo());
    }
}
