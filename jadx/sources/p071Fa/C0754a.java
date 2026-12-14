package p071Fa;

import com.facebook.imageutils.JfifUtil;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.security.SecureRandom;
import na.C8389h;

/* JADX INFO: renamed from: Fa.a */
/* JADX INFO: loaded from: classes.dex */
class C0754a {

    /* JADX INFO: renamed from: a */
    private final SecureRandom f2408a;

    /* JADX INFO: renamed from: b */
    private final C8389h f2409b = new C8389h(UserVerificationMethods.USER_VERIFY_HANDPRINT);

    /* JADX INFO: renamed from: c */
    private final int f2410c;

    /* JADX INFO: renamed from: d */
    private final int f2411d;

    /* JADX INFO: renamed from: e */
    private final int f2412e;

    /* JADX INFO: renamed from: f */
    private final int f2413f;

    /* JADX INFO: renamed from: g */
    private final int f2414g;

    /* JADX INFO: renamed from: h */
    private final int f2415h;

    /* JADX INFO: renamed from: i */
    private final int f2416i;

    /* JADX INFO: renamed from: j */
    private final int f2417j;

    /* JADX INFO: renamed from: k */
    private final int f2418k;

    /* JADX INFO: renamed from: l */
    private final int f2419l;

    /* JADX INFO: renamed from: m */
    private final int f2420m;

    /* JADX INFO: renamed from: n */
    private final int f2421n;

    /* JADX INFO: renamed from: o */
    private final int f2422o;

    /* JADX INFO: renamed from: p */
    private final int f2423p;

    /* JADX INFO: renamed from: q */
    private final int f2424q;

    /* JADX INFO: renamed from: r */
    private final int f2425r;

    /* JADX INFO: renamed from: s */
    private final int f2426s;

    /* JADX INFO: renamed from: t */
    private final int f2427t;

    /* JADX INFO: renamed from: u */
    private final AbstractC0759f f2428u;

    C0754a(int i10, SecureRandom secureRandom, boolean z10) {
        int i11;
        int i12;
        int i13;
        this.f2414g = i10;
        if (i10 != 2) {
            if (i10 == 3) {
                this.f2415h = 6;
                this.f2416i = 5;
                this.f2417j = 4;
                this.f2418k = 49;
                this.f2419l = 196;
                this.f2420m = 524288;
                this.f2421n = 261888;
                this.f2422o = 55;
                this.f2411d = 640;
                this.f2412e = 128;
                this.f2413f = 128;
                i13 = 48;
            } else {
                if (i10 != 5) {
                    throw new IllegalArgumentException("The mode " + i10 + "is not supported by Crystals Dilithium!");
                }
                this.f2415h = 8;
                this.f2416i = 7;
                this.f2417j = 2;
                this.f2418k = 60;
                this.f2419l = 120;
                this.f2420m = 524288;
                this.f2421n = 261888;
                this.f2422o = 75;
                this.f2411d = 640;
                this.f2412e = 128;
                this.f2413f = 96;
                i13 = 64;
            }
            this.f2423p = i13;
        } else {
            this.f2415h = 4;
            this.f2416i = 4;
            this.f2417j = 2;
            this.f2418k = 39;
            this.f2419l = 78;
            this.f2420m = 131072;
            this.f2421n = 95232;
            this.f2422o = 80;
            this.f2411d = 576;
            this.f2412e = JfifUtil.MARKER_SOFn;
            this.f2413f = 96;
            this.f2423p = 32;
        }
        this.f2428u = z10 ? new AbstractC0759f.a() : new AbstractC0759f.b();
        this.f2408a = secureRandom;
        int i14 = this.f2422o;
        int i15 = this.f2415h;
        int i16 = i14 + i15;
        this.f2410c = i16;
        this.f2424q = (i15 * 320) + 32;
        int i17 = this.f2416i;
        int i18 = this.f2413f;
        this.f2425r = (i17 * i18) + 128 + (i18 * i15) + (i15 * 416);
        this.f2426s = this.f2423p + (i17 * this.f2411d) + i16;
        int i19 = this.f2420m;
        if (i19 == 131072) {
            i11 = this.f2428u.f2446b;
            i12 = i11 + 575;
        } else {
            if (i19 != 524288) {
                throw new RuntimeException("Wrong Dilithium Gamma1!");
            }
            i11 = this.f2428u.f2446b;
            i12 = i11 + 639;
        }
        this.f2427t = i12 / i11;
    }

    /* JADX INFO: renamed from: a */
    int m2988a() {
        return this.f2415h;
    }

    /* JADX INFO: renamed from: b */
    int m2989b() {
        return this.f2416i;
    }

    /* JADX INFO: renamed from: c */
    int m2990c() {
        return this.f2413f;
    }
}
