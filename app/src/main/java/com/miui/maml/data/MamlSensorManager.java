package com.miui.maml.data;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.util.ArrayMap;
import com.miui.maml.util.MamlLog;
import java.util.Iterator;
import java.util.WeakHashMap;

/* loaded from: classes2.dex */
public class MamlSensorManager {
    private static final int INVALID_TYPE = -1;
    private static final String TAG = "MAML_SensorManager";
    private static ArrayMap<String, MamlSensor> sSensors = new ArrayMap<>();
    private static final Object sLock = new Object();

    private int getValidRate(int i) {
        if (i == 0 || i == 1) {
            return 1;
        }
        return i != 2 ? 3 : 2;
    }

    private MamlSensorManager() {
    }

    public static class MamlSensorManagerHolder {
        public static final MamlSensorManager INSTANCE = new MamlSensorManager();

        private MamlSensorManagerHolder() {
        }
    }

    public static MamlSensorManager getInstance() {
        return MamlSensorManagerHolder.INSTANCE;
    }

    public void registerListener(Context context, String str, int i, SensorEventListener sensorEventListener) {
        int validRate = getValidRate(i);
        synchronized (sLock) {
            try {
                MamlSensor mamlSensor = sSensors.get(str);
                if (mamlSensor != null) {
                    mamlSensor.addCallback(validRate, sensorEventListener);
                } else {
                    MamlSensor mamlSensor2 = new MamlSensor(context, getType(str), validRate);
                    if (mamlSensor2.mSensor != null) {
                        mamlSensor2.addCallback(validRate, sensorEventListener);
                        sSensors.put(str, mamlSensor2);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void unregisterListener(String str, SensorEventListener sensorEventListener) {
        synchronized (sLock) {
            try {
                MamlSensor mamlSensor = sSensors.get(str);
                if (mamlSensor != null) {
                    mamlSensor.removeCallback(sensorEventListener);
                    if (mamlSensor.mCallbacks.size() == 0) {
                        sSensors.remove(str);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static class MamlSensor {
        private int mRate;
        private boolean mRegistered;
        private Sensor mSensor;
        private SensorManager mSensorManager;
        private int mType;
        private WeakHashMap<SensorEventListener, Integer> mCallbacks = new WeakHashMap<>();
        private final Object mLock = new Object();
        private SensorEventListener mListener = new SensorEventListener() { // from class: com.miui.maml.data.MamlSensorManager.MamlSensor.1
            @Override // android.hardware.SensorEventListener
            public void onAccuracyChanged(Sensor sensor, int i) {
            }

            @Override // android.hardware.SensorEventListener
            public void onSensorChanged(SensorEvent sensorEvent) {
                synchronized (MamlSensor.this.mLock) {
                    try {
                        Iterator it = MamlSensor.this.mCallbacks.keySet().iterator();
                        while (it.hasNext()) {
                            ((SensorEventListener) it.next()).onSensorChanged(sensorEvent);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        };

        public MamlSensor(Context context, int i, int i2) {
            if (i == -1) {
                MamlLog.e(MamlSensorManager.TAG, "Wront sensor type: " + i);
                return;
            }
            this.mType = i;
            this.mRate = i2;
            SensorManager sensorManager = (SensorManager) context.getSystemService("sensor");
            this.mSensorManager = sensorManager;
            Sensor defaultSensor = sensorManager.getDefaultSensor(i);
            this.mSensor = defaultSensor;
            if (defaultSensor == null) {
                MamlLog.e(MamlSensorManager.TAG, "Fail to get sensor! TYPE: " + this.mType);
            }
        }

        public void addCallback(int i, SensorEventListener sensorEventListener) {
            synchronized (this.mLock) {
                this.mCallbacks.put(sensorEventListener, Integer.valueOf(i));
            }
            if (this.mRate < i) {
                this.mRate = i;
                if (this.mRegistered) {
                    unRegisterListener();
                }
            }
            registerListener();
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x0059 A[Catch: all -> 0x000f, TryCatch #0 {all -> 0x000f, blocks: (B:4:0x0003, B:6:0x000d, B:9:0x0011, B:11:0x001e, B:12:0x002b, B:14:0x0031, B:17:0x003f, B:22:0x0046, B:25:0x0051, B:27:0x0059, B:28:0x0065, B:31:0x005f), top: B:3:0x0003 }] */
        /* JADX WARN: Removed duplicated region for block: B:30:0x005d  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void removeCallback(SensorEventListener sensorEventListener) {
            boolean z;
            synchronized (this.mLock) {
                try {
                    Integer num = this.mCallbacks.get(sensorEventListener);
                    if (num == null) {
                        return;
                    }
                    this.mCallbacks.remove(sensorEventListener);
                    if (this.mRate == num.intValue()) {
                        this.mRate = 3;
                        for (Integer num2 : this.mCallbacks.values()) {
                            if (this.mRate > num2.intValue()) {
                                this.mRate = num2.intValue();
                            }
                        }
                        if (this.mRate != num.intValue()) {
                            z = true;
                            if (this.mCallbacks.size() != 0) {
                                unRegisterListener();
                            } else if (z) {
                                unRegisterListener();
                                registerListener();
                            }
                        }
                    }
                    z = false;
                    if (this.mCallbacks.size() != 0) {
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        private boolean registerListener() {
            Sensor sensor = this.mSensor;
            if (sensor != null && !this.mRegistered) {
                try {
                    this.mRegistered = this.mSensorManager.registerListener(this.mListener, sensor, this.mRate);
                    MamlLog.d(MamlSensorManager.TAG, "registerListener " + this.mType);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            return this.mRegistered;
        }

        private void unRegisterListener() {
            Sensor sensor = this.mSensor;
            if (sensor == null || !this.mRegistered) {
                return;
            }
            try {
                this.mSensorManager.unregisterListener(this.mListener, sensor);
                this.mRegistered = false;
                MamlLog.d(MamlSensorManager.TAG, "unregisterListener " + this.mType);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private int getType(String str) {
        char c;
        str.getClass();
        switch (str.hashCode()) {
            case -1439500848:
                if (str.equals(VariableNames.ORIENTATION)) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case -1276242363:
                if (str.equals("pressure")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case -490041217:
                if (str.equals("proximity")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 102970646:
                if (str.equals("light")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 280523342:
                if (str.equals("gravity")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 325741829:
                if (str.equals("gyroscope")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case 517518170:
                if (str.equals("linear_acceleration")) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case 697872463:
                if (str.equals("accelerometer")) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
                return 3;
            case 1:
                return 6;
            case 2:
                return 8;
            case 3:
                return 5;
            case 4:
                return 9;
            case 5:
                return 4;
            case 6:
                return 10;
            case 7:
                return 1;
            default:
                return -1;
        }
    }
}
