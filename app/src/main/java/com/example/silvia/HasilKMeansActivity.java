package com.example.silvia;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;
import com.android.volley.RequestQueue;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class HasilKMeansActivity extends AppCompatActivity {

    ListView lvHasil;
    RequestQueue queue;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hasil_kmeans);

        lvHasil = findViewById(R.id.lvHasil);
        queue = Volley.newRequestQueue(this);

        loadData();
    }

    private void loadData() {
        String url = "http://10.180.189.32:8080/SILVIA/warga.php"; // ganti sesuai IP server

        JsonArrayRequest request = new JsonArrayRequest(
                Request.Method.GET,
                url,
                null,
                response -> {
                    List<String> list = new ArrayList<>();
                    for (int i = 0; i < response.length(); i++) {
                        try {
                            JSONObject obj = response.getJSONObject(i);
                            String nama = obj.getString("nama");
                            String cluster = obj.optString("cluster", "Belum diklasifikasi");
                            list.add(nama + " → " + cluster);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }

                    if (list.isEmpty()) {
                        Toast.makeText(HasilKMeansActivity.this, "Belum ada data", Toast.LENGTH_SHORT).show();
                    } else {
                        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, list);
                        lvHasil.setAdapter(adapter);
                    }
                },
                error -> Toast.makeText(HasilKMeansActivity.this, "Gagal mengambil data: " + error.getMessage(), Toast.LENGTH_SHORT).show()
        );

        queue.add(request);
    }
}
