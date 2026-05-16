package com.vidyavahini.app.activities;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.vidyavahini.app.R;
import com.vidyavahini.app.models.Breakdown;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class BreakdownActivity extends AppCompatActivity {

    private TextInputEditText etBreakdownMsg;
    private Button btnSubmitBreakdown;
    private String routeId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_breakdown);

        etBreakdownMsg = findViewById(R.id.etBreakdownMsg);
        btnSubmitBreakdown = findViewById(R.id.btnSubmitBreakdown);

        SharedPreferences sp = getSharedPreferences("UserPrefs", MODE_PRIVATE);
        routeId = sp.getString("routeId", null);

        btnSubmitBreakdown.setOnClickListener(v -> {
            String msg = etBreakdownMsg.getText().toString().trim();
            if (msg.isEmpty()) {
                Toast.makeText(this, "Enter a message", Toast.LENGTH_SHORT).show();
                return;
            }
            reportBreakdown(msg);
        });
    }

    private void reportBreakdown(String message) {
        DatabaseReference db = FirebaseDatabase.getInstance().getReference("breakdowns").child(routeId);
        String timestamp = new SimpleDateFormat("HH:mm", Locale.getDefault()).format(new Date());

        Breakdown b = new Breakdown(message, timestamp, routeId);
        db.push().setValue(b).addOnCompleteListener(task -> {
            if (task.isSuccessful()) {
                Toast.makeText(BreakdownActivity.this, "Breakdown reported!", Toast.LENGTH_SHORT).show();
                finish();
            }
        });
    }
}
