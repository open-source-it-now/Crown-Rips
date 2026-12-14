package p056E7;

import android.hardware.SensorEvent;
import android.os.Bundle;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p044D7.AbstractC0460e;
import p044D7.C0457b;
import p408h7.AbstractC6740c;
import p408h7.C6741d;
import p408h7.C6742e;
import p462l8.AbstractC8202g;
import p628z0.AbstractC9476a;

/* JADX INFO: renamed from: E7.q */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u001b\u0010\f\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, m34231d2 = {"LE7/q;", "Lh7/c;", "<init>", "()V", "Lh7/e;", "e", "()Lh7/e;", "LD7/b;", "d", "Lkotlin/Lazy;", "o", "()LD7/b;", "sensorProxy", "expo-sensors_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public final class C0545q extends AbstractC6740c {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Lazy sensorProxy = AbstractC8202g.m35228a(new Function0() { // from class: E7.p
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C0545q.m2197p(this.f1799a);
        }
    });

    /* JADX INFO: renamed from: E7.q$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class a implements Function0 {
        a() {
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C0457b invoke() {
            return C0545q.this.m2196o();
        }
    }

    /* JADX INFO: renamed from: E7.q$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b implements Function1 {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ WeakReference f1802a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f1803b;

        public b(WeakReference weakReference, String str) {
            this.f1802a = weakReference;
            this.f1803b = str;
        }

        /* JADX INFO: renamed from: a */
        public final void m2199a(SensorEvent sensorEvent) {
            Intrinsics.checkNotNullParameter(sensorEvent, "sensorEvent");
            AbstractC6740c abstractC6740c = (AbstractC6740c) this.f1802a.get();
            if (abstractC6740c != null) {
                String str = this.f1803b;
                Bundle bundle = new Bundle();
                bundle.putDouble("x", sensorEvent.values[0]);
                bundle.putDouble("y", sensorEvent.values[1]);
                bundle.putDouble("z", sensorEvent.values[2]);
                bundle.putDouble("timestamp", sensorEvent.timestamp / 1.0E9d);
                abstractC6740c.m29575i(str, bundle);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m2199a((SensorEvent) obj);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public final C0457b m2196o() {
        return (C0457b) this.sensorProxy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static final C0457b m2197p(C0545q c0545q) {
        return new C0457b(14, c0545q.mo29572a(), new b(new WeakReference(c0545q), "magnetometerUncalibratedDidUpdate"));
    }

    @Override // p408h7.AbstractC6740c
    /* JADX INFO: renamed from: e */
    public C6742e mo130e() {
        AbstractC9476a.m40298b("[ExpoModulesCore] " + (getClass() + ".ModuleDefinition"));
        try {
            C6741d c6741d = new C6741d(this);
            c6741d.m29562r("ExponentMagnetometerUncalibrated");
            AbstractC0460e.m1751d(c6741d, this, 14, "magnetometerUncalibratedDidUpdate", null, new a(), 8, null);
            return c6741d.m29564t();
        } finally {
            AbstractC9476a.m40300d();
        }
    }
}
