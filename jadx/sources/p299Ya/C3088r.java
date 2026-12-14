package p299Ya;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import la.InterfaceC8232j;
import p387fa.C6611t;
import p411ha.InterfaceC6776a;
import p575ub.AbstractC9174e;

/* JADX INFO: renamed from: Ya.r */
/* JADX INFO: loaded from: classes.dex */
public final class C3088r {

    /* JADX INFO: renamed from: e */
    private static final Map f11040e;

    /* JADX INFO: renamed from: a */
    private final InterfaceC3093w f11041a;

    /* JADX INFO: renamed from: b */
    private final C3094x f11042b;

    /* JADX INFO: renamed from: c */
    private final int f11043c;

    /* JADX INFO: renamed from: d */
    private final int f11044d;

    static {
        HashMap map = new HashMap();
        Integer numM39391b = AbstractC9174e.m39391b(1);
        C6611t c6611t = InterfaceC6776a.f26911c;
        map.put(numM39391b, new C3088r(20, 2, c6611t));
        map.put(AbstractC9174e.m39391b(2), new C3088r(20, 4, c6611t));
        map.put(AbstractC9174e.m39391b(3), new C3088r(40, 2, c6611t));
        map.put(AbstractC9174e.m39391b(4), new C3088r(40, 4, c6611t));
        map.put(AbstractC9174e.m39391b(5), new C3088r(40, 8, c6611t));
        map.put(AbstractC9174e.m39391b(6), new C3088r(60, 3, c6611t));
        map.put(AbstractC9174e.m39391b(7), new C3088r(60, 6, c6611t));
        map.put(AbstractC9174e.m39391b(8), new C3088r(60, 12, c6611t));
        Integer numM39391b2 = AbstractC9174e.m39391b(9);
        C6611t c6611t2 = InterfaceC6776a.f26915e;
        map.put(numM39391b2, new C3088r(20, 2, c6611t2));
        map.put(AbstractC9174e.m39391b(10), new C3088r(20, 4, c6611t2));
        map.put(AbstractC9174e.m39391b(11), new C3088r(40, 2, c6611t2));
        map.put(AbstractC9174e.m39391b(12), new C3088r(40, 4, c6611t2));
        map.put(AbstractC9174e.m39391b(13), new C3088r(40, 8, c6611t2));
        map.put(AbstractC9174e.m39391b(14), new C3088r(60, 3, c6611t2));
        map.put(AbstractC9174e.m39391b(15), new C3088r(60, 6, c6611t2));
        map.put(AbstractC9174e.m39391b(16), new C3088r(60, 12, c6611t2));
        Integer numM39391b3 = AbstractC9174e.m39391b(17);
        C6611t c6611t3 = InterfaceC6776a.f26931m;
        map.put(numM39391b3, new C3088r(20, 2, c6611t3));
        map.put(AbstractC9174e.m39391b(18), new C3088r(20, 4, c6611t3));
        map.put(AbstractC9174e.m39391b(19), new C3088r(40, 2, c6611t3));
        map.put(AbstractC9174e.m39391b(20), new C3088r(40, 4, c6611t3));
        map.put(AbstractC9174e.m39391b(21), new C3088r(40, 8, c6611t3));
        map.put(AbstractC9174e.m39391b(22), new C3088r(60, 3, c6611t3));
        map.put(AbstractC9174e.m39391b(23), new C3088r(60, 6, c6611t3));
        map.put(AbstractC9174e.m39391b(24), new C3088r(60, 12, c6611t3));
        Integer numM39391b4 = AbstractC9174e.m39391b(25);
        C6611t c6611t4 = InterfaceC6776a.f26933n;
        map.put(numM39391b4, new C3088r(20, 2, c6611t4));
        map.put(AbstractC9174e.m39391b(26), new C3088r(20, 4, c6611t4));
        map.put(AbstractC9174e.m39391b(27), new C3088r(40, 2, c6611t4));
        map.put(AbstractC9174e.m39391b(28), new C3088r(40, 4, c6611t4));
        map.put(AbstractC9174e.m39391b(29), new C3088r(40, 8, c6611t4));
        map.put(AbstractC9174e.m39391b(30), new C3088r(60, 3, c6611t4));
        map.put(AbstractC9174e.m39391b(31), new C3088r(60, 6, c6611t4));
        map.put(AbstractC9174e.m39391b(32), new C3088r(60, 12, c6611t4));
        f11040e = Collections.unmodifiableMap(map);
    }

    public C3088r(int i10, int i11, C6611t c6611t) {
        this.f11043c = i10;
        this.f11044d = i11;
        this.f11042b = new C3094x(m12001j(i10, i11), c6611t);
        this.f11041a = C3074d.m11930c(m12006e(), m12007f(), m12008g(), m12004c(), m12002a(), i11);
    }

    /* JADX INFO: renamed from: i */
    public static C3088r m12000i(int i10) {
        return (C3088r) f11040e.get(AbstractC9174e.m39391b(i10));
    }

    /* JADX INFO: renamed from: j */
    private static int m12001j(int i10, int i11) {
        if (i10 < 2) {
            throw new IllegalArgumentException("totalHeight must be > 1");
        }
        if (i10 % i11 != 0) {
            throw new IllegalArgumentException("layers must divide totalHeight without remainder");
        }
        int i12 = i10 / i11;
        if (i12 != 1) {
            return i12;
        }
        throw new IllegalArgumentException("height / layers must be greater than 1");
    }

    /* JADX INFO: renamed from: a */
    public int m12002a() {
        return this.f11043c;
    }

    /* JADX INFO: renamed from: b */
    public int m12003b() {
        return this.f11044d;
    }

    /* JADX INFO: renamed from: c */
    protected int m12004c() {
        return this.f11042b.m12050d();
    }

    /* JADX INFO: renamed from: d */
    protected InterfaceC3093w m12005d() {
        return this.f11041a;
    }

    /* JADX INFO: renamed from: e */
    protected String m12006e() {
        return this.f11042b.m12052f();
    }

    /* JADX INFO: renamed from: f */
    public int m12007f() {
        return this.f11042b.m12054h();
    }

    /* JADX INFO: renamed from: g */
    int m12008g() {
        return this.f11042b.m12056j();
    }

    /* JADX INFO: renamed from: h */
    protected C3094x m12009h() {
        return this.f11042b;
    }

    public C3088r(int i10, int i11, InterfaceC8232j interfaceC8232j) {
        this(i10, i11, AbstractC3076f.m11936c(interfaceC8232j.mo4275d()));
    }
}
