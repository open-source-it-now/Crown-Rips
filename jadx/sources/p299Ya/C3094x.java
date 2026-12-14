package p299Ya;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import la.InterfaceC8232j;
import p387fa.C6611t;
import p411ha.InterfaceC6776a;
import p575ub.AbstractC9174e;

/* JADX INFO: renamed from: Ya.x */
/* JADX INFO: loaded from: classes.dex */
public final class C3094x {

    /* JADX INFO: renamed from: i */
    private static final Map f11072i;

    /* JADX INFO: renamed from: a */
    private final InterfaceC3093w f11073a;

    /* JADX INFO: renamed from: b */
    private final int f11074b;

    /* JADX INFO: renamed from: c */
    private final int f11075c;

    /* JADX INFO: renamed from: d */
    private final C6611t f11076d;

    /* JADX INFO: renamed from: e */
    private final int f11077e;

    /* JADX INFO: renamed from: f */
    private final String f11078f;

    /* JADX INFO: renamed from: g */
    private final int f11079g;

    /* JADX INFO: renamed from: h */
    private final C3083m f11080h;

    static {
        HashMap map = new HashMap();
        Integer numM39391b = AbstractC9174e.m39391b(1);
        C6611t c6611t = InterfaceC6776a.f26911c;
        map.put(numM39391b, new C3094x(10, c6611t));
        map.put(AbstractC9174e.m39391b(2), new C3094x(16, c6611t));
        map.put(AbstractC9174e.m39391b(3), new C3094x(20, c6611t));
        Integer numM39391b2 = AbstractC9174e.m39391b(4);
        C6611t c6611t2 = InterfaceC6776a.f26915e;
        map.put(numM39391b2, new C3094x(10, c6611t2));
        map.put(AbstractC9174e.m39391b(5), new C3094x(16, c6611t2));
        map.put(AbstractC9174e.m39391b(6), new C3094x(20, c6611t2));
        Integer numM39391b3 = AbstractC9174e.m39391b(7);
        C6611t c6611t3 = InterfaceC6776a.f26931m;
        map.put(numM39391b3, new C3094x(10, c6611t3));
        map.put(AbstractC9174e.m39391b(8), new C3094x(16, c6611t3));
        map.put(AbstractC9174e.m39391b(9), new C3094x(20, c6611t3));
        Integer numM39391b4 = AbstractC9174e.m39391b(10);
        C6611t c6611t4 = InterfaceC6776a.f26933n;
        map.put(numM39391b4, new C3094x(10, c6611t4));
        map.put(AbstractC9174e.m39391b(11), new C3094x(16, c6611t4));
        map.put(AbstractC9174e.m39391b(12), new C3094x(20, c6611t4));
        f11072i = Collections.unmodifiableMap(map);
    }

    public C3094x(int i10, C6611t c6611t) {
        if (i10 < 2) {
            throw new IllegalArgumentException("height must be >= 2");
        }
        if (c6611t == null) {
            throw new NullPointerException("digest == null");
        }
        this.f11074b = i10;
        this.f11075c = m12046a();
        String strM11935b = AbstractC3076f.m11935b(c6611t);
        this.f11078f = strM11935b;
        this.f11076d = c6611t;
        C3083m c3083m = new C3083m(c6611t);
        this.f11080h = c3083m;
        int iM11985c = c3083m.m11985c();
        this.f11079g = iM11985c;
        int iM11986d = c3083m.m11986d();
        this.f11077e = iM11986d;
        this.f11073a = C3075e.m11933c(strM11935b, iM11985c, iM11986d, c3083m.m11983a(), i10);
    }

    /* JADX INFO: renamed from: a */
    private int m12046a() {
        int i10 = 2;
        while (true) {
            int i11 = this.f11074b;
            if (i10 > i11) {
                throw new IllegalStateException("should never happen...");
            }
            if ((i11 - i10) % 2 == 0) {
                return i10;
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: k */
    public static C3094x m12047k(int i10) {
        return (C3094x) f11072i.get(AbstractC9174e.m39391b(i10));
    }

    /* JADX INFO: renamed from: b */
    public int m12048b() {
        return this.f11074b;
    }

    /* JADX INFO: renamed from: c */
    int m12049c() {
        return this.f11075c;
    }

    /* JADX INFO: renamed from: d */
    int m12050d() {
        return this.f11080h.m11983a();
    }

    /* JADX INFO: renamed from: e */
    InterfaceC3093w m12051e() {
        return this.f11073a;
    }

    /* JADX INFO: renamed from: f */
    String m12052f() {
        return this.f11078f;
    }

    /* JADX INFO: renamed from: g */
    public C6611t m12053g() {
        return this.f11076d;
    }

    /* JADX INFO: renamed from: h */
    public int m12054h() {
        return this.f11079g;
    }

    /* JADX INFO: renamed from: i */
    C3081k m12055i() {
        return new C3081k(this.f11080h);
    }

    /* JADX INFO: renamed from: j */
    int m12056j() {
        return this.f11077e;
    }

    public C3094x(int i10, InterfaceC8232j interfaceC8232j) {
        this(i10, AbstractC3076f.m11936c(interfaceC8232j.mo4275d()));
    }
}
