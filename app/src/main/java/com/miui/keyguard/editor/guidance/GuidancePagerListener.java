package com.miui.keyguard.editor.guidance;

import android.util.Log;
import android.widget.Button;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.miui.keyguard.editor.R;
import kotlin.Metadata;
import miuix.appcompat.app.AlertDialog;

/* compiled from: GuidancePagerListener.kt */
@Metadata
/* loaded from: classes2.dex */
public final class GuidancePagerListener extends ViewPager2.OnPageChangeCallback {
    public final AlertDialog guidanceDialog = null;
    public final LinearLayoutCompat indicator = null;
    public final int pagerLastIndex = 0;
    public final RecyclerView recyclerView = null;
    public int selectedPosition;
    public final String tag = null;

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public void onPageScrollStateChanged(int i) {
        GuidanceViewHolder findViewHolder;
        super.onPageScrollStateChanged(i);
        int i2 = this.selectedPosition;
        if (i2 != -1) {
            if (i != 0) {
                if (i == 1 && (findViewHolder = findViewHolder(i2)) != null) {
                    findViewHolder.stop();
                    return;
                }
                return;
            }
            Log.i(this.tag, "onPageScrollStateChanged selectedPosition " + i2);
            GuidanceViewHolder findViewHolder2 = findViewHolder(this.selectedPosition);
            if (findViewHolder2 != null) {
                findViewHolder2.play();
            }
        }
    }

    public final GuidanceViewHolder findViewHolder(int i) {
        RecyclerView.ViewHolder findViewHolderForAdapterPosition = this.recyclerView.findViewHolderForAdapterPosition(i);
        if (findViewHolderForAdapterPosition instanceof GuidanceViewHolder) {
            return (GuidanceViewHolder) findViewHolderForAdapterPosition;
        }
        return null;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public void onPageSelected(int i) {
        int i2;
        int i3 = this.selectedPosition;
        if (i3 != -1) {
            this.indicator.getChildAt(i3).setSelected(false);
            GuidanceViewHolder findViewHolder = findViewHolder(this.selectedPosition);
            if (findViewHolder != null) {
                findViewHolder.stop();
            }
        } else {
            GuidanceViewHolder findViewHolder2 = findViewHolder(i);
            if (findViewHolder2 != null) {
                findViewHolder2.play();
            }
        }
        this.indicator.getChildAt(i).setSelected(true);
        Button button = this.guidanceDialog.getButton(-1);
        if (i < this.pagerLastIndex) {
            i2 = R.string.kg_guidance_dialog_positive_button_text_next_step;
        } else {
            i2 = R.string.kg_guidance_dialog_positive_button_text_start;
        }
        button.setText(i2);
        this.selectedPosition = i;
    }
}
