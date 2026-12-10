package ro.ase.dam.seminar04_10762;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

//CERINTA 0
@Dao
public interface CarteDAO {
    //CERINTA 1
    @Insert
    long insertCarte(Carte carte);

    //CERINTA 2
    @Query("SELECT * FROM Carte")
    List<Carte> getAllCarti();

    //CERINTA 3
    @Query("SELECT * FROM Carte WHERE titlu = :titlu LIMIT 1")
    Carte getCarteDupaTitlu(String titlu);

    //BONUS
    @Update
    void update(Carte carte);

    //CERINTA 4
    @Delete
    void delete(Carte carte);

    @Query("SELECT * FROM Carte WHERE esteDisponibila = 1")
    List<Carte> getCartiDisponibile();

    @Query("SELECT COUNT(*) FROM Carte")
    int getNumarCarti();
}
