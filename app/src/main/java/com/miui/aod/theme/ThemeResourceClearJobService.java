package com.miui.aod.theme;

import android.app.job.JobInfo;
import android.app.job.JobParameters;
import android.app.job.JobScheduler;
import android.app.job.JobService;
import android.content.ComponentName;
import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.ArraySet;
import android.util.Log;
import com.miui.aod.AODApplication;
import com.miui.aod.AODStyleController;
import com.miui.aod.category.ImageSelectorCategoryInfo;
import com.miui.aod.db.ThemeEntity;
import com.miui.aod.db.ThemeProviderHelper;
import com.miui.aod.theme.beans.ThemeBean;
import com.miui.aod.theme.utils.ThemeUtils;
import com.miui.aod.util.FileUtils;
import java.io.File;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class ThemeResourceClearJobService extends JobService {
    public static Handler sHandler;

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        return false;
    }

    public static Handler getHandler() {
        Handler handler;
        synchronized (ThemeResourceClearJobService.class) {
            try {
                if (sHandler == null) {
                    HandlerThread handlerThread = new HandlerThread("ThemeResourceClear", 10);
                    handlerThread.start();
                    sHandler = new Handler(handlerThread.getLooper());
                }
                handler = sHandler;
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    public static void schedule(Context context) {
        Log.i("ThemeResourceClearJobSe", "schedule: ");
        if (isScheduled(context)) {
            return;
        }
        try {
            JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
            if (jobScheduler == null) {
                return;
            }
            jobScheduler.schedule(new JobInfo.Builder(666, new ComponentName(context.getPackageName(), ThemeResourceClearJobService.class.getName())).setPersisted(true).setRequiresDeviceIdle(true).setRequiresCharging(true).setPeriodic(36000000L).build());
        } catch (Exception unused) {
            Log.e("ThemeResourceClearJobSe", "scheduleNotifications failure");
        }
    }

    public static boolean isScheduled(Context context) {
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService(JobScheduler.class);
        if (jobScheduler == null) {
            return false;
        }
        Iterator<JobInfo> it = jobScheduler.getAllPendingJobs().iterator();
        while (it.hasNext()) {
            if (it.next().getId() == 666) {
                return true;
            }
        }
        return false;
    }

    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context.createDeviceProtectedStorageContext());
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        getHandler().post(new ClearTask(jobParameters));
        return true;
    }

    public class ClearTask implements Runnable {
        public final JobParameters mParameters;

        public ClearTask(JobParameters jobParameters) {
            this.mParameters = jobParameters;
        }

        @Override // java.lang.Runnable
        public void run() {
            File[] listFiles;
            try {
                try {
                    Log.i("ThemeResourceClearJobSe", "ThemeResourceClearJob started");
                    List allThemes = ThemeProviderHelper.getInstance(AODApplication.sInstance).getAllThemes();
                    if (allThemes != null) {
                        ArraySet arraySet = new ArraySet();
                        Iterator it = allThemes.iterator();
                        while (it.hasNext()) {
                            arraySet.add(((ThemeEntity) it.next()).getThemeDirName());
                        }
                        ThemeBean themeBean = AODStyleController.getStyleInfo(AODApplication.sInstance).getThemeBean();
                        if (themeBean != null && themeBean.mTemporaryTheme == 1) {
                            arraySet.add(themeBean.mThemeDirName);
                        }
                        ThemeUtils.clearThemeResource(AODApplication.sInstance, arraySet);
                        File file = new File(ThemeUtils.getRootDir(AODApplication.sInstance));
                        Log.i("ThemeResourceClearJobSe", "ClearJob: count to reserve : " + arraySet.size() + " rootDir: " + file.getName());
                        if (file.exists() && (listFiles = file.listFiles()) != null) {
                            for (File file2 : listFiles) {
                                if (!arraySet.contains(file2.getName())) {
                                    file2.delete();
                                }
                            }
                        }
                        ThemeResourceClearJobService.clearImageShareFile();
                    }
                    ThemeResourceClearJobService.this.jobFinished(this.mParameters, false);
                } catch (Exception e) {
                    Log.e("ThemeResourceClearJobSe", "run: " + e.getMessage());
                    ThemeResourceClearJobService.this.jobFinished(this.mParameters, false);
                }
            } catch (Throwable th) {
                ThemeResourceClearJobService.this.jobFinished(this.mParameters, false);
                throw th;
            }
        }
    }

    public static void clearImageShareFile() {
        File file = new File(ImageSelectorCategoryInfo.ALBUM_PATH);
        if (file.exists() && file.isDirectory()) {
            long currentTimeMillis = System.currentTimeMillis();
            File[] listFiles = file.listFiles();
            if (listFiles == null || listFiles.length == 0) {
                file.delete();
                return;
            }
            for (File file2 : listFiles) {
                long lastModified = currentTimeMillis - file2.lastModified();
                if (lastModified > 86400000) {
                    Log.i("ThemeResourceClearJobSe", "clearImageShareFile: elapse " + lastModified + " " + file2.getName());
                    FileUtils.deleteFileAll(file2);
                }
            }
        }
    }
}
