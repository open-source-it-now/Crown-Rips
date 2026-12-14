package p510p6;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC8034p;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8075o;
import p370e7.AbstractC6175g;
import p370e7.C6176h;
import p370e7.C6177i;
import p370e7.C6178j;
import p370e7.C6180l;
import p370e7.C6182n;
import p370e7.C6187s;
import p408h7.AbstractC6740c;
import p408h7.C6741d;
import p408h7.C6742e;
import p409h8.AbstractC6765w;
import p409h8.InterfaceC6758p;
import p462l8.AbstractC8209n;
import p462l8.C8208m;
import p523q7.C8770b;
import p523q7.C8772c;
import p523q7.InterfaceC8764W;
import p535r7.AbstractC8887g;
import p535r7.AbstractC8888h;
import p535r7.C8884d;
import p628z0.AbstractC9476a;

/* JADX INFO: renamed from: p6.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34231d2 = {"Lp6/k;", "Lh7/c;", "<init>", "()V", "Lh7/e;", "e", "()Lh7/e;", "process-exit_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public final class C8620k extends AbstractC6740c {

    /* JADX INFO: renamed from: p6.k$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final a f32457a = new a();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(Double.TYPE);
        }
    }

    /* JADX INFO: renamed from: p6.k$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final b f32458a = new b();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(Integer.TYPE);
        }
    }

    /* JADX INFO: renamed from: p6.k$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c implements Function1 {
        public c() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            Object obj = objArr[0];
            int iIntValue = ((Number) objArr[1]).intValue();
            double dDoubleValue = ((Number) obj).doubleValue();
            Context contextM10378z = C8620k.this.mo29572a().m10378z();
            Context applicationContext = contextM10378z != null ? contextM10378z.getApplicationContext() : null;
            if (applicationContext == null || Build.VERSION.SDK_INT < 30) {
                return AbstractC8621l.m37166b();
            }
            try {
                return C8619j.f32456a.m37161b(applicationContext, (long) dDoubleValue, iIntValue);
            } catch (Throwable th) {
                Log.w("ProcessExit", "exit records not read", th);
                return AbstractC8621l.m37166b();
            }
        }
    }

    @Override // p408h7.AbstractC6740c
    /* JADX INFO: renamed from: e */
    public C6742e mo130e() {
        Object objM35233b;
        Object objM35233b2;
        AbstractC6175g c6182n;
        AbstractC9476a.m40298b("[ExpoModulesCore] " + (getClass() + ".ModuleDefinition"));
        try {
            C6741d c6741d = new C6741d(this);
            c6741d.m29562r("ProcessExit");
            InterfaceC8764W interfaceC8764WM29952m = c6741d.m29952m();
            C8770b c8770b = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(Double.class), Boolean.FALSE));
            Class cls = Double.TYPE;
            Object obj = null;
            if (c8770b == null) {
                try {
                    C8208m.a aVar = C8208m.f31136b;
                    Intrinsics.m34625j(6, "P0");
                    InterfaceC6758p interfaceC6758pM29616a = AbstractC6765w.m29616a();
                    AbstractC8034p.m34674a("io.github.lukmccall.pika.typeDescriptorOf");
                    objM35233b = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(interfaceC6758pM29616a), a.f32457a));
                } catch (Throwable th) {
                    C8208m.a aVar2 = C8208m.f31136b;
                    objM35233b = C8208m.m35233b(AbstractC8209n.m35241a(th));
                }
                if (C8208m.m35237f(objM35233b)) {
                    objM35233b = null;
                }
                C8884d c8884dM38013c = (C8884d) objM35233b;
                if (c8884dM38013c == null) {
                    c8884dM38013c = AbstractC8887g.m38013c(C8010F.m34609l(cls));
                }
                c8770b = new C8770b(c8884dM38013c, interfaceC8764WM29952m);
            }
            C8770b c8770b2 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(Integer.class), Boolean.FALSE));
            Class cls2 = Integer.TYPE;
            if (c8770b2 == null) {
                try {
                    C8208m.a aVar3 = C8208m.f31136b;
                    Intrinsics.m34625j(6, "P1");
                    InterfaceC6758p interfaceC6758pM29616a2 = AbstractC6765w.m29616a();
                    AbstractC8034p.m34674a("io.github.lukmccall.pika.typeDescriptorOf");
                    objM35233b2 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(interfaceC6758pM29616a2), b.f32458a));
                } catch (Throwable th2) {
                    C8208m.a aVar4 = C8208m.f31136b;
                    objM35233b2 = C8208m.m35233b(AbstractC8209n.m35241a(th2));
                }
                if (!C8208m.m35237f(objM35233b2)) {
                    obj = objM35233b2;
                }
                C8884d c8884dM38013c2 = (C8884d) obj;
                if (c8884dM38013c2 == null) {
                    c8884dM38013c2 = AbstractC8887g.m38013c(C8010F.m34609l(cls2));
                }
                c8770b2 = new C8770b(c8884dM38013c2, interfaceC8764WM29952m);
            }
            C8770b[] c8770bArr = {c8770b, c8770b2};
            c cVar = new c();
            if (Intrinsics.m34617b(Map.class, cls2)) {
                c6182n = new C6180l("recentExits", c8770bArr, cVar);
            } else if (Intrinsics.m34617b(Map.class, Boolean.TYPE)) {
                c6182n = new C6176h("recentExits", c8770bArr, cVar);
            } else if (Intrinsics.m34617b(Map.class, cls)) {
                c6182n = new C6177i("recentExits", c8770bArr, cVar);
            } else if (Intrinsics.m34617b(Map.class, Float.TYPE)) {
                c6182n = new C6178j("recentExits", c8770bArr, cVar);
            } else {
                c6182n = Intrinsics.m34617b(Map.class, String.class) ? new C6182n("recentExits", c8770bArr, cVar) : new C6187s("recentExits", c8770bArr, cVar);
            }
            c6741d.m29950k().put("recentExits", c6182n);
            C6742e c6742eM29564t = c6741d.m29564t();
            AbstractC9476a.m40300d();
            return c6742eM29564t;
        } catch (Throwable th3) {
            AbstractC9476a.m40300d();
            throw th3;
        }
    }
}
