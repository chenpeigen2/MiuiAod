package com.miui.keyguard.shortcuts.manager;

import android.content.Context;
import android.database.ContentObserver;
import android.os.Handler;
import android.os.Looper;
import com.miui.keyguard.shortcuts.data.ShortcutEntity;
import com.miui.keyguard.shortcuts.utils.DataUtils;
import com.miui.keyguard.shortcuts.utils.LogUtils;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: ShortcutOverlayManager.kt */
@Metadata
/* loaded from: classes2.dex */
public final class ShortcutOverlayManager {
    public static final Companion Companion = new Companion(null);
    public final MutableStateFlow _shortcutLeftOverlayFlow;
    public final MutableStateFlow _shortcutRightOverlayFlow;
    public ShortcutEntity attachedLeftShortcut;
    public ShortcutEntity attachedRightShortcut;
    public final Context context;
    public final CoroutineScope coroutineScope;
    public final ShortcutOverlayRepositoryImpl overlayRepository;
    public final StateFlow shortcutLeftOverlayFlow;
    public final ContentObserver shortcutObserver;
    public final StateFlow shortcutRightOverlayFlow;

    /* JADX WARN: Type inference failed for: r0v9, types: [com.miui.keyguard.shortcuts.manager.ShortcutOverlayManager$shortcutObserver$1] */
    public ShortcutOverlayManager(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.overlayRepository = new ShortcutOverlayRepositoryImpl(context);
        this.coroutineScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().getImmediate());
        DataUtils dataUtils = DataUtils.INSTANCE;
        this.attachedLeftShortcut = dataUtils.getUNKNOWN_ENTITY();
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(new Pair("empty_unique_tag", dataUtils.getUNKNOWN_ENTITY()));
        this._shortcutLeftOverlayFlow = MutableStateFlow;
        this.shortcutLeftOverlayFlow = FlowKt.asStateFlow(MutableStateFlow);
        this.attachedRightShortcut = dataUtils.getUNKNOWN_ENTITY();
        MutableStateFlow MutableStateFlow2 = StateFlowKt.MutableStateFlow(new Pair("empty_unique_tag", dataUtils.getUNKNOWN_ENTITY()));
        this._shortcutRightOverlayFlow = MutableStateFlow2;
        this.shortcutRightOverlayFlow = FlowKt.asStateFlow(MutableStateFlow2);
        final Handler handler = new Handler(Looper.getMainLooper());
        this.shortcutObserver = new ContentObserver(handler) { // from class: com.miui.keyguard.shortcuts.manager.ShortcutOverlayManager$shortcutObserver$1
            @Override // android.database.ContentObserver
            public void onChange(boolean z) {
                CoroutineScope coroutineScope;
                coroutineScope = ShortcutOverlayManager.this.coroutineScope;
                BuildersKt.launch(coroutineScope, null, null, new ShortcutOverlayManager$shortcutObserver$1$onChange$1(ShortcutOverlayManager.this, null));
            }
        };
    }

    public final StateFlow getShortcutLeftOverlayFlow() {
        return this.shortcutLeftOverlayFlow;
    }

    public final StateFlow getShortcutRightOverlayFlow() {
        return this.shortcutRightOverlayFlow;
    }

    public static /* synthetic */ Object updateShortcutOverlayFromRemote$default(ShortcutOverlayManager shortcutOverlayManager, boolean z, boolean z2, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            z2 = false;
        }
        return shortcutOverlayManager.updateShortcutOverlayFromRemote(z, z2, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object updateShortcutOverlayFromRemote(boolean z, boolean z2, Continuation continuation) {
        ShortcutOverlayManager$updateShortcutOverlayFromRemote$1 shortcutOverlayManager$updateShortcutOverlayFromRemote$1;
        int i;
        String uniqueTag = null;
        MutableStateFlow mutableStateFlow = null;
        if (continuation instanceof ShortcutOverlayManager$updateShortcutOverlayFromRemote$1) {
            shortcutOverlayManager$updateShortcutOverlayFromRemote$1 = (ShortcutOverlayManager$updateShortcutOverlayFromRemote$1) continuation;
            int i2 = shortcutOverlayManager$updateShortcutOverlayFromRemote$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                shortcutOverlayManager$updateShortcutOverlayFromRemote$1.label = i2 - Integer.MIN_VALUE;
                Object obj = shortcutOverlayManager$updateShortcutOverlayFromRemote$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = shortcutOverlayManager$updateShortcutOverlayFromRemote$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    ShortcutEntity shortcutEntity = z ? this.attachedLeftShortcut : this.attachedRightShortcut;
                    MutableStateFlow mutableStateFlow2 = z ? this._shortcutLeftOverlayFlow : this._shortcutRightOverlayFlow;
                    if (shortcutEntity.isEmptyOrUnknown()) {
                        mutableStateFlow2.setValue(new Pair(shortcutEntity.getUniqueTag(), null));
                        return Unit.INSTANCE;
                    }
                    uniqueTag = shortcutEntity.getUniqueTag();
                    ShortcutOverlayRepositoryImpl shortcutOverlayRepositoryImpl = this.overlayRepository;
                    String packageName = shortcutEntity.getPackageName();
                    String tag = shortcutEntity.getTag();
                    shortcutOverlayManager$updateShortcutOverlayFromRemote$1.L$0 = this;
                    shortcutOverlayManager$updateShortcutOverlayFromRemote$1.L$1 = mutableStateFlow2;
                    shortcutOverlayManager$updateShortcutOverlayFromRemote$1.L$2 = uniqueTag;
                    shortcutOverlayManager$updateShortcutOverlayFromRemote$1.Z$0 = z;
                    shortcutOverlayManager$updateShortcutOverlayFromRemote$1.Z$1 = z2;
                    shortcutOverlayManager$updateShortcutOverlayFromRemote$1.label = 1;
                    obj = shortcutOverlayRepositoryImpl.getShortcut(packageName, tag, shortcutOverlayManager$updateShortcutOverlayFromRemote$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    mutableStateFlow = mutableStateFlow2;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    z2 = shortcutOverlayManager$updateShortcutOverlayFromRemote$1.Z$1;
                    z = shortcutOverlayManager$updateShortcutOverlayFromRemote$1.Z$0;
                    String str = (String) shortcutOverlayManager$updateShortcutOverlayFromRemote$1.L$2;
                    mutableStateFlow = (MutableStateFlow) shortcutOverlayManager$updateShortcutOverlayFromRemote$1.L$1;
                    ShortcutOverlayManager shortcutOverlayManager = (ShortcutOverlayManager) shortcutOverlayManager$updateShortcutOverlayFromRemote$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    uniqueTag = str;
                }
                ShortcutEntity shortcutEntity2 = (ShortcutEntity) obj;
                if (Intrinsics.areEqual(uniqueTag, (!z ? this.attachedLeftShortcut : this.attachedRightShortcut).getUniqueTag())) {
                    if (z2) {
                        mutableStateFlow.setValue(new Pair(DataUtils.INSTANCE.getUNKNOWN_ENTITY().getUniqueTag(), null));
                    }
                    mutableStateFlow.setValue(new Pair(uniqueTag, shortcutEntity2));
                }
                return Unit.INSTANCE;
            }
        }
        shortcutOverlayManager$updateShortcutOverlayFromRemote$1 = new ShortcutOverlayManager$updateShortcutOverlayFromRemote$1(this, continuation);
        Object obj2 = shortcutOverlayManager$updateShortcutOverlayFromRemote$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = shortcutOverlayManager$updateShortcutOverlayFromRemote$1.label;
        if (i != 0) {
        }
        ShortcutEntity shortcutEntity22 = (ShortcutEntity) obj2;
        if (Intrinsics.areEqual(uniqueTag, (!z ? this.attachedLeftShortcut : this.attachedRightShortcut).getUniqueTag())) {
        }
        return Unit.INSTANCE;
    }

    public final void attachShortcut(ShortcutEntity shortcut, boolean z) {
        Intrinsics.checkNotNullParameter(shortcut, "shortcut");
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        if (z && shortcut.isUniqueTagSame(this.attachedLeftShortcut)) {
            if (shortcut.isOverlay() == this.attachedLeftShortcut.isOverlay()) {
                return;
            } else {
                booleanRef.element = true;
            }
        }
        if (!z && shortcut.isUniqueTagSame(this.attachedRightShortcut)) {
            if (shortcut.isOverlay() == this.attachedRightShortcut.isOverlay()) {
                return;
            } else {
                booleanRef.element = true;
            }
        }
        LogUtils.logI$default(LogUtils.INSTANCE, "ShortcutOverlayManager", "attachShortcut shortcut:" + shortcut + ", isLeft: " + z + ", forceNotify:" + booleanRef.element, null, 4, null);
        if (z) {
            this.attachedLeftShortcut = shortcut;
        } else {
            this.attachedRightShortcut = shortcut;
        }
        BuildersKt.launch(this.coroutineScope, null, null, new ShortcutOverlayManager$attachShortcut$1(this, z, booleanRef, null));
    }

    public final Object deleteShortcuts(String str, Continuation continuation) {
        Object deleteShortcuts = this.overlayRepository.deleteShortcuts(str, continuation);
        return deleteShortcuts == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? deleteShortcuts : Unit.INSTANCE;
    }

    public final void init() {
        try {
            this.context.getContentResolver().registerContentObserver(ShortcutOverlayRepositoryImpl.Companion.getCONTENT_URI(), true, this.shortcutObserver);
        } catch (Exception e) {
            LogUtils.logE$default(LogUtils.INSTANCE, "ShortcutOverlayManager", "registerContentObserver error, " + e.getMessage(), null, 4, null);
        }
    }

    public final void release() {
        try {
            this.context.getContentResolver().unregisterContentObserver(this.shortcutObserver);
        } catch (Exception e) {
            LogUtils.logE$default(LogUtils.INSTANCE, "ShortcutOverlayManager", "unregisterContentObserver error, " + e.getMessage(), null, 4, null);
        }
        CoroutineScopeKt.cancel(this.coroutineScope, null);
    }

    /* compiled from: ShortcutOverlayManager.kt */
    @Metadata
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }
    }
}
