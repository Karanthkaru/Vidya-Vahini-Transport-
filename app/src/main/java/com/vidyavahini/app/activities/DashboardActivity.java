package com.vidyavahini.app.activities;

import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.vidyavahini.app.R;
import com.vidyavahini.app.models.Breakdown;
import com.vidyavahini.app.models.BusUpdate;

public class DashboardActivity extends AppCompatActivity {

    private TextView tvRouteName, tvLastPing, tvETA;
    private String routeId, routeName;
    private DatabaseReference mDb;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        tvRouteName = findViewById(R.id.tvRouteName);
        tvLastPing = findViewById(R.id.tvLastPing);
        tvETA = findViewById(R.id.tvETA);

        SharedPreferences sp = getSharedPreferences("UserPrefs", MODE_PRIVATE);
        routeId = sp.getString("routeId", null);
        routeName = sp.getString("routeName", "No Route Selected");

        if (routeId == null) {
            startActivity(new Intent(this, RouteSelectionActivity.class));
            finish();
            return;
        }

        tvRouteName.setText("Route: " + routeName);
        mDb = FirebaseDatabase.getInstance().getReference();

        // Listen for Bus Updates
        mDb.child("bus_updates").child(routeId).orderByChild("timestamp").limitToLast(1)
                .addValueEventListener(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        for (DataSnapshot postSnapshot : snapshot.getChildren()) {
                            BusUpdate update = postSnapshot.getValue(BusUpdate.class);
                            if (update != null) {
                                tvLastPing.setText("Bus seen at: " + update.landmark);
                                calculateETA(update.landmark);
                            }
                        }
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {}
                });

        // Listen for Breakdowns
        mDb.child("breakdowns").child(routeId).orderByChild("timestamp").limitToLast(1)
                .addValueEventListener(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        for (DataSnapshot postSnapshot : snapshot.getChildren()) {
                            Breakdown b = postSnapshot.getValue(Breakdown.class);
                            if (b != null) {
                                showBreakdownAlert(b.message);
                            }
                        }
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {}
                });

        findViewById(R.id.btnPing).setOnClickListener(v -> startActivity(new Intent(this, BusPingActivity.class)));
        findViewById(R.id.btnBreakdown).setOnClickListener(v -> startActivity(new Intent(this, BreakdownActivity.class)));
        findViewById(R.id.btnSafeReach).setOnClickListener(v -> sendSafeReachSMS());
        findViewById(R.id.btnTimeline).setOnClickListener(v -> startActivity(new Intent(this, TimelineActivity.class)));
        findViewById(R.id.ivProfile).setOnClickListener(v -> startActivity(new Intent(this, ProfileActivity.class)));
    }

    private void calculateETA(String landmark) {
        String eta = "Unknown";
        if (landmark.contains("Bridge")) eta = "12 minutes";
        else if (landmark.contains("Circle")) eta = "8 minutes";
        else if (landmark.contains("Gate")) eta = "2 minutes";
        tvETA.setText("Estimated Arrival: " + eta);
    }

    private void showBreakdownAlert(String message) {
        new AlertDialog.Builder(this)
                .setTitle("BUS BREAKDOWN ALERT!")
                .setMessage(message)
                .setPositiveButton("OK", null)
                .setIcon(android.R.drawable.ic_dialog_alert)
                .show();
    }

    private void sendSafeReachSMS() {
        Intent intent = new Intent(Intent.ACTION_SENDTO);
        intent.setData(Uri.parse("smsto:")); 
        intent.putExtra("sms_body", "I reached college safely. - Sent via Vidya Vahini");
        startActivity(intent);
    }
}
