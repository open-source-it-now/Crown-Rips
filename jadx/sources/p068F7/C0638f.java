package p068F7;

import expo.modules.splashscreen.SplashScreenOptions;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8075o;
import p190P9.AbstractC2007k;
import p190P9.InterfaceC1931B0;
import p190P9.InterfaceC1956O;
import p345c7.C4078a;
import p345c7.EnumC4082e;
import p370e7.AbstractC6175g;
import p370e7.C6176h;
import p370e7.C6177i;
import p370e7.C6178j;
import p370e7.C6180l;
import p370e7.C6182n;
import p370e7.C6186r;
import p370e7.C6187s;
import p408h7.AbstractC6740c;
import p408h7.C6741d;
import p408h7.C6742e;
import p409h8.C6763u;
import p462l8.AbstractC8209n;
import p462l8.C8208m;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;
import p523q7.AbstractC8761T;
import p523q7.C8760S;
import p523q7.C8762U;
import p523q7.C8770b;
import p523q7.C8772c;
import p523q7.InterfaceC8749G;
import p523q7.InterfaceC8764W;
import p535r7.AbstractC8887g;
import p535r7.AbstractC8888h;
import p535r7.C8884d;
import p628z0.AbstractC9476a;

/* JADX INFO: renamed from: F7.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u0016\u0010\n\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, m34231d2 = {"LF7/f;", "Lh7/c;", "<init>", "()V", "Lh7/e;", "e", "()Lh7/e;", "", "d", "Z", "userControlledAutoHideEnabled", "expo-splash-screen_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public final class C0638f extends AbstractC6740c {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private boolean userControlledAutoHideEnabled;

    /* JADX INFO: renamed from: F7.f$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class a extends AbstractC8004m implements Function2 {

        /* JADX INFO: renamed from: a */
        int f2162a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ SplashScreenOptions f2163b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(SplashScreenOptions splashScreenOptions, InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
            this.f2163b = splashScreenOptions;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            return new a(this.f2163b, interfaceC8486c);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
            return ((a) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            AbstractC8638b.m37196e();
            if (this.f2162a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC8209n.m35242b(obj);
            C0636d.f2153a.m2587m(this.f2163b);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: F7.f$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b implements Function1 {
        public b() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] it) {
            Intrinsics.checkNotNullParameter(it, "it");
            C0638f.this.userControlledAutoHideEnabled = true;
            C0636d.f2153a.m2586l(true);
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: renamed from: F7.f$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] it) {
            Intrinsics.checkNotNullParameter(it, "it");
            C0636d.f2153a.m2586l(true);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: F7.f$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class d implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] it) {
            Intrinsics.checkNotNullParameter(it, "it");
            C0636d.f2153a.m2584j();
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: F7.f$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class e implements Function1 {
        public e() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] it) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (!C0638f.this.userControlledAutoHideEnabled) {
                C0636d.f2153a.m2584j();
            }
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: F7.f$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class f implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final f f2166a = new f();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(SplashScreenOptions.class);
        }
    }

    /* JADX INFO: renamed from: F7.f$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class g implements Function1 {
        public g() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            return AbstractC2007k.m7755d(C0638f.this.mo29572a().m10374v(), null, null, new a((SplashScreenOptions) objArr[0], null), 3, null);
        }
    }

    /* JADX INFO: renamed from: F7.f$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class h implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] it) {
            Intrinsics.checkNotNullParameter(it, "it");
            C0636d.f2153a.m2584j();
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: F7.f$i */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class i implements Function0 {
        /* JADX INFO: renamed from: a */
        public final void m2599a() {
            C0636d.f2153a.m2588n();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m2599a();
            return Unit.f30640a;
        }
    }

    @Override // p408h7.AbstractC6740c
    /* JADX INFO: renamed from: e */
    public C6742e mo130e() {
        AbstractC6175g c6182n;
        AbstractC6175g c6182n2;
        Object objM35233b;
        AbstractC9476a.m40298b("[ExpoModulesCore] " + (getClass() + ".ModuleDefinition"));
        try {
            C6741d c6741d = new C6741d(this);
            c6741d.m29562r("ExpoSplashScreen");
            C8770b[] c8770bArr = new C8770b[0];
            b bVar = new b();
            Class cls = Integer.TYPE;
            boolean zM34617b = Intrinsics.m34617b(Boolean.class, cls);
            Class cls2 = Float.TYPE;
            Class cls3 = Double.TYPE;
            Class cls4 = Boolean.TYPE;
            if (zM34617b) {
                c6182n = new C6180l("preventAutoHideAsync", c8770bArr, bVar);
            } else if (Intrinsics.m34617b(Boolean.class, cls4)) {
                c6182n = new C6176h("preventAutoHideAsync", c8770bArr, bVar);
            } else if (Intrinsics.m34617b(Boolean.class, cls3)) {
                c6182n = new C6177i("preventAutoHideAsync", c8770bArr, bVar);
            } else if (Intrinsics.m34617b(Boolean.class, cls2)) {
                c6182n = new C6178j("preventAutoHideAsync", c8770bArr, bVar);
            } else {
                c6182n = Intrinsics.m34617b(Boolean.class, String.class) ? new C6182n("preventAutoHideAsync", c8770bArr, bVar) : new C6187s("preventAutoHideAsync", c8770bArr, bVar);
            }
            c6741d.m29950k().put("preventAutoHideAsync", c6182n);
            C8770b[] c8770bArr2 = new C8770b[0];
            c cVar = new c();
            if (Intrinsics.m34617b(Unit.class, cls)) {
                c6182n2 = new C6180l("internalPreventAutoHideAsync", c8770bArr2, cVar);
            } else if (Intrinsics.m34617b(Unit.class, cls4)) {
                c6182n2 = new C6176h("internalPreventAutoHideAsync", c8770bArr2, cVar);
            } else if (Intrinsics.m34617b(Unit.class, cls3)) {
                c6182n2 = new C6177i("internalPreventAutoHideAsync", c8770bArr2, cVar);
            } else if (Intrinsics.m34617b(Unit.class, cls2)) {
                c6182n2 = new C6178j("internalPreventAutoHideAsync", c8770bArr2, cVar);
            } else {
                c6182n2 = Intrinsics.m34617b(Unit.class, String.class) ? new C6182n("internalPreventAutoHideAsync", c8770bArr2, cVar) : new C6187s("internalPreventAutoHideAsync", c8770bArr2, cVar);
            }
            c6741d.m29950k().put("internalPreventAutoHideAsync", c6182n2);
            InterfaceC8764W interfaceC8764WM29952m = c6741d.m29952m();
            C8770b c8770b = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(SplashScreenOptions.class), Boolean.FALSE));
            if (c8770b == null) {
                try {
                    C8208m.a aVar = C8208m.f31136b;
                    objM35233b = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(SplashScreenOptions.class, false, SplashScreenOptions.C6326a.f24016b)), f.f2166a));
                } catch (Throwable th) {
                    C8208m.a aVar2 = C8208m.f31136b;
                    objM35233b = C8208m.m35233b(AbstractC8209n.m35241a(th));
                }
                if (C8208m.m35237f(objM35233b)) {
                    objM35233b = null;
                }
                C8884d c8884dM38013c = (C8884d) objM35233b;
                if (c8884dM38013c == null) {
                    c8884dM38013c = AbstractC8887g.m38013c(C8010F.m34609l(SplashScreenOptions.class));
                }
                c8770b = new C8770b(c8884dM38013c, interfaceC8764WM29952m);
            }
            C8770b[] c8770bArr3 = {c8770b};
            C8762U c8762u = C8762U.f32813a;
            C8760S c8760s = (C8760S) c8762u.m37531a().get(InterfaceC1931B0.class);
            if (c8760s == null) {
                InterfaceC8749G interfaceC8749GM37529a = AbstractC8761T.m37529a(InterfaceC1931B0.class);
                if (interfaceC8749GM37529a == null) {
                    interfaceC8749GM37529a = AbstractC8761T.m37530b(InterfaceC1931B0.class, null);
                }
                C8760S c8760s2 = new C8760S(interfaceC8749GM37529a);
                c8762u.m37531a().put(InterfaceC1931B0.class, c8760s2);
                c8760s = c8760s2;
            }
            c6741d.m29955p().put("setOptions", new C6186r("setOptions", c8770bArr3, c8760s, new g()));
            C8770b[] c8770bArr4 = new C8770b[0];
            C8760S c8760s3 = (C8760S) c8762u.m37531a().get(Object.class);
            if (c8760s3 == null) {
                InterfaceC8749G interfaceC8749GM37529a2 = AbstractC8761T.m37529a(Object.class);
                if (interfaceC8749GM37529a2 == null) {
                    interfaceC8749GM37529a2 = AbstractC8761T.m37530b(Object.class, null);
                }
                C8760S c8760s4 = new C8760S(interfaceC8749GM37529a2);
                c8762u.m37531a().put(Object.class, c8760s4);
                c8760s3 = c8760s4;
            }
            c6741d.m29955p().put("hide", new C6186r("hide", c8770bArr4, c8760s3, new h()));
            c6741d.m29950k().put("hideAsync", new C6187s("hideAsync", new C8770b[0], new d()));
            c6741d.m29950k().put("internalMaybeHideAsync", new C6187s("internalMaybeHideAsync", new C8770b[0], new e()));
            Map mapM29566v = c6741d.m29566v();
            EnumC4082e enumC4082e = EnumC4082e.MODULE_DESTROY;
            mapM29566v.put(enumC4082e, new C4078a(enumC4082e, new i()));
            C6742e c6742eM29564t = c6741d.m29564t();
            AbstractC9476a.m40300d();
            return c6742eM29564t;
        } catch (Throwable th2) {
            AbstractC9476a.m40300d();
            throw th2;
        }
    }
}
