package com.miui.keyguard.editor.settings.data;

import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.util.Log;
import com.miui.keyguard.editor.data.bean.CommonConfig;
import com.miui.keyguard.editor.data.template.TemplateApi;
import com.miui.keyguard.editor.settings.data.CurrentTemplateDataSource;
import com.miui.keyguard.editor.utils.GsonSingletonKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: SettingsConfigChangeDataSource.kt */
@Metadata
@DebugMetadata(c = "com.miui.keyguard.editor.settings.data.SettingsConfigChangeDataSource$getSettingsConfigChangedEventFlow$1", f = "SettingsConfigChangeDataSource.kt", l = {50}, m = "invokeSuspend")
/* loaded from: classes2.dex */
public final class SettingsConfigChangeDataSource$getSettingsConfigChangedEventFlow$1 extends SuspendLambda implements Function2<ProducerScope<? super String>, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ SettingsConfigChangeDataSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingsConfigChangeDataSource$getSettingsConfigChangedEventFlow$1(SettingsConfigChangeDataSource settingsConfigChangeDataSource, Continuation continuation) {
        super(2, continuation);
        this.this$0 = settingsConfigChangeDataSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        SettingsConfigChangeDataSource$getSettingsConfigChangedEventFlow$1 settingsConfigChangeDataSource$getSettingsConfigChangedEventFlow$1 = new SettingsConfigChangeDataSource$getSettingsConfigChangedEventFlow$1(this.this$0, continuation);
        settingsConfigChangeDataSource$getSettingsConfigChangedEventFlow$1.L$0 = obj;
        return settingsConfigChangeDataSource$getSettingsConfigChangedEventFlow$1;
    }

    @Override // kotlin.jvm.functions.Function2

    public Object invoke(Object p0, Object p1) {
        return invokeSpecialised((ProducerScope) p0, (Continuation) p1);
    }
    public final Object invokeSpecialised(ProducerScope producerScope, Continuation continuation) {
        return ((SettingsConfigChangeDataSource$getSettingsConfigChangedEventFlow$1) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* SendChannel.trySend-JP2dKIU has a '-' in its name, not callable from Java. */
    private static Object trySend(kotlinx.coroutines.channels.SendChannel channel, Object value) {
        try {
            java.lang.reflect.Method m = kotlinx.coroutines.channels.SendChannel.class.getMethod("trySend-JP2dKIU", Object.class);
            return m.invoke(channel, value);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [android.database.ContentObserver, com.miui.keyguard.editor.settings.data.SettingsConfigChangeDataSource$getSettingsConfigChangedEventFlow$1$settingsConfigChangedListener$1] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final ProducerScope producerScope = (ProducerScope) this.L$0;
            final Handler handler = new Handler(Looper.getMainLooper());
            final SettingsConfigChangeDataSource settingsConfigChangeDataSource = this.this$0;
            final ContentObserver r3 = new ContentObserver(handler) { // from class: com.miui.keyguard.editor.settings.data.SettingsConfigChangeDataSource$getSettingsConfigChangedEventFlow$1$settingsConfigChangedListener$1
                @Override // android.database.ContentObserver
                public void onChange(boolean z, Uri uri) {
                    CommonConfig commonConfig;
                    super.onChange(z, uri);
                    String string = Settings.Secure.getString(settingsConfigChangeDataSource.getContext().getContentResolver(), "constant_template_editor_info");
                    if (string == null) {
                        return;
                    }
                    CommonConfig commonConfig2 = (CommonConfig) GsonSingletonKt.getGSON_SINGLETON().fromJson(string, CommonConfig.class);
                    Log.i("SettingsConfigChangeDataSource", "Settings template info changed uri=" + uri + ",templateConfig=" + commonConfig2);
                    CurrentTemplateDataSource.Companion companion = CurrentTemplateDataSource.Companion;
                    commonConfig = settingsConfigChangeDataSource.lastTemplateConfig;
                    boolean isConfigDiff = companion.isConfigDiff(commonConfig, commonConfig2);
                    TemplateApi companion2 = TemplateApi.Companion.getInstance(settingsConfigChangeDataSource.getContext());
                    boolean z2 = (companion2.isLockSetPkgSupportDepth() && companion2.isHomeSetPkgSupportDepth()) ? false : true;
                    if (!isConfigDiff || z2) {
                        return;
                    }
                    Log.i("SettingsConfigChangeDataSource", "config is changed, need to notify to refresh");
                    settingsConfigChangeDataSource.lastTemplateConfig = commonConfig2;
                    trySend(producerScope, "settings_template_info_changed");
                }
            };
            this.this$0.getContext().getContentResolver().registerContentObserver(Settings.Secure.getUriFor("constant_template_editor_info"), false, r3);
            final SettingsConfigChangeDataSource settingsConfigChangeDataSource2 = this.this$0;
            Function0 function0 = new Function0() { // from class: com.miui.keyguard.editor.settings.data.SettingsConfigChangeDataSource$getSettingsConfigChangedEventFlow$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit invokeSuspend$lambda$0;
                    invokeSuspend$lambda$0 = invokeSuspend$lambda$0(settingsConfigChangeDataSource2, r3);
                    return invokeSuspend$lambda$0;
                }
            };
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, function0, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    public static final Unit invokeSuspend$lambda$0(SettingsConfigChangeDataSource settingsConfigChangeDataSource, android.database.ContentObserver settingsConfigChangeDataSource$getSettingsConfigChangedEventFlow$1$settingsConfigChangedListener$1) {
        settingsConfigChangeDataSource.getContext().getContentResolver().unregisterContentObserver(settingsConfigChangeDataSource$getSettingsConfigChangedEventFlow$1$settingsConfigChangedListener$1);
        return Unit.INSTANCE;
    }
}
