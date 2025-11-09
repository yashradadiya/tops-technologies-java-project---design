package com.yashradadiya.societymanager.ui.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.yashradadiya.societymanager.R;
import java.util.Arrays;
import java.util.List;

public class EventAdapter extends RecyclerView.Adapter<EventAdapter.VH> {
    private final List<String[]> data = Arrays.asList(
        new String[]{"Navratri Celebration","Garba Night for all members","2025-11-10"},
        new String[]{"Diwali Decoration","Best Flat Decoration Competition","2025-11-12"}
    );

    @NonNull @Override public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_event, parent, false);
        return new VH(v);
    }
    @Override public void onBindViewHolder(@NonNull VH h, int i) {
        String[] e = data.get(i);
        h.t.setText(e[0]); h.d.setText(e[1]); h.dt.setText(e[2]);
    }
    @Override public int getItemCount(){ return data.size(); }
    static class VH extends RecyclerView.ViewHolder {
        TextView t,d,dt; VH(View v){ super(v);
            t=v.findViewById(R.id.tvTitle); d=v.findViewById(R.id.tvDesc); dt=v.findViewById(R.id.tvDate);
        }
    }
}
