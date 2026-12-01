package com.example.masima13;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    public EditText Snum, Jnum;
    public RadioGroup rgBase;
    public Button btnCal;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Snum = findViewById(R.id.StartNum);
        Jnum = findViewById(R.id.Step);
        rgBase = findViewById(R.id.rgBasePick);
        btnCal = findViewById(R.id.btnCal);
    }

    public void newSc(View view) {
        String SStr = Snum.getText().toString().trim();
        String JStr = Jnum.getText().toString().trim();

        if (SStr.isEmpty()) {
            Snum.setError("מספר התחלתי לא תקין");
            Snum.requestFocus();
            return;
        }
        if (JStr.isEmpty()) {
            Jnum.setError("מספר קפיצה לא תקין");
            Jnum.requestFocus();
            return;
        }

        int startNum, step;
        try {
            startNum = Integer.parseInt(SStr);
            step = Integer.parseInt(JStr);
        } catch (NumberFormatException e) {
            Toast.makeText(MainActivity.this, "קלט לא תקין", Toast.LENGTH_SHORT).show();
            return;
        }

        if (step == 0) {
            Jnum.setError("קפיצה לא יכולה להיות 0");
            Jnum.requestFocus();
            return;
        }

        long maxVal = (long) startNum + 19L * step;
        if (maxVal > Integer.MAX_VALUE || maxVal < Integer.MIN_VALUE) {
            Toast.makeText(MainActivity.this, "המספרים גדולים מדי", Toast.LENGTH_SHORT).show();
            return;
        }

        int selectedId = rgBase.getCheckedRadioButtonId();
        int base = 10;
        if (selectedId == R.id.rbB) {
            base = 2;
        } else if (selectedId == R.id.rbH) {
            base = 16;
        }

        Intent intent = new Intent(MainActivity.this, ResultActivity.class);
        intent.putExtra("START_NUM", startNum);
        intent.putExtra("STEP", step);
        intent.putExtra("BASE", base);
        startActivity(intent);
    }
}