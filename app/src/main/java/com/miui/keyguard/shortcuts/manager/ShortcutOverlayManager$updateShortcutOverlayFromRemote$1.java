package com.miui.keyguard.shortcuts.manager;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: ShortcutOverlayManager.kt */
@Metadata
@DebugMetadata(c = "com.miui.keyguard.shortcuts.manager.ShortcutOverlayManager", f = "ShortcutOverlayManager.kt", l = {61}, m = "updateShortcutOverlayFromRemote")
/* loaded from: classes2.dex */
public final class ShortcutOverlayManager$updateShortcutOverlayFromRemote$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public boolean Z$0;
    public boolean Z$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ShortcutOverlayManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShortcutOverlayManager$updateShortcutOverlayFromRemote$1(ShortcutOverlayManager shortcutOverlayManager, Continuation continuation) {
        super(continuation);
        this.this$0 = shortcutOverlayManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object updateShortcutOverlayFromRemote;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        updateShortcutOverlayFromRemote = this.this$0.updateShortcutOverlayFromRemote(false, false, this);
        return updateShortcutOverlayFromRemote;
    }
}
