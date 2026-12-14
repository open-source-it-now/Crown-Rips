package p056E7;

import android.app.Activity;
import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener2;
import android.hardware.SensorManager;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.Choreographer;
import android.view.Display;
import android.view.WindowManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8075o;
import p044D7.C0461f;
import p055E6.InterfaceC0528b;
import p223S6.InterfaceC2308a;
import p259V6.InterfaceC2691s;
import p345c7.C4078a;
import p345c7.EnumC4082e;
import p357d7.C6029j;
import p370e7.AbstractC6175g;
import p370e7.C6174f;
import p370e7.C6176h;
import p370e7.C6177i;
import p370e7.C6178j;
import p370e7.C6180l;
import p370e7.C6182n;
import p370e7.C6187s;
import p408h7.AbstractC6740c;
import p408h7.C6741d;
import p408h7.C6742e;
import p409h8.C6763u;
import p421i7.C6845c;
import p462l8.AbstractC8202g;
import p462l8.AbstractC8209n;
import p462l8.C8208m;
import p523q7.C8770b;
import p523q7.C8772c;
import p523q7.InterfaceC8764W;
import p535r7.AbstractC8887g;
import p535r7.AbstractC8888h;
import p535r7.C8884d;
import p628z0.AbstractC9476a;

/* JADX INFO: renamed from: E7.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 I2\u00020\u00012\u00020\u0002:\u0003JKLB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010 \u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u001fR\u0014\u0010$\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010&\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010#R\u0018\u0010)\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010+\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010(R\u0018\u0010-\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010(R\u0018\u0010/\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010(R\u0018\u00101\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010(R\u0016\u00105\u001a\u0002028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00109\u001a\u000606R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u0010=\u001a\u00060:R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010A\u001a\u00020>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R!\u0010H\u001a\b\u0012\u0004\u0012\u00020C0B8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G¨\u0006M"}, m34231d2 = {"LE7/g;", "Lh7/c;", "Landroid/hardware/SensorEventListener2;", "<init>", "()V", "Landroid/os/Bundle;", "z", "()Landroid/os/Bundle;", "", "A", "()I", "Lh7/e;", "e", "()Lh7/e;", "Landroid/hardware/SensorEvent;", "sensorEvent", "", "onSensorChanged", "(Landroid/hardware/SensorEvent;)V", "Landroid/hardware/Sensor;", "sensor", "accuracy", "onAccuracyChanged", "(Landroid/hardware/Sensor;I)V", "onFlushCompleted", "(Landroid/hardware/Sensor;)V", "", "d", "J", "lastUpdate", "", "F", "updateInterval", "", "f", "[F", "rotationMatrix", "i", "rotationResult", "n", "Landroid/hardware/SensorEvent;", "accelerationEvent", "o", "accelerationIncludingGravityEvent", "p", "rotationEvent", "q", "rotationRateEvent", "r", "gravityEvent", "LE6/b;", "s", "LE6/b;", "uiManager", "LE7/g$c;", "t", "LE7/g$c;", "currentFrameCallback", "LE7/g$b;", "u", "LE7/g$b;", "dispatchEventRunnable", "", "v", "Z", "isObserving", "", "LD7/f;", "w", "Lkotlin/Lazy;", "B", "()Ljava/util/List;", "subscriptions", "x", "c", "b", "a", "expo-sensors_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public final class C0535g extends AbstractC6740c implements SensorEventListener2 {

    /* JADX INFO: renamed from: y */
    private static final String f1746y = C8010F.m34599b(C0535g.class).mo2722l();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private long lastUpdate;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private SensorEvent accelerationEvent;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private SensorEvent accelerationIncludingGravityEvent;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private SensorEvent rotationEvent;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private SensorEvent rotationRateEvent;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private SensorEvent gravityEvent;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private InterfaceC0528b uiManager;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private boolean isObserving;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private float updateInterval = 0.016666668f;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final float[] rotationMatrix = new float[9];

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final float[] rotationResult = new float[3];

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final c currentFrameCallback = new c();

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private final b dispatchEventRunnable = new b(this, new WeakReference(this));

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private final Lazy subscriptions = AbstractC8202g.m35228a(new Function0() { // from class: E7.f
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C0535g.m2138C(this.f1744a);
        }
    });

    /* JADX INFO: renamed from: E7.g$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private final class b implements Runnable {

        /* JADX INFO: renamed from: a */
        private final WeakReference f1761a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C0535g f1762b;

        public b(C0535g c0535g, WeakReference weakReference) {
            Intrinsics.checkNotNullParameter(weakReference, "weakReference");
            this.f1762b = c0535g;
            this.f1761a = weakReference;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0535g c0535g = (C0535g) this.f1761a.get();
            if (c0535g != null) {
                c0535g.m29575i("deviceMotionDidUpdate", this.f1762b.m2152z());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E7.g$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    final class c implements Choreographer.FrameCallback {

        /* JADX INFO: renamed from: a */
        private volatile boolean f1763a;

        /* JADX INFO: renamed from: b */
        private volatile boolean f1764b;

        public c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public static final void m2154d(c cVar) {
            cVar.m2156b();
        }

        /* JADX INFO: renamed from: e */
        private final void m2155e() {
            Choreographer.getInstance().postFrameCallback(C0535g.this.currentFrameCallback);
        }

        /* JADX INFO: renamed from: b */
        public final void m2156b() {
            synchronized (this) {
                try {
                    this.f1764b = false;
                    if (!this.f1763a) {
                        this.f1763a = true;
                        m2155e();
                    }
                    Unit unit = Unit.f30640a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: c */
        public final void m2157c() {
            if (this.f1763a) {
                return;
            }
            InterfaceC0528b interfaceC0528b = C0535g.this.uiManager;
            if (interfaceC0528b == null) {
                Intrinsics.m34635t("uiManager");
                interfaceC0528b = null;
            }
            interfaceC0528b.mo2121d(new Runnable() { // from class: E7.h
                @Override // java.lang.Runnable
                public final void run() {
                    C0535g.c.m2154d(this.f1782a);
                }
            });
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j10) {
            synchronized (this) {
                try {
                    if (this.f1764b) {
                        this.f1763a = false;
                    } else {
                        m2155e();
                    }
                    Unit unit = Unit.f30640a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - C0535g.this.lastUpdate > C0535g.this.updateInterval) {
                InterfaceC0528b interfaceC0528b = C0535g.this.uiManager;
                if (interfaceC0528b == null) {
                    Intrinsics.m34635t("uiManager");
                    interfaceC0528b = null;
                }
                interfaceC0528b.mo2122e(C0535g.this.dispatchEventRunnable);
                C0535g.this.lastUpdate = jCurrentTimeMillis;
            }
        }

        /* JADX INFO: renamed from: f */
        public final void m2158f() {
            synchronized (this) {
                this.f1764b = true;
                Unit unit = Unit.f30640a;
            }
        }
    }

    /* JADX INFO: renamed from: E7.g$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class d implements Function0 {
        d() {
        }

        /* JADX INFO: renamed from: a */
        public final void m2159a() {
            if (C0535g.this.isObserving) {
                Iterator it = C0535g.this.m2137B().iterator();
                while (it.hasNext()) {
                    ((C0461f) it.next()).m1766e();
                }
            }
            C0535g.this.currentFrameCallback.m2158f();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m2159a();
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: E7.g$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class e implements Function0 {
        e() {
        }

        /* JADX INFO: renamed from: a */
        public final void m2160a() {
            Iterator it = C0535g.this.m2137B().iterator();
            while (it.hasNext()) {
                ((C0461f) it.next()).m1765d();
            }
            C0535g.this.isObserving = true;
            C0535g.this.currentFrameCallback.m2157c();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m2160a();
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: E7.g$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class f implements Function1 {
        public f() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] it) {
            Intrinsics.checkNotNullParameter(it, "it");
            Context contextM10378z = C0535g.this.mo29572a().m10378z();
            Object systemService = contextM10378z != null ? contextM10378z.getSystemService("sensor") : null;
            SensorManager sensorManager = systemService instanceof SensorManager ? (SensorManager) systemService : null;
            boolean z10 = false;
            if (sensorManager != null) {
                Iterator it2 = AbstractC0537i.f1783a.iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                while (it2.hasNext()) {
                    Object next = it2.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    if (sensorManager.getDefaultSensor(((Number) next).intValue()) == null) {
                    }
                }
                z10 = true;
            }
            return Boolean.valueOf(z10);
        }
    }

    /* JADX INFO: renamed from: E7.g$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class g implements Function2 {
        public g() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public final void m2162a(Object[] objArr, InterfaceC2691s promise) {
            Intrinsics.checkNotNullParameter(objArr, "<unused var>");
            Intrinsics.checkNotNullParameter(promise, "promise");
            C0535g.this.updateInterval = ((Float) promise).floatValue();
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            m2162a((Object[]) obj, (InterfaceC2691s) obj2);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: E7.g$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class h implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final h f1770a = new h();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(Float.TYPE);
        }
    }

    /* JADX INFO: renamed from: E7.g$i */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class i implements Function1 {
        public i() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            C0535g.this.updateInterval = ((Number) objArr[0]).floatValue();
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: E7.g$j */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class j implements Function2 {
        public j() {
        }

        /* JADX INFO: renamed from: a */
        public final void m2165a(Object[] objArr, InterfaceC2691s promise) {
            Intrinsics.checkNotNullParameter(objArr, "<unused var>");
            Intrinsics.checkNotNullParameter(promise, "promise");
            InterfaceC2308a.m9048f(C0535g.this.mo29572a().m10376x(), promise, "android.permission.ACTIVITY_RECOGNITION");
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            m2165a((Object[]) obj, (InterfaceC2691s) obj2);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: E7.g$k */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class k implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final k f1773a = new k();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(InterfaceC2691s.class);
        }
    }

    /* JADX INFO: renamed from: E7.g$l */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class l implements Function1 {
        public l() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            InterfaceC2308a.m9048f(C0535g.this.mo29572a().m10376x(), (InterfaceC2691s) objArr[0], "android.permission.ACTIVITY_RECOGNITION");
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: E7.g$m */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class m implements Function2 {
        public m() {
        }

        /* JADX INFO: renamed from: a */
        public final void m2168a(Object[] objArr, InterfaceC2691s promise) {
            Intrinsics.checkNotNullParameter(objArr, "<unused var>");
            Intrinsics.checkNotNullParameter(promise, "promise");
            InterfaceC2308a.m9046a(C0535g.this.mo29572a().m10376x(), promise, "android.permission.ACTIVITY_RECOGNITION");
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            m2168a((Object[]) obj, (InterfaceC2691s) obj2);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: E7.g$n */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class n implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final n f1776a = new n();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(InterfaceC2691s.class);
        }
    }

    /* JADX INFO: renamed from: E7.g$o */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class o implements Function1 {
        public o() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            InterfaceC2308a.m9046a(C0535g.this.mo29572a().m10376x(), (InterfaceC2691s) objArr[0], "android.permission.ACTIVITY_RECOGNITION");
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: E7.g$p */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class p implements Function0 {
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Float.valueOf(9.80665f);
        }
    }

    /* JADX INFO: renamed from: E7.g$q */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class q implements Function0 {
        public q() {
        }

        /* JADX INFO: renamed from: a */
        public final void m2171a() {
            if (C0535g.this.isObserving) {
                Iterator it = C0535g.this.m2137B().iterator();
                while (it.hasNext()) {
                    ((C0461f) it.next()).m1766e();
                }
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m2171a();
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: E7.g$r */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class r implements Function0 {
        public r() {
        }

        /* JADX INFO: renamed from: a */
        public final void m2172a() {
            if (C0535g.this.isObserving) {
                Iterator it = C0535g.this.m2137B().iterator();
                while (it.hasNext()) {
                    ((C0461f) it.next()).m1765d();
                }
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m2172a();
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: E7.g$s */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class s implements Function0 {
        public s() {
        }

        /* JADX INFO: renamed from: a */
        public final void m2173a() {
            Object objM114b;
            C0535g c0535g = C0535g.this;
            try {
                objM114b = c0535g.mo29572a().m10372t().m114b(InterfaceC0528b.class);
            } catch (Exception unused) {
                objM114b = null;
            }
            Intrinsics.m34619d(objM114b);
            c0535g.uiManager = (InterfaceC0528b) objM114b;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m2173a();
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: E7.g$t */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class t implements Function0 {
        public t() {
        }

        /* JADX INFO: renamed from: a */
        public final void m2174a() {
            if (C0535g.this.isObserving) {
                Iterator it = C0535g.this.m2137B().iterator();
                while (it.hasNext()) {
                    ((C0461f) it.next()).m1766e();
                }
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m2174a();
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: A */
    private final int m2136A() {
        Display defaultDisplay;
        Context contextM10378z = mo29572a().m10378z();
        Integer numValueOf = null;
        Object systemService = contextM10378z != null ? contextM10378z.getSystemService("window") : null;
        WindowManager windowManager = systemService instanceof WindowManager ? (WindowManager) systemService : null;
        if (Build.VERSION.SDK_INT >= 30) {
            Activity activityMo10360a = mo29572a().mo10360a();
            if (activityMo10360a == null) {
                Log.e(f1746y, "[expo-sensors]: The currentActivity is no longer available");
                numValueOf = 0;
            } else {
                Display display = activityMo10360a.getDisplay();
                if (display != null) {
                    numValueOf = Integer.valueOf(display.getRotation());
                }
            }
        } else if (windowManager != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null) {
            numValueOf = Integer.valueOf(defaultDisplay.getRotation());
        }
        if (numValueOf == null || numValueOf.intValue() == 0) {
            return 0;
        }
        if (numValueOf.intValue() == 1) {
            return 90;
        }
        if (numValueOf.intValue() == 2) {
            return 180;
        }
        return numValueOf.intValue() == 3 ? -90 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B */
    public final List m2137B() {
        return (List) this.subscriptions.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C */
    public static final List m2138C(C0535g c0535g) throws C6029j {
        Context contextM10378z = c0535g.mo29572a().m10378z();
        if (contextM10378z == null) {
            throw new C6029j();
        }
        ArrayList arrayList = AbstractC0537i.f1783a;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.m34538x(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new C0461f(contextM10378z, ((Number) it.next()).intValue(), c0535g, 0L));
        }
        return arrayList2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public final Bundle m2152z() {
        Bundle bundle = new Bundle();
        if (this.accelerationEvent != null) {
            Bundle bundle2 = new Bundle();
            SensorEvent sensorEvent = this.accelerationEvent;
            Intrinsics.m34619d(sensorEvent);
            bundle2.putDouble("x", sensorEvent.values[0]);
            SensorEvent sensorEvent2 = this.accelerationEvent;
            Intrinsics.m34619d(sensorEvent2);
            bundle2.putDouble("y", sensorEvent2.values[1]);
            SensorEvent sensorEvent3 = this.accelerationEvent;
            Intrinsics.m34619d(sensorEvent3);
            bundle2.putDouble("z", sensorEvent3.values[2]);
            SensorEvent sensorEvent4 = this.accelerationEvent;
            Intrinsics.m34619d(sensorEvent4);
            bundle2.putDouble("timestamp", sensorEvent4.timestamp / 1.0E9d);
            Unit unit = Unit.f30640a;
            bundle.putBundle("acceleration", bundle2);
        }
        if (this.accelerationIncludingGravityEvent != null && this.gravityEvent != null) {
            Bundle bundle3 = new Bundle();
            SensorEvent sensorEvent5 = this.accelerationIncludingGravityEvent;
            Intrinsics.m34619d(sensorEvent5);
            float f10 = sensorEvent5.values[0];
            float f11 = 2;
            SensorEvent sensorEvent6 = this.gravityEvent;
            Intrinsics.m34619d(sensorEvent6);
            bundle3.putDouble("x", f10 - (sensorEvent6.values[0] * f11));
            SensorEvent sensorEvent7 = this.accelerationIncludingGravityEvent;
            Intrinsics.m34619d(sensorEvent7);
            float f12 = sensorEvent7.values[1];
            SensorEvent sensorEvent8 = this.gravityEvent;
            Intrinsics.m34619d(sensorEvent8);
            bundle3.putDouble("y", f12 - (sensorEvent8.values[1] * f11));
            SensorEvent sensorEvent9 = this.accelerationIncludingGravityEvent;
            Intrinsics.m34619d(sensorEvent9);
            float f13 = sensorEvent9.values[2];
            SensorEvent sensorEvent10 = this.gravityEvent;
            Intrinsics.m34619d(sensorEvent10);
            bundle3.putDouble("z", f13 - (f11 * sensorEvent10.values[2]));
            SensorEvent sensorEvent11 = this.accelerationIncludingGravityEvent;
            Intrinsics.m34619d(sensorEvent11);
            bundle3.putDouble("timestamp", sensorEvent11.timestamp / 1.0E9d);
            Unit unit2 = Unit.f30640a;
            bundle.putBundle("accelerationIncludingGravity", bundle3);
        }
        if (this.rotationRateEvent != null) {
            Bundle bundle4 = new Bundle();
            SensorEvent sensorEvent12 = this.rotationRateEvent;
            Intrinsics.m34619d(sensorEvent12);
            bundle4.putDouble("alpha", Math.toDegrees(sensorEvent12.values[0]));
            SensorEvent sensorEvent13 = this.rotationRateEvent;
            Intrinsics.m34619d(sensorEvent13);
            bundle4.putDouble("beta", Math.toDegrees(sensorEvent13.values[1]));
            SensorEvent sensorEvent14 = this.rotationRateEvent;
            Intrinsics.m34619d(sensorEvent14);
            bundle4.putDouble("gamma", Math.toDegrees(sensorEvent14.values[2]));
            SensorEvent sensorEvent15 = this.rotationRateEvent;
            Intrinsics.m34619d(sensorEvent15);
            bundle4.putDouble("timestamp", sensorEvent15.timestamp / 1.0E9d);
            Unit unit3 = Unit.f30640a;
            bundle.putBundle("rotationRate", bundle4);
        }
        SensorEvent sensorEvent16 = this.rotationEvent;
        if (sensorEvent16 != null) {
            float[] fArr = this.rotationMatrix;
            Intrinsics.m34619d(sensorEvent16);
            SensorManager.getRotationMatrixFromVector(fArr, sensorEvent16.values);
            SensorManager.getOrientation(this.rotationMatrix, this.rotationResult);
            Bundle bundle5 = new Bundle();
            bundle5.putDouble("alpha", -this.rotationResult[0]);
            bundle5.putDouble("beta", -this.rotationResult[1]);
            bundle5.putDouble("gamma", this.rotationResult[2]);
            SensorEvent sensorEvent17 = this.rotationEvent;
            Intrinsics.m34619d(sensorEvent17);
            bundle5.putDouble("timestamp", sensorEvent17.timestamp / 1.0E9d);
            Unit unit4 = Unit.f30640a;
            bundle.putBundle("rotation", bundle5);
        }
        bundle.putDouble("interval", this.updateInterval);
        bundle.putInt("orientation", m2136A());
        return bundle;
    }

    @Override // p408h7.AbstractC6740c
    /* JADX INFO: renamed from: e */
    public C6742e mo130e() {
        Object objM35233b;
        AbstractC6175g c6182n;
        AbstractC6175g c6174f;
        Object objM35233b2;
        AbstractC6175g c6182n2;
        AbstractC6175g c6174f2;
        Object obj;
        Object objM35233b3;
        AbstractC6175g c6182n3;
        AbstractC6175g c6174f3;
        AbstractC6175g c6182n4;
        AbstractC9476a.m40298b("[ExpoModulesCore] " + (getClass() + ".ModuleDefinition"));
        try {
            C6741d c6741d = new C6741d(this);
            c6741d.m29562r("ExponentDeviceMotion");
            c6741d.m29944d("deviceMotionDidUpdate");
            C6845c c6845c = new C6845c("Gravity");
            c6845c.m29932b(new p());
            c6741d.m29951l().put("Gravity", c6845c);
            Map mapM29566v = c6741d.m29566v();
            EnumC4082e enumC4082e = EnumC4082e.MODULE_CREATE;
            mapM29566v.put(enumC4082e, new C4078a(enumC4082e, new s()));
            boolean zM34617b = Intrinsics.m34617b(Float.class, InterfaceC2691s.class);
            Class cls = Double.TYPE;
            Class cls2 = Boolean.TYPE;
            Class cls3 = Integer.TYPE;
            Class cls4 = Float.TYPE;
            if (zM34617b) {
                c6174f = new C6174f("setUpdateInterval", new C8770b[0], new g());
            } else {
                InterfaceC8764W interfaceC8764WM29952m = c6741d.m29952m();
                C8770b c8770b = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(Float.class), Boolean.FALSE));
                if (c8770b == null) {
                    try {
                        C8208m.a aVar = C8208m.f31136b;
                        objM35233b = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26767f), h.f1770a));
                    } catch (Throwable th) {
                        C8208m.a aVar2 = C8208m.f31136b;
                        objM35233b = C8208m.m35233b(AbstractC8209n.m35241a(th));
                    }
                    if (C8208m.m35237f(objM35233b)) {
                        objM35233b = null;
                    }
                    C8884d c8884dM38013c = (C8884d) objM35233b;
                    if (c8884dM38013c == null) {
                        c8884dM38013c = AbstractC8887g.m38013c(C8010F.m34609l(cls4));
                    }
                    c8770b = new C8770b(c8884dM38013c, interfaceC8764WM29952m);
                }
                C8770b[] c8770bArr = {c8770b};
                i iVar = new i();
                if (Intrinsics.m34617b(Unit.class, cls3)) {
                    c6182n = new C6180l("setUpdateInterval", c8770bArr, iVar);
                } else if (Intrinsics.m34617b(Unit.class, cls2)) {
                    c6182n = new C6176h("setUpdateInterval", c8770bArr, iVar);
                } else if (Intrinsics.m34617b(Unit.class, cls)) {
                    c6182n = new C6177i("setUpdateInterval", c8770bArr, iVar);
                } else if (Intrinsics.m34617b(Unit.class, cls4)) {
                    c6182n = new C6178j("setUpdateInterval", c8770bArr, iVar);
                } else {
                    c6182n = Intrinsics.m34617b(Unit.class, String.class) ? new C6182n("setUpdateInterval", c8770bArr, iVar) : new C6187s("setUpdateInterval", c8770bArr, iVar);
                }
                c6174f = c6182n;
            }
            c6741d.m29950k().put("setUpdateInterval", c6174f);
            if (Intrinsics.m34617b(InterfaceC2691s.class, InterfaceC2691s.class)) {
                c6174f2 = new C6174f("getPermissionsAsync", new C8770b[0], new j());
            } else {
                InterfaceC8764W interfaceC8764WM29952m2 = c6741d.m29952m();
                C8770b c8770b2 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(InterfaceC2691s.class), Boolean.FALSE));
                if (c8770b2 == null) {
                    try {
                        C8208m.a aVar3 = C8208m.f31136b;
                        objM35233b2 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(InterfaceC2691s.class, false, null)), k.f1773a));
                    } catch (Throwable th2) {
                        C8208m.a aVar4 = C8208m.f31136b;
                        objM35233b2 = C8208m.m35233b(AbstractC8209n.m35241a(th2));
                    }
                    Object obj2 = objM35233b2;
                    if (C8208m.m35237f(obj2)) {
                        obj2 = null;
                    }
                    C8884d c8884dM38013c2 = (C8884d) obj2;
                    if (c8884dM38013c2 == null) {
                        c8884dM38013c2 = AbstractC8887g.m38013c(C8010F.m34609l(InterfaceC2691s.class));
                    }
                    c8770b2 = new C8770b(c8884dM38013c2, interfaceC8764WM29952m2);
                }
                C8770b[] c8770bArr2 = {c8770b2};
                l lVar = new l();
                if (Intrinsics.m34617b(Unit.class, cls3)) {
                    c6182n2 = new C6180l("getPermissionsAsync", c8770bArr2, lVar);
                } else if (Intrinsics.m34617b(Unit.class, cls2)) {
                    c6182n2 = new C6176h("getPermissionsAsync", c8770bArr2, lVar);
                } else if (Intrinsics.m34617b(Unit.class, cls)) {
                    c6182n2 = new C6177i("getPermissionsAsync", c8770bArr2, lVar);
                } else if (Intrinsics.m34617b(Unit.class, cls4)) {
                    c6182n2 = new C6178j("getPermissionsAsync", c8770bArr2, lVar);
                } else {
                    c6182n2 = Intrinsics.m34617b(Unit.class, String.class) ? new C6182n("getPermissionsAsync", c8770bArr2, lVar) : new C6187s("getPermissionsAsync", c8770bArr2, lVar);
                }
                c6174f2 = c6182n2;
            }
            c6741d.m29950k().put("getPermissionsAsync", c6174f2);
            if (Intrinsics.m34617b(InterfaceC2691s.class, InterfaceC2691s.class)) {
                c6174f3 = new C6174f("requestPermissionsAsync", new C8770b[0], new m());
            } else {
                InterfaceC8764W interfaceC8764WM29952m3 = c6741d.m29952m();
                C8770b c8770b3 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(InterfaceC2691s.class), Boolean.FALSE));
                if (c8770b3 == null) {
                    try {
                        C8208m.a aVar5 = C8208m.f31136b;
                        obj = null;
                        try {
                            objM35233b3 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(InterfaceC2691s.class, false, null)), n.f1776a));
                        } catch (Throwable th3) {
                            th = th3;
                            C8208m.a aVar6 = C8208m.f31136b;
                            objM35233b3 = C8208m.m35233b(AbstractC8209n.m35241a(th));
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        obj = null;
                    }
                    if (!C8208m.m35237f(objM35233b3)) {
                        obj = objM35233b3;
                    }
                    C8884d c8884dM38013c3 = (C8884d) obj;
                    if (c8884dM38013c3 == null) {
                        c8884dM38013c3 = AbstractC8887g.m38013c(C8010F.m34609l(InterfaceC2691s.class));
                    }
                    c8770b3 = new C8770b(c8884dM38013c3, interfaceC8764WM29952m3);
                }
                C8770b[] c8770bArr3 = {c8770b3};
                o oVar = new o();
                if (Intrinsics.m34617b(Unit.class, cls3)) {
                    c6182n3 = new C6180l("requestPermissionsAsync", c8770bArr3, oVar);
                } else if (Intrinsics.m34617b(Unit.class, cls2)) {
                    c6182n3 = new C6176h("requestPermissionsAsync", c8770bArr3, oVar);
                } else if (Intrinsics.m34617b(Unit.class, cls)) {
                    c6182n3 = new C6177i("requestPermissionsAsync", c8770bArr3, oVar);
                } else if (Intrinsics.m34617b(Unit.class, cls4)) {
                    c6182n3 = new C6178j("requestPermissionsAsync", c8770bArr3, oVar);
                } else {
                    c6182n3 = Intrinsics.m34617b(Unit.class, String.class) ? new C6182n("requestPermissionsAsync", c8770bArr3, oVar) : new C6187s("requestPermissionsAsync", c8770bArr3, oVar);
                }
                c6174f3 = c6182n3;
            }
            c6741d.m29950k().put("requestPermissionsAsync", c6174f3);
            Map mapM29566v2 = c6741d.m29566v();
            EnumC4082e enumC4082e2 = EnumC4082e.MODULE_DESTROY;
            mapM29566v2.put(enumC4082e2, new C4078a(enumC4082e2, new t()));
            c6741d.m29946f(new e());
            Map mapM29566v3 = c6741d.m29566v();
            EnumC4082e enumC4082e3 = EnumC4082e.ACTIVITY_ENTERS_FOREGROUND;
            mapM29566v3.put(enumC4082e3, new C4078a(enumC4082e3, new r()));
            Map mapM29566v4 = c6741d.m29566v();
            EnumC4082e enumC4082e4 = EnumC4082e.ACTIVITY_ENTERS_BACKGROUND;
            mapM29566v4.put(enumC4082e4, new C4078a(enumC4082e4, new q()));
            c6741d.m29948h(new d());
            C8770b[] c8770bArr4 = new C8770b[0];
            f fVar = new f();
            if (Intrinsics.m34617b(Boolean.class, cls3)) {
                c6182n4 = new C6180l("isAvailableAsync", c8770bArr4, fVar);
            } else if (Intrinsics.m34617b(Boolean.class, cls2)) {
                c6182n4 = new C6176h("isAvailableAsync", c8770bArr4, fVar);
            } else if (Intrinsics.m34617b(Boolean.class, cls)) {
                c6182n4 = new C6177i("isAvailableAsync", c8770bArr4, fVar);
            } else if (Intrinsics.m34617b(Boolean.class, cls4)) {
                c6182n4 = new C6178j("isAvailableAsync", c8770bArr4, fVar);
            } else {
                c6182n4 = Intrinsics.m34617b(Boolean.class, String.class) ? new C6182n("isAvailableAsync", c8770bArr4, fVar) : new C6187s("isAvailableAsync", c8770bArr4, fVar);
            }
            c6741d.m29950k().put("isAvailableAsync", c6182n4);
            C6742e c6742eM29564t = c6741d.m29564t();
            AbstractC9476a.m40300d();
            return c6742eM29564t;
        } catch (Throwable th5) {
            AbstractC9476a.m40300d();
            throw th5;
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int accuracy) {
        Intrinsics.checkNotNullParameter(sensor, "sensor");
    }

    @Override // android.hardware.SensorEventListener2
    public void onFlushCompleted(Sensor sensor) {
        Intrinsics.checkNotNullParameter(sensor, "sensor");
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        Intrinsics.checkNotNullParameter(sensorEvent, "sensorEvent");
        int type = sensorEvent.sensor.getType();
        if (type == 1) {
            this.accelerationIncludingGravityEvent = sensorEvent;
        } else if (type != 4) {
            switch (type) {
                case 9:
                    this.gravityEvent = sensorEvent;
                    break;
                case 10:
                    this.accelerationEvent = sensorEvent;
                    break;
                case 11:
                    this.rotationEvent = sensorEvent;
                    break;
            }
        } else {
            this.rotationRateEvent = sensorEvent;
        }
        this.currentFrameCallback.m2157c();
    }
}
