package com.ozoniobras.fertiirrigacao;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.ozoniobras.fertiirrigacao.databinding.ActivityFormVisitaBinding;

import java.util.Calendar;

public class FormVisita extends AppCompatActivity {
    private ActivityFormVisitaBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityFormVisitaBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        configurarTela();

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
    }

    private void configurarTela() {

        binding.btnSalvar.setOnClickListener(v -> {
            salvarVisita();
        });

    }


    private void salvarVisita() {
        // Aqui vamos pegar os dados depois
        System.out.println("Salvando visita...");
    }
}