package com.example.av2;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.example.av2.utils.NetworkUtils;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        if (!NetworkUtils.isOnline(this)) {
            new AlertDialog.Builder(this)
                    .setTitle(R.string.error_offline_title)
                    .setMessage(R.string.error_offline_message)
                    .setCancelable(false)
                    .setPositiveButton(R.string.btn_exit, (dialog, which) -> finishAffinity())
                    .show();
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.menu_add_type) {
            startActivity(new Intent(this, TipoActivity.class));
            return true;
        } else if (id == R.id.menu_add_breed) {
            startActivity(new Intent(this, RacaActivity.class));
            return true;
        } else if (id == R.id.menu_add_city) {
            startActivity(new Intent(this, CidadeActivity.class));
            return true;
        } else if (id == R.id.menu_add_animal) {
            startActivity(new Intent(this, AnimalActivity.class));
            return true;
        } else if (id == R.id.menu_search_animals) {
            startActivity(new Intent(this, AnimalSearchActivity.class));
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
