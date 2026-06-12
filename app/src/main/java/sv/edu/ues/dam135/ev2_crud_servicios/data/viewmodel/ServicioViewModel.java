package sv.edu.ues.dam135.ev2_crud_servicios.data.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import java.util.List;

import sv.edu.ues.dam135.ev2_crud_servicios.data.entities.Servicio;
import sv.edu.ues.dam135.ev2_crud_servicios.data.repository.ServicioRepository;

public class ServicioViewModel extends AndroidViewModel {

    private final ServicioRepository repository;

    public ServicioViewModel(@NonNull Application application) {
        super(application);
        repository = new ServicioRepository(application);
    }

    public LiveData<List<Servicio>> obtenerPorCliente(int clienteId) {
        return repository.obtenerPorCliente(clienteId);
    }

    public void insertar(Servicio servicio) {
        repository.insertar(servicio);
    }

    public void actualizar(Servicio servicio) {
        repository.actualizar(servicio);
    }

    public void eliminar(Servicio servicio) {
        repository.eliminar(servicio);
    }

    public String obtenerEstado(int id) {
        return repository.obtenerEstado(id);
    }

    public LiveData<List<Servicio>> obtenerTodos() {
        return repository.obtenerTodos();
    }

    public LiveData<Integer> contarServiciosDeCliente(int clienteId) {
        return repository.contarServiciosDeCliente(clienteId);
    }

}
