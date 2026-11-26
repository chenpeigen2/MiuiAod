package com.miui.fastplayer;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.hardware.display.DisplayManager.DisplayListener;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.Build.VERSION;
import android.os.Handler.Callback;
import android.util.Log;
import android.view.Choreographer;
import android.view.Display;
import android.view.WindowManager;
import android.view.Choreographer.FrameCallback;

public final class VideoFrameReleaseHelper {
   private static final long ALPHA_VSYNC_OFFSET_PERCENTAGE = 20L;
   private static final long MAGIC_VSYNC_OFFSET_PERCENTAGE = 50L;
   private static final String TAG = "FastPlayerVideoFrameReleaseHelper";
   private static final long VSYNC_OFFSET_PERCENTAGE = 80L;
   private static final long VSYNC_SAMPLE_UPDATE_PERIOD_MS = 500L;
   private final VideoFrameReleaseHelper.DisplayHelper displayHelper;
   private boolean isObserverAdded = false;
   private long vsyncDurationNs;
   private long vsyncOffsetNs;
   private final VideoFrameReleaseHelper.VSyncSampler vsyncSampler;

   public VideoFrameReleaseHelper(Context var1) {
      VideoFrameReleaseHelper.DisplayHelper var2 = maybeBuildDisplayHelper(var1);
      this.displayHelper = var2;
      VideoFrameReleaseHelper.VSyncSampler var3;
      if (var2 != null) {
         var3 = VideoFrameReleaseHelper.VSyncSampler.getInstance();
      } else {
         var3 = null;
      }

      this.vsyncSampler = var3;
      this.vsyncDurationNs = -9223372036854775807L;
      this.vsyncOffsetNs = -9223372036854775807L;
   }

   private static long closestVsync(long var0, long var2, long var4) {
      var2 += (var0 - var2) / var4 * var4;
      if (var0 <= var2) {
         long var6 = var2 - var4;
         var0 = var2;
         var2 = var6;
      } else {
         var0 = var2 + var4;
      }

      var4 = var4 * 20L / 100L;
      long var12 = System.nanoTime();
      var2 += var4;
      if (var12 <= var2) {
         return var2;
      } else {
         Log.d("FastPlayerVideoFrameReleaseHelper", "jump to next vsync");
         return var0 + var4;
      }
   }

   private static VideoFrameReleaseHelper.DisplayHelper maybeBuildDisplayHelper(Context var0) {
      VideoFrameReleaseHelper.DisplayHelper var1 = null;
      Object var2 = null;
      if (var0 != null) {
         Context var3 = var0.getApplicationContext();
         VideoFrameReleaseHelper.DisplayHelper var4 = (VideoFrameReleaseHelper.DisplayHelper)var2;
         if (VideoFrameReleaseHelper.Util.SDK_INT >= 17) {
            var4 = VideoFrameReleaseHelper.DisplayHelperV17.maybeBuildNewInstance(var3);
         }

         var1 = var4;
         if (var4 == null) {
            return VideoFrameReleaseHelper.DisplayHelperV16.maybeBuildNewInstance(var3);
         }
      }

      return var1;
   }

   public long adjustReleaseTime(long var1) {
      VideoFrameReleaseHelper.VSyncSampler var5 = this.vsyncSampler;
      if (var5 != null && this.vsyncDurationNs != -9223372036854775807L) {
         long var3 = var5.sampledVsyncTimeNs;
         if (var3 != -9223372036854775807L) {
            return closestVsync(var1, var3, this.vsyncDurationNs);
         }
      }

      return var1;
   }

   public long getSampledVsyncTimeNs() {
      return this.vsyncSampler.sampledVsyncTimeNs == -9223372036854775807L ? -1L : this.vsyncSampler.sampledVsyncTimeNs;
   }

   public long getVsyncDurationNs() {
      long var3 = this.vsyncDurationNs;
      long var1 = var3;
      if (var3 == -9223372036854775807L) {
         var1 = -1L;
      }

      return var1;
   }

   public void start() {
      if (this.displayHelper != null) {
         VideoFrameReleaseHelper.VSyncSampler var1 = this.vsyncSampler;
         if (var1 != null) {
            var1.addObserver();
            this.displayHelper.register(new VideoFrameReleaseHelper.DisplayHelperListener(VideoFrameReleaseHelper.this));
            this.isObserverAdded = true;
            Log.d("FastPlayerVideoFrameReleaseHelper", "start VideoFrameReleaseHelper success");
         }
      }
   }

   public void startObserver() {
      StringBuilder var1 = new StringBuilder();
      var1.append("startObserver start isObserverAdded:");
      var1.append(this.isObserverAdded);
      Log.d("FastPlayerVideoFrameReleaseHelper", var1.toString());
      if (this.displayHelper != null) {
         VideoFrameReleaseHelper.VSyncSampler var2 = this.vsyncSampler;
         if (var2 != null && !this.isObserverAdded) {
            var2.addObserver();
            this.isObserverAdded = true;
            Log.d("FastPlayerVideoFrameReleaseHelper", "startObserver success");
         }
      }

      Log.d("FastPlayerVideoFrameReleaseHelper", "startObserver end");
   }

   public void stop() {
      VideoFrameReleaseHelper.DisplayHelper var1 = this.displayHelper;
      if (var1 != null && this.vsyncSampler != null) {
         var1.unregister();
         this.vsyncSampler.removeObserver();
         this.isObserverAdded = false;
         Log.d("FastPlayerVideoFrameReleaseHelper", "stop VideoFrameReleaseHelper success");
      }
   }

   public void stopObserver() {
      StringBuilder var1 = new StringBuilder();
      var1.append("stopObserver start isObserverAdded:");
      var1.append(this.isObserverAdded);
      Log.d("FastPlayerVideoFrameReleaseHelper", var1.toString());
      if (this.displayHelper != null) {
         VideoFrameReleaseHelper.VSyncSampler var2 = this.vsyncSampler;
         if (var2 != null && this.isObserverAdded && var2.sampledVsyncTimeNs != -9223372036854775807L) {
            this.vsyncSampler.removeObserver();
            this.isObserverAdded = false;
            Log.d("FastPlayerVideoFrameReleaseHelper", "stopObserver success");
         }
      }

      Log.d("FastPlayerVideoFrameReleaseHelper", "stopObserver end");
   }

   public static final class C {
      public static final int INDEX_UNSET = -1;
      public static final long NANOS_PER_SECOND = 1000000000L;
      public static final int NO_VALUE = -1;
      public static final long TIME_END_OF_SOURCE = Long.MIN_VALUE;
      public static final long TIME_UNSET = -9223372036854775807L;

      private C() {
      }
   }

   public interface DisplayHelper {
      void register(VideoFrameReleaseHelper.DisplayHelper.Listener var1);

      void unregister();

      public interface Listener {
         void onDefaultDisplayChanged(Display var1);
      }
   }

   public final class DisplayHelperListener implements VideoFrameReleaseHelper.DisplayHelper.Listener {
      final VideoFrameReleaseHelper this$0;

      private DisplayHelperListener(VideoFrameReleaseHelper var1) {
         this.this$0 = var1;
      }

      @Override
      public void onDefaultDisplayChanged(Display var1) {
         if (var1 != null) {
            double var2 = (double)var1.getRefreshRate();
            StringBuilder var4 = new StringBuilder();
            var4.append("defaultDisplayRefreshRate: ");
            var4.append(var2);
            Log.i("FastPlayerVideoFrameReleaseHelper", var4.toString());
            this.this$0.vsyncDurationNs = (long)(1.0E9 / var2);
            VideoFrameReleaseHelper var5 = this.this$0;
            var5.vsyncOffsetNs = var5.vsyncDurationNs * 80L / 100L;
         } else {
            Log.w("FastPlayerVideoFrameReleaseHelper", "Unable to query display refresh rate");
            this.this$0.vsyncDurationNs = -9223372036854775807L;
            this.this$0.vsyncOffsetNs = -9223372036854775807L;
         }
      }
   }

   public static final class DisplayHelperV16 implements VideoFrameReleaseHelper.DisplayHelper {
      private final WindowManager windowManager;

      private DisplayHelperV16(WindowManager var1) {
         this.windowManager = var1;
      }

      public static VideoFrameReleaseHelper.DisplayHelper maybeBuildNewInstance(Context var0) {
         WindowManager var1 = (WindowManager)var0.getSystemService("window");
         return var1 != null ? new VideoFrameReleaseHelper.DisplayHelperV16(var1) : null;
      }

      @Override
      public void register(VideoFrameReleaseHelper.DisplayHelper.Listener var1) {
         var1.onDefaultDisplayChanged(this.windowManager.getDefaultDisplay());
      }

      @Override
      public void unregister() {
      }
   }

   public static final class DisplayHelperV17 implements VideoFrameReleaseHelper.DisplayHelper, DisplayListener {
      private final DisplayManager displayManager;
      private VideoFrameReleaseHelper.DisplayHelper.Listener listener;

      private DisplayHelperV17(DisplayManager var1) {
         this.displayManager = var1;
      }

      private Display getDefaultDisplay() {
         return this.displayManager.getDisplay(0);
      }

      public static VideoFrameReleaseHelper.DisplayHelper maybeBuildNewInstance(Context var0) {
         DisplayManager var1 = (DisplayManager)var0.getSystemService("display");
         return var1 != null ? new VideoFrameReleaseHelper.DisplayHelperV17(var1) : null;
      }

      @Override
      public void onDisplayAdded(int var1) {
      }

      @Override
      public void onDisplayChanged(int var1) {
         VideoFrameReleaseHelper.DisplayHelper.Listener var2 = this.listener;
         if (var2 != null && var1 == 0) {
            var2.onDefaultDisplayChanged(this.getDefaultDisplay());
         }
      }

      @Override
      public void onDisplayRemoved(int var1) {
      }

      @Override
      public void register(VideoFrameReleaseHelper.DisplayHelper.Listener var1) {
         this.listener = var1;
         this.displayManager.registerDisplayListener(this, VideoFrameReleaseHelper.Util.createHandlerForCurrentLooper());
         var1.onDefaultDisplayChanged(this.getDefaultDisplay());
      }

      @Override
      public void unregister() {
         this.displayManager.unregisterDisplayListener(this);
         this.listener = null;
      }
   }

   public static final class Util {
      public static final String DEVICE;
      public static final String MANUFACTURER;
      public static final String MODEL;
      public static final int SDK_INT;

      static {
         String var1 = VERSION.CODENAME;
         int var0;
         if ("S".equals(var1)) {
            var0 = 31;
         } else if ("R".equals(var1)) {
            var0 = 30;
         } else {
            var0 = VERSION.SDK_INT;
         }

         SDK_INT = var0;
         DEVICE = Build.DEVICE;
         MANUFACTURER = Build.MANUFACTURER;
         MODEL = Build.MODEL;
      }

      private Util() {
      }

      public static Handler createHandler(Looper var0, Callback var1) {
         return new Handler(var0, var1);
      }

      public static Handler createHandlerForCurrentLooper() {
         return createHandlerForCurrentLooper(null);
      }

      public static Handler createHandlerForCurrentLooper(Callback var0) {
         return createHandler(Looper.myLooper(), var0);
      }
   }

   public static final class VSyncSampler implements FrameCallback, Callback {
      private static final int CREATE_CHOREOGRAPHER = 0;
      private static final VideoFrameReleaseHelper.VSyncSampler INSTANCE = new VideoFrameReleaseHelper.VSyncSampler();
      private static final int MSG_ADD_OBSERVER = 1;
      private static final int MSG_REMOVE_OBSERVER = 2;
      private Choreographer choreographer;
      private final HandlerThread choreographerOwnerThread;
      private final Handler handler;
      private int observerCount;
      public volatile long sampledVsyncTimeNs = -9223372036854775807L;

      private VSyncSampler() {
         HandlerThread var1 = new HandlerThread("FastPlayer:FrameReleaseChoreographer");
         this.choreographerOwnerThread = var1;
         var1.start();
         Handler var2 = VideoFrameReleaseHelper.Util.createHandler(var1.getLooper(), this);
         this.handler = var2;
         var2.sendEmptyMessage(0);
      }

      private void addObserverInternal() {
         int var1 = this.observerCount + 1;
         this.observerCount = var1;
         if (var1 == 1) {
            Choreographer var2 = this.choreographer;
            if (var2 != null) {
               var2.postFrameCallback(this);
            }
         }
      }

      private void createChoreographerInstanceInternal() {
         this.choreographer = Choreographer.getInstance();
      }

      public static VideoFrameReleaseHelper.VSyncSampler getInstance() {
         return INSTANCE;
      }

      private void removeObserverInternal() {
         int var1 = this.observerCount - 1;
         this.observerCount = var1;
         if (var1 == 0) {
            Choreographer var2 = this.choreographer;
            if (var2 != null) {
               var2.removeFrameCallback(this);
            }
         }
      }

      public void addObserver() {
         this.handler.sendEmptyMessage(1);
      }

      @Override
      public void doFrame(long var1) {
         StringBuilder var3 = new StringBuilder();
         var3.append("doFrame, postdely vsyncTimeNs: ");
         var3.append(var1 / 1000L);
         Log.d("FastPlayerVideoFrameReleaseHelper", var3.toString());
         this.sampledVsyncTimeNs = var1;
         Choreographer var4 = this.choreographer;
         if (var4 != null) {
            var4.postFrameCallbackDelayed(this, 500L);
         }
      }

      @Override
      public boolean handleMessage(Message var1) {
         int var2 = var1.what;
         if (var2 != 0) {
            if (var2 != 1) {
               if (var2 != 2) {
                  return false;
               } else {
                  this.removeObserverInternal();
                  return true;
               }
            } else {
               this.addObserverInternal();
               return true;
            }
         } else {
            this.createChoreographerInstanceInternal();
            return true;
         }
      }

      public void removeObserver() {
         this.handler.sendEmptyMessage(2);
      }
   }
}
