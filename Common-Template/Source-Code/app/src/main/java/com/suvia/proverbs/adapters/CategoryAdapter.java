package com.suvia.proverbs.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.suvia.proverbs.R;
import com.suvia.proverbs.models.CategoryProgress;

import java.util.ArrayList;
import java.util.List;

public class CategoryAdapter extends RecyclerView.Adapter<CategoryAdapter.CategoryViewHolder> {

    public interface OnCategoryClickListener {
        void onCategoryClick(CategoryProgress categoryProgress);
    }

    private final List<CategoryProgress> items = new ArrayList<>();
    private final OnCategoryClickListener listener;

    public CategoryAdapter(OnCategoryClickListener listener) {
        this.listener = listener;
    }

    public void submitList(List<CategoryProgress> newItems) {
        items.clear();
        items.addAll(newItems);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public CategoryViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_category_grid, parent, false);
        return new CategoryViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CategoryViewHolder holder, int position) {
        CategoryProgress cp = items.get(position);
        String nameEn = cp.getCategory().getNameEn();
        String nameTa = cp.getCategory().getNameTa();

        holder.tvInitial.setText(nameEn.isEmpty() ? "?" : nameEn.substring(0, 1).toUpperCase());
        holder.tvNameEn.setText(nameEn);
        holder.tvNameTa.setText(nameTa);
        holder.tvCount.setText(cp.getLearnedCount() + "/" + cp.getTotalCount() + " learned");

        holder.itemView.setOnClickListener(v -> listener.onCategoryClick(cp));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class CategoryViewHolder extends RecyclerView.ViewHolder {
        final TextView tvInitial;
        final TextView tvNameEn;
        final TextView tvNameTa;
        final TextView tvCount;

        CategoryViewHolder(@NonNull View itemView) {
            super(itemView);
            tvInitial = itemView.findViewById(R.id.tv_cat_initial);
            tvNameEn = itemView.findViewById(R.id.tv_cat_name_en);
            tvNameTa = itemView.findViewById(R.id.tv_cat_name_ta);
            tvCount = itemView.findViewById(R.id.tv_cat_count);
        }
    }
}
