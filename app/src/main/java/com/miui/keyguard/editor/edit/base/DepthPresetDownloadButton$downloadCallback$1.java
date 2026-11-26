package com.miui.keyguard.editor.edit.base;

import android.content.Context;
import com.miui.keyguard.editor.R;
import com.miui.maml.folme.AnimatedPropertyType;
import kotlin.Metadata;

/* compiled from: DepthPresetDownloadButton.kt */
@Metadata
/* loaded from: classes2.dex */
public final class DepthPresetDownloadButton$downloadCallback$1 implements DownloadButtonCallback {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ DepthPresetDownloadButton this$0;

    public DepthPresetDownloadButton$downloadCallback$1(DepthPresetDownloadButton depthPresetDownloadButton, Context context) {
        this.this$0 = depthPresetDownloadButton;
        this.$context = context;
    }

    @Override // com.miui.keyguard.editor.edit.base.DownloadButtonCallback
    public void onChanged(final int i, final int i2) {
        final DepthPresetDownloadButton depthPresetDownloadButton = this.this$0;
        final Context context = this.$context;
        depthPresetDownloadButton.post(new Runnable() { // from class: com.miui.keyguard.editor.edit.base.DepthPresetDownloadButton$downloadCallback$1$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                DepthPresetDownloadButton$downloadCallback$1.onChanged$lambda$0(i, depthPresetDownloadButton, i2, context);
            }
        });
    }

    public static final void onChanged$lambda$0(int i, DepthPresetDownloadButton depthPresetDownloadButton, int i2, Context context) {
        switch (i) {
            case AnimatedPropertyType.TEXT_SIZE /* 1002 */:
                if (depthPresetDownloadButton.getStatus() == 0) {
                    depthPresetDownloadButton.changeStatus(1, true);
                }
                depthPresetDownloadButton.changeProgressStatus(AnimatedPropertyType.TEXT_SIZE, i2);
                break;
            case AnimatedPropertyType.FILL_COLOR /* 1004 */:
                if (depthPresetDownloadButton.getStatus() == 1) {
                    depthPresetDownloadButton.changeStatus(0, true);
                    break;
                }
                break;
            case AnimatedPropertyType.STROKE_COLOR /* 1005 */:
                depthPresetDownloadButton.checkVideoFinish();
                break;
            case AnimatedPropertyType.CORNER_RADIUS_X /* 1006 */:
            case AnimatedPropertyType.TINT_COLOR /* 1008 */:
                if (depthPresetDownloadButton.getStatus() == 1) {
                    depthPresetDownloadButton.changeStatus(0, true);
                    depthPresetDownloadButton.getIcon().setImageResource(R.drawable.kg_function_icon_no_network);
                    depthPresetDownloadButton.getTextView().setText(context.getResources().getString(R.string.kg_depth_preset_network_fail));
                    break;
                }
                break;
        }
    }
}
