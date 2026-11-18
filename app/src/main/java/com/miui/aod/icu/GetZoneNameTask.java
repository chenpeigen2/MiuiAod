package com.miui.aod.icu;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.core.Single;
import io.reactivex.rxjava3.core.SingleEmitter;
import io.reactivex.rxjava3.core.SingleObserver;
import io.reactivex.rxjava3.core.SingleOnSubscribe;
import io.reactivex.rxjava3.disposables.Disposable;
import io.reactivex.rxjava3.schedulers.Schedulers;

/* loaded from: classes.dex */
public class GetZoneNameTask {
    public static final String TAG = "GetZoneNameTask";

    public interface OnGetZoneNameCompleteListener {
        void onComplete(String str);
    }

    public static void doTask(final OnGetZoneNameCompleteListener onGetZoneNameCompleteListener, final Context context, final String str) {
        Single.create(new SingleOnSubscribe() { // from class: com.miui.aod.icu.GetZoneNameTask$$ExternalSyntheticLambda0
            @Override // io.reactivex.rxjava3.core.SingleOnSubscribe
            public final void subscribe(SingleEmitter singleEmitter) {
                GetZoneNameTask.m420$r8$lambda$xSVQuCMW1SccltkPhaijyRuC4c(context, str, singleEmitter);
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<String>() { // from class: com.miui.aod.icu.GetZoneNameTask.1
            @Override // io.reactivex.rxjava3.core.SingleObserver
            public void onError(Throwable th) {
            }

            @Override // io.reactivex.rxjava3.core.SingleObserver
            public void onSubscribe(Disposable disposable) {
            }

            @Override // io.reactivex.rxjava3.core.SingleObserver
            public void onSuccess(String str) {
                onGetZoneNameCompleteListener.onComplete(str);
            }
        });
    }

    /* renamed from: $r8$lambda$xSVQuCMW1SccltkP-haijyRuC4c, reason: not valid java name */
    public static /* synthetic */ void m420$r8$lambda$xSVQuCMW1SccltkPhaijyRuC4c(Context context, String str, SingleEmitter singleEmitter) {
        String str2 = null;
        try {
            Cursor query = context.getContentResolver().query(Uri.parse(str), null, null, null, null);
            if (query != null) {
                while (query.moveToNext()) {
                    try {
                        if (query.getColumnIndex("zone_timename") >= 0) {
                            str2 = query.getString(query.getColumnIndex("zone_timename"));
                        }
                        if (TextUtils.isEmpty(str2) && query.getColumnIndex("zone_displayname") >= 0) {
                            str2 = query.getString(query.getColumnIndex("zone_displayname"));
                        }
                    } finally {
                    }
                }
            }
            Log.i(TAG, "get city name: " + str2 + ", from: " + str);
            if (query != null) {
                query.close();
            }
        } catch (Exception e) {
            Log.e(TAG, "get city from " + str + " exception", e);
        }
        singleEmitter.onSuccess(str2);
    }
}
