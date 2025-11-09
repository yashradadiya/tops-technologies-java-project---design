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

public class NoticeAdapter extends RecyclerView.Adapter<NoticeAdapter.VH> {
    private final List<String[]> data = Arrays.asList(
        new String[]{"Maintenance Update","Water tank cleaning on Sunday","2025-11-05"},
        new String[]{"Electricity Issue","Power maintenance 9–11 AM","2025-11-06"}
    );

    @NonNull @Override public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_notice, parent, false);
        return new VH(v);
    }
    @Override public void onBindViewHolder(@NonNull VH h, int i) {
        String[] n = data.get(i);
        h.t.setText(n[0]); h.d.setText(n[1]); h.dt.setText(n[2]);
    }
    @Override public int getItemCount(){ return data.size(); }
    static class VH extends RecyclerView.ViewHolder {
        TextView t,d,dt; VH(View v){ super(v);
            t=v.findViewById(R.id.tvTitle); d=v.findViewById(R.id.tvDesc); dt=v.findViewById(R.id.tvDate);
        }
    }
}
