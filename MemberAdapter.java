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

public class MemberAdapter extends RecyclerView.Adapter<MemberAdapter.VH> {
    private final List<String[]> data = Arrays.asList(
        new String[]{"Yash Radadiya","A-101","9157906543"},
        new String[]{"Ravi Patel","A-102","8888888888"}
    );

    @NonNull @Override public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_member, parent, false);
        return new VH(v);
    }
    @Override public void onBindViewHolder(@NonNull VH h, int i) {
        String[] m = data.get(i);
        h.n.setText(m[0]); h.f.setText(m[1]); h.p.setText(m[2]);
    }
    @Override public int getItemCount(){ return data.size(); }
    static class VH extends RecyclerView.ViewHolder {
        TextView n,f,p; VH(View v){ super(v);
            n=v.findViewById(R.id.tvName); f=v.findViewById(R.id.tvFlat); p=v.findViewById(R.id.tvPhone);
        }
    }
}
