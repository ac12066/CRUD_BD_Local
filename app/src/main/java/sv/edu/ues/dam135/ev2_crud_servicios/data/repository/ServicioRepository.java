package sv.edu.ues.dam135.ev2_crud_servicios.data.repository;

import android.app.Application;

import androidx.lifecycle.LiveData;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import sv.edu.ues.dam135.ev2_crud_servicios.data.dao.ServicioDao;
import sv.edu.ues.dam135.ev2_crud_servicios.data.database.AppDatabase;
import sv.edu.ues.dam135.ev2_crud_servicios.data.entities.Servicio;

public class ServicioRepository {

    private final ServicioDao servicioDao;
    private final ExecutorService executorService;

    public ServicioRepository(Application application) {
        AppDatabase db = AppDatabase.getDatabase(application);
        servicioDao = db.servicioDao();
        executorService = Executors.newSingleThreadExecutor();
    }

    public LiveData<List<Servicio>> obtenerPorCliente(int clienteId) {
        return servicioDao.obtenerPorCliente(clienteId);
    }

    public void insertar(Servicio servicio) {
        executorService.execute(() -> servicioDao.insertar(servicio));
    }

    public void actualizar(Servicio servicio) {
        executorService.execute(() -> servicioDao.actualizar(servicio));
    }

    public void eliminar(Servicio servicio) {
        executorService.execute(() -> servicioDao.eliminar(servicio));
    }

    public String obtenerEstado(int id) {
        return servicioDao.obtenerEstado(id);
    }

    public LiveData<List<Servicio>> obtenerTodos() {
        return servicioDao.obtenerTodos();
    }

    public LiveData<Integer> contarServiciosDeCliente(int clienteId) {
        return servicioDao.contarServiciosDeCliente(clienteId);
    }

}
