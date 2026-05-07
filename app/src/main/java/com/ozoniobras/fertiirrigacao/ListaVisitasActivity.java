package com.ozoniobras.fertiirrigacao;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.ozoniobras.fertiirrigacao.data.entity.Visita;
import com.ozoniobras.fertiirrigacao.data.repository.VisitaRepository;

import java.util.List;

public class ListaVisitasActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lista_visitas);

        Button btnVoltar = findViewById(R.id.btnVoltar);

        btnVoltar.setOnClickListener(v -> {
            finish();
        });
        LinearLayout container = findViewById(R.id.containerTodasVisitas);

        VisitaRepository repository = new VisitaRepository(this);

        List<Visita> visitas = repository.listar();

        for (Visita v : visitas) {

            View item = getLayoutInflater().inflate(R.layout.item_visita, container, false);


            TextView cliente = item.findViewById(R.id.txtCliente);
            TextView propriedade = item.findViewById(R.id.txtPropriedade);
            TextView data = item.findViewById(R.id.txtData);

            Button btnVerMais = item.findViewById(R.id.btnVerMais);

            View corSaida = item.findViewById(R.id.corSaida);
            View corCaixa = item.findViewById(R.id.corCaixa);
            View corBarra = item.findViewById(R.id.corBarra);

            cliente.setText(v.cliente);
            propriedade.setText(v.propriedade);
            data.setText(v.data);

            corSaida.setBackgroundResource(getCorOzonio(v.ozonioSaida));

            corCaixa.setBackgroundResource(getCorOzonio(v.ozonioCaixa));

            corBarra.setBackgroundResource(getCorOzonio(v.ozonioBarra));

            btnVerMais.setOnClickListener(view -> {

            });

            container.addView(item);
        }
    }

    private int getCorOzonio(int nivel) {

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
}