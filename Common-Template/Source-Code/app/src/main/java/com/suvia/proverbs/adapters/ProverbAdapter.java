package com.suvia.proverbs.adapters;

import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.suvia.proverbs.R;
import com.suvia.proverbs.models.Proverb;

import java.util.ArrayList;
import java.util.List;

public class ProverbAdapter extends RecyclerView.Adapter<ProverbAdapter.ProverbViewHolder> {
    public interface OnProverbClickListener {
        void onProverbClick(Proverb proverb);

        void onFavoriteToggle(Proverb proverb, int position);
    }

    private final List<Proverb> items = new ArrayList<>();
    private final OnProverbClickListener listener;
    private boolean showTransliteration = true;
    private float fontScale = 1.0f;

    public ProverbAdapter(OnProverbClickListener listener) {
        this.listener = listener;
    }

    public void submitList(List<Proverb> newItems) {
        items.clear();
        items.addAll(newItems);
        notifyDataSetChanged();
    }

    public void setDisplayPreferences(boolean showTransliteration, float fontScale) {
        this.showTransliteration = showTransliteration;
        this.fontScale = fontScale;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ProverbViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_proverb, parent, false);
        return new ProverbViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ProverbViewHolder holder, int position) {
        Proverb proverb = items.get(position);
        holder.tvCategory.setText(proverb.getCategoryNameEn() + " · " + proverb.getCategoryNameTa());
        holder.tvDifficulty.setText(proverb.getDifficultyLabel());
        holder.tvTamil.setText(proverb.getTamilText());
        holder.tvTamil.setTextSize(TypedValue.COMPLEX_UNIT_SP, 17f * fontScale);
        holder.tvTranslit.setText(proverb.getTransliteration());
        holder.tvTranslit.setVisibility(showTransliteration ? View.VISIBLE : View.GONE);
        holder.tvEnglish.setText(proverb.getEnglishEquivalent());
        holder.tvEnglish.setTextSize(TypedValue.COMPLEX_UNIT_SP, 15f * fontScale);
        holder.tvMeaning.setText(proverb.getMeaningEn());
        holder.ivLearned.setVisibility(proverb.isLearned() ? View.VISIBLE : View.GONE);
        holder.btnFavorite.setImageResource(proverb.isFavorite()
                ? R.drawable.ic_heart_filled : R.drawable.ic_heart_outline);

        holder.itemView.setOnClickListener(v -> listener.onProverbClick(proverb));
        holder.btnFavorite.setOnClickListener(v -> listener.onFavoriteToggle(proverb, holder.getBindingAdapterPosition()));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class ProverbViewHolder extends RecyclerView.ViewHolder {
        final TextView tvCategory;
        final TextView tvDifficulty;
        final ImageView ivLearned;
        final ImageButton btnFavorite;
        final TextView tvTamil;
        final TextView tvTranslit;
        final TextView tvEnglish;
        final TextView tvMeaning;

        ProverbViewHolder(@NonNull View itemView) {
            super(itemView);
            tvCategory = itemView.findViewById(R.id.tv_item_category);
            tvDifficulty = itemView.findViewById(R.id.tv_item_difficulty);
            ivLearned = itemView.findViewById(R.id.iv_item_learned);
            btnFavorite = itemView.findViewById(R.id.btn_item_favorite);
            tvTamil = itemView.findViewById(R.id.tv_item_tamil);
            tvTranslit = itemView.findViewById(R.id.tv_item_translit);
            tvEnglish = itemView.findViewById(R.id.tv_item_english);
            tvMeaning = itemView.findViewById(R.id.tv_item_meaning);
        }
    }
}
