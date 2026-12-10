package ro.ase.dam.seminar04_10762;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.room.Room;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private static CarteDatabase database;

    //private static final int REQ_MODIFICA = 209;
    private static final int REQ_ADAUGA = 37;
    private static final int REQ_LISTA = 38;

    private TextView tvRezultat;
    private ArrayList<Carte> listaCarti = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        tvRezultat = findViewById(R.id.TV_rezultat);

        //cerinta 0
        database = CarteDatabase.getInstance(this);
    }

    public void deschideAdaugare(View view) {
        Intent intent = new Intent(getApplicationContext(), AdaugaCarte.class);
        startActivityForResult(intent, REQ_ADAUGA);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if(resultCode == RESULT_OK && data != null) {
            if(requestCode == REQ_ADAUGA) {
                /*Bundle b = data.getExtras();
                Carte carte = new Carte(
                        b.getString("titlu"),
                        b.getString("autor"),
                        b.getInt("an", 0),
                        b.getFloat("pret", 0f),
                        b.getBoolean("disponibila", false)
                );*/
                Carte carte = data.getParcelableExtra("carte");
                listaCarti.add(carte);
                //tvRezultat.setText(carte.toString()); aceasta era inainte de array list
                Toast.makeText(this, "Carte adaugata: " + carte.getTitlu(), Toast.LENGTH_SHORT).show();
            }

            if(requestCode == REQ_LISTA) {
                //listaCarti = (ArrayList<Carte>) data.getSerializableExtra("lista");
                listaCarti = data.getParcelableArrayListExtra("lista");
            }
        }
        afiseazaNumar();
    }

    //CERINTA 4
    private void afiseazaNumar(){
        int nrBD = database.carteDAO().getNumarCarti();
        tvRezultat.setText("Numar de carti in baza de date: " + nrBD);
    }

    public void deschideLista(View view) {
        Intent intent = new Intent(getApplicationContext(), ListaCarti.class);
        //intent.putExtra("lista",listaCarti);
        intent.putParcelableArrayListExtra("lista", listaCarti); //parcelable
        startActivityForResult(intent, REQ_LISTA);
    }

    public void deschideImagini(View view) {
        Intent intent = new Intent(getApplicationContext(), ImaginiCartiActivity.class);
        startActivity(intent);
    }

    //CERINTA 3
    public void cautaCarte(View view) {
        EditText etCautare = findViewById(R.id.ET_cautare);
        String titlu = etCautare.getText().toString();
        Carte carte = database.carteDAO().getCarteDupaTitlu(titlu);
        if(carte != null){
            Toast.makeText(this, "Gasita: " + carte, Toast.LENGTH_SHORT).show();
        } else{
            Toast.makeText(this, "Nu exista cartea cu titlul: " + titlu, Toast.LENGTH_SHORT).show();
        }
    }

    //CERINTA 4
    public void afiseazaDisponibile(View view) {
        List<Carte> disponibile = database.carteDAO().getCartiDisponibile();

        if(disponibile.isEmpty()){
            Toast.makeText(this, "Nu exista carti disponibile", Toast.LENGTH_SHORT).show();
            return;
        }

        String titluri = "";
        for(Carte c : disponibile){
            titluri+= c.getTitlu() + ", ";
        }
        Toast.makeText(this, "Disponibile: " + titluri, Toast.LENGTH_SHORT).show();
    }
}