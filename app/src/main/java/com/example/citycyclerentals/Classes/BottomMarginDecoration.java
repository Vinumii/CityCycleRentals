package com.example.citycyclerentals.Classes;

import android.graphics.Rect;
import android.view.View;

import androidx.recyclerview.widget.RecyclerView;

public class BottomMarginDecoration extends RecyclerView.ItemDecoration {
    private final int bottomMargin;

    public BottomMarginDecoration(int bottomMargin) {
        this.bottomMargin = bottomMargin;
    }

    @Override
    public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        super.getItemOffsets(outRect, view, parent, state);

        int position = parent.getChildAdapterPosition(view);
        int itemCount = parent.getAdapter().getItemCount();

        if (position == itemCount - 1) { // Check if it's the last item
            outRect.bottom = bottomMargin;
        }
    }
}
