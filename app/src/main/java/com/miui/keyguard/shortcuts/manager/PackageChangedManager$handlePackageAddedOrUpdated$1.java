package com.miui.keyguard.shortcuts.manager;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import com.miui.keyguard.shortcuts.utils.DataUtils;
import com.miui.keyguard.shortcuts.utils.LogUtils;
import com.miui.keyguard.shortcuts.utils.PackageUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: PackageChangedManager.kt */
@Metadata
@DebugMetadata(c = "com.miui.keyguard.shortcuts.manager.PackageChangedManager$handlePackageAddedOrUpdated$1", f = "PackageChangedManager.kt", l = {109}, m = "invokeSuspend")
/* loaded from: classes2.dex */
public final class PackageChangedManager$handlePackageAddedOrUpdated$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ boolean $isUpdate;
    public final /* synthetic */ String $packageName;
    public int label;
    public final /* synthetic */ PackageChangedManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PackageChangedManager$handlePackageAddedOrUpdated$1(boolean z, String str, Context context, PackageChangedManager packageChangedManager, Continuation continuation) {
        super(2, continuation);
        this.$isUpdate = z;
        this.$packageName = str;
        this.$context = context;
        this.this$0 = packageChangedManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new PackageChangedManager$handlePackageAddedOrUpdated$1(this.$isUpdate, this.$packageName, this.$context, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2

    public Object invoke(Object p0, Object p1) {
        return invokeSpecialised((CoroutineScope) p0, (Continuation) p1);
    }
    public final Object invokeSpecialised(CoroutineScope coroutineScope, Continuation continuation) {
        return ((PackageChangedManager$handlePackageAddedOrUpdated$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            LogUtils logUtils = LogUtils.INSTANCE;
            String str = this.$isUpdate ? "update" : "install";
            logUtils.logD("PackageChangedManager", str + " success : " + this.$packageName, null);
            ApplicationInfo applicationInfo = PackageUtils.INSTANCE.getApplicationInfo(this.$context, this.$packageName);
            if (applicationInfo != null && applicationInfo.metaData != null) {
                String str2 = this.$packageName;
                Context context = this.$context;
                boolean z = this.$isUpdate;
                PackageChangedManager packageChangedManager = this.this$0;
                List shortcutDataFromApplication$default = DataUtils.INSTANCE.getShortcutDataFromApplication(applicationInfo, str2, context, null, true);
                MainCoroutineDispatcher main = Dispatchers.getMain();
                PackageChangedManager$handlePackageAddedOrUpdated$1$1$1 packageChangedManager$handlePackageAddedOrUpdated$1$1$1 = new PackageChangedManager$handlePackageAddedOrUpdated$1$1$1(z, packageChangedManager, str2, shortcutDataFromApplication$default, null);
                this.label = 1;
                if (BuildersKt.withContext(main, packageChangedManager$handlePackageAddedOrUpdated$1$1$1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
