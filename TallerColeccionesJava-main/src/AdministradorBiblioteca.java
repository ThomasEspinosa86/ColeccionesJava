import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class AdministradorBiblioteca {
    private Map<String, RecursoBibliografico> materialesPorCodigo = new HashMap<>();
    private Map<String, List<String>> colaDeEspera = new HashMap<>();
    private Set<String> usuariosRegistrados = new HashSet<>();

    public void incorporarMaterial(RecursoBibliografico material) {
        materialesPorCodigo.put(material.getCodigo(), material);
    }

    public RecursoBibliografico obtenerMaterial(String codigo) {
        return materialesPorCodigo.get(codigo);
    }

    public void imprimirCatalogo() {
        for (Map.Entry<String, RecursoBibliografico> registro : materialesPorCodigo.entrySet()) {
            System.out.print(registro.getKey() + " -> ");
            registro.getValue().mostrarInfo();
        }
    }

    public void encolarUsuario(String codigoMaterial, String nombreUsuario) {
        if (!colaDeEspera.containsKey(codigoMaterial)) {
            colaDeEspera.put(codigoMaterial, new ArrayList<>());
        }
        colaDeEspera.get(codigoMaterial).add(nombreUsuario);
    }

    public String retirarSiguienteUsuario(String codigoMaterial) {
        List<String> usuariosEnCola = colaDeEspera.get(codigoMaterial);
        if (usuariosEnCola == null || usuariosEnCola.isEmpty()) {
            return null;
        }
        return usuariosEnCola.remove(0);
    }

    public boolean registrarUsuario(String nombreUsuario) {
        return usuariosRegistrados.add(nombreUsuario);
    }

    public boolean usuarioEstaRegistrado(String nombreUsuario) {
        return usuariosRegistrados.contains(nombreUsuario);
    }
}
