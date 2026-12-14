package p044D7;

import android.content.Context;
import android.hardware.SensorManager;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8075o;
import p259V6.InterfaceC2691s;
import p345c7.C4078a;
import p345c7.EnumC4082e;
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
import p409h8.C6763u;
import p462l8.AbstractC8209n;
import p462l8.C8208m;
import p523q7.C8770b;
import p523q7.C8772c;
import p523q7.InterfaceC8764W;
import p535r7.AbstractC8887g;
import p535r7.AbstractC8888h;
import p535r7.C8884d;

/* JADX INFO: renamed from: D7.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0460e {

    /* JADX INFO: renamed from: D7.e$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements Function2 {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Function0 f1539a;

        public a(Function0 function0) {
            this.f1539a = function0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public final void m1754a(Object[] objArr, InterfaceC2691s promise) {
            Intrinsics.checkNotNullParameter(objArr, "<unused var>");
            Intrinsics.checkNotNullParameter(promise, "promise");
            ((C0457b) this.f1539a.invoke()).m1745g(((Integer) promise).intValue());
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            m1754a((Object[]) obj, (InterfaceC2691s) obj2);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: D7.e$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final b f1540a = new b();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(Integer.TYPE);
        }
    }

    /* JADX INFO: renamed from: D7.e$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c implements Function1 {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Function0 f1541a;

        public c(Function0 function0) {
            this.f1541a = function0;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            ((C0457b) this.f1541a.invoke()).m1745g(((Number) objArr[0]).intValue());
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: D7.e$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class d implements Function1 {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AbstractC6740c f1542a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ int f1543b;

        public d(AbstractC6740c abstractC6740c, int i10) {
            this.f1542a = abstractC6740c;
            this.f1543b = i10;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] it) {
            Intrinsics.checkNotNullParameter(it, "it");
            Context contextM10378z = this.f1542a.mo29572a().m10378z();
            Object systemService = contextM10378z != null ? contextM10378z.getSystemService("sensor") : null;
            SensorManager sensorManager = systemService instanceof SensorManager ? (SensorManager) systemService : null;
            return Boolean.valueOf((sensorManager != null ? sensorManager.getDefaultSensor(this.f1543b) : null) != null);
        }
    }

    /* JADX INFO: renamed from: D7.e$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class e implements Function0 {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Function0 f1544a;

        public e(Function0 function0) {
            this.f1544a = function0;
        }

        /* JADX INFO: renamed from: a */
        public final void m1758a() {
            ((C0457b) this.f1544a.invoke()).m1742c();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m1758a();
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: D7.e$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class f implements Function0 {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Function0 f1545a;

        public f(Function0 function0) {
            this.f1545a = function0;
        }

        /* JADX INFO: renamed from: a */
        public final void m1759a() {
            ((C0457b) this.f1545a.invoke()).m1743d();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m1759a();
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: D7.e$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class g implements Function0 {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Function0 f1546a;

        public g(Function0 function0) {
            this.f1546a = function0;
        }

        /* JADX INFO: renamed from: a */
        public final void m1760a() {
            ((C0457b) this.f1546a.invoke()).m1744e();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m1760a();
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: D7.e$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class h implements Function0 {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Function0 f1547a;

        public h(Function0 function0) {
            this.f1547a = function0;
        }

        /* JADX INFO: renamed from: a */
        public final void m1761a() {
            ((C0457b) this.f1547a.invoke()).m1742c();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m1761a();
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m1750c(C6741d c6741d, AbstractC6740c module, int i10, String eventName, final Function0 function0, final Function0 sensorProxyGetter) {
        Object objM35233b;
        AbstractC6175g c6182n;
        AbstractC6175g c6174f;
        AbstractC6175g c6182n2;
        Intrinsics.checkNotNullParameter(c6741d, "<this>");
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(sensorProxyGetter, "sensorProxyGetter");
        c6741d.m29944d(eventName);
        c6741d.m29946f(new Function0() { // from class: D7.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AbstractC0460e.m1752e(function0, sensorProxyGetter);
            }
        });
        c6741d.m29948h(new Function0() { // from class: D7.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AbstractC0460e.m1753f(function0, sensorProxyGetter);
            }
        });
        Map mapM29566v = c6741d.m29566v();
        EnumC4082e enumC4082e = EnumC4082e.ACTIVITY_ENTERS_FOREGROUND;
        mapM29566v.put(enumC4082e, new C4078a(enumC4082e, new g(sensorProxyGetter)));
        Map mapM29566v2 = c6741d.m29566v();
        EnumC4082e enumC4082e2 = EnumC4082e.ACTIVITY_ENTERS_BACKGROUND;
        mapM29566v2.put(enumC4082e2, new C4078a(enumC4082e2, new f(sensorProxyGetter)));
        Map mapM29566v3 = c6741d.m29566v();
        EnumC4082e enumC4082e3 = EnumC4082e.ACTIVITY_DESTROYS;
        mapM29566v3.put(enumC4082e3, new C4078a(enumC4082e3, new e(sensorProxyGetter)));
        Map mapM29566v4 = c6741d.m29566v();
        EnumC4082e enumC4082e4 = EnumC4082e.MODULE_DESTROY;
        mapM29566v4.put(enumC4082e4, new C4078a(enumC4082e4, new h(sensorProxyGetter)));
        boolean zM34617b = Intrinsics.m34617b(Integer.class, InterfaceC2691s.class);
        Class cls = Float.TYPE;
        Class cls2 = Double.TYPE;
        Class cls3 = Boolean.TYPE;
        Class cls4 = Integer.TYPE;
        if (zM34617b) {
            c6174f = new C6174f("setUpdateInterval", new C8770b[0], new a(sensorProxyGetter));
        } else {
            InterfaceC8764W interfaceC8764WM29952m = c6741d.m29952m();
            C8770b c8770b = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(Integer.class), Boolean.FALSE));
            if (c8770b == null) {
                try {
                    C8208m.a aVar = C8208m.f31136b;
                    objM35233b = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26763b), b.f1540a));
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
            c cVar = new c(sensorProxyGetter);
            if (Intrinsics.m34617b(Unit.class, cls4)) {
                c6182n = new C6180l("setUpdateInterval", c8770bArr, cVar);
            } else if (Intrinsics.m34617b(Unit.class, cls3)) {
                c6182n = new C6176h("setUpdateInterval", c8770bArr, cVar);
            } else if (Intrinsics.m34617b(Unit.class, cls2)) {
                c6182n = new C6177i("setUpdateInterval", c8770bArr, cVar);
            } else if (Intrinsics.m34617b(Unit.class, cls)) {
                c6182n = new C6178j("setUpdateInterval", c8770bArr, cVar);
            } else {
                c6182n = Intrinsics.m34617b(Unit.class, String.class) ? new C6182n("setUpdateInterval", c8770bArr, cVar) : new C6187s("setUpdateInterval", c8770bArr, cVar);
            }
            c6174f = c6182n;
        }
        c6741d.m29950k().put("setUpdateInterval", c6174f);
        C8770b[] c8770bArr2 = new C8770b[0];
        d dVar = new d(module, i10);
        if (Intrinsics.m34617b(Boolean.class, cls4)) {
            c6182n2 = new C6180l("isAvailableAsync", c8770bArr2, dVar);
        } else if (Intrinsics.m34617b(Boolean.class, cls3)) {
            c6182n2 = new C6176h("isAvailableAsync", c8770bArr2, dVar);
        } else if (Intrinsics.m34617b(Boolean.class, cls2)) {
            c6182n2 = new C6177i("isAvailableAsync", c8770bArr2, dVar);
        } else if (Intrinsics.m34617b(Boolean.class, cls)) {
            c6182n2 = new C6178j("isAvailableAsync", c8770bArr2, dVar);
        } else {
            c6182n2 = Intrinsics.m34617b(Boolean.class, String.class) ? new C6182n("isAvailableAsync", c8770bArr2, dVar) : new C6187s("isAvailableAsync", c8770bArr2, dVar);
        }
        c6741d.m29950k().put("isAvailableAsync", c6182n2);
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m1751d(C6741d c6741d, AbstractC6740c abstractC6740c, int i10, String str, Function0 function0, Function0 function1, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            function0 = null;
        }
        m1750c(c6741d, abstractC6740c, i10, str, function0, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final Unit m1752e(Function0 function0, Function0 function1) {
        if (function0 != null) {
            function0.invoke();
        }
        ((C0457b) function1.invoke()).m1746h();
        return Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final Unit m1753f(Function0 function0, Function0 function1) {
        if (function0 != null) {
            function0.invoke();
        }
        ((C0457b) function1.invoke()).m1747i();
        return Unit.f30640a;
    }
}
