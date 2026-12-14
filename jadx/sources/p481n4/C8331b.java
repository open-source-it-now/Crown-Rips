package p481n4;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import p147M2.C1510t;
import p147M2.C1515y;
import p244U3.EnumC2497a;

/* JADX INFO: renamed from: n4.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8331b {

    /* JADX INFO: renamed from: a */
    public static final C8331b f31573a = new C8331b();

    /* JADX INFO: renamed from: n4.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final C8330a f31574a;

        /* JADX INFO: renamed from: b */
        public final C8330a f31575b;

        public a(C8330a c8330a, C8330a c8330a2) {
            this.f31574a = c8330a;
            this.f31575b = c8330a2;
        }
    }

    private C8331b() {
    }

    /* JADX INFO: renamed from: a */
    public static final a m35875a(int i10, int i11, List sources) {
        Intrinsics.checkNotNullParameter(sources, "sources");
        return m35876b(i10, i11, sources, 1.0d);
    }

    /* JADX INFO: renamed from: b */
    public static final a m35876b(int i10, int i11, List sources, double d10) {
        Intrinsics.checkNotNullParameter(sources, "sources");
        if (sources.isEmpty()) {
            return new a(null, null);
        }
        if (sources.size() == 1) {
            return new a((C8330a) sources.get(0), null);
        }
        if (i10 <= 0 || i11 <= 0) {
            return new a(null, null);
        }
        C1510t c1510tM5749j = C1515y.m5738l().m5749j();
        Intrinsics.checkNotNullExpressionValue(c1510tM5749j, "getImagePipeline(...)");
        double d11 = ((double) (i10 * i11)) * d10;
        Iterator it = sources.iterator();
        double d12 = Double.MAX_VALUE;
        double d13 = Double.MAX_VALUE;
        C8330a c8330a = null;
        C8330a c8330a2 = null;
        while (it.hasNext()) {
            C8330a c8330a3 = (C8330a) it.next();
            double dAbs = Math.abs(1.0d - (c8330a3.m35870d() / d11));
            if (dAbs < d12) {
                c8330a2 = c8330a3;
                d12 = dAbs;
            }
            if (dAbs < d13 && c8330a3.m35869c() != EnumC2497a.RELOAD && (c1510tM5749j.m5590r(c8330a3.m35872f()) || c1510tM5749j.m5592t(c8330a3.m35872f()))) {
                c8330a = c8330a3;
                d13 = dAbs;
            }
        }
        return new a(c8330a2, (c8330a == null || c8330a2 == null || !Intrinsics.m34617b(c8330a.m35871e(), c8330a2.m35871e())) ? c8330a : null);
    }
}
