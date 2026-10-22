package ro.ase.dam.lab4;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private final ArrayList<Calculator> pcList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Intent intent = getIntent();
        Integer nrOfPc = intent.getIntExtra("numberOfPc", 0);
        Log.i("info", "A number of " + nrOfPc + " computers added!");

        for (Integer i=0; i<nrOfPc; i++) {
            pcList.add((Calculator) intent.getParcelableExtra(i.toString()));
        }

        if (nrOfPc > 0) {
            StringBuilder sb = new StringBuilder();
            for (Calculator c : pcList) {
                sb.append("<font color='#2563EB'><b>#").append(pcList.indexOf(c) + 1).append(" ")
                        .append(c.getNume() != null ? c.getNume() : "Sistem PC").append("</b></font><br/>");

                sb.append("<small><font color='#64748B'>SPECIFICAȚII</font></small><br/>");
                sb.append("• <b>CPU:</b> ").append(c.getModelProcesor()).append("<br/>");
                sb.append("• <b>GPU:</b> ").append(c.getModelPlacaVideo()).append("<br/>");
                sb.append("• <b>RAM:</b> ").append(c.getMemorieRam()).append(" GB<br/>");
                sb.append("• <b>Stocare:</b> ").append(c.getSpatiuStocare()).append(" GB<br/>");

                if (pcList.indexOf(c) < pcList.size() - 1) {
                    sb.append("<br/><font color='#E2E8F0'>────────────────────────────</font><br/><br/>");
                }
            }
            TextView tv = findViewById(R.id.outputText);
            tv.setText(android.text.Html.fromHtml(sb.toString(), android.text.Html.FROM_HTML_MODE_LEGACY));
            Toast.makeText(this, "Calculatorul " + pcList.get(nrOfPc - 1) + " a fost adaugat!", Toast.LENGTH_LONG).show();
        }
    }

    public void deschideActivitate(View view) {
        Intent intent = new Intent(getApplicationContext(), AddActivity.class);
        Bundle bundle = new Bundle();
        Integer nr = 0;
        for (Calculator c : pcList) {
            bundle.putParcelable(nr.toString(), c);
            nr++;
        }
        bundle.putInt("numberOfPc", (int) nr);
        intent.putExtras(bundle);
        startActivity(intent);
    }

    public void deschideActivitate2(View view) {
        Intent intent = new Intent(getApplicationContext(), AddActivityAi.class);
        Bundle bundle = new Bundle();
        Integer nr = 0;
        for (Calculator c : pcList) {
            bundle.putParcelable(nr.toString(), c);
            nr++;
        }
        bundle.putInt("numberOfPc", (int) nr);
        intent.putExtras(bundle);
        startActivity(intent);
    }
}