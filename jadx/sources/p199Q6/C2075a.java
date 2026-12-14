package p199Q6;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.view.View;
import expo.modules.haptics.HapticType;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8075o;
import p211R6.AbstractC2165f;
import p211R6.C2161b;
import p211R6.C2164e;
import p211R6.C2166g;
import p259V6.InterfaceC2691s;
import p268W3.AbstractC2751a;
import p357d7.C6029j;
import p370e7.AbstractC6175g;
import p370e7.C6174f;
import p370e7.C6176h;
import p370e7.C6177i;
import p370e7.C6178j;
import p370e7.C6180l;
import p370e7.C6182n;
import p370e7.C6187s;
import p370e7.EnumC6181m;
import p408h7.AbstractC6740c;
import p408h7.C6741d;
import p408h7.C6742e;
import p409h8.C6763u;
import p462l8.AbstractC8209n;
import p462l8.C8208m;
import p523q7.C8770b;
import p523q7.C8772c;
import p523q7.InterfaceC8764W;
import p535r7.AbstractC8887g;
import p535r7.AbstractC8888h;
import p535r7.C8884d;
import p628z0.AbstractC9476a;

/* JADX INFO: renamed from: Q6.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m34231d2 = {"LQ6/a;", "Lh7/c;", "<init>", "()V", "LR6/g;", "type", "", "p", "(LR6/g;)V", "Lh7/e;", "e", "()Lh7/e;", "Landroid/content/Context;", "n", "()Landroid/content/Context;", "context", "Landroid/os/Vibrator;", "o", "()Landroid/os/Vibrator;", "vibrator", "expo-haptics_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public final class C2075a extends AbstractC6740c {

    /* JADX INFO: renamed from: Q6.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements Function1 {
        public a() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            HapticType hapticType = (HapticType) objArr[0];
            Activity activityMo10360a = C2075a.this.mo29572a().mo10360a();
            View viewFindViewById = activityMo10360a != null ? activityMo10360a.findViewById(R.id.content) : null;
            if (viewFindViewById != null) {
                return Boolean.valueOf(viewFindViewById.performHapticFeedback(hapticType.toHapticFeedbackType()));
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: Q6.a$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b implements Function2 {
        public b() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public final void m7987a(Object[] objArr, InterfaceC2691s promise) {
            Intrinsics.checkNotNullParameter(objArr, "<unused var>");
            Intrinsics.checkNotNullParameter(promise, "promise");
            C2075a.this.m7985p(C2164e.f7323a.m8228a((String) promise));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            m7987a((Object[]) obj, (InterfaceC2691s) obj2);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: Q6.a$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final c f7160a = new c();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(String.class);
        }
    }

    /* JADX INFO: renamed from: Q6.a$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class d implements Function1 {
        public d() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            C2075a.this.m7985p(C2164e.f7323a.m8228a((String) objArr[0]));
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: Q6.a$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class e implements Function1 {
        public e() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] it) {
            Intrinsics.checkNotNullParameter(it, "it");
            C2075a.this.m7985p(AbstractC2165f.m8229a());
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: Q6.a$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class f implements Function2 {
        public f() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public final void m7991a(Object[] objArr, InterfaceC2691s promise) {
            Intrinsics.checkNotNullParameter(objArr, "<unused var>");
            Intrinsics.checkNotNullParameter(promise, "promise");
            C2075a.this.m7985p(C2161b.f7321a.m8227a((String) promise));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            m7991a((Object[]) obj, (InterfaceC2691s) obj2);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: Q6.a$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class g implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final g f7164a = new g();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(String.class);
        }
    }

    /* JADX INFO: renamed from: Q6.a$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class h implements Function1 {
        public h() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            C2075a.this.m7985p(C2161b.f7321a.m8227a((String) objArr[0]));
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: Q6.a$i */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class i implements Function2 {
        public i() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public final void m7994a(Object[] objArr, InterfaceC2691s promise) {
            Intrinsics.checkNotNullParameter(objArr, "<unused var>");
            Intrinsics.checkNotNullParameter(promise, "promise");
            HapticType hapticType = (HapticType) promise;
            Activity activityMo10360a = C2075a.this.mo29572a().mo10360a();
            View viewFindViewById = activityMo10360a != null ? activityMo10360a.findViewById(R.id.content) : null;
            if (viewFindViewById != null) {
                viewFindViewById.performHapticFeedback(hapticType.toHapticFeedbackType());
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            m7994a((Object[]) obj, (InterfaceC2691s) obj2);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: Q6.a$j */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class j implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final j f7167a = new j();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(HapticType.class);
        }
    }

    /* JADX INFO: renamed from: n */
    private final Context m7983n() throws C6029j {
        Context contextM10378z = mo29572a().m10378z();
        if (contextM10378z != null) {
            return contextM10378z;
        }
        throw new C6029j();
    }

    /* JADX INFO: renamed from: o */
    private final Vibrator m7984o() {
        if (Build.VERSION.SDK_INT < 31) {
            Object systemService = m7983n().getSystemService("vibrator");
            Intrinsics.m34620e(systemService, "null cannot be cast to non-null type android.os.Vibrator");
            return (Vibrator) systemService;
        }
        Object systemService2 = m7983n().getSystemService("vibrator_manager");
        Intrinsics.m34620e(systemService2, "null cannot be cast to non-null type android.os.VibratorManager");
        Vibrator defaultVibrator = AbstractC2751a.m10681a(systemService2).getDefaultVibrator();
        Intrinsics.m34619d(defaultVibrator);
        return defaultVibrator;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public final void m7985p(C2166g type) {
        m7984o().vibrate(VibrationEffect.createWaveform(type.m8231b(), type.m8230a(), -1));
    }

    @Override // p408h7.AbstractC6740c
    /* JADX INFO: renamed from: e */
    public C6742e mo130e() {
        Object objM35233b;
        AbstractC6175g c6182n;
        AbstractC6175g c6174f;
        AbstractC6175g c6182n2;
        Object objM35233b2;
        AbstractC6175g c6182n3;
        AbstractC6175g c6174f2;
        Object obj;
        Object objM35233b3;
        AbstractC6175g c6187s;
        AbstractC9476a.m40298b("[ExpoModulesCore] " + (getClass() + ".ModuleDefinition"));
        try {
            C6741d c6741d = new C6741d(this);
            c6741d.m29562r("ExpoHaptics");
            boolean zM34617b = Intrinsics.m34617b(String.class, InterfaceC2691s.class);
            Class cls = Float.TYPE;
            Class cls2 = Double.TYPE;
            Class cls3 = Boolean.TYPE;
            Class cls4 = Integer.TYPE;
            if (zM34617b) {
                c6174f = new C6174f("notificationAsync", new C8770b[0], new b());
            } else {
                InterfaceC8764W interfaceC8764WM29952m = c6741d.m29952m();
                C8770b c8770b = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(String.class), Boolean.FALSE));
                if (c8770b == null) {
                    try {
                        C8208m.a aVar = C8208m.f31136b;
                        objM35233b = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26773l), c.f7160a));
                    } catch (Throwable th) {
                        C8208m.a aVar2 = C8208m.f31136b;
                        objM35233b = C8208m.m35233b(AbstractC8209n.m35241a(th));
                    }
                    if (C8208m.m35237f(objM35233b)) {
                        objM35233b = null;
                    }
                    C8884d c8884dM38013c = (C8884d) objM35233b;
                    if (c8884dM38013c == null) {
                        c8884dM38013c = AbstractC8887g.m38013c(C8010F.m34609l(String.class));
                    }
                    c8770b = new C8770b(c8884dM38013c, interfaceC8764WM29952m);
                }
                C8770b[] c8770bArr = {c8770b};
                d dVar = new d();
                if (Intrinsics.m34617b(Unit.class, cls4)) {
                    c6182n = new C6180l("notificationAsync", c8770bArr, dVar);
                } else if (Intrinsics.m34617b(Unit.class, cls3)) {
                    c6182n = new C6176h("notificationAsync", c8770bArr, dVar);
                } else if (Intrinsics.m34617b(Unit.class, cls2)) {
                    c6182n = new C6177i("notificationAsync", c8770bArr, dVar);
                } else if (Intrinsics.m34617b(Unit.class, cls)) {
                    c6182n = new C6178j("notificationAsync", c8770bArr, dVar);
                } else {
                    c6182n = Intrinsics.m34617b(Unit.class, String.class) ? new C6182n("notificationAsync", c8770bArr, dVar) : new C6187s("notificationAsync", c8770bArr, dVar);
                }
                c6174f = c6182n;
            }
            c6741d.m29950k().put("notificationAsync", c6174f);
            C8770b[] c8770bArr2 = new C8770b[0];
            e eVar = new e();
            if (Intrinsics.m34617b(Unit.class, cls4)) {
                c6182n2 = new C6180l("selectionAsync", c8770bArr2, eVar);
            } else if (Intrinsics.m34617b(Unit.class, cls3)) {
                c6182n2 = new C6176h("selectionAsync", c8770bArr2, eVar);
            } else if (Intrinsics.m34617b(Unit.class, cls2)) {
                c6182n2 = new C6177i("selectionAsync", c8770bArr2, eVar);
            } else if (Intrinsics.m34617b(Unit.class, cls)) {
                c6182n2 = new C6178j("selectionAsync", c8770bArr2, eVar);
            } else {
                c6182n2 = Intrinsics.m34617b(Unit.class, String.class) ? new C6182n("selectionAsync", c8770bArr2, eVar) : new C6187s("selectionAsync", c8770bArr2, eVar);
            }
            c6741d.m29950k().put("selectionAsync", c6182n2);
            if (Intrinsics.m34617b(String.class, InterfaceC2691s.class)) {
                c6174f2 = new C6174f("impactAsync", new C8770b[0], new f());
            } else {
                InterfaceC8764W interfaceC8764WM29952m2 = c6741d.m29952m();
                C8770b c8770b2 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(String.class), Boolean.FALSE));
                if (c8770b2 == null) {
                    try {
                        C8208m.a aVar3 = C8208m.f31136b;
                        objM35233b2 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26773l), g.f7164a));
                    } catch (Throwable th2) {
                        C8208m.a aVar4 = C8208m.f31136b;
                        objM35233b2 = C8208m.m35233b(AbstractC8209n.m35241a(th2));
                    }
                    if (C8208m.m35237f(objM35233b2)) {
                        objM35233b2 = null;
                    }
                    C8884d c8884dM38013c2 = (C8884d) objM35233b2;
                    if (c8884dM38013c2 == null) {
                        c8884dM38013c2 = AbstractC8887g.m38013c(C8010F.m34609l(String.class));
                    }
                    c8770b2 = new C8770b(c8884dM38013c2, interfaceC8764WM29952m2);
                }
                C8770b[] c8770bArr3 = {c8770b2};
                h hVar = new h();
                if (Intrinsics.m34617b(Unit.class, cls4)) {
                    c6182n3 = new C6180l("impactAsync", c8770bArr3, hVar);
                } else if (Intrinsics.m34617b(Unit.class, cls3)) {
                    c6182n3 = new C6176h("impactAsync", c8770bArr3, hVar);
                } else if (Intrinsics.m34617b(Unit.class, cls2)) {
                    c6182n3 = new C6177i("impactAsync", c8770bArr3, hVar);
                } else if (Intrinsics.m34617b(Unit.class, cls)) {
                    c6182n3 = new C6178j("impactAsync", c8770bArr3, hVar);
                } else {
                    c6182n3 = Intrinsics.m34617b(Unit.class, String.class) ? new C6182n("impactAsync", c8770bArr3, hVar) : new C6187s("impactAsync", c8770bArr3, hVar);
                }
                c6174f2 = c6182n3;
            }
            c6741d.m29950k().put("impactAsync", c6174f2);
            if (Intrinsics.m34617b(HapticType.class, InterfaceC2691s.class)) {
                c6187s = new C6174f("performHapticsAsync", new C8770b[0], new i());
            } else {
                InterfaceC8764W interfaceC8764WM29952m3 = c6741d.m29952m();
                C8770b c8770b3 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(HapticType.class), Boolean.FALSE));
                if (c8770b3 == null) {
                    try {
                        C8208m.a aVar5 = C8208m.f31136b;
                        obj = null;
                        try {
                            objM35233b3 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(HapticType.class, false, null)), j.f7167a));
                        } catch (Throwable th3) {
                            th = th3;
                            C8208m.a aVar6 = C8208m.f31136b;
                            objM35233b3 = C8208m.m35233b(AbstractC8209n.m35241a(th));
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        obj = null;
                    }
                    C8884d c8884dM38013c3 = (C8884d) (C8208m.m35237f(objM35233b3) ? obj : objM35233b3);
                    if (c8884dM38013c3 == null) {
                        c8884dM38013c3 = AbstractC8887g.m38013c(C8010F.m34609l(HapticType.class));
                    }
                    c8770b3 = new C8770b(c8884dM38013c3, interfaceC8764WM29952m3);
                }
                c6187s = new C6187s("performHapticsAsync", new C8770b[]{c8770b3}, new a());
            }
            c6741d.m29950k().put("performHapticsAsync", c6187s);
            c6187s.m26485n(EnumC6181m.MAIN);
            C6742e c6742eM29564t = c6741d.m29564t();
            AbstractC9476a.m40300d();
            return c6742eM29564t;
        } catch (Throwable th5) {
            AbstractC9476a.m40300d();
            throw th5;
        }
    }
}
