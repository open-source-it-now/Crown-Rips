package p039D2;

import kotlin.collections.AbstractC7967j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p206R1.AbstractC2130c;

/* JADX INFO: renamed from: D2.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C0432a implements C0434c.b {

    /* JADX INFO: renamed from: c */
    private static final byte[] f1475c;

    /* JADX INFO: renamed from: d */
    private static final int f1476d;

    /* JADX INFO: renamed from: e */
    private static final byte[] f1477e;

    /* JADX INFO: renamed from: f */
    private static final int f1478f;

    /* JADX INFO: renamed from: i */
    private static final byte[] f1481i;

    /* JADX INFO: renamed from: j */
    private static final int f1482j;

    /* JADX INFO: renamed from: k */
    private static final byte[] f1483k;

    /* JADX INFO: renamed from: l */
    private static final int f1484l;

    /* JADX INFO: renamed from: m */
    private static final byte[] f1485m;

    /* JADX INFO: renamed from: n */
    private static final byte[][] f1486n;

    /* JADX INFO: renamed from: o */
    private static final byte[] f1487o;

    /* JADX INFO: renamed from: p */
    private static final byte[] f1488p;

    /* JADX INFO: renamed from: q */
    private static final int f1489q;

    /* JADX INFO: renamed from: r */
    private static final byte[] f1490r;

    /* JADX INFO: renamed from: s */
    private static final byte[] f1491s;

    /* JADX INFO: renamed from: t */
    private static final byte[] f1492t;

    /* JADX INFO: renamed from: a */
    private final int f1493a;

    /* JADX INFO: renamed from: b */
    public static final a f1474b = new a(null);

    /* JADX INFO: renamed from: g */
    private static final byte[] f1479g = C0437f.m1696a("GIF87a");

    /* JADX INFO: renamed from: h */
    private static final byte[] f1480h = C0437f.m1696a("GIF89a");

    /* JADX INFO: renamed from: D2.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: k */
        private final int m1669k(byte[] bArr) {
            if (bArr.length < 4) {
                return -1;
            }
            return ((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: l */
        public final C0434c m1670l(byte[] bArr, int i10) {
            if (!AbstractC2130c.m8160h(bArr, 0, i10)) {
                throw new IllegalStateException("Check failed.");
            }
            if (AbstractC2130c.m8159g(bArr, 0)) {
                return C0433b.f1500g;
            }
            if (AbstractC2130c.m8158f(bArr, 0)) {
                return C0433b.f1501h;
            }
            if (!AbstractC2130c.m8155c(bArr, 0, i10)) {
                return C0434c.f1511d;
            }
            if (AbstractC2130c.m8154b(bArr, 0)) {
                return C0433b.f1504k;
            }
            return AbstractC2130c.m8156d(bArr, 0) ? C0433b.f1503j : C0433b.f1502i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: m */
        public final boolean m1671m(byte[] bArr, int i10) {
            if (i10 >= 12 && m1669k(bArr) >= 8 && C0437f.m1697b(bArr, C0432a.f1491s, 4)) {
                return C0437f.m1697b(bArr, C0432a.f1492t, 8);
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: n */
        public final boolean m1672n(byte[] bArr, int i10) {
            return i10 >= 4 && C0437f.m1698c(bArr, C0432a.f1490r);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: o */
        public final boolean m1673o(byte[] bArr, int i10) {
            if (i10 < C0432a.f1481i.length) {
                return false;
            }
            return C0437f.m1698c(bArr, C0432a.f1481i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: p */
        public final boolean m1674p(byte[] bArr, int i10) {
            if (i10 >= C0432a.f1489q) {
                return C0437f.m1698c(bArr, C0432a.f1487o) || C0437f.m1698c(bArr, C0432a.f1488p);
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: q */
        public final boolean m1675q(byte[] bArr, int i10) {
            if (i10 < 6) {
                return false;
            }
            return C0437f.m1698c(bArr, C0432a.f1479g) || C0437f.m1698c(bArr, C0432a.f1480h);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: r */
        public final boolean m1676r(byte[] bArr, int i10) {
            if (i10 < 12 || bArr[3] < 8 || !C0437f.m1697b(bArr, C0432a.f1485m, 4)) {
                return false;
            }
            for (byte[] bArr2 : C0432a.f1486n) {
                if (C0437f.m1697b(bArr, bArr2, 8)) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: s */
        public final boolean m1677s(byte[] bArr, int i10) {
            if (i10 < C0432a.f1483k.length) {
                return false;
            }
            return C0437f.m1698c(bArr, C0432a.f1483k);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: t */
        public final boolean m1678t(byte[] bArr, int i10) {
            return i10 >= C0432a.f1475c.length && C0437f.m1698c(bArr, C0432a.f1475c);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: u */
        public final boolean m1679u(byte[] bArr, int i10) {
            return i10 >= C0432a.f1477e.length && C0437f.m1698c(bArr, C0432a.f1477e);
        }

        private a() {
        }
    }

    static {
        byte[] bArr = {-1, -40, -1};
        f1475c = bArr;
        f1476d = bArr.length;
        byte[] bArr2 = {-119, 80, 78, 71, 13, 10, 26, 10};
        f1477e = bArr2;
        f1478f = bArr2.length;
        byte[] bArrM1696a = C0437f.m1696a("BM");
        f1481i = bArrM1696a;
        f1482j = bArrM1696a.length;
        byte[] bArr3 = {0, 0, 1, 0};
        f1483k = bArr3;
        f1484l = bArr3.length;
        f1485m = C0437f.m1696a("ftyp");
        f1486n = new byte[][]{C0437f.m1696a("heic"), C0437f.m1696a("heix"), C0437f.m1696a("hevc"), C0437f.m1696a("hevx"), C0437f.m1696a("mif1"), C0437f.m1696a("msf1")};
        byte[] bArr4 = {73, 73, 42, 0};
        f1487o = bArr4;
        f1488p = new byte[]{77, 77, 0, 42};
        f1489q = bArr4.length;
        f1490r = new byte[]{3, 0, 8, 0};
        f1491s = C0437f.m1696a("ftyp");
        f1492t = C0437f.m1696a("avif");
    }

    public C0432a() {
        Object objQ0 = AbstractC7967j.m34501q0(new Integer[]{21, 20, Integer.valueOf(f1476d), Integer.valueOf(f1478f), 6, Integer.valueOf(f1482j), Integer.valueOf(f1484l), 12, 4, 12});
        if (objQ0 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f1493a = ((Number) objQ0).intValue();
    }

    @Override // p039D2.C0434c.b
    /* JADX INFO: renamed from: a */
    public int mo1657a() {
        return this.f1493a;
    }

    @Override // p039D2.C0434c.b
    /* JADX INFO: renamed from: b */
    public C0434c mo1658b(byte[] headerBytes, int i10) {
        Intrinsics.checkNotNullParameter(headerBytes, "headerBytes");
        if (AbstractC2130c.m8160h(headerBytes, 0, i10)) {
            return f1474b.m1670l(headerBytes, i10);
        }
        a aVar = f1474b;
        if (aVar.m1678t(headerBytes, i10)) {
            return C0433b.f1495b;
        }
        if (aVar.m1679u(headerBytes, i10)) {
            return C0433b.f1496c;
        }
        if (aVar.m1675q(headerBytes, i10)) {
            return C0433b.f1497d;
        }
        if (aVar.m1673o(headerBytes, i10)) {
            return C0433b.f1498e;
        }
        if (aVar.m1677s(headerBytes, i10)) {
            return C0433b.f1499f;
        }
        if (aVar.m1671m(headerBytes, i10)) {
            return C0433b.f1508o;
        }
        if (aVar.m1676r(headerBytes, i10)) {
            return C0433b.f1505l;
        }
        if (aVar.m1672n(headerBytes, i10)) {
            return C0433b.f1507n;
        }
        return aVar.m1674p(headerBytes, i10) ? C0433b.f1506m : C0434c.f1511d;
    }
}
