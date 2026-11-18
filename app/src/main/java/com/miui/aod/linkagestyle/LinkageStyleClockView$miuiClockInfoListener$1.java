package com.miui.aod.linkagestyle;

import android.util.Log;
import android.view.ViewParent;
import com.miui.aod.AODView;
import com.miui.aod.DozeHost;
import com.miui.aod.doze.DozeMachine;
import com.miui.clock.MiuiClockController;
import com.miui.clock.module.ClockBean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LinkageStyleClockView.kt */
@Metadata
/* loaded from: classes.dex */
public final class LinkageStyleClockView$miuiClockInfoListener$1 implements MiuiClockController.MiuiClockInfoListener {
    public final /* synthetic */ LinkageStyleClockView this$0;

    public LinkageStyleClockView$miuiClockInfoListener$1(LinkageStyleClockView linkageStyleClockView) {
        this.this$0 = linkageStyleClockView;
    }

    @Override // com.miui.clock.MiuiClockController.MiuiClockInfoListener
    public void onMiuiClockInfoChange(ClockBean clockBean, boolean z) {
        String str;
        DozeHost host;
        DozeMachine.Service service;
        DozeMachine dozeMachine;
        DozeHost host2;
        DozeHost host3;
        DozeMachine.Service service2;
        DozeMachine dozeMachine2;
        ViewParent parent;
        ViewParent parent2;
        int i;
        Log.d(this.this$0.getTAG(), "onMiuiClockInfoChange: " + (clockBean != null ? clockBean.getTemplateId() : null));
        if (clockBean != null) {
            str = this.this$0.mCurrentClockTemplateId;
            if (Intrinsics.areEqual(str, clockBean.getTemplateId())) {
                i = this.this$0.mClockViewStyle;
                if (i == clockBean.getStyle()) {
                    return;
                }
            }
            ViewParent parent3 = this.this$0.getParent();
            Object parent4 = (parent3 == null || (parent = parent3.getParent()) == null || (parent2 = parent.getParent()) == null) ? null : parent2.getParent();
            AODView aODView = parent4 instanceof AODView ? (AODView) parent4 : null;
            if (aODView != null && (host3 = aODView.getHost()) != null && (service2 = host3.getService()) != null && (dozeMachine2 = service2.getDozeMachine()) != null) {
                dozeMachine2.preDestroyForChange();
            }
            if (aODView != null && (host2 = aODView.getHost()) != null) {
                host2.updateClockTypeForChange();
            }
            if (aODView != null && (host = aODView.getHost()) != null && (service = host.getService()) != null && (dozeMachine = service.getDozeMachine()) != null) {
                dozeMachine.rebindForChange();
            }
            if (aODView != null) {
                aODView.handleUpdateIcons(true);
            }
        }
    }

    @Override // com.miui.clock.MiuiClockController.MiuiClockInfoListener
    public void onDualClockChange(boolean z) {
        int i;
        LinkageStyleClockView linkageStyleClockView = this.this$0;
        i = linkageStyleClockView.mSize;
        linkageStyleClockView.updateClockViewLayout(i);
    }

    @Override // com.miui.clock.MiuiClockController.MiuiClockInfoListener
    public void onClockBeanChange(ClockBean clockBean, boolean z) {
        boolean z2;
        this.this$0.updateBattery();
        z2 = this.this$0.isBindView;
        if (z2) {
            this.this$0.isBindView = false;
        } else {
            this.this$0.setMClockIsChange(true);
        }
    }
}
