package com.quantumsparkconver.unitaraxapp;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.card.MaterialCardView;

import java.util.List;

/**
 * RecyclerView adapter for displaying unit conversion category cards.
 */
public class CategoryAdapter extends RecyclerView.Adapter<CategoryAdapter.CategoryViewHolder> {

    private final List<UnitCategory> categories;
    private final LayoutInflater inflater;

    public CategoryAdapter(Context context, List<UnitCategory> categories) {
        this.categories = categories;
        this.inflater = LayoutInflater.from(context);
    }

    @NonNull
    @Override
    public CategoryViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = inflater.inflate(R.layout.item_category, parent, false);
        return new CategoryViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CategoryViewHolder holder, int position) {
        UnitCategory category = categories.get(position);
        holder.iconView.setImageResource(category.getIconResId());
        holder.labelView.setText(category.getTitle());

        holder.cardView.setOnClickListener(v -> {
            Intent intent = new Intent(v.getContext(), ConverterActivity.class);
            intent.putExtra(ConverterActivity.EXTRA_CATEGORY_KEY, category.getCategoryKey());
            v.getContext().startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return categories.size();
    }

    static class CategoryViewHolder extends RecyclerView.ViewHolder {
        final MaterialCardView cardView;
        final ImageView iconView;
        final TextView labelView;

        CategoryViewHolder(@NonNull View itemView) {
            super(itemView);
            cardView = (MaterialCardView) itemView;
            iconView = itemView.findViewById(R.id.category_icon);
            labelView = itemView.findViewById(R.id.category_label);
        }
    }
}
