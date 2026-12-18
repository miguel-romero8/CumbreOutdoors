package cl.cumbreoutdoors.repository;

import cl.cumbreoutdoors.dao.EquipoArriendoDAO;
import cl.cumbreoutdoors.dao.PersistenciaException;
import cl.cumbreoutdoors.model.EquipoArriendo;
import cl.cumbreoutdoors.model.Excursionista;

import java.util.Comparator;
import java.util.List;

public class ArriendoRepository {
    private final EquipoArriendoDAO dao;

    public ArriendoRepository(EquipoArriendoDAO dao) {
        this.dao = dao;
    }

    public List<EquipoArriendo> listarTodos() throws PersistenciaException {
        return dao.obtenerTodos();
    }

    public List<Excursionista> listarExcursionistas() throws PersistenciaException {
        return dao.obtenerExcursionistas();
    }

    public void guardarExcursionista(Excursionista excursionista) throws PersistenciaException {
        dao.insertarExcursionista(excursionista);
    }

    public void guardarEquipo(EquipoArriendo equipo) throws PersistenciaException {
        dao.insertar(equipo);
    }

    public void actualizarEquipo(EquipoArriendo equipo) throws PersistenciaException {
        dao.actualizar(equipo);
    }

    public void eliminarEquipo(String codigo) throws PersistenciaException {
        dao.eliminar(codigo);
    }

    /**
     * Variante R4: Calcula el total aplicando 10% de descuento si hay 3 o más equipos.
     */
    public double calcularTotalConDescuento(List<EquipoArriendo> equipos) {
        double subtotal = equipos.stream()
                .mapToDouble(EquipoArriendo::calcularValorArriendo)
                .sum();
        if (equipos.size() >= 3) {
            return subtotal * 0.90; // 10% de descuento
        }
        return subtotal;
    }

    /**
     * Cambio individual: Ordena la lista de mayor a menor valor de arriendo.
     */
    public List<EquipoArriendo> ordenarPorValorDescendente(List<EquipoArriendo> equipos) {
        return equipos.stream()
                .sorted(Comparator.comparingDouble(EquipoArriendo::calcularValorArriendo).reversed())
                .toList();
    }
}
