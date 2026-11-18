package com.miui.aod.template.data.template;

import android.content.Context;
import android.util.Log;
import com.miui.aod.template.FullAodTemplateView;
import com.miui.aod.template.data.template.base.BaseTemplateConfig;
import com.miui.aod.template.data.template.base.EffectsTemplateConfig;
import com.miui.aod.template.data.template.classicclock.AllInOneTemplateConfig;
import com.miui.aod.template.data.template.classicclock.ClassicTemplateConfig;
import com.miui.aod.template.data.template.easternartclock.EasternArtATemplateConfig;
import com.miui.aod.template.data.template.easternartclock.EasternArtBTemplateConfig;
import com.miui.aod.template.data.template.easternartclock.TraditionalChinaTemplateConfig;
import com.miui.aod.template.data.template.magazineclock.MagazineATemplateConfig;
import com.miui.aod.template.data.template.magazineclock.MagazineBTemplateConfig;
import com.miui.aod.template.data.template.magazineclock.MagazineCTemplateConfig;
import com.miui.aod.template.data.template.padclock.PadATemplateConfig;
import com.miui.aod.template.data.template.padclock.PadBTemplateConfig;
import com.miui.aod.template.data.template.padclock.PadCTemplateConfig;
import com.miui.aod.template.data.template.rhombusclock.RhombusTemplateConfig;
import com.miui.keyguard.editor.data.bean.TemplateConfig;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TemplateDataFactory.kt */
@Metadata
/* loaded from: classes.dex */
public final class TemplateDataFactory {
    public final String TAG = "TemplateDataFactory";
    public final boolean isDebug = true;
    public final Map idToInit = MapsKt.mapOf(TuplesKt.to("rhombus", new Function3() { // from class: com.miui.aod.template.data.template.TemplateDataFactory$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            EffectsTemplateConfig idToInit$lambda$0;
            idToInit$lambda$0 = TemplateDataFactory.idToInit$lambda$0((TemplateConfig) obj, (Context) obj2, (FullAodTemplateView) obj3);
            return idToInit$lambda$0;
        }
    }), TuplesKt.to("classic", new Function3() { // from class: com.miui.aod.template.data.template.TemplateDataFactory$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            BaseTemplateConfig idToInit$lambda$1;
            idToInit$lambda$1 = TemplateDataFactory.idToInit$lambda$1((TemplateConfig) obj, (Context) obj2, (FullAodTemplateView) obj3);
            return idToInit$lambda$1;
        }
    }), TuplesKt.to("magazine_a", new Function3() { // from class: com.miui.aod.template.data.template.TemplateDataFactory$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            BaseTemplateConfig idToInit$lambda$2;
            idToInit$lambda$2 = TemplateDataFactory.idToInit$lambda$2((TemplateConfig) obj, (Context) obj2, (FullAodTemplateView) obj3);
            return idToInit$lambda$2;
        }
    }), TuplesKt.to("magazine_b", new Function3() { // from class: com.miui.aod.template.data.template.TemplateDataFactory$$ExternalSyntheticLambda5
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            BaseTemplateConfig idToInit$lambda$3;
            idToInit$lambda$3 = TemplateDataFactory.idToInit$lambda$3((TemplateConfig) obj, (Context) obj2, (FullAodTemplateView) obj3);
            return idToInit$lambda$3;
        }
    }), TuplesKt.to("magazine_c", new Function3() { // from class: com.miui.aod.template.data.template.TemplateDataFactory$$ExternalSyntheticLambda6
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            BaseTemplateConfig idToInit$lambda$4;
            idToInit$lambda$4 = TemplateDataFactory.idToInit$lambda$4((TemplateConfig) obj, (Context) obj2, (FullAodTemplateView) obj3);
            return idToInit$lambda$4;
        }
    }), TuplesKt.to("eastern_a", new Function3() { // from class: com.miui.aod.template.data.template.TemplateDataFactory$$ExternalSyntheticLambda7
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            BaseTemplateConfig idToInit$lambda$5;
            idToInit$lambda$5 = TemplateDataFactory.idToInit$lambda$5((TemplateConfig) obj, (Context) obj2, (FullAodTemplateView) obj3);
            return idToInit$lambda$5;
        }
    }), TuplesKt.to("eastern_b", new Function3() { // from class: com.miui.aod.template.data.template.TemplateDataFactory$$ExternalSyntheticLambda8
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            BaseTemplateConfig idToInit$lambda$6;
            idToInit$lambda$6 = TemplateDataFactory.idToInit$lambda$6((TemplateConfig) obj, (Context) obj2, (FullAodTemplateView) obj3);
            return idToInit$lambda$6;
        }
    }), TuplesKt.to("eastern_c", new Function3() { // from class: com.miui.aod.template.data.template.TemplateDataFactory$$ExternalSyntheticLambda9
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            BaseTemplateConfig idToInit$lambda$7;
            idToInit$lambda$7 = TemplateDataFactory.idToInit$lambda$7((TemplateConfig) obj, (Context) obj2, (FullAodTemplateView) obj3);
            return idToInit$lambda$7;
        }
    }), TuplesKt.to("pad_exclusive_a", new Function3() { // from class: com.miui.aod.template.data.template.TemplateDataFactory$$ExternalSyntheticLambda10
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            BaseTemplateConfig idToInit$lambda$8;
            idToInit$lambda$8 = TemplateDataFactory.idToInit$lambda$8((TemplateConfig) obj, (Context) obj2, (FullAodTemplateView) obj3);
            return idToInit$lambda$8;
        }
    }), TuplesKt.to("pad_exclusive_b", new Function3() { // from class: com.miui.aod.template.data.template.TemplateDataFactory$$ExternalSyntheticLambda11
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            BaseTemplateConfig idToInit$lambda$9;
            idToInit$lambda$9 = TemplateDataFactory.idToInit$lambda$9((TemplateConfig) obj, (Context) obj2, (FullAodTemplateView) obj3);
            return idToInit$lambda$9;
        }
    }), TuplesKt.to("pad_exclusive_c", new Function3() { // from class: com.miui.aod.template.data.template.TemplateDataFactory$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            BaseTemplateConfig idToInit$lambda$10;
            idToInit$lambda$10 = TemplateDataFactory.idToInit$lambda$10((TemplateConfig) obj, (Context) obj2, (FullAodTemplateView) obj3);
            return idToInit$lambda$10;
        }
    }), TuplesKt.to("all_in_one", new Function3() { // from class: com.miui.aod.template.data.template.TemplateDataFactory$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            BaseTemplateConfig idToInit$lambda$11;
            idToInit$lambda$11 = TemplateDataFactory.idToInit$lambda$11((TemplateConfig) obj, (Context) obj2, (FullAodTemplateView) obj3);
            return idToInit$lambda$11;
        }
    }));

    public static final EffectsTemplateConfig idToInit$lambda$0(TemplateConfig config, Context ctx, FullAodTemplateView templateView) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(templateView, "templateView");
        return new RhombusTemplateConfig(config, ctx, templateView);
    }

    public static final BaseTemplateConfig idToInit$lambda$1(TemplateConfig config, Context ctx, FullAodTemplateView templateView) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(templateView, "templateView");
        return new ClassicTemplateConfig(config, ctx, templateView);
    }

    public static final BaseTemplateConfig idToInit$lambda$2(TemplateConfig config, Context ctx, FullAodTemplateView templateView) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(templateView, "templateView");
        return new MagazineATemplateConfig(config, ctx, templateView);
    }

    public static final BaseTemplateConfig idToInit$lambda$3(TemplateConfig config, Context ctx, FullAodTemplateView templateView) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(templateView, "templateView");
        return new MagazineBTemplateConfig(config, ctx, templateView);
    }

    public static final BaseTemplateConfig idToInit$lambda$4(TemplateConfig config, Context ctx, FullAodTemplateView templateView) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(templateView, "templateView");
        return new MagazineCTemplateConfig(config, ctx, templateView);
    }

    public static final BaseTemplateConfig idToInit$lambda$5(TemplateConfig config, Context ctx, FullAodTemplateView templateView) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(templateView, "templateView");
        return new EasternArtATemplateConfig(config, ctx, templateView);
    }

    public static final BaseTemplateConfig idToInit$lambda$6(TemplateConfig config, Context ctx, FullAodTemplateView templateView) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(templateView, "templateView");
        return new EasternArtBTemplateConfig(config, ctx, templateView);
    }

    public static final BaseTemplateConfig idToInit$lambda$7(TemplateConfig config, Context ctx, FullAodTemplateView templateView) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(templateView, "templateView");
        return new TraditionalChinaTemplateConfig(config, ctx, templateView);
    }

    public static final BaseTemplateConfig idToInit$lambda$8(TemplateConfig config, Context ctx, FullAodTemplateView templateView) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(templateView, "templateView");
        return new PadATemplateConfig(config, ctx, templateView);
    }

    public static final BaseTemplateConfig idToInit$lambda$9(TemplateConfig config, Context ctx, FullAodTemplateView templateView) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(templateView, "templateView");
        return new PadBTemplateConfig(config, ctx, templateView);
    }

    public static final BaseTemplateConfig idToInit$lambda$10(TemplateConfig config, Context ctx, FullAodTemplateView templateView) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(templateView, "templateView");
        return new PadCTemplateConfig(config, ctx, templateView);
    }

    public static final BaseTemplateConfig idToInit$lambda$11(TemplateConfig config, Context ctx, FullAodTemplateView templateView) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(templateView, "templateView");
        return new AllInOneTemplateConfig(config, ctx, templateView);
    }

    public final BaseTemplateConfig getTemplateConfig(Context ctx, TemplateConfig config, FullAodTemplateView templateView) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(templateView, "templateView");
        Function3 function3 = (Function3) this.idToInit.get(config.getClockInfo().getTemplateId());
        BaseTemplateConfig baseTemplateConfig = function3 != null ? (BaseTemplateConfig) function3.invoke(config, ctx, templateView) : null;
        if (this.isDebug) {
            Log.i(this.TAG, "templateId = " + config.getClockInfo().getTemplateId() + ", templateConfig = " + baseTemplateConfig);
        }
        return baseTemplateConfig;
    }
}
