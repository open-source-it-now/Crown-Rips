package p299Ya;

import la.InterfaceC8232j;
import p387fa.C6611t;

/* JADX INFO: renamed from: Ya.m */
/* JADX INFO: loaded from: classes.dex */
final class C3083m {

    /* JADX INFO: renamed from: a */
    private final InterfaceC3093w f11022a;

    /* JADX INFO: renamed from: b */
    private final int f11023b;

    /* JADX INFO: renamed from: c */
    private final int f11024c;

    /* JADX INFO: renamed from: d */
    private final int f11025d;

    /* JADX INFO: renamed from: e */
    private final int f11026e;

    /* JADX INFO: renamed from: f */
    private final int f11027f;

    /* JADX INFO: renamed from: g */
    private final C6611t f11028g;

    protected C3083m(C6611t c6611t) {
        if (c6611t == null) {
            throw new NullPointerException("treeDigest == null");
        }
        this.f11028g = c6611t;
        InterfaceC8232j interfaceC8232jM11934a = AbstractC3076f.m11934a(c6611t);
        int iM11896h = AbstractC3070A.m11896h(interfaceC8232jM11934a);
        this.f11023b = iM11896h;
        this.f11024c = 16;
        int iCeil = (int) Math.ceil(((double) (iM11896h * 8)) / ((double) AbstractC3070A.m11903o(16)));
        this.f11026e = iCeil;
        int iFloor = ((int) Math.floor(AbstractC3070A.m11903o((16 - 1) * iCeil) / AbstractC3070A.m11903o(16))) + 1;
        this.f11027f = iFloor;
        int i10 = iCeil + iFloor;
        this.f11025d = i10;
        C3082l c3082lM11982c = C3082l.m11982c(interfaceC8232jM11934a.mo4275d(), iM11896h, 16, i10);
        this.f11022a = c3082lM11982c;
        if (c3082lM11982c != null) {
            return;
        }
        throw new IllegalArgumentException("cannot find OID for digest algorithm: " + interfaceC8232jM11934a.mo4275d());
    }

    /* JADX INFO: renamed from: a */
    protected int m11983a() {
        return this.f11025d;
    }

    /* JADX INFO: renamed from: b */
    public C6611t m11984b() {
        return this.f11028g;
    }

    /* JADX INFO: renamed from: c */
    protected int m11985c() {
        return this.f11023b;
    }

    /* JADX INFO: renamed from: d */
    protected int m11986d() {
        return this.f11024c;
    }
}
