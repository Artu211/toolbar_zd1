package com.example.toolbar1;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.graphics.Color;
import android.os.Bundle;
import android.text.Layout;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.Toolbar;

public class MainActivity extends AppCompatActivity {

    private TextView infoText;
    private View main;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        infoText = findViewById(R.id.infoText);
        main = findViewById(R.id.activity_main);
//        action_favourite = findViewById(R.id.action_favourite);
    }

    // 1. Metoda tworząca menu na ekranie
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.main_menu, menu); // Wskazujemy nasz plik XML
        return true; // Zwracamy true, żeby menu się wyświetliło
    }

    // 2. Metoda obsługująca kliknięcia w opcje
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        // Pobieramy ID klikniętego elementu
        int id = item.getItemId();

        if (id == R.id.action_settings) {
            Toast.makeText(this, "Wybrano Ustawienia", Toast.LENGTH_SHORT).show();
            return true;
        }
        else if (id == R.id.action_info) {
            if (infoText != null) {
                infoText.setText("Aplikacja stworzona przez: Jana Kowalskiego");
            } else {
                Toast.makeText(this, "Aplikacja stworzona przez: Jana Kowalskiego", Toast.LENGTH_SHORT).show();
            }
            return true;
        }
        else if (id == R.id.action_exit) {
            finish(); // Zamyka bieżącą aktywność (to nie zawsze = "ubij aplikację")
            return true;
        } else if (id == R.id.action_favourite) {
            Toast.makeText(this, "Dodano do ulubionych", Toast.LENGTH_SHORT).show();
        }
        else if(id == R.id.action_red){
            main.setBackgroundColor(Color.parseColor("#FF0000"));
        }
        else if(id == R.id.action_green){
            main.setBackgroundColor(Color.parseColor("#00FF00"));
        }
        else if(id == R.id.action_blue){
            main.setBackgroundColor(Color.parseColor("#0000FF"));
        }


        return super.onOptionsItemSelected(item);
    }
}