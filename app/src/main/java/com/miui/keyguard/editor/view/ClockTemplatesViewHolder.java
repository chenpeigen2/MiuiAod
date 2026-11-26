package com.miui.keyguard.editor.view;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.miui.keyguard.editor.R;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ClockTemplatePagerAdapter.kt */
@Metadata
@SourceDebugExtension
/* loaded from: classes2.dex */
public final class ClockTemplatesViewHolder extends RecyclerView.ViewHolder {
    public final ClockTemplateAdapter clockTemplateAdapter;
    public final RecyclerView recyclerView;
    public final TextView templatesTitle;

    public static final void bindClockTemplatesView$lambda$2(View view) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClockTemplatesViewHolder(View itemView, Function2 clickCallback) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(clickCallback, "clickCallback");
        View findViewById = itemView.findViewById(R.id.clock_template_title);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        this.templatesTitle = (TextView) findViewById;
        View findViewById2 = itemView.findViewById(R.id.kg_clock_template_horizontal_recycler);
        Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) findViewById2;
        this.recyclerView = recyclerView;
        ClockTemplateAdapter clockTemplateAdapter = new ClockTemplateAdapter(clickCallback);
        this.clockTemplateAdapter = clockTemplateAdapter;
        recyclerView.setAdapter(clockTemplateAdapter);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(recyclerView.getContext());
        linearLayoutManager.setOrientation(0);
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.setNestedScrollingEnabled(false);
    }

    public final ClockTemplateAdapter getClockTemplateAdapter() {
        return this.clockTemplateAdapter;
    }

    public final void bindClockTemplatesView(ClockTemplateRow clockTemplateRow) {
        Intrinsics.checkNotNullParameter(clockTemplateRow, "clockTemplateRow");
        this.templatesTitle.setText(this.itemView.getResources().getString(clockTemplateRow.getTitleId()));
        this.templatesTitle.getRootView().setOnClickListener(new View.OnClickListener() { // from class: com.miui.keyguard.editor.view.ClockTemplatesViewHolder$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ClockTemplatesViewHolder.bindClockTemplatesView$lambda$2(view);
            }
        });
        ClockTemplateAdapter clockTemplateAdapter = this.clockTemplateAdapter;
        clockTemplateAdapter.setTitleRes(clockTemplateRow.getTitleId());
        clockTemplateAdapter.submitList(clockTemplateRow.getTemplateList());
        Iterator it = clockTemplateRow.getTemplateList().iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            } else if (((ClockTemplateItem) it.next()).isSelected()) {
                break;
            } else {
                i++;
            }
        }
        if (i != -1) {
            final int iFinal = i;
            this.recyclerView.post(new Runnable() { // from class: com.miui.keyguard.editor.view.ClockTemplatesViewHolder$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    ClockTemplatesViewHolder.bindClockTemplatesView$lambda$6$lambda$5(ClockTemplatesViewHolder.this, iFinal);
                }
            });
        }
    }

    public static final void bindClockTemplatesView$lambda$6$lambda$5(ClockTemplatesViewHolder clockTemplatesViewHolder, int i) {
        RecyclerView.LayoutManager layoutManager = clockTemplatesViewHolder.recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager != null) {
            linearLayoutManager.scrollToPositionWithOffset(i, clockTemplatesViewHolder.itemView.getResources().getDimensionPixelSize(R.dimen.kg_clock_template_recycler_view_margin_start));
        }
    }
}
