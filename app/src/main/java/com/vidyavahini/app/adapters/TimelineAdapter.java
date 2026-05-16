package com.vidyavahini.app.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.vidyavahini.app.R;
import com.vidyavahini.app.models.BusUpdate;
import java.util.List;

public class TimelineAdapter extends RecyclerView.Adapter<TimelineAdapter.ViewHolder> {

    private List<BusUpdate> updates;

    public TimelineAdapter(List<BusUpdate> updates) {
        this.updates = updates;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_timeline, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        BusUpdate update = updates.get(position);
        holder.tvLandmark.setText(update.landmark);
        holder.tvStatus.setText("Bus seen at " + update.timestamp + " by " + update.userName);
    }

    @Override
    public int getItemCount() {
        return updates.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvLandmark, tvStatus;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvLandmark = itemView.findViewById(R.id.tvTimelineLandmark);
            tvStatus = itemView.findViewById(R.id.tvTimelineStatus);
        }
    }
}
