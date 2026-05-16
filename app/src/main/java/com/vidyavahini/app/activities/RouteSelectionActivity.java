package com.vidyavahini.app.activities;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.vidyavahini.app.R;
import com.vidyavahini.app.adapters.RouteAdapter;
import com.vidyavahini.app.models.Route;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.FirebaseDatabase;
import java.util.ArrayList;
import java.util.List;

public class RouteSelectionActivity extends AppCompatActivity {

    private RecyclerView rvRoutes;
    private RouteAdapter adapter;
    private List<Route> routeList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_route_selection);

        rvRoutes = findViewById(R.id.rvRoutes);
        rvRoutes.setLayoutManager(new LinearLayoutManager(this));

        routeList = new ArrayList<>();
        routeList.add(new Route("R1", "Kolar to Bangalore"));
        routeList.add(new Route("R2", "Malur to Bangalore"));
        routeList.add(new Route("R3", "Hoskote to Bangalore"));

        adapter = new RouteAdapter(routeList, route -> {
            // Save to SharedPreferences
            SharedPreferences sp = getSharedPreferences("UserPrefs", MODE_PRIVATE);
            sp.edit().putString("routeId", route.routeId).putString("routeName", route.name).apply();

            // Update Firebase
            String uid = FirebaseAuth.getInstance().getCurrentUser().getUid();
            FirebaseDatabase.getInstance().getReference("users").child(uid).child("route").setValue(route.name);

            startActivity(new Intent(RouteSelectionActivity.this, DashboardActivity.class));
            finish();
        });

        rvRoutes.setAdapter(adapter);
    }
}
