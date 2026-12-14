package p247U6;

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
import p259V6.InterfaceC2691s;
import p357d7.C6024e;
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

/* JADX INFO: renamed from: U6.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u001b\u0010\f\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, m34231d2 = {"LU6/e;", "Lh7/c;", "<init>", "()V", "Lh7/e;", "e", "()Lh7/e;", "LU6/c;", "d", "Lkotlin/Lazy;", "o", "()LU6/c;", "keepAwakeManager", "expo-keep-awake_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public final class C2516e extends AbstractC6740c {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Lazy keepAwakeManager = AbstractC8202g.m35228a(new Function0() { // from class: U6.d
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C2516e.m9768p(this.f8905a);
        }
    });

    /* JADX INFO: renamed from: U6.e$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements Function2 {
        public a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public final void m9769a(Object[] objArr, InterfaceC2691s promise) throws C6024e {
            Intrinsics.checkNotNullParameter(objArr, "<unused var>");
            Intrinsics.checkNotNullParameter(promise, "promise");
            C2516e.this.m9767o().m9762c((String) promise);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws C6024e {
            m9769a((Object[]) obj, (InterfaceC2691s) obj2);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: U6.e$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final b f8908a = new b();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(String.class);
        }
    }

    /* JADX INFO: renamed from: U6.e$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c implements Function1 {
        public c() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) throws C6024e {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            C2516e.this.m9767o().m9762c((String) objArr[0]);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: U6.e$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class d implements Function2 {
        public d() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public final void m9772a(Object[] objArr, InterfaceC2691s promise) throws C6024e {
            Intrinsics.checkNotNullParameter(objArr, "<unused var>");
            Intrinsics.checkNotNullParameter(promise, "promise");
            C2516e.this.m9767o().m9763e((String) promise);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws C6024e {
            m9772a((Object[]) obj, (InterfaceC2691s) obj2);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: U6.e$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class e implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final e f8911a = new e();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(String.class);
        }
    }

    /* JADX INFO: renamed from: U6.e$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class f implements Function1 {
        public f() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) throws C6024e {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            C2516e.this.m9767o().m9763e((String) objArr[0]);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: U6.e$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class g implements Function1 {
        public g() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Boolean.valueOf(C2516e.this.m9767o().m9764h());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public final C2514c m9767o() {
        return (C2514c) this.keepAwakeManager.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static final C2514c m9768p(C2516e c2516e) {
        return new C2514c(c2516e.mo29572a());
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
        AbstractC6175g c6182n3;
        AbstractC9476a.m40298b("[ExpoModulesCore] " + (getClass() + ".ModuleDefinition"));
        try {
            C6741d c6741d = new C6741d(this);
            c6741d.m29562r("ExpoKeepAwake");
            boolean zM34617b = Intrinsics.m34617b(String.class, InterfaceC2691s.class);
            Class cls = Float.TYPE;
            Class cls2 = Double.TYPE;
            Class cls3 = Boolean.TYPE;
            Class cls4 = Integer.TYPE;
            if (zM34617b) {
                c6174f = new C6174f("activate", new C8770b[0], new a());
            } else {
                InterfaceC8764W interfaceC8764WM29952m = c6741d.m29952m();
                C8770b c8770b = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(String.class), Boolean.FALSE));
                if (c8770b == null) {
                    try {
                        C8208m.a aVar = C8208m.f31136b;
                        objM35233b = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26773l), b.f8908a));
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
                c cVar = new c();
                if (Intrinsics.m34617b(Unit.class, cls4)) {
                    c6182n = new C6180l("activate", c8770bArr, cVar);
                } else if (Intrinsics.m34617b(Unit.class, cls3)) {
                    c6182n = new C6176h("activate", c8770bArr, cVar);
                } else if (Intrinsics.m34617b(Unit.class, cls2)) {
                    c6182n = new C6177i("activate", c8770bArr, cVar);
                } else if (Intrinsics.m34617b(Unit.class, cls)) {
                    c6182n = new C6178j("activate", c8770bArr, cVar);
                } else {
                    c6182n = Intrinsics.m34617b(Unit.class, String.class) ? new C6182n("activate", c8770bArr, cVar) : new C6187s("activate", c8770bArr, cVar);
                }
                c6174f = c6182n;
            }
            c6741d.m29950k().put("activate", c6174f);
            if (Intrinsics.m34617b(String.class, InterfaceC2691s.class)) {
                c6174f2 = new C6174f("deactivate", new C8770b[0], new d());
            } else {
                InterfaceC8764W interfaceC8764WM29952m2 = c6741d.m29952m();
                C8770b c8770b2 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(String.class), Boolean.FALSE));
                if (c8770b2 == null) {
                    try {
                        C8208m.a aVar3 = C8208m.f31136b;
                        objM35233b2 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26773l), e.f8911a));
                    } catch (Throwable th2) {
                        C8208m.a aVar4 = C8208m.f31136b;
                        objM35233b2 = C8208m.m35233b(AbstractC8209n.m35241a(th2));
                    }
                    C8884d c8884dM38013c2 = (C8884d) (C8208m.m35237f(objM35233b2) ? null : objM35233b2);
                    if (c8884dM38013c2 == null) {
                        c8884dM38013c2 = AbstractC8887g.m38013c(C8010F.m34609l(String.class));
                    }
                    c8770b2 = new C8770b(c8884dM38013c2, interfaceC8764WM29952m2);
                }
                C8770b[] c8770bArr2 = {c8770b2};
                f fVar = new f();
                if (Intrinsics.m34617b(Unit.class, cls4)) {
                    c6182n2 = new C6180l("deactivate", c8770bArr2, fVar);
                } else if (Intrinsics.m34617b(Unit.class, cls3)) {
                    c6182n2 = new C6176h("deactivate", c8770bArr2, fVar);
                } else if (Intrinsics.m34617b(Unit.class, cls2)) {
                    c6182n2 = new C6177i("deactivate", c8770bArr2, fVar);
                } else if (Intrinsics.m34617b(Unit.class, cls)) {
                    c6182n2 = new C6178j("deactivate", c8770bArr2, fVar);
                } else {
                    c6182n2 = Intrinsics.m34617b(Unit.class, String.class) ? new C6182n("deactivate", c8770bArr2, fVar) : new C6187s("deactivate", c8770bArr2, fVar);
                }
                c6174f2 = c6182n2;
            }
            c6741d.m29950k().put("deactivate", c6174f2);
            C8770b[] c8770bArr3 = new C8770b[0];
            g gVar = new g();
            if (Intrinsics.m34617b(Boolean.class, cls4)) {
                c6182n3 = new C6180l("isActivated", c8770bArr3, gVar);
            } else if (Intrinsics.m34617b(Boolean.class, cls3)) {
                c6182n3 = new C6176h("isActivated", c8770bArr3, gVar);
            } else if (Intrinsics.m34617b(Boolean.class, cls2)) {
                c6182n3 = new C6177i("isActivated", c8770bArr3, gVar);
            } else if (Intrinsics.m34617b(Boolean.class, cls)) {
                c6182n3 = new C6178j("isActivated", c8770bArr3, gVar);
            } else {
                c6182n3 = Intrinsics.m34617b(Boolean.class, String.class) ? new C6182n("isActivated", c8770bArr3, gVar) : new C6187s("isActivated", c8770bArr3, gVar);
            }
            c6741d.m29950k().put("isActivated", c6182n3);
            C6742e c6742eM29564t = c6741d.m29564t();
            AbstractC9476a.m40300d();
            return c6742eM29564t;
        } catch (Throwable th3) {
            AbstractC9476a.m40300d();
            throw th3;
        }
    }
}
