package com.example.masima13;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class ResultActivity extends AppCompatActivity {

    public ListView lvSeries;
    public TextView tvDetails;
    public Button btnBack;

    public ArrayList<Integer> rawNums;
    public ArrayList<String> displayList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_act2_screen);

        lvSeries = findViewById(R.id.lvSeries);
        tvDetails = findViewById(R.id.tvDetails);
        btnBack = findViewById(R.id.btnBack);

        Intent intent = getIntent();
        int startNum = intent.getIntExtra("START_NUM", 0);
        int step = intent.getIntExtra("STEP", 1);
        int base = intent.getIntExtra("BASE", 10);

        rawNums = new ArrayList<>();
        displayList = new ArrayList<>();

        for (int i = 0; i < 20; i++) {
            int val = startNum + (i * step);
            rawNums.add(val);
            displayList.add((i + 1) + ". " + formatByBase(val, base));
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                displayList
        );
        lvSeries.setAdapter(adapter);

        lvSeries.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                int num = rawNums.get(position);
                showId(num, position + 1);
            }
        });

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }

    private String formatByBase(int number, int base) {
        if (base == 2) {
            return Integer.toBinaryString(number);
        } else if (base == 16) {
            return "0x" + Integer.toHexString(number).toUpperCase();
        } else {
            return String.valueOf(number);
        }
    }

    private void showId(int number, int index) {
        String dec = String.valueOf(number);
        String bin = Integer.toBinaryString(number);
        String hex = Integer.toHexString(number).toUpperCase();
        String parity = (number % 2 == 0) ? "זוגי" : "אי-זוגי";
        int onesCount = Integer.bitCount(number);

        String text = "תעודת זהות (איבר" + index + ")\n\n" +
                "DEC: " + dec + "\n" +
                "BIN: " + bin + "\n" +
                "HEX: 0x" + hex + "\n" +
                "זוגיות: " + parity + "\n" +
                "ביטים דולקים (1): " + onesCount;

        tvDetails.setText(text);
    }
}