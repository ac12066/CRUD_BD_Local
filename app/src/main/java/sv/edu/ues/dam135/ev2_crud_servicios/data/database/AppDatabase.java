package sv.edu.ues.dam135.ev2_crud_servicios.data.database;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import sv.edu.ues.dam135.ev2_crud_servicios.data.dao.ClienteDao;
import sv.edu.ues.dam135.ev2_crud_servicios.data.dao.ServicioDao;
import sv.edu.ues.dam135.ev2_crud_servicios.data.entities.Cliente;
import sv.edu.ues.dam135.ev2_crud_servicios.data.entities.Servicio;

@Database(entities = {Cliente.class, Servicio.class}, version = 1, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {

    private static volatile AppDatabase INSTANCE;

    public abstract ClienteDao clienteDao();
    public abstract ServicioDao servicioDao();

    public static AppDatabase getDatabase(final Context context) {
        if (INSTANCE == null) {
            synchronized (AppDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(
                                    context.getApplicationContext(),
                                    AppDatabase.class,
                                    "ev2_database"
                            ).fallbackToDestructiveMigration()
                            .build();
                }
            }
        }
        return INSTANCE;
    }
}
