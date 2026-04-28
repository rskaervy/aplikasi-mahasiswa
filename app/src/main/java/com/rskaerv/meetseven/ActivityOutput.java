package com.rskaerv.meetseven;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.util.Log;

public class ActivityOutput extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_output);

        Log.d("DEBUG", "MASUK OUTPUT ACTIVITY");        // ambil data
        final Intent intent = getIntent();

        String nama = intent.getStringExtra(Constants.NAMA);
        String jk = intent.getStringExtra(Constants.JK);
        String alamat = intent.getStringExtra(Constants.KOTA);
        String hobi = intent.getStringExtra(Constants.HOBI);
        String tgl = intent.getStringExtra(Constants.TANGGAL);
        String status = intent.getStringExtra(Constants.STATUS);
        int umur = intent.getIntExtra(Constants.UMUR,0);
        EditText outNama = findViewById(R.id.outputnamaMhs);
        EditText outJK = findViewById(R.id.outputJK);
        EditText outAlamat = findViewById(R.id.outputAlamat);
        EditText outHobi = findViewById(R.id.outputHobi);
        EditText outTL = findViewById(R.id.outputTL);
        EditText outStatus = findViewById(R.id.outputstatus);

        outNama.setText(nama != null ? nama : "");
        outJK.setText(jk != null ? jk : "");
        outAlamat.setText(alamat != null ? alamat : "");
        outHobi.setText(hobi != null ? hobi : "");
        outTL.setText((tgl != null ? tgl : "") + " (" + umur + " thn)");        outStatus.setText(status != null ? status : "");
        System.out.println("MODE: " + intent.getStringExtra("MODE"));
        System.out.println("INDEX: " + intent.getIntExtra("INDEX", -1));
        System.out.println("LIST SIZE: " + DataHolder.list.size());

        // SIMPAN DATA
        if (intent.hasExtra("MODE")) {
            String mode = intent.getStringExtra("MODE");

            if ("EDIT".equals(mode)) {
                int index = intent.getIntExtra("INDEX", -1);

                if (index != -1) {
                    DataHolder.list.set(index,
                            new Mahasiswa(nama, jk, alamat, hobi, tgl, status, umur)
                    );
                }
            } else {
                DataHolder.list.add(new Mahasiswa(nama, jk, alamat, hobi, tgl, status, umur));
            }

        } else {
            DataHolder.list.add(new Mahasiswa(nama, jk, alamat, hobi, tgl, status, umur));
        }
        // BUTTON
        Button btnKembali = findViewById(R.id.btnKembali);

        btnKembali.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ActivityOutput.this,MainActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
            }
        });
    }
}