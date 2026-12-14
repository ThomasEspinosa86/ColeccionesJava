public class EjecutarTaller {
    public static void main(String[] args) {
        AdministradorBiblioteca biblioteca = new AdministradorBiblioteca();

        LibroBiblioteca libro1 = new LibroBiblioteca("BK-2024-001", "Clean Code", 2008, "Robert C. Martin", "978-0132350884");
        LibroBiblioteca libro2 = new LibroBiblioteca("BK-2024-002", "Effective Java", 2018, "Joshua Bloch", "978-0134685991");
        RevistaBiblioteca revista1 = new RevistaBiblioteca("RV-2024-001", "Java Magazine", 2024, 45, "Tecnología");
        RevistaBiblioteca revista2 = new RevistaBiblioteca("RV-2024-002", "Investigación y Ciencia", 2023, 12, "Ciencias");

        System.out.println("=== HashMap: catálogo ===");
        biblioteca.incorporarMaterial(libro1);
        biblioteca.incorporarMaterial(libro2);
        biblioteca.incorporarMaterial(revista1);
        biblioteca.incorporarMaterial(revista2);

        RecursoBibliografico encontrado = biblioteca.obtenerMaterial("BK-2024-001");
        if (encontrado != null) {
            encontrado.mostrarInfo();
        }

        RecursoBibliografico inexistente = biblioteca.obtenerMaterial("XX-0000-000");
        if (inexistente == null) {
            System.out.println("El código XX-0000-000 no existe en el catálogo");
        }

        System.out.println();
        System.out.println("=== ArrayList: lista de espera ===");
        libro1.setDisponible(false);
        libro1.mostrarInfo();
        biblioteca.encolarUsuario("BK-2024-001", "Ana");
        biblioteca.encolarUsuario("BK-2024-001", "Carlos");
        biblioteca.encolarUsuario("BK-2024-001", "Laura");
        System.out.println("Siguiente en espera: " + biblioteca.retirarSiguienteUsuario("BK-2024-001"));
        System.out.println("Siguiente en espera: " + biblioteca.retirarSiguienteUsuario("BK-2024-001"));

        System.out.println();
        System.out.println("=== HashSet: membresías ===");
        System.out.println("Registrar Ana: " + biblioteca.registrarUsuario("Ana"));
        System.out.println("Registrar Carlos: " + biblioteca.registrarUsuario("Carlos"));
        System.out.println("Registrar Laura: " + biblioteca.registrarUsuario("Laura"));
        boolean repetido = biblioteca.registrarUsuario("Ana");
        System.out.println("Registrar Ana otra vez: " + repetido);
        if (!repetido) {
            System.out.println("Ana ya tiene membresía activa");
        }
        System.out.println("¿thomas tiene membresía? " + biblioteca.usuarioEstaRegistrado("Carlos"));
        System.out.println("¿Pedro tiene membresía? " + biblioteca.usuarioEstaRegistrado("Pedro"));

        System.out.println();
        System.out.println("=== Polimorfismo: imprimirCatalogo() ===");
        biblioteca.imprimirCatalogo();
    }
}
