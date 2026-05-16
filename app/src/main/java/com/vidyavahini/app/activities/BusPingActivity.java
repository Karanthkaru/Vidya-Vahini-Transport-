package com.vidyavahini.app.activities;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.vidyavahini.app.R;
import com.vidyavahini.app.models.BusUpdate;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class BusPingActivity extends AppCompatActivity {

    private RadioGroup rgLandmarks;
    private Button btnSubmitPing;
    private String routeId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bus_ping);

        rgLandmarks = findViewById(R.id.rgLandmarks);
        btnSubmitPing = findViewById(R.id.btnSubmitPing);

        SharedPreferences sp = getSharedPreferences("UserPrefs", MODE_PRIVATE);
        routeId = sp.getString("routeId", null);

        btnSubmitPing.setOnClickListener(v -> {
            int selectedId = rgLandmarks.getCheckedRadioButtonId();
            if (selectedId == -1) {
                Toast.makeText(this, "Select a landmark", Toast.LENGTH_SHORT).show();
                return;
            }

            RadioButton rb = findViewById(selectedId);
            String landmark = rb.getText().toString();
            sendPing(landmark);
        });
    }

    private void sendPing(String landmark) {
        DatabaseReference db = FirebaseDatabase.getInstance().getReference("bus_updates").child(routeId);
        String timestamp = new SimpleDateFormat("HH:mm", Locale.getDefault()).format(new Date());
        String userName = FirebaseAuth.getInstance().getCurrentUser().getEmail(); // Simple identifier

        BusUpdate update = new BusUpdate(landmark, timestamp, userName, routeId);
        db.push().setValue(update).addOnCompleteListener(task -> {
            if (task.isSuccessful()) {
                Toast.makeText(BusPingActivity.this, "Ping sent successfully!", Toast.LENGTH_SHORT).show();
                finish();
            }
        });
    }
}
