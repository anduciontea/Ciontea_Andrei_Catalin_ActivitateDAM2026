package ro.ase.dam.lab4;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.NumberPicker;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class AddActivity extends AppCompatActivity {

    private ArrayList<Calculator> pcList = new ArrayList<>();
    private Integer nrOfPc = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Intent intent = getIntent();
        nrOfPc = intent.getIntExtra("numberOfPc", 0);

        if (nrOfPc > 0) {
            for (Integer i = 0; i < nrOfPc; i++) {
                pcList.add((Calculator) intent.getParcelableExtra(i.toString()));
            }
        }
     }

    public void proceseazaComanda(View view) {
        EditText nameEt = findViewById(R.id.pcName);
        String pcName = nameEt.getText().toString().trim();
        if (pcName.isEmpty()) {
            Toast.makeText(this, "Numele nu poate sa fie gol", Toast.LENGTH_SHORT).show();
            return;
        }

        RadioGroup rgCpu = findViewById(R.id.cpuRg);
        RadioButton selectedCpuButton = findViewById(rgCpu.getCheckedRadioButtonId());

        if (selectedCpuButton == null) {
            Toast.makeText(this, "Alege un tip de procesor!", Toast.LENGTH_SHORT).show();
            return;
        }

        RadioGroup rgGpu = findViewById(R.id.gpuRg);
        RadioButton selectedGpuButton = findViewById(rgGpu.getCheckedRadioButtonId());

        if (selectedGpuButton == null) {
            Toast.makeText(this, "Alege un tip de placa video!", Toast.LENGTH_SHORT).show();
            return;
        }

        EditText et = findViewById(R.id.ramValue);
        int ramValue = Integer.parseInt(et.getText().toString());

        EditText et2 = findViewById(R.id.storageValue);
        int storageValue = Integer.parseInt(et2.getText().toString());

        if (ramValue <= 0 || storageValue <= 0) {
            Toast.makeText(this, "Valoarea RAM sau a stocarii nu poate sa fie mai mica sau egal cu 0!", Toast.LENGTH_SHORT).show();
            return;
        }

        Calculator pc = new Calculator(pcName, selectedCpuButton.getText().toString(), selectedGpuButton.getText().toString(), ramValue, storageValue);

        pcList.add(pc);
        nrOfPc++;
        Integer count = 0;

        Bundle bundle = new Bundle();
        for (Calculator c : pcList) {
            bundle.putParcelable(count.toString(), c);
            count++;
        }
        bundle.putInt("numberOfPc", (int) count);

        Intent intent = new Intent(getApplicationContext(), MainActivity.class);
        intent.putExtras(bundle);

        startActivity(intent);
    }
}