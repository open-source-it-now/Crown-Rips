package p056E7;

import android.hardware.SensorEvent;
import android.os.Bundle;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8075o;
import p044D7.AbstractC0460e;
import p044D7.C0457b;
import p223S6.InterfaceC2308a;
import p259V6.InterfaceC2691s;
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

/* JADX INFO: renamed from: E7.t */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\tR\u001b\u0010\u000f\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, m34231d2 = {"LE7/t;", "Lh7/c;", "<init>", "()V", "Lh7/e;", "e", "()Lh7/e;", "", "d", "Ljava/lang/Integer;", "stepsAtTheBeginning", "LD7/b;", "Lkotlin/Lazy;", "q", "()LD7/b;", "sensorProxy", "expo-sensors_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public final class C0548t extends AbstractC6740c {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private Integer stepsAtTheBeginning;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Lazy sensorProxy = AbstractC8202g.m35228a(new Function0() { // from class: E7.s
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C0548t.m2205r(this.f1804a);
        }
    });

    /* JADX INFO: renamed from: E7.t$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class a implements Function0 {
        a() {
        }

        /* JADX INFO: renamed from: a */
        public final void m2206a() {
            C0548t.this.stepsAtTheBeginning = null;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m2206a();
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: E7.t$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class b implements Function0 {
        b() {
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C0457b invoke() {
            return C0548t.this.m2204q();
        }
    }

    /* JADX INFO: renamed from: E7.t$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c implements Function2 {
        public c() {
        }

        /* JADX INFO: renamed from: a */
        public final void m2208a(Object[] objArr, InterfaceC2691s promise) {
            Intrinsics.checkNotNullParameter(objArr, "<unused var>");
            Intrinsics.checkNotNullParameter(promise, "promise");
            InterfaceC2308a.m9048f(C0548t.this.mo29572a().m10376x(), promise, "android.permission.ACTIVITY_RECOGNITION");
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            m2208a((Object[]) obj, (InterfaceC2691s) obj2);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: E7.t$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class d implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final d f1810a = new d();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(InterfaceC2691s.class);
        }
    }

    /* JADX INFO: renamed from: E7.t$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class e implements Function1 {
        public e() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            InterfaceC2308a.m9048f(C0548t.this.mo29572a().m10376x(), (InterfaceC2691s) objArr[0], "android.permission.ACTIVITY_RECOGNITION");
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: E7.t$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class f implements Function2 {
        public f() {
        }

        /* JADX INFO: renamed from: a */
        public final void m2211a(Object[] objArr, InterfaceC2691s promise) {
            Intrinsics.checkNotNullParameter(objArr, "<unused var>");
            Intrinsics.checkNotNullParameter(promise, "promise");
            InterfaceC2308a.m9046a(C0548t.this.mo29572a().m10376x(), promise, "android.permission.ACTIVITY_RECOGNITION");
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            m2211a((Object[]) obj, (InterfaceC2691s) obj2);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: E7.t$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class g implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final g f1813a = new g();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(InterfaceC2691s.class);
        }
    }

    /* JADX INFO: renamed from: E7.t$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class h implements Function1 {
        public h() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            InterfaceC2308a.m9046a(C0548t.this.mo29572a().m10376x(), (InterfaceC2691s) objArr[0], "android.permission.ACTIVITY_RECOGNITION");
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: E7.t$i */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class i implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final i f1815a = new i();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(Integer.TYPE);
        }
    }

    /* JADX INFO: renamed from: E7.t$j */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class j implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final j f1816a = new j();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(Integer.TYPE);
        }
    }

    /* JADX INFO: renamed from: E7.t$k */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class k implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) throws C0546r {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            Object obj = objArr[0];
            ((Number) objArr[1]).intValue();
            ((Number) obj).intValue();
            throw new C0546r("Getting step count for date range is not supported on Android yet");
        }
    }

    /* JADX INFO: renamed from: E7.t$l */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class l implements Function1 {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ WeakReference f1817a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f1818b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C0548t f1819c;

        public l(WeakReference weakReference, String str, C0548t c0548t) {
            this.f1817a = weakReference;
            this.f1818b = str;
            this.f1819c = c0548t;
        }

        /* JADX INFO: renamed from: a */
        public final void m2217a(SensorEvent sensorEvent) {
            Intrinsics.checkNotNullParameter(sensorEvent, "sensorEvent");
            AbstractC6740c abstractC6740c = (AbstractC6740c) this.f1817a.get();
            if (abstractC6740c != null) {
                String str = this.f1818b;
                if (this.f1819c.stepsAtTheBeginning == null) {
                    this.f1819c.stepsAtTheBeginning = Integer.valueOf(((int) sensorEvent.values[0]) - 1);
                }
                Bundle bundle = new Bundle();
                float f10 = sensorEvent.values[0];
                Integer num = this.f1819c.stepsAtTheBeginning;
                bundle.putDouble("steps", f10 - (num != null ? num.intValue() : ((int) sensorEvent.values[0]) - 1));
                abstractC6740c.m29575i(str, bundle);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m2217a((SensorEvent) obj);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public final C0457b m2204q() {
        return (C0457b) this.sensorProxy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public static final C0457b m2205r(C0548t c0548t) {
        return new C0457b(19, c0548t.mo29572a(), new l(new WeakReference(c0548t), "Exponent.pedometerUpdate", c0548t));
    }

    @Override // p408h7.AbstractC6740c
    /* JADX INFO: renamed from: e */
    public C6742e mo130e() {
        Object objM35233b;
        AbstractC6175g c6182n;
        AbstractC6175g c6174f;
        Object obj;
        Object objM35233b2;
        AbstractC6175g c6182n2;
        AbstractC6175g c6174f2;
        Object objM35233b3;
        C8770b c8770b;
        Object objM35233b4;
        AbstractC6175g c6182n3;
        AbstractC9476a.m40298b("[ExpoModulesCore] " + (getClass() + ".ModuleDefinition"));
        try {
            C6741d c6741d = new C6741d(this);
            c6741d.m29562r("ExponentPedometer");
            AbstractC0460e.m1750c(c6741d, this, 19, "Exponent.pedometerUpdate", new a(), new b());
            boolean zM34617b = Intrinsics.m34617b(InterfaceC2691s.class, InterfaceC2691s.class);
            Class cls = Float.TYPE;
            Class cls2 = Double.TYPE;
            Class cls3 = Boolean.TYPE;
            Class cls4 = Integer.TYPE;
            if (zM34617b) {
                c6174f = new C6174f("getPermissionsAsync", new C8770b[0], new c());
            } else {
                InterfaceC8764W interfaceC8764WM29952m = c6741d.m29952m();
                C8770b c8770b2 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(InterfaceC2691s.class), Boolean.FALSE));
                if (c8770b2 == null) {
                    try {
                        C8208m.a aVar = C8208m.f31136b;
                        objM35233b = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(InterfaceC2691s.class, false, null)), d.f1810a));
                    } catch (Throwable th) {
                        C8208m.a aVar2 = C8208m.f31136b;
                        objM35233b = C8208m.m35233b(AbstractC8209n.m35241a(th));
                    }
                    Object obj2 = objM35233b;
                    if (C8208m.m35237f(obj2)) {
                        obj2 = null;
                    }
                    C8884d c8884dM38013c = (C8884d) obj2;
                    if (c8884dM38013c == null) {
                        c8884dM38013c = AbstractC8887g.m38013c(C8010F.m34609l(InterfaceC2691s.class));
                    }
                    c8770b2 = new C8770b(c8884dM38013c, interfaceC8764WM29952m);
                }
                C8770b[] c8770bArr = {c8770b2};
                e eVar = new e();
                if (Intrinsics.m34617b(Unit.class, cls4)) {
                    c6182n = new C6180l("getPermissionsAsync", c8770bArr, eVar);
                } else if (Intrinsics.m34617b(Unit.class, cls3)) {
                    c6182n = new C6176h("getPermissionsAsync", c8770bArr, eVar);
                } else if (Intrinsics.m34617b(Unit.class, cls2)) {
                    c6182n = new C6177i("getPermissionsAsync", c8770bArr, eVar);
                } else if (Intrinsics.m34617b(Unit.class, cls)) {
                    c6182n = new C6178j("getPermissionsAsync", c8770bArr, eVar);
                } else {
                    c6182n = Intrinsics.m34617b(Unit.class, String.class) ? new C6182n("getPermissionsAsync", c8770bArr, eVar) : new C6187s("getPermissionsAsync", c8770bArr, eVar);
                }
                c6174f = c6182n;
            }
            c6741d.m29950k().put("getPermissionsAsync", c6174f);
            if (Intrinsics.m34617b(InterfaceC2691s.class, InterfaceC2691s.class)) {
                c6174f2 = new C6174f("requestPermissionsAsync", new C8770b[0], new f());
                obj = null;
            } else {
                InterfaceC8764W interfaceC8764WM29952m2 = c6741d.m29952m();
                C8770b c8770b3 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(InterfaceC2691s.class), Boolean.FALSE));
                if (c8770b3 != null) {
                    obj = null;
                } else {
                    try {
                        C8208m.a aVar3 = C8208m.f31136b;
                        obj = null;
                        try {
                            objM35233b2 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(InterfaceC2691s.class, false, null)), g.f1813a));
                        } catch (Throwable th2) {
                            th = th2;
                            C8208m.a aVar4 = C8208m.f31136b;
                            objM35233b2 = C8208m.m35233b(AbstractC8209n.m35241a(th));
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        obj = null;
                    }
                    if (C8208m.m35237f(objM35233b2)) {
                        objM35233b2 = obj;
                    }
                    C8884d c8884dM38013c2 = (C8884d) objM35233b2;
                    if (c8884dM38013c2 == null) {
                        c8884dM38013c2 = AbstractC8887g.m38013c(C8010F.m34609l(InterfaceC2691s.class));
                    }
                    c8770b3 = new C8770b(c8884dM38013c2, interfaceC8764WM29952m2);
                }
                C8770b[] c8770bArr2 = {c8770b3};
                h hVar = new h();
                if (Intrinsics.m34617b(Unit.class, cls4)) {
                    c6182n2 = new C6180l("requestPermissionsAsync", c8770bArr2, hVar);
                } else if (Intrinsics.m34617b(Unit.class, cls3)) {
                    c6182n2 = new C6176h("requestPermissionsAsync", c8770bArr2, hVar);
                } else if (Intrinsics.m34617b(Unit.class, cls2)) {
                    c6182n2 = new C6177i("requestPermissionsAsync", c8770bArr2, hVar);
                } else if (Intrinsics.m34617b(Unit.class, cls)) {
                    c6182n2 = new C6178j("requestPermissionsAsync", c8770bArr2, hVar);
                } else {
                    c6182n2 = Intrinsics.m34617b(Unit.class, String.class) ? new C6182n("requestPermissionsAsync", c8770bArr2, hVar) : new C6187s("requestPermissionsAsync", c8770bArr2, hVar);
                }
                c6174f2 = c6182n2;
            }
            c6741d.m29950k().put("requestPermissionsAsync", c6174f2);
            InterfaceC8764W interfaceC8764WM29952m3 = c6741d.m29952m();
            C8770b c8770b4 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(Integer.class), Boolean.FALSE));
            if (c8770b4 != null) {
                c8770b = c8770b4;
            } else {
                try {
                    C8208m.a aVar5 = C8208m.f31136b;
                    objM35233b3 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26763b), i.f1815a));
                } catch (Throwable th4) {
                    C8208m.a aVar6 = C8208m.f31136b;
                    objM35233b3 = C8208m.m35233b(AbstractC8209n.m35241a(th4));
                }
                if (C8208m.m35237f(objM35233b3)) {
                    objM35233b3 = obj;
                }
                C8884d c8884dM38013c3 = (C8884d) objM35233b3;
                if (c8884dM38013c3 == null) {
                    c8884dM38013c3 = AbstractC8887g.m38013c(C8010F.m34609l(cls4));
                }
                c8770b = new C8770b(c8884dM38013c3, interfaceC8764WM29952m3);
            }
            C8770b c8770b5 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(Integer.class), Boolean.FALSE));
            if (c8770b5 == null) {
                try {
                    C8208m.a aVar7 = C8208m.f31136b;
                    objM35233b4 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26763b), j.f1816a));
                } catch (Throwable th5) {
                    C8208m.a aVar8 = C8208m.f31136b;
                    objM35233b4 = C8208m.m35233b(AbstractC8209n.m35241a(th5));
                }
                if (!C8208m.m35237f(objM35233b4)) {
                    obj = objM35233b4;
                }
                C8884d c8884dM38013c4 = (C8884d) obj;
                if (c8884dM38013c4 == null) {
                    c8884dM38013c4 = AbstractC8887g.m38013c(C8010F.m34609l(cls4));
                }
                c8770b5 = new C8770b(c8884dM38013c4, interfaceC8764WM29952m3);
            }
            C8770b[] c8770bArr3 = {c8770b, c8770b5};
            k kVar = new k();
            if (Intrinsics.m34617b(Unit.class, cls4)) {
                c6182n3 = new C6180l("getStepCountAsync", c8770bArr3, kVar);
            } else if (Intrinsics.m34617b(Unit.class, cls3)) {
                c6182n3 = new C6176h("getStepCountAsync", c8770bArr3, kVar);
            } else if (Intrinsics.m34617b(Unit.class, cls2)) {
                c6182n3 = new C6177i("getStepCountAsync", c8770bArr3, kVar);
            } else if (Intrinsics.m34617b(Unit.class, cls)) {
                c6182n3 = new C6178j("getStepCountAsync", c8770bArr3, kVar);
            } else {
                c6182n3 = Intrinsics.m34617b(Unit.class, String.class) ? new C6182n("getStepCountAsync", c8770bArr3, kVar) : new C6187s("getStepCountAsync", c8770bArr3, kVar);
            }
            c6741d.m29950k().put("getStepCountAsync", c6182n3);
            C6742e c6742eM29564t = c6741d.m29564t();
            AbstractC9476a.m40300d();
            return c6742eM29564t;
        } catch (Throwable th6) {
            AbstractC9476a.m40300d();
            throw th6;
        }
    }
}
