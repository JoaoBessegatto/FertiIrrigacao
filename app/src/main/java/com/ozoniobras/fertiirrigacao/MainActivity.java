package com.ozoniobras.fertiirrigacao;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.ozoniobras.fertiirrigacao.data.entity.Visita;
import com.ozoniobras.fertiirrigacao.data.repository.VisitaRepository;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        carregarVisitas();
        Button btnNovaVisita = findViewById(R.id.btnNovaVisita);

        btnNovaVisita.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, FormVisita.class);
            startActivity(intent);
        });

        Button btnVerTodas = findViewById(R.id.btnVerTodas);

        btnVerTodas.setOnClickListener(v -> {
            Intent intent = new Intent(this, ListaVisitasActivity.class);
            startActivity(intent);
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


    }
    private void carregarVisitas() {

        VisitaRepository repository = new VisitaRepository(this);

        LinearLayout container = findViewById(R.id.containerVisitas);

        container.removeAllViews();

        List<Visita> visitas = repository.listarUltimas();

        for (Visita v : visitas) {

            View item = getLayoutInflater().inflate(R.layout.item_visita, container, false);


            TextView cliente = item.findViewById(R.id.txtCliente);
            TextView propriedade = item.findViewById(R.id.txtPropriedade);
            TextView data = item.findViewById(R.id.txtData);

            View corSaida = item.findViewById(R.id.corSaida);
            View corCaixa = item.findViewById(R.id.corCaixa);
            View corBarra = item.findViewById(R.id.corBarra);

            cliente.setText(v.cliente);
            propriedade.setText(v.propriedade);
            data.setText(v.data);

            corSaida.setBackgroundResource(getCorOzoniio(v.ozonioSaida));

            corCaixa.setBackgroundResource(getCorOzoniio(v.ozonioCaixa));

            corBarra.setBackgroundResource(getCorOzoniio(v.ozonioBarra));

            item.setOnClickListener(view -> {
                Toast.makeText(this,
                        "Abrir visita: " + v.cliente,
                        Toast.LENGTH_SHORT).show();
            });

            container.addView(item);
        }
    }
    private int getCorOzoniio(int nivel) {

        switch (nivel) {

            case 0:
                return R.drawable.bg_oz0;

            case 1:
                return R.drawable.bg_oz1;

            case 2:
                return R.drawable.bg_oz2;

            case 3:
                return R.drawable.bg_oz3;

            default:
                return R.drawable.bg_oz0;
        }
    }
    @Override
    protected void onResume() {
        super.onResume();
        carregarVisitas();
    }
}