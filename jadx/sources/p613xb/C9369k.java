package p613xb;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: xb.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class C9369k {

    /* JADX INFO: renamed from: A */
    byte[] f35039A;

    /* JADX INFO: renamed from: B */
    int f35040B;

    /* JADX INFO: renamed from: C */
    int f35041C;

    /* JADX INFO: renamed from: D */
    int f35042D;

    /* JADX INFO: renamed from: E */
    int f35043E;

    /* JADX INFO: renamed from: F */
    int f35044F;

    /* JADX INFO: renamed from: G */
    int f35045G;

    /* JADX INFO: renamed from: H */
    byte[] f35046H;

    /* JADX INFO: renamed from: I */
    int f35047I;

    /* JADX INFO: renamed from: J */
    int f35048J;

    /* JADX INFO: renamed from: K */
    int f35049K;

    /* JADX INFO: renamed from: L */
    int f35050L;

    /* JADX INFO: renamed from: M */
    int f35051M;

    /* JADX INFO: renamed from: N */
    int f35052N;

    /* JADX INFO: renamed from: O */
    int f35053O;

    /* JADX INFO: renamed from: P */
    int f35054P;

    /* JADX INFO: renamed from: U */
    int f35059U;

    /* JADX INFO: renamed from: V */
    int f35060V;

    /* JADX INFO: renamed from: W */
    int f35061W;

    /* JADX INFO: renamed from: X */
    int f35062X;

    /* JADX INFO: renamed from: Y */
    int f35063Y;

    /* JADX INFO: renamed from: Z */
    byte[] f35064Z;

    /* JADX INFO: renamed from: b */
    int f35066b;

    /* JADX INFO: renamed from: d */
    byte[] f35068d;

    /* JADX INFO: renamed from: g */
    int f35071g;

    /* JADX INFO: renamed from: h */
    boolean f35072h;

    /* JADX INFO: renamed from: i */
    boolean f35073i;

    /* JADX INFO: renamed from: j */
    boolean f35074j;

    /* JADX INFO: renamed from: w */
    int f35087w;

    /* JADX INFO: renamed from: x */
    int f35088x;

    /* JADX INFO: renamed from: y */
    int f35089y;

    /* JADX INFO: renamed from: z */
    byte[] f35090z;

    /* JADX INFO: renamed from: a */
    int f35065a = 0;

    /* JADX INFO: renamed from: c */
    final C9359a f35067c = new C9359a();

    /* JADX INFO: renamed from: e */
    final int[] f35069e = new int[3240];

    /* JADX INFO: renamed from: f */
    final int[] f35070f = new int[3240];

    /* JADX INFO: renamed from: k */
    final C9366h f35075k = new C9366h();

    /* JADX INFO: renamed from: l */
    final C9366h f35076l = new C9366h();

    /* JADX INFO: renamed from: m */
    final C9366h f35077m = new C9366h();

    /* JADX INFO: renamed from: n */
    final int[] f35078n = new int[3];

    /* JADX INFO: renamed from: o */
    final int[] f35079o = new int[3];

    /* JADX INFO: renamed from: p */
    final int[] f35080p = new int[6];

    /* JADX INFO: renamed from: q */
    final int[] f35081q = {16, 15, 11, 4};

    /* JADX INFO: renamed from: r */
    int f35082r = 0;

    /* JADX INFO: renamed from: s */
    int f35083s = 0;

    /* JADX INFO: renamed from: t */
    int f35084t = 0;

    /* JADX INFO: renamed from: u */
    boolean f35085u = false;

    /* JADX INFO: renamed from: v */
    int f35086v = 0;

    /* JADX INFO: renamed from: Q */
    int f35055Q = 0;

    /* JADX INFO: renamed from: R */
    long f35056R = 0;

    /* JADX INFO: renamed from: S */
    byte[] f35057S = new byte[0];

    /* JADX INFO: renamed from: T */
    int f35058T = 0;

    C9369k() {
    }

    /* JADX INFO: renamed from: a */
    static void m39947a(C9369k c9369k) throws IOException {
        int i10 = c9369k.f35065a;
        if (i10 == 0) {
            throw new IllegalStateException("State MUST be initialized");
        }
        if (i10 == 11) {
            return;
        }
        c9369k.f35065a = 11;
        C9359a.m39904b(c9369k.f35067c);
    }

    /* JADX INFO: renamed from: b */
    private static int m39948b(C9359a c9359a) {
        if (C9359a.m39911i(c9359a, 1) == 0) {
            return 16;
        }
        int iM39911i = C9359a.m39911i(c9359a, 3);
        if (iM39911i != 0) {
            return iM39911i + 17;
        }
        int iM39911i2 = C9359a.m39911i(c9359a, 3);
        if (iM39911i2 != 0) {
            return iM39911i2 + 8;
        }
        return 17;
    }

    /* JADX INFO: renamed from: c */
    static void m39949c(C9369k c9369k, InputStream inputStream) {
        if (c9369k.f35065a != 0) {
            throw new IllegalStateException("State MUST be uninitialized");
        }
        C9359a.m39907e(c9369k.f35067c, inputStream);
        int iM39948b = m39948b(c9369k.f35067c);
        if (iM39948b == 9) {
            throw new C9361c("Invalid 'windowBits' code");
        }
        int i10 = 1 << iM39948b;
        c9369k.f35054P = i10;
        c9369k.f35053O = i10 - 16;
        c9369k.f35065a = 1;
    }
}
