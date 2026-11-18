package com.miui.aod.other.step;

import android.content.ActivityNotFoundException;
import android.content.ContentProviderClient;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.util.AndroidRuntimeException;
import android.util.Log;
import com.miui.aod.R;
import com.miui.aod.other.step.GoalLiveData;
import com.xiaomi.onetrack.g.a;
import java.net.URISyntaxException;
import miui.os.Build;
import miuix.appcompat.app.AlertDialog;

/* loaded from: classes.dex */
public class StepUtils {
    public static /* synthetic */ void $r8$lambda$Znbh5ql06btHWPv89FnonYubLrA(DialogInterface dialogInterface, int i) {
    }

    public static /* synthetic */ void $r8$lambda$yNy6r_yNMpw1kty1cYtJnAmm9QU(DialogInterface dialogInterface, int i) {
    }

    public static boolean isHealthProviderExist(Context context) {
        try {
            ContentProviderClient acquireContentProviderClient = context.getContentResolver().acquireContentProviderClient("com.mi.health.provider.main");
            boolean z = acquireContentProviderClient != null;
            if (acquireContentProviderClient == null) {
                return z;
            }
            acquireContentProviderClient.close();
            return z;
        } catch (Exception e) {
            Log.e("StepUtils", "isHealthProviderExist: ", e);
            return false;
        }
    }

    public static boolean isStepPathValid(Context context) {
        String type = context.getContentResolver().getType(Uri.parse("content://com.mi.health.provider.main/widget/steps/simple"));
        Log.i("StepUtils", "checkPathValid: com.mi.health.provider.main/widget/steps/simple");
        return type != null;
    }

    public static void registerContentObserver(Context context, ContentObserver contentObserver, String str) {
        if (isHealthProviderExist(context)) {
            context.getContentResolver().registerContentObserver(Uri.parse("content://com.mi.health.provider.main" + str), false, contentObserver);
        }
    }

    public static StepBean queryStep(Context context) {
        StepBean stepBean = null;
        if (!isHealthProviderExist(context)) {
            return null;
        }
        try (Cursor query = context.getContentResolver().query(Uri.parse("content://com.mi.health.provider.main/widget/steps/simple"), new String[]{a.d, "title", "content", "unit", "icon", "setup_uri", "privacy_grant_uri"}, null, null, null)) {
            if (query != null) {
                stepBean = StepBean.createStepBean(query);
                Log.i("StepUtils", "queryStep: " + stepBean.toBeanString());
            } else {
                Log.e("StepUtils", "queryStep: cursor == null");
            }
            return stepBean;
        } catch (Exception e) {
            Log.e("StepUtils", "queryStep: ", e);
            return stepBean;
        }
    }

    public static GoalLiveData.GoalBean queryStepGoal(Context context) {
        GoalLiveData.GoalBean goalBean = null;
        if (!isHealthProviderExist(context)) {
            return null;
        }
        try (Cursor query = context.getContentResolver().query(Uri.parse("content://com.mi.health.provider.main/widget/steps/goal"), new String[]{"goal"}, null, null, null)) {
            if (query != null) {
                goalBean = GoalLiveData.GoalBean.createGoalBean(query);
                Log.i("StepUtils", "queryStepGoal: " + (goalBean == null ? "null" : Integer.valueOf(goalBean.goal)));
            } else {
                Log.e("StepUtils", "queryStepGoal: cursor == null");
            }
            return goalBean;
        } catch (Exception e) {
            Log.e("StepUtils", "queryStepGoal: ", e);
            return goalBean;
        }
    }

    public static void startSetupUri(Context context, StepBean stepBean) {
        if (stepActive(stepBean) || stepBean == null) {
            return;
        }
        try {
            String str = stepBean.privacy_grant_uri;
            if (str != null) {
                Intent parseUri = Intent.parseUri(str, 2);
                parseUri.addFlags(268435456);
                context.startActivity(parseUri);
            }
        } catch (ActivityNotFoundException | AndroidRuntimeException | URISyntaxException e) {
            Log.e("StepUtils", "error...", e);
        }
    }

    public static void startToInstall(Context context) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=com.mi.health"));
            intent.setPackage("com.xiaomi.market");
            intent.addFlags(268435456);
            context.startActivity(intent);
        } catch (Exception e) {
            Log.e("StepUtils", "error...", e);
        }
    }

    public static void dealWithEnableStepComponent(Context context, final Runnable runnable, final Runnable runnable2) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setMessage(R.string.step_component_info_tip);
        builder.setNegativeButton(R.string.cancel, new DialogInterface.OnClickListener() { // from class: com.miui.aod.other.step.StepUtils$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                StepUtils.$r8$lambda$Znbh5ql06btHWPv89FnonYubLrA(dialogInterface, i);
            }
        });
        builder.setPositiveButton(R.string.continue_to_use, new DialogInterface.OnClickListener() { // from class: com.miui.aod.other.step.StepUtils$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                runnable.run();
            }
        });
        AlertDialog create = builder.create();
        create.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.miui.aod.other.step.StepUtils$$ExternalSyntheticLambda2
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                runnable2.run();
            }
        });
        create.show();
    }

    public static void dealWithActiveComponent(Context context, final Runnable runnable, final Runnable runnable2) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setMessage(R.string.step_component_info_active_tip);
        builder.setNegativeButton(R.string.cancel, new DialogInterface.OnClickListener() { // from class: com.miui.aod.other.step.StepUtils$$ExternalSyntheticLambda3
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                StepUtils.$r8$lambda$yNy6r_yNMpw1kty1cYtJnAmm9QU(dialogInterface, i);
            }
        });
        builder.setPositiveButton(R.string.continue_to_use, new DialogInterface.OnClickListener() { // from class: com.miui.aod.other.step.StepUtils$$ExternalSyntheticLambda4
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                runnable.run();
            }
        });
        AlertDialog create = builder.create();
        create.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.miui.aod.other.step.StepUtils$$ExternalSyntheticLambda5
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                runnable2.run();
            }
        });
        create.show();
    }

    public static boolean stepActive(StepBean stepBean) {
        return stepBean != null && "0".equals(stepBean.code);
    }

    public static boolean hasAchieveTarget(StepBean stepBean, GoalLiveData.GoalBean goalBean) {
        if (stepBean != null && goalBean != null && "0".equals(stepBean.code)) {
            try {
                int parseInt = Integer.parseInt(stepBean.content);
                int i = goalBean.goal;
                if (i >= 0 && parseInt >= i) {
                    return true;
                }
            } catch (NumberFormatException e) {
                Log.e("StepUtils", "error...", e);
            }
        }
        return false;
    }

    public static boolean supportStepComponent() {
        return !Build.IS_INTERNATIONAL_BUILD;
    }
}
