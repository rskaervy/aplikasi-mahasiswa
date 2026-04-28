package com.rskaerv.meetseven;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.content.Intent;
import android.widget.*;
import android.view.View;
import java.util.Calendar;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;


public class InputPage extends AppCompatActivity {
    long tanggalDipilih;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_input_page);

        final CalendarView kalender = findViewById(R.id.kalender);
        kalender.setMaxDate(System.currentTimeMillis());

        tanggalDipilih = kalender.getDate();

        kalender.setOnDateChangeListener(new CalendarView.OnDateChangeListener() {
            @Override
            public void onSelectedDayChange(CalendarView view, int year, int month, int dayOfMonth) {

                Calendar cal = Calendar.getInstance();
                cal.set(year, month, dayOfMonth);

                tanggalDipilih = cal.getTimeInMillis();
            }
        });

        Button btn = findViewById(R.id.btn_submit);
        final Spinner spinner = findViewById(R.id.alamat);

        String[] kota = {"Jakarta", "Bandung", "Cianjur", "Bogor", "Sukabumi"};

        ArrayAdapter<String> adapter = new ArrayAdapter<String>(
                InputPage.this,
                android.R.layout.simple_spinner_item,
                kota
        );

        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);

        Intent intent = getIntent();

        if (intent.hasExtra("MODE")) {
            String mode = intent.getStringExtra("MODE");

            if ("EDIT".equals(mode)) {
                int index = intent.getIntExtra("INDEX", -1);

                Mahasiswa mhs = DataHolder.list.get(index);

                EditText nama = findViewById(R.id.namaMhs);
                nama.setText(mhs.nama);

                RadioButton pria = findViewById(R.id.rbtn_pria);
                RadioButton wanita = findViewById(R.id.rbtn_wanita);

                if ("Pria".equals(mhs.jk)) {
                    pria.setChecked(true);
                } else {
                    wanita.setChecked(true);
                }


                int posisi = adapter.getPosition(mhs.alamat);
                spinner.setSelection(posisi);                spinner.setSelection(posisi);

                CheckBox membaca = findViewById(R.id.hbi_membaca);
                CheckBox menulis = findViewById(R.id.hbi_menulis);
                CheckBox menari = findViewById(R.id.hbi_menari);
                CheckBox berenang = findViewById(R.id.hbi_berenang);

                membaca.setChecked(mhs.hobi.contains("Membaca"));
                menulis.setChecked(mhs.hobi.contains("Menulis"));
                menari.setChecked(mhs.hobi.contains("Menari"));
                berenang.setChecked(mhs.hobi.contains("Berenang"));

                Switch sw = findViewById(R.id.switch_status);

                if ("Aktif".equals(mhs.status)) {
                    sw.setChecked(true);
                } else {
                    sw.setChecked(false);
                }

                try {
                    SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
                    Date date = sdf.parse(mhs.tgl);

                    Calendar cal = Calendar.getInstance();
                    cal.setTime(date);

                    kalender.setDate(cal.getTimeInMillis());

                    tanggalDipilih = cal.getTimeInMillis();
                } catch (Exception e) {
                    e.printStackTrace();
                }



            }
        }

        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                EditText nama = findViewById(R.id.namaMhs);
                RadioButton pria = findViewById(R.id.rbtn_pria);
                String jk = pria.isChecked() ? "Pria" : "Wanita";

                String hobi = "";
                if (((CheckBox) findViewById(R.id.hbi_membaca)).isChecked()) hobi += "Membaca ";
                if (((CheckBox) findViewById(R.id.hbi_menulis)).isChecked()) hobi += "Menulis ";
                if (((CheckBox) findViewById(R.id.hbi_menari)).isChecked()) hobi += "Menari ";
                if (((CheckBox) findViewById(R.id.hbi_berenang)).isChecked()) hobi += "Berenang ";

                Switch sw = findViewById(R.id.switch_status);
                String status = sw.isChecked() ? "Tidak Aktif" : "Aktif";

                CalendarView kalender = findViewById(R.id.kalender);

                Calendar tanggalLahir = Calendar.getInstance();
                tanggalLahir.setTimeInMillis(tanggalDipilih);

                Calendar hariIni = Calendar.getInstance();

                int umur = hariIni.get(Calendar.YEAR) - tanggalLahir.get(Calendar.YEAR);

                // koreksi jika belum ulang tahun
                if (hariIni.get(Calendar.MONTH) < tanggalLahir.get(Calendar.MONTH) ||
                        (hariIni.get(Calendar.MONTH) == tanggalLahir.get(Calendar.MONTH) &&
                                hariIni.get(Calendar.DAY_OF_MONTH) < tanggalLahir.get(Calendar.DAY_OF_MONTH))) {
                    umur--;
                }

                Intent intent = new Intent(InputPage.this, ActivityOutput.class);

                intent.putExtra(Constants.NAMA, nama.getText().toString());
                intent.putExtra(Constants.JK, jk);
                intent.putExtra(Constants.KOTA, spinner.getSelectedItem().toString());
                intent.putExtra(Constants.HOBI, hobi);
                intent.putExtra(Constants.STATUS, status);
                intent.putExtra(Constants.UMUR,umur);
                SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
                String tanggalFormatted = sdf.format(new Date(tanggalDipilih));

                intent.putExtra(Constants.TANGGAL, tanggalFormatted);
                Intent oldIntent = getIntent();

                if (oldIntent.hasExtra("MODE")) {
                    intent.putExtra("MODE", oldIntent.getStringExtra("MODE"));
                    intent.putExtra("INDEX", oldIntent.getIntExtra("INDEX", -1));
                }
                startActivity(intent);
            }
        });
}}