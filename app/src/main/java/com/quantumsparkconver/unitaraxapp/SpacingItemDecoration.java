package com.quantumsparkconver.unitaraxapp;

import android.graphics.Rect;
import android.view.View;

import androidx.recyclerview.widget.RecyclerView;

/**
 * ItemDecoration for equal spacing in a grid RecyclerView.
 * Applies outer spacing (top + edges) and inner spacing (between items).
 */
public class SpacingItemDecoration extends RecyclerView.ItemDecoration {
    private final int outerSpacing;
    private final int innerSpacing;
    private final int spanCount;

    public SpacingItemDecoration(int outerSpacing, int innerSpacing, int spanCount) {
        this.outerSpacing = outerSpacing;
        this.innerSpacing = innerSpacing;
        this.spanCount = spanCount;
    }

    @Override
    public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        int position = parent.getChildAdapterPosition(view);
        int column = position % spanCount;
        int row = position / spanCount;

        // Inner spacing (equal distribution between items)
        outRect.left = column * innerSpacing / spanCount;
        outRect.right = innerSpacing - (column + 1) * innerSpacing / spanCount;
        outRect.top = row * innerSpacing / spanCount;
        outRect.bottom = innerSpacing - (row + 1) * innerSpacing / spanCount;

        // Outer spacing for edge items
        if (column == 0) outRect.left += outerSpacing;
        if (column == spanCount - 1) outRect.right += outerSpacing;
        if (row == 0) outRect.top += outerSpacing;
        outRect.bottom += outerSpacing;
    }
}
