package com.scrimatec.hospital;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;

public class MainActivity extends AppCompatActivity {

    private EditText editTextSpeedA, editTextSpeedB;
    private AppCompatButton btnCompare, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textSpeedCompareResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextSpeedA = findViewById(R.id.editTextSpeedA);
        editTextSpeedB = findViewById(R.id.editTextSpeedB);
        btnCompare = findViewById(R.id.btnCompareSpeed);
        btnCopy = findViewById(R.id.btnCopySpeedCompare);
        btnShare = findViewById(R.id.btnShareSpeedCompare);
        btnReset = findViewById(R.id.btnResetSpeedCompare);
        resultCard = findViewById(R.id.resultCardSpeedCompare);
        textSpeedCompareResult = findViewById(R.id.textSpeedCompareResult);

        resultCard.setVisibility(View.VISIBLE);
        textSpeedCompareResult.setText("Faster value will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCompare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                compareSpeed();
            }
        });

        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void compareSpeed() {
        String speedAStr = editTextSpeedA.getText().toString().trim();
        String speedBStr = editTextSpeedB.getText().toString().trim();

        if (speedAStr.isEmpty() || speedBStr.isEmpty()) {
            Toast.makeText(this, "Enter both speed values.", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double speedA = Double.parseDouble(speedAStr);
            double speedB = Double.parseDouble(speedBStr);

            if (speedA < 0 || speedB < 0) {
                resultText = "Speeds must be non-negative.";
            } else if (speedA > speedB) {
                resultText = "Faster: " + String.format("%.2f", speedA) +
                        "\nSpeed A: " + String.format("%.2f", speedA) +
                        "\nSpeed B: " + String.format("%.2f", speedB);
            } else if (speedB > speedA) {
                resultText = "Faster: " + String.format("%.2f", speedB) +
                        "\nSpeed A: " + String.format("%.2f", speedA) +
                        "\nSpeed B: " + String.format("%.2f", speedB);
            } else {
                resultText = "Both speeds are equal: " + String.format("%.2f", speedA);
            }
            textSpeedCompareResult.setText(resultText);
            btnCopy.setVisibility(View.VISIBLE);
            btnShare.setVisibility(View.VISIBLE);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid speed values.", Toast.LENGTH_SHORT).show();
        }
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("SpeedCompare Result", resultText);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        if (resultText.isEmpty()) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(shareIntent, "Share Result"));
    }

    private void resetFields() {
        editTextSpeedA.setText("");
        editTextSpeedB.setText("");
        resultText = "";
        textSpeedCompareResult.setText("Faster value will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}