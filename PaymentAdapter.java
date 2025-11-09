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

public class PaymentAdapter extends RecyclerView.Adapter<PaymentAdapter.VH> {
    private final List<String[]> data = Arrays.asList(
        new String[]{"Yash Radadiya","November","1200 - Paid"},
        new String[]{"Ravi Patel","November","1200 - Pending"}
    );

    @NonNull @Override public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_payment, parent, false);
        return new VH(v);
    }
    @Override public void onBindViewHolder(@NonNull VH h, int i) {
        String[] p = data.get(i);
        h.u.setText(p[0]); h.m.setText(p[1]); h.a.setText(p[2]);
    }
    @Override public int getItemCount(){ return data.size(); }
    static class VH extends RecyclerView.ViewHolder {
        TextView u,m,a; VH(View v){ super(v);
            u=v.findViewById(R.id.tvUser); m=v.findViewById(R.id.tvMonth); a=v.findViewById(R.id.tvAmount);
        }
    }
}
