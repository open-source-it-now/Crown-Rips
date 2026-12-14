package p044D7;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener2;
import android.hardware.SensorManager;
import android.os.Build;
import kotlin.collections.AbstractC7967j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: D7.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0461f implements SensorEventListener2 {

    /* JADX INFO: renamed from: a */
    private final Context f1548a;

    /* JADX INFO: renamed from: b */
    private final int f1549b;

    /* JADX INFO: renamed from: c */
    private final SensorEventListener2 f1550c;

    /* JADX INFO: renamed from: d */
    private long f1551d;

    /* JADX INFO: renamed from: e */
    private Sensor f1552e;

    /* JADX INFO: renamed from: f */
    private final SensorManager f1553f;

    /* JADX INFO: renamed from: i */
    private long f1554i;

    public C0461f(Context context, int i10, SensorEventListener2 listener, long j10) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f1548a = context;
        this.f1549b = i10;
        this.f1550c = listener;
        this.f1551d = j10;
        Object systemService = context.getSystemService("sensor");
        Intrinsics.m34620e(systemService, "null cannot be cast to non-null type android.hardware.SensorManager");
        this.f1553f = (SensorManager) systemService;
    }

    /* JADX INFO: renamed from: a */
    private final int m1762a() {
        return m1763b() ? 0 : 3;
    }

    /* JADX INFO: renamed from: b */
    private final boolean m1763b() {
        if (Build.VERSION.SDK_INT < 31) {
            return true;
        }
        try {
            PackageInfo packageInfo = this.f1548a.getPackageManager().getPackageInfo(this.f1548a.getPackageName(), 4096);
            if (packageInfo != null) {
                String[] strArr = packageInfo.requestedPermissions;
                Boolean boolValueOf = strArr != null ? Boolean.valueOf(AbstractC7967j.m34436C(strArr, "android.permission.HIGH_SAMPLING_RATE_SENSORS")) : null;
                if (boolValueOf != null) {
                    return boolValueOf.booleanValue();
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public final void m1764c(long j10) {
        this.f1551d = j10;
    }

    /* JADX INFO: renamed from: d */
    public final void m1765d() {
        Sensor defaultSensor = this.f1553f.getDefaultSensor(this.f1549b);
        this.f1552e = defaultSensor;
        if (defaultSensor != null) {
            this.f1553f.registerListener(this, defaultSensor, m1762a());
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m1766e() {
        this.f1553f.unregisterListener(this);
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i10) {
        this.f1550c.onAccuracyChanged(sensor, i10);
    }

    @Override // android.hardware.SensorEventListener2
    public void onFlushCompleted(Sensor sensor) {
        this.f1550c.onFlushCompleted(sensor);
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        Intrinsics.checkNotNullParameter(sensorEvent, "sensorEvent");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f1554i > this.f1551d) {
            this.f1550c.onSensorChanged(sensorEvent);
            this.f1554i = jCurrentTimeMillis;
        }
    }

    public /* synthetic */ C0461f(Context context, int i10, SensorEventListener2 sensorEventListener2, long j10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, i10, sensorEventListener2, (i11 & 8) != 0 ? 100L : j10);
    }
}
