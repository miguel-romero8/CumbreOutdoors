package cl.cumbreoutdoors.dao;

import cl.cumbreoutdoors.model.EquipoArriendo;
import cl.cumbreoutdoors.model.Excursionista;
import java.util.List;

public interface EquipoArriendoDAO {
    List<EquipoArriendo> obtenerTodos() throws PersistenciaException;
    List<Excursionista> obtenerExcursionistas() throws PersistenciaException;
    void insertarExcursionista(Excursionista excursionista) throws PersistenciaException;
    void insertar(EquipoArriendo equipo) throws PersistenciaException;
    void actualizar(EquipoArriendo equipo) throws PersistenciaException;
    void eliminar(String codigo) throws PersistenciaException;
}
