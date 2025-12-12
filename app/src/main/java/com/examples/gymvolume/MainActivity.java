package com.examples.gymvolume;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    private EditText editTextReps, editTextSets, editTextWeight;
    private AppCompatButton btnCalc, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textGymVolumeResult;
    private String resultText = "";

    DecimalFormat format = new DecimalFormat("#,##0.00");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextReps = findViewById(R.id.editTextReps);
        editTextSets = findViewById(R.id.editTextSets);
        editTextWeight = findViewById(R.id.editTextWeight);
        btnCalc = findViewById(R.id.btnCalculateGymVolume);
        btnCopy = findViewById(R.id.btnCopyGymVolume);
        btnShare = findViewById(R.id.btnShareGymVolume);
        btnReset = findViewById(R.id.btnResetGymVolume);
        resultCard = findViewById(R.id.resultCardGymVolume);
        textGymVolumeResult = findViewById(R.id.textGymVolumeResult);

        resultCard.setVisibility(View.VISIBLE);
        textGymVolumeResult.setText("Total workout volume will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateGymVolume();
            }
        });

        btnCopy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                copyResult();
            }
        });

        btnShare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                shareResult();
            }
        });

        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetFields();
            }
        });
    }

    private void calculateGymVolume() {
        String repsStr = editTextReps.getText().toString().trim();
        String setsStr = editTextSets.getText().toString().trim();
        String weightStr = editTextWeight.getText().toString().trim();

        if (repsStr.isEmpty() || setsStr.isEmpty() || weightStr.isEmpty()) {
            Toast.makeText(this, "Enter reps, sets, and weight.", Toast.LENGTH_SHORT).show();
            return;
        }
        try {
            double reps = Double.parseDouble(repsStr);
            double sets = Double.parseDouble(setsStr);
            double weight = Double.parseDouble(weightStr);

            if (reps < 0 || sets < 0 || weight < 0) {
                Toast.makeText(this, "All values must be non-negative.", Toast.LENGTH_SHORT).show();
                return;
            }

            double volume = reps * sets * weight;
            resultText = "Total volume: " + format.format(volume);
            textGymVolumeResult.setText(resultText);

            btnCopy.setVisibility(View.VISIBLE);
            btnShare.setVisibility(View.VISIBLE);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Enter valid numbers.", Toast.LENGTH_SHORT).show();
        }
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("GymVolume Result", resultText);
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
        editTextReps.setText("");
        editTextSets.setText("");
        editTextWeight.setText("");
        resultText = "";
        textGymVolumeResult.setText("Total workout volume will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}