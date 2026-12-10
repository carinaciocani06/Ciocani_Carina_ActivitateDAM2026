package ro.ase.dam.seminar04_10762;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

@Database(entities = {Carte.class}, version=1)
public abstract class CarteDatabase extends RoomDatabase {
    public abstract CarteDAO carteDAO();
    private static CarteDatabase instance;

    public static synchronized CarteDatabase getInstance(Context context){
        if(instance == null){
            instance = Room.databaseBuilder(
                    context.getApplicationContext(),
                    CarteDatabase.class,
                    "CarteDatabase"
            ).allowMainThreadQueries().build();
        }
        return instance;
    }
}
