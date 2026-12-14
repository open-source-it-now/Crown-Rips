package p138L5;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: renamed from: L5.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1316a {

    /* JADX INFO: renamed from: h */
    public static final C1316a f4341h = new C1316a(4201, 4096, 1);

    /* JADX INFO: renamed from: i */
    public static final C1316a f4342i = new C1316a(1033, UserVerificationMethods.USER_VERIFY_ALL, 1);

    /* JADX INFO: renamed from: j */
    public static final C1316a f4343j;

    /* JADX INFO: renamed from: k */
    public static final C1316a f4344k;

    /* JADX INFO: renamed from: l */
    public static final C1316a f4345l;

    /* JADX INFO: renamed from: m */
    public static final C1316a f4346m;

    /* JADX INFO: renamed from: n */
    public static final C1316a f4347n;

    /* JADX INFO: renamed from: o */
    public static final C1316a f4348o;

    /* JADX INFO: renamed from: a */
    private final int[] f4349a;

    /* JADX INFO: renamed from: b */
    private final int[] f4350b;

    /* JADX INFO: renamed from: c */
    private final C1317b f4351c;

    /* JADX INFO: renamed from: d */
    private final C1317b f4352d;

    /* JADX INFO: renamed from: e */
    private final int f4353e;

    /* JADX INFO: renamed from: f */
    private final int f4354f;

    /* JADX INFO: renamed from: g */
    private final int f4355g;

    static {
        C1316a c1316a = new C1316a(67, 64, 1);
        f4343j = c1316a;
        f4344k = new C1316a(19, 16, 1);
        f4345l = new C1316a(285, UserVerificationMethods.USER_VERIFY_HANDPRINT, 0);
        C1316a c1316a2 = new C1316a(301, UserVerificationMethods.USER_VERIFY_HANDPRINT, 1);
        f4346m = c1316a2;
        f4347n = c1316a2;
        f4348o = c1316a;
    }

    public C1316a(int i10, int i11, int i12) {
        this.f4354f = i10;
        this.f4353e = i11;
        this.f4355g = i12;
        this.f4349a = new int[i11];
        this.f4350b = new int[i11];
        int i13 = 1;
        for (int i14 = 0; i14 < i11; i14++) {
            this.f4349a[i14] = i13;
            i13 <<= 1;
            if (i13 >= i11) {
                i13 = (i13 ^ i10) & (i11 - 1);
            }
        }
        for (int i15 = 0; i15 < i11 - 1; i15++) {
            this.f4350b[this.f4349a[i15]] = i15;
        }
        this.f4351c = new C1317b(this, new int[]{0});
        this.f4352d = new C1317b(this, new int[]{1});
    }

    /* JADX INFO: renamed from: a */
    static int m4922a(int i10, int i11) {
        return i10 ^ i11;
    }

    /* JADX INFO: renamed from: b */
    C1317b m4923b(int i10, int i11) {
        if (i10 < 0) {
            throw new IllegalArgumentException();
        }
        if (i11 == 0) {
            return this.f4351c;
        }
        int[] iArr = new int[i10 + 1];
        iArr[0] = i11;
        return new C1317b(this, iArr);
    }

    /* JADX INFO: renamed from: c */
    int m4924c(int i10) {
        return this.f4349a[i10];
    }

    /* JADX INFO: renamed from: d */
    public int m4925d() {
        return this.f4355g;
    }

    /* JADX INFO: renamed from: e */
    C1317b m4926e() {
        return this.f4351c;
    }

    /* JADX INFO: renamed from: f */
    int m4927f(int i10) {
        if (i10 != 0) {
            return this.f4349a[(this.f4353e - this.f4350b[i10]) - 1];
        }
        throw new ArithmeticException();
    }

    /* JADX INFO: renamed from: g */
    int m4928g(int i10) {
        if (i10 != 0) {
            return this.f4350b[i10];
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: renamed from: h */
    int m4929h(int i10, int i11) {
        if (i10 == 0 || i11 == 0) {
            return 0;
        }
        int[] iArr = this.f4349a;
        int[] iArr2 = this.f4350b;
        return iArr[(iArr2[i10] + iArr2[i11]) % (this.f4353e - 1)];
    }

    public String toString() {
        return "GF(0x" + Integer.toHexString(this.f4354f) + ',' + this.f4353e + ')';
    }
}
