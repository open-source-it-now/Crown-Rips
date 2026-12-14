package p059Ea;

import com.facebook.imageutils.JfifUtil;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import la.InterfaceC8224b;

/* JADX INFO: renamed from: Ea.f */
/* JADX INFO: loaded from: classes.dex */
public class C0571f implements InterfaceC8224b {

    /* JADX INFO: renamed from: n */
    private static int[] f1983n;

    /* JADX INFO: renamed from: s */
    public static final C0571f f1988s;

    /* JADX INFO: renamed from: t */
    public static final C0571f f1989t;

    /* JADX INFO: renamed from: a */
    private final String f1996a;

    /* JADX INFO: renamed from: b */
    private final int f1997b;

    /* JADX INFO: renamed from: c */
    private final int f1998c;

    /* JADX INFO: renamed from: d */
    private final int f1999d;

    /* JADX INFO: renamed from: e */
    private final boolean f2000e;

    /* JADX INFO: renamed from: f */
    private final int f2001f;

    /* JADX INFO: renamed from: i */
    private final C0569d f2002i;

    /* JADX INFO: renamed from: o */
    private static int[] f1984o = {10, 9, 6, 0};

    /* JADX INFO: renamed from: p */
    private static int[] f1985p = {7, 2, 1, 0};

    /* JADX INFO: renamed from: q */
    private static int[] f1986q = {8, 0};

    /* JADX INFO: renamed from: r */
    private static int[] f1987r = {7, 2, 1, 0};

    /* JADX INFO: renamed from: u */
    public static final C0571f f1990u = new C0571f("mceliece460896", 13, 4608, 96, f1984o, false, JfifUtil.MARKER_SOFn);

    /* JADX INFO: renamed from: v */
    public static final C0571f f1991v = new C0571f("mceliece460896f", 13, 4608, 96, f1984o, true, JfifUtil.MARKER_SOFn);

    /* JADX INFO: renamed from: w */
    public static final C0571f f1992w = new C0571f("mceliece6688128", 13, 6688, 128, f1985p, false, UserVerificationMethods.USER_VERIFY_HANDPRINT);

    /* JADX INFO: renamed from: x */
    public static final C0571f f1993x = new C0571f("mceliece6688128f", 13, 6688, 128, f1985p, true, UserVerificationMethods.USER_VERIFY_HANDPRINT);

    /* JADX INFO: renamed from: y */
    public static final C0571f f1994y = new C0571f("mceliece6960119", 13, 6960, 119, f1986q, false, UserVerificationMethods.USER_VERIFY_HANDPRINT);

    /* JADX INFO: renamed from: z */
    public static final C0571f f1995z = new C0571f("mceliece6960119f", 13, 6960, 119, f1986q, true, UserVerificationMethods.USER_VERIFY_HANDPRINT);

    /* JADX INFO: renamed from: A */
    public static final C0571f f1981A = new C0571f("mceliece8192128", 13, 8192, 128, f1987r, false, UserVerificationMethods.USER_VERIFY_HANDPRINT);

    /* JADX INFO: renamed from: B */
    public static final C0571f f1982B = new C0571f("mceliece8192128f", 13, 8192, 128, f1987r, true, UserVerificationMethods.USER_VERIFY_HANDPRINT);

    static {
        int[] iArr = {3, 1, 0};
        f1983n = iArr;
        f1988s = new C0571f("mceliece348864", 12, 3488, 64, iArr, false, 128);
        f1989t = new C0571f("mceliece348864f", 12, 3488, 64, f1983n, true, 128);
    }

    private C0571f(String str, int i10, int i11, int i12, int[] iArr, boolean z10, int i13) {
        this.f1996a = str;
        this.f1997b = i10;
        this.f1998c = i11;
        this.f1999d = i12;
        this.f2000e = z10;
        this.f2001f = i13;
        this.f2002i = new C0569d(i10, i11, i12, iArr, z10, i13);
    }

    /* JADX INFO: renamed from: a */
    C0569d m2326a() {
        return this.f2002i;
    }

    /* JADX INFO: renamed from: b */
    public String m2327b() {
        return this.f1996a;
    }

    /* JADX INFO: renamed from: c */
    public int m2328c() {
        return this.f1999d;
    }
}
