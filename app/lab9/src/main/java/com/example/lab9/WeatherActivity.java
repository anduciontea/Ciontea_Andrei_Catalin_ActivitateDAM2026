package com.example.lab9;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReference;

import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

public class WeatherActivity extends AppCompatActivity {

    private String code = null;
    private Spinner spinner;
    private final List<Temperature> tempList = new ArrayList<>();
    private ListView lv;
    private TempAdapter lvAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_weather);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        String[] options = {"1 zi", "5 zile"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(getApplicationContext(), android.R.layout.simple_spinner_dropdown_item, options);
        spinner = findViewById(R.id.spinner);
        spinner.setAdapter(adapter);

        lv = findViewById(R.id.daysLV);
        lvAdapter = new TempAdapter(getApplicationContext(), R.layout.temp_layout, tempList);
        lv.setAdapter(lvAdapter);
    }

    public void requestActivityForLocation(View view) throws IOException {
        EditText et = findViewById(R.id.editTextText);

        if (et.getText().toString().isEmpty()) {
            Toast.makeText(getApplicationContext(), "Codul nu poate sa fie gol!", Toast.LENGTH_LONG).show();
            return;
        }

        JSONArray array;
        String rez = "";
        String apikey = "";

        List<Future<String>> futureList = new ArrayList<>();

        try (ExecutorService executorService = Executors.newFixedThreadPool(4)) {
             futureList.add((Future<String>) executorService.submit(() -> {
                OkHttpClient client = new OkHttpClient();

                Request request = new Request.Builder()
                        .url("https://dataservice.accuweather.com/locations/v1/cities/search?q=" + et.getText().toString().trim())
                        .get()
                        .addHeader("authorization", "Bearer " + apikey)
                        .build();

                try (Response response = client.newCall(request).execute();) {
                    String rezInner = response.body().string();
                    Log.i("test", rezInner);
                    return rezInner;
                } catch (IOException e) {
                    Log.i("eroare2", e.getMessage() + " " + e.getCause() + " " + e.getStackTrace());
                }
                return null;
             }));
             for (Future<String> f : futureList) {
                 rez = f.get();
             }

            array = new JSONArray(rez);
            JSONObject obj = array.getJSONObject(0);

            Log.i("json obj", obj.toString());
            TextView display = findViewById(R.id.displayCode);
            display.setText(new StringBuilder().append("Cod: ").append(obj.getString("Key")).toString());
            code = obj.getString("Key");

            String url;
            if (spinner.getSelectedItem().toString().equals("1 zi")) {
                Log.i("info", "1 zi selectat");
                url = "https://dataservice.accuweather.com/forecasts/v1/daily/1day/";
            } else if (spinner.getSelectedItem().toString().equals("5 zile")) {
                Log.i("info", "5 zile selecat");
                url = "https://dataservice.accuweather.com/forecasts/v1/daily/5day/";
            } else {
                url = null;
                Toast.makeText(getApplicationContext(), "Selecteaza o optiune!", Toast.LENGTH_LONG).show();
                return;
            }

            if (!code.isBlank()){
                futureList.add(executorService.submit(() -> {
                    OkHttpClient client = new OkHttpClient();

                    Request request = new Request.Builder()
                            .url(url + code + "?metric=true")
                            .get()
                            .addHeader("Authorization", "Bearer " + apikey)
                            .build();

                    Response response = client.newCall(request).execute();
                    String forecastRes = response.body().string();

                    JSONObject forecastObject = new JSONObject(forecastRes);
                    JSONArray tempsArray = forecastObject.getJSONArray("DailyForecasts");

                    for (int i = 0; i<tempsArray.length(); i++) {
                        JSONObject minObj = tempsArray.getJSONObject(i).getJSONObject("Temperature").getJSONObject("Minimum");
                        double min = minObj.getDouble("Value");

                        JSONObject maxObj = tempsArray.getJSONObject(i).getJSONObject("Temperature").getJSONObject("Maximum");
                        double max = maxObj.getDouble("Value");

                        tempList.add(new Temperature((i+1), min, max));
                    }

                    lvAdapter.notifyDataSetChanged();
                    return null;
                }));
                for (Future<String> f : futureList) {
                    f.get();
                }
            } else {
                Toast.makeText(getApplicationContext(), "Orasul nu a putut fi gasit!", Toast.LENGTH_SHORT).show();
            }
        } catch (Exception e) {
            String error = e.getMessage() + " " + e.getCause();
            Log.i("eroare1", error);
        }
    }
}