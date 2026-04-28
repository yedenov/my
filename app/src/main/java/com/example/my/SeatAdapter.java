package com.example.my;

import android.view.*;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class SeatAdapter extends RecyclerView.Adapter<SeatAdapter.VH> {

    ArrayList<Boolean> selected;

    public SeatAdapter(ArrayList<Boolean> seats) {
        selected = new ArrayList<>();
        for(int i=0;i<seats.size();i++) selected.add(false);
    }

    @Override
    public VH onCreateViewHolder(ViewGroup p,int v){
        return new VH(LayoutInflater.from(p.getContext()).inflate(R.layout.item_seat,p,false));
    }

    @Override
    public void onBindViewHolder(VH h,int pos){
        h.img.setImageResource(selected.get(pos)?R.drawable.seat_selected:R.drawable.seat_free);

        h.img.setOnClickListener(v->{
            selected.set(pos,!selected.get(pos));
            notifyItemChanged(pos);
        });
    }

    @Override public int getItemCount(){return selected.size();}

    public int getSelectedCount(){
        int c=0;
        for(Boolean b:selected) if(b) c++;
        return c;
    }

    static class VH extends RecyclerView.ViewHolder{
        ImageView img;
        VH(View v){
            super(v);
            img=v.findViewById(R.id.seat);
        }
    }
}