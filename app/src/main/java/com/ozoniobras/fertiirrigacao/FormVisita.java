package com.ozoniobras.fertiirrigacao;



import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.ozoniobras.fertiirrigacao.data.entity.Visita;
import com.ozoniobras.fertiirrigacao.data.repository.VisitaRepository;
import com.ozoniobras.fertiirrigacao.databinding.ActivityFormVisitaBinding;

import java.util.Calendar;

public class FormVisita extends AppCompatActivity {
    private ActivityFormVisitaBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityFormVisitaBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        VisitaRepository repository = new VisitaRepository(this);

        binding.editData.setOnClickListener(v -> {
            Calendar cal = Calendar.getInstance();

            DatePickerDialog dialog = new DatePickerDialog(this,
                    (view, year, month, day) -> {
                        String data = day + "/" + (month+1) + "/" + year;
                        binding.editData.setText(data);
                    },
                    cal.get(Calendar.YEAR),
                    cal.get(Calendar.MONTH),
                    cal.get(Calendar.DAY_OF_MONTH)
            );

            dialog.show();
        });

        binding.editHora.setOnClickListener(v -> {
            Calendar cal = Calendar.getInstance();

            TimePickerDialog dialog = new TimePickerDialog(this,
                    (view, hour, minute) -> {
                        String hora = String.format("%02d:%02d", hour, minute);
                        binding.editHora.setText(hora);
                    },
                    cal.get(Calendar.HOUR_OF_DAY),
                    cal.get(Calendar.MINUTE),
                    true
            );

            dialog.show();
        });

        binding.btnSalvar.setOnClickListener(v -> {

            Visita visita = new Visita();

            visita.cliente = binding.editCliente.getText().toString();
            visita.propriedade = binding.editPropriedade.getText().toString();
            visita.responsavel = binding.editResponsavel.getText().toString();
            visita.data = binding.editData.getText().toString();
            visita.hora = binding.editHora.getText().toString();

            visita.volume = parseDouble(R.id.editVolume);
            visita.vazao = parseDouble(R.id.editVazao);
            visita.tempo = binding.editTempo.getText().toString();

            visita.phSaida = parseDouble(R.id.editPhSaida);
            visita.tempSaida = parseDouble(R.id.editTempSaida);

            RadioGroup radioSaida = findViewById(R.id.radioOzonioSaida);
            int saidaId = radioSaida.getCheckedRadioButtonId();

            if (saidaId == R.id.ozSaida0) visita.ozonioSaida = 0;
            else if (saidaId == R.id.ozSaida1) visita.ozonioSaida = 1;
            else if (saidaId == R.id.ozSaida2) visita.ozonioSaida = 2;
            else if (saidaId == R.id.ozSaida3) visita.ozonioSaida = 3;

            visita.phCaixa = parseDouble(R.id.editPhCaixa);
            visita.tempCaixa = parseDouble(R.id.editTempCaixa);

            RadioGroup radioCaixa = findViewById(R.id.radioOzonioCaixa);
            int caixaId = radioCaixa.getCheckedRadioButtonId();

            if (caixaId == R.id.oz0Caixa) visita.ozonioCaixa = 0;
            else if (caixaId == R.id.oz1Caixa) visita.ozonioCaixa = 1;
            else if (caixaId == R.id.oz2Caixa) visita.ozonioCaixa = 2;
            else if (caixaId == R.id.oz3Caixa) visita.ozonioCaixa = 3;

            visita.phBarra = parseDouble(R.id.editPhBarra);
            visita.tempBarra = parseDouble(R.id.editTempBarra);

            RadioGroup radioBarra = findViewById(R.id.radioOzonioBarra);
            int barraId = radioBarra.getCheckedRadioButtonId();

            if (barraId == R.id.oz0Barra) visita.ozonioBarra = 0;
            else if (barraId == R.id.oz1Barra) visita.ozonioBarra = 1;
            else if (barraId == R.id.oz2Barra) visita.ozonioBarra = 2;
            else if (barraId == R.id.oz3Barra) visita.ozonioBarra = 3;

            visita.observacoes = binding.editObs.getText().toString();

            repository.salvar(visita);

            Toast.makeText(this, "Visita salva com sucesso!", Toast.LENGTH_SHORT).show();

            finish();
        });

        binding.btnVoltar.setOnClickListener(v -> {
            finish();
        });
    }
    private double parseDouble(int id) {
        EditText edit = findViewById(id);
        String texto = edit.getText().toString();

        if (texto.isEmpty()) return 0;

        return Double.parseDouble(texto);
    }
}