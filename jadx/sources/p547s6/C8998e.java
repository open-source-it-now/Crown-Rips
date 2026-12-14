package p547s6;

import android.content.Context;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.AbstractC7944L;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC8034p;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8075o;
import p259V6.InterfaceC2691s;
import p370e7.AbstractC6175g;
import p370e7.C6174f;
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
import p409h8.AbstractC6765w;
import p409h8.InterfaceC6758p;
import p462l8.AbstractC8209n;
import p462l8.AbstractC8213r;
import p462l8.C8208m;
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

/* JADX INFO: renamed from: s6.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34231d2 = {"Ls6/e;", "Lh7/c;", "<init>", "()V", "Lh7/e;", "e", "()Lh7/e;", "webview-start-up_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public final class C8998e extends AbstractC6740c {

    /* JADX INFO: renamed from: s6.e$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class a implements Function1 {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC2691s f33774a;

        a(InterfaceC2691s interfaceC2691s) {
            this.f33774a = interfaceC2691s;
        }

        /* JADX INFO: renamed from: a */
        public final void m38574a(C8997d.a outcome) {
            Intrinsics.checkNotNullParameter(outcome, "outcome");
            this.f33774a.mo10392h(AbstractC7944L.m34336l(AbstractC8213r.m35247a("status", outcome.m38569d()), AbstractC8213r.m35247a("elapsedMs", outcome.m38566a()), AbstractC8213r.m35247a("uiThreadMs", outcome.m38571f()), AbstractC8213r.m35247a("maxUiThreadTaskMs", outcome.m38568c()), AbstractC8213r.m35247a("uiThreadBlockingLocations", outcome.m38570e()), AbstractC8213r.m35247a("failure", outcome.m38567b())));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m38574a((C8997d.a) obj);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: s6.e$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b implements Function2 {
        /* JADX INFO: renamed from: a */
        public final void m38575a(Object[] objArr, InterfaceC2691s promise) {
            Intrinsics.checkNotNullParameter(objArr, "<unused var>");
            Intrinsics.checkNotNullParameter(promise, "promise");
            C8997d.f33761a.m38565n(new a(promise));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            m38575a((Object[]) obj, (InterfaceC2691s) obj2);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: s6.e$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final c f33775a = new c();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(InterfaceC2691s.class);
        }
    }

    /* JADX INFO: renamed from: s6.e$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class d implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            C8997d.f33761a.m38565n(new a((InterfaceC2691s) objArr[0]));
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: s6.e$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class e implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Boolean.valueOf(C8997d.f33761a.m38564f());
        }
    }

    /* JADX INFO: renamed from: s6.e$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class f implements Function1 {
        public f() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] it) {
            Intrinsics.checkNotNullParameter(it, "it");
            C8994a c8994a = C8994a.f33757a;
            Context contextM10378z = C8998e.this.mo29572a().m10378z();
            return c8994a.m38551c(contextM10378z != null ? contextM10378z.getApplicationContext() : null);
        }
    }

    @Override // p408h7.AbstractC6740c
    /* JADX INFO: renamed from: e */
    public C6742e mo130e() {
        Object objM35233b;
        AbstractC6175g c6182n;
        AbstractC6175g c6174f;
        AbstractC9476a.m40298b("[ExpoModulesCore] " + (getClass() + ".ModuleDefinition"));
        try {
            C6741d c6741d = new C6741d(this);
            c6741d.m29562r("WebViewStartUp");
            if (Intrinsics.m34617b(InterfaceC2691s.class, InterfaceC2691s.class)) {
                c6174f = new C6174f("awaitOutcome", new C8770b[0], new b());
            } else {
                InterfaceC8764W interfaceC8764WM29952m = c6741d.m29952m();
                C8770b c8770b = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(InterfaceC2691s.class), Boolean.FALSE));
                if (c8770b == null) {
                    try {
                        C8208m.a aVar = C8208m.f31136b;
                        Intrinsics.m34625j(6, "P0");
                        InterfaceC6758p interfaceC6758pM29616a = AbstractC6765w.m29616a();
                        AbstractC8034p.m34674a("io.github.lukmccall.pika.typeDescriptorOf");
                        objM35233b = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(interfaceC6758pM29616a), c.f33775a));
                    } catch (Throwable th) {
                        C8208m.a aVar2 = C8208m.f31136b;
                        objM35233b = C8208m.m35233b(AbstractC8209n.m35241a(th));
                    }
                    if (C8208m.m35237f(objM35233b)) {
                        objM35233b = null;
                    }
                    C8884d c8884dM38013c = (C8884d) objM35233b;
                    if (c8884dM38013c == null) {
                        c8884dM38013c = AbstractC8887g.m38013c(C8010F.m34609l(InterfaceC2691s.class));
                    }
                    c8770b = new C8770b(c8884dM38013c, interfaceC8764WM29952m);
                }
                C8770b[] c8770bArr = {c8770b};
                d dVar = new d();
                if (Intrinsics.m34617b(Unit.class, Integer.TYPE)) {
                    c6182n = new C6180l("awaitOutcome", c8770bArr, dVar);
                } else if (Intrinsics.m34617b(Unit.class, Boolean.TYPE)) {
                    c6182n = new C6176h("awaitOutcome", c8770bArr, dVar);
                } else if (Intrinsics.m34617b(Unit.class, Double.TYPE)) {
                    c6182n = new C6177i("awaitOutcome", c8770bArr, dVar);
                } else if (Intrinsics.m34617b(Unit.class, Float.TYPE)) {
                    c6182n = new C6178j("awaitOutcome", c8770bArr, dVar);
                } else {
                    c6182n = Intrinsics.m34617b(Unit.class, String.class) ? new C6182n("awaitOutcome", c8770bArr, dVar) : new C6187s("awaitOutcome", c8770bArr, dVar);
                }
                c6174f = c6182n;
            }
            c6741d.m29950k().put("awaitOutcome", c6174f);
            C8770b[] c8770bArr2 = new C8770b[0];
            C8762U c8762u = C8762U.f32813a;
            C8760S c8760s = (C8760S) c8762u.m37531a().get(Object.class);
            if (c8760s == null) {
                InterfaceC8749G interfaceC8749GM37529a = AbstractC8761T.m37529a(Object.class);
                if (interfaceC8749GM37529a == null) {
                    interfaceC8749GM37529a = AbstractC8761T.m37530b(Object.class, null);
                }
                C8760S c8760s2 = new C8760S(interfaceC8749GM37529a);
                c8762u.m37531a().put(Object.class, c8760s2);
                c8760s = c8760s2;
            }
            c6741d.m29955p().put("claimReport", new C6186r("claimReport", c8770bArr2, c8760s, new e()));
            C8770b[] c8770bArr3 = new C8770b[0];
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
            c6741d.m29955p().put("readProvider", new C6186r("readProvider", c8770bArr3, c8760s3, new f()));
            C6742e c6742eM29564t = c6741d.m29564t();
            AbstractC9476a.m40300d();
            return c6742eM29564t;
        } catch (Throwable th2) {
            AbstractC9476a.m40300d();
            throw th2;
        }
    }
}
