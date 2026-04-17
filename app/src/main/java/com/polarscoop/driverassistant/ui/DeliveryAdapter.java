package com.polarscoop.driverassistant.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.polarscoop.driverassistant.R;
import com.polarscoop.driverassistant.model.Delivery;

import java.util.ArrayList;
import java.util.List;

public class DeliveryAdapter extends RecyclerView.Adapter<DeliveryAdapter.ViewHolder> {

    private List<Delivery> deliveries = new ArrayList<>();
    private final OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(Delivery delivery);
    }

    public DeliveryAdapter(OnItemClickListener listener) {
        this.listener = listener;
    }

    public void setDeliveries(List<Delivery> deliveries) {
        this.deliveries = deliveries;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_delivery, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Delivery delivery = deliveries.get(position);
        holder.tvStoreName.setText(delivery.storeName);
        holder.tvAddress.setText(delivery.address);
        holder.tvStatus.setText(delivery.status);
        
        // Simple status coloring
        if ("Delivered".equals(delivery.status)) {
            holder.tvStatus.setTextColor(0xFF4CAF50);
        } else if ("Failed".equals(delivery.status)) {
            holder.tvStatus.setTextColor(0xFFF44336);
        } else {
            holder.tvStatus.setTextColor(0xFF000000);
        }

        holder.itemView.setOnClickListener(v -> listener.onItemClick(delivery));
    }

    @Override
    public int getItemCount() {
        return deliveries.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvStoreName, tvAddress, tvStatus;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvStoreName = itemView.findViewById(R.id.tvStoreName);
            tvAddress = itemView.findViewById(R.id.tvAddress);
            tvStatus = itemView.findViewById(R.id.tvStatus);
        }
    }
}
