package p555t3;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: t3.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C9039e implements SensorEventListener {

    /* JADX INFO: renamed from: a */
    private final a f33902a;

    /* JADX INFO: renamed from: b */
    private final int f33903b;

    /* JADX INFO: renamed from: c */
    private float f33904c;

    /* JADX INFO: renamed from: d */
    private float f33905d;

    /* JADX INFO: renamed from: e */
    private float f33906e;

    /* JADX INFO: renamed from: f */
    private SensorManager f33907f;

    /* JADX INFO: renamed from: i */
    private long f33908i;

    /* JADX INFO: renamed from: n */
    private int f33909n;

    /* JADX INFO: renamed from: o */
    private long f33910o;

    /* JADX INFO: renamed from: t3.e$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo20227a();
    }

    public C9039e(a shakeListener, int i10) {
        Intrinsics.checkNotNullParameter(shakeListener, "shakeListener");
        this.f33902a = shakeListener;
        this.f33903b = i10;
    }

    /* JADX INFO: renamed from: a */
    private final boolean m38752a(float f10) {
        return Math.abs(f10) > 13.042845f;
    }

    /* JADX INFO: renamed from: b */
    private final void m38753b(long j10) {
        if (this.f33909n >= this.f33903b * 8) {
            m38755d();
            this.f33902a.mo20227a();
        }
        if (j10 - this.f33910o > AbstractC9040f.f33912b) {
            m38755d();
        }
    }

    /* JADX INFO: renamed from: c */
    private final void m38754c(long j10) {
        this.f33910o = j10;
        this.f33909n++;
    }

    /* JADX INFO: renamed from: d */
    private final void m38755d() {
        this.f33909n = 0;
        this.f33904c = 0.0f;
        this.f33905d = 0.0f;
        this.f33906e = 0.0f;
    }

    /* JADX INFO: renamed from: e */
    public final void m38756e(SensorManager manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        Sensor defaultSensor = manager.getDefaultSensor(1);
        if (defaultSensor == null) {
            return;
        }
        this.f33907f = manager;
        this.f33908i = -1L;
        manager.registerListener(this, defaultSensor, 2);
        this.f33910o = 0L;
        m38755d();
    }

    /* JADX INFO: renamed from: f */
    public final void m38757f() {
        SensorManager sensorManager = this.f33907f;
        if (sensorManager != null) {
            sensorManager.unregisterListener(this);
        }
        this.f33907f = null;
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i10) {
        Intrinsics.checkNotNullParameter(sensor, "sensor");
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        Intrinsics.checkNotNullParameter(sensorEvent, "sensorEvent");
        if (sensorEvent.timestamp - this.f33908i < AbstractC9040f.f33911a) {
            return;
        }
        float[] fArr = sensorEvent.values;
        float f10 = fArr[0];
        float f11 = fArr[1];
        float f12 = fArr[2] - 9.80665f;
        this.f33908i = sensorEvent.timestamp;
        if (m38752a(f10) && this.f33904c * f10 <= 0.0f) {
            m38754c(sensorEvent.timestamp);
            this.f33904c = f10;
        } else if (m38752a(f11) && this.f33905d * f11 <= 0.0f) {
            m38754c(sensorEvent.timestamp);
            this.f33905d = f11;
        } else if (m38752a(f12) && this.f33906e * f12 <= 0.0f) {
            m38754c(sensorEvent.timestamp);
            this.f33906e = f12;
        }
        m38753b(sensorEvent.timestamp);
    }
}
