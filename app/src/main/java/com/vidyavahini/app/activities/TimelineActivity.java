package com.vidyavahini.app.activities;

import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.vidyavahini.app.R;
import com.vidyavahini.app.adapters.TimelineAdapter;
import com.vidyavahini.app.models.BusUpdate;
import java.util.ArrayList;
import java.util.List;

public class TimelineActivity extends AppCompatActivity {

    private RecyclerView rvTimeline;
    private TimelineAdapter adapter;
    private List<BusUpdate> updatesList;
    private String routeId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_timeline);

        rvTimeline = findViewById(R.id.rvTimeline);
        rvTimeline.setLayoutManager(new LinearLayoutManager(this));

        updatesList = new ArrayList<>();
        adapter = new TimelineAdapter(updatesList);
        rvTimeline.setAdapter(adapter);

        SharedPreferences sp = getSharedPreferences("UserPrefs", MODE_PRIVATE);
        routeId = sp.getString("routeId", null);

        DatabaseReference db = FirebaseDatabase.getInstance().getReference("bus_updates").child(routeId);
        db.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                updatesList.clear();
                for (DataSnapshot postSnapshot : snapshot.getChildren()) {
                    BusUpdate update = postSnapshot.getValue(BusUpdate.class);
                    updatesList.add(0, update); // Latest on top
                }
                adapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {}
        });
    }
}
