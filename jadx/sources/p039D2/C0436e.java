package p039D2;

import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p098I1.AbstractC0914a;
import p098I1.AbstractC0929p;
import p462l8.AbstractC8202g;
import p462l8.EnumC8205j;

/* JADX INFO: renamed from: D2.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C0436e {

    /* JADX INFO: renamed from: e */
    public static final a f1514e = new a(null);

    /* JADX INFO: renamed from: f */
    private static final Lazy f1515f = AbstractC8202g.m35229b(EnumC8205j.SYNCHRONIZED, new Function0() { // from class: D2.d
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C0436e.m1687f();
        }
    });

    /* JADX INFO: renamed from: a */
    private int f1516a;

    /* JADX INFO: renamed from: b */
    private List f1517b;

    /* JADX INFO: renamed from: c */
    private final C0432a f1518c = new C0432a();

    /* JADX INFO: renamed from: d */
    private boolean f1519d;

    /* JADX INFO: renamed from: D2.e$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: e */
        public final int m1692e(int i10, InputStream inputStream, byte[] bArr) throws IOException {
            if (bArr.length < i10) {
                throw new IllegalStateException("Check failed.");
            }
            if (!inputStream.markSupported()) {
                return AbstractC0914a.m3479b(inputStream, bArr, 0, i10);
            }
            try {
                inputStream.mark(i10);
                return AbstractC0914a.m3479b(inputStream, bArr, 0, i10);
            } finally {
                inputStream.reset();
            }
        }

        /* JADX INFO: renamed from: b */
        public final C0434c m1693b(InputStream is) {
            Intrinsics.checkNotNullParameter(is, "is");
            return m1695d().m1689c(is);
        }

        /* JADX INFO: renamed from: c */
        public final C0434c m1694c(InputStream is) {
            Intrinsics.checkNotNullParameter(is, "is");
            try {
                return m1693b(is);
            } catch (IOException e10) {
                throw AbstractC0929p.m3514a(e10);
            }
        }

        /* JADX INFO: renamed from: d */
        public final C0436e m1695d() {
            return (C0436e) C0436e.f1515f.getValue();
        }

        private a() {
        }
    }

    private C0436e() {
        m1688h();
    }

    /* JADX INFO: renamed from: d */
    public static final C0434c m1685d(InputStream inputStream) {
        return f1514e.m1694c(inputStream);
    }

    /* JADX INFO: renamed from: e */
    public static final C0436e m1686e() {
        return f1514e.m1695d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final C0436e m1687f() {
        return new C0436e();
    }

    /* JADX INFO: renamed from: h */
    private final void m1688h() {
        this.f1516a = this.f1518c.mo1657a();
        List list = this.f1517b;
        if (list != null) {
            Intrinsics.m34619d(list);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                this.f1516a = Math.max(this.f1516a, ((C0434c.b) it.next()).mo1657a());
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final C0434c m1689c(InputStream is) throws IOException {
        Intrinsics.checkNotNullParameter(is, "is");
        int i10 = this.f1516a;
        byte[] bArr = new byte[i10];
        int iM1692e = f1514e.m1692e(i10, is, bArr);
        C0434c c0434cMo1658b = this.f1518c.mo1658b(bArr, iM1692e);
        if (Intrinsics.m34617b(c0434cMo1658b, C0433b.f1507n) && !this.f1519d) {
            c0434cMo1658b = C0434c.f1511d;
        }
        if (c0434cMo1658b != C0434c.f1511d) {
            return c0434cMo1658b;
        }
        List list = this.f1517b;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C0434c c0434cMo1658b2 = ((C0434c.b) it.next()).mo1658b(bArr, iM1692e);
                if (c0434cMo1658b2 != C0434c.f1511d) {
                    return c0434cMo1658b2;
                }
            }
        }
        return C0434c.f1511d;
    }

    /* JADX INFO: renamed from: g */
    public final C0436e m1690g(boolean z10) {
        this.f1519d = z10;
        return this;
    }
}
