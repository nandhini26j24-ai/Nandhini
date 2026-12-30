package com.suvia.proverbs.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.suvia.proverbs.R;
import com.suvia.proverbs.models.QuizAttempt;
import com.suvia.proverbs.utils.DateUtils;

import java.util.ArrayList;
import java.util.List;

public class QuizHistoryAdapter extends RecyclerView.Adapter<QuizHistoryAdapter.AttemptViewHolder> {
    private final List<QuizAttempt> items = new ArrayList<>();

    public void submitList(List<QuizAttempt> attempts) {
        items.clear();
        items.addAll(attempts);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public AttemptViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_quiz_attempt, parent, false);
        return new AttemptViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AttemptViewHolder holder, int position) {
        QuizAttempt attempt = items.get(position);
        holder.tvMode.setText(attempt.getModeLabel());
        holder.tvDate.setText(DateUtils.formatDisplay(attempt.getCompletedAt()));
        holder.tvScore.setText(attempt.getScore() + "/" + attempt.getTotalQuestions()
                + " (" + attempt.getPercent() + "%)");
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class AttemptViewHolder extends RecyclerView.ViewHolder {
        final TextView tvMode;
        final TextView tvDate;
        final TextView tvScore;

        AttemptViewHolder(@NonNull View itemView) {
            super(itemView);
            tvMode = itemView.findViewById(R.id.tv_attempt_mode);
            tvDate = itemView.findViewById(R.id.tv_attempt_date);
            tvScore = itemView.findViewById(R.id.tv_attempt_score);
        }
    }
}
