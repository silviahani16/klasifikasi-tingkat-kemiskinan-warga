package com.example.silvia;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.Button;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.Volley;
import com.android.volley.toolbox.JsonObjectRequest;

import org.json.JSONException;
import org.json.JSONObject;

public class InputDataActivity extends AppCompatActivity {

    EditText etNama, etPendapatan, etPengeluaran, etAset;
    Button btnSimpan;
    RequestQueue queue;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_input_data);

        etNama = findViewById(R.id.etNama);
        etPendapatan = findViewById(R.id.etPendapatan);
        etPengeluaran = findViewById(R.id.etPengeluaran);
        etAset = findViewById(R.id.etAset);
        btnSimpan = findViewById(R.id.btnSimpan);

        queue = Volley.newRequestQueue(this);

        btnSimpan.setOnClickListener(v -> {
            String nama = etNama.getText().toString().trim();
            String sPendapatan = etPendapatan.getText().toString().trim();
            String sPengeluaran = etPengeluaran.getText().toString().trim();
            String sAset = etAset.getText().toString().trim();

            if (nama.isEmpty() || sPendapatan.isEmpty() || sPengeluaran.isEmpty() || sAset.isEmpty()) {
                Toast.makeText(this, "Harap isi semua field", Toast.LENGTH_SHORT).show();
                return;
            }

            double pendapatan = Double.parseDouble(sPendapatan);
            double pengeluaran = Double.parseDouble(sPengeluaran);
            int aset = Integer.parseInt(sAset);

            kirimDataKeServer(nama, pendapatan, pengeluaran, aset);
        });
    }

    private void kirimDataKeServer(String nama, double pendapatan, double pengeluaran, int aset) {
        String url = "http://10.180.189.32:8080/SILVIA/warga.php"; // ganti sesuai IP server

        JSONObject jsonBody = new JSONObject();
        try {
            jsonBody.put("nama", nama);
            jsonBody.put("pendapatan", pendapatan);
            jsonBody.put("pengeluaran", pengeluaran);
            jsonBody.put("aset", aset);
        } catch (JSONException e) {
            e.printStackTrace();
        }

        JsonObjectRequest request = new JsonObjectRequest(
                Request.Method.POST,
                url,
                jsonBody,
                response -> {
                    Toast.makeText(this, "Data berhasil disimpan", Toast.LENGTH_SHORT).show();
                    etNama.setText("");
                    etPendapatan.setText("");
                    etPengeluaran.setText("");
                    etAset.setText("");
                },
                error -> Toast.makeText(this, "Gagal kirim data: " + error.getMessage(), Toast.LENGTH_SHORT).show()
        );

        queue.add(request);
    }
}
