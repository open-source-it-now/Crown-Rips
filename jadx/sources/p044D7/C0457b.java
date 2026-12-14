package p044D7;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener2;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p259V6.C2676d;
import p357d7.C6029j;
import p462l8.AbstractC8202g;

/* JADX INFO: renamed from: D7.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0457b implements SensorEventListener2 {

    /* JADX INFO: renamed from: a */
    private final int f1530a;

    /* JADX INFO: renamed from: b */
    private final Function1 f1531b;

    /* JADX INFO: renamed from: c */
    private final WeakReference f1532c;

    /* JADX INFO: renamed from: d */
    private final Lazy f1533d;

    /* JADX INFO: renamed from: e */
    private boolean f1534e;

    public C0457b(int i10, C2676d appContext, Function1 onNewEvent) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(onNewEvent, "onNewEvent");
        this.f1530a = i10;
        this.f1531b = onNewEvent;
        this.f1532c = new WeakReference(appContext);
        this.f1533d = AbstractC8202g.m35228a(new Function0() { // from class: D7.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C0457b.m1741f(this.f1529a);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    private final C0461f m1740b() {
        return (C0461f) this.f1533d.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final C0461f m1741f(C0457b c0457b) throws C6029j {
        Context contextM10378z;
        C2676d c2676d = (C2676d) c0457b.f1532c.get();
        if (c2676d == null || (contextM10378z = c2676d.m10378z()) == null) {
            throw new C6029j();
        }
        return new C0461f(contextM10378z, c0457b.f1530a, c0457b, 0L, 8, null);
    }

    /* JADX INFO: renamed from: c */
    public final void m1742c() {
        if (this.f1534e) {
            m1740b().m1766e();
            this.f1534e = false;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m1743d() {
        if (this.f1534e) {
            m1740b().m1766e();
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m1744e() {
        if (this.f1534e) {
            m1740b().m1765d();
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m1745g(int i10) {
        m1740b().m1764c(i10);
    }

    /* JADX INFO: renamed from: h */
    public final void m1746h() {
        this.f1534e = true;
        m1740b().m1765d();
    }

    /* JADX INFO: renamed from: i */
    public final void m1747i() {
        if (this.f1534e) {
            this.f1534e = false;
            m1740b().m1766e();
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.f1531b.invoke(event);
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i10) {
    }

    @Override // android.hardware.SensorEventListener2
    public void onFlushCompleted(Sensor sensor) {
    }
}
