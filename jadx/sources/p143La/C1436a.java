package p143La;

import com.facebook.imageutils.JfifUtil;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.security.SecureRandom;
import na.C8389h;

/* JADX INFO: renamed from: La.a */
/* JADX INFO: loaded from: classes.dex */
class C1436a {

    /* JADX INFO: renamed from: a */
    private final SecureRandom f4653a;

    /* JADX INFO: renamed from: b */
    final C8389h f4654b = new C8389h(UserVerificationMethods.USER_VERIFY_HANDPRINT);

    /* JADX INFO: renamed from: c */
    private final int f4655c;

    /* JADX INFO: renamed from: d */
    private final int f4656d;

    /* JADX INFO: renamed from: e */
    private final int f4657e;

    /* JADX INFO: renamed from: f */
    private final int f4658f;

    /* JADX INFO: renamed from: g */
    private final int f4659g;

    /* JADX INFO: renamed from: h */
    private final int f4660h;

    /* JADX INFO: renamed from: i */
    private final int f4661i;

    /* JADX INFO: renamed from: j */
    private final int f4662j;

    /* JADX INFO: renamed from: k */
    private final int f4663k;

    /* JADX INFO: renamed from: l */
    private final int f4664l;

    /* JADX INFO: renamed from: m */
    private final int f4665m;

    /* JADX INFO: renamed from: n */
    private final int f4666n;

    /* JADX INFO: renamed from: o */
    private final int f4667o;

    /* JADX INFO: renamed from: p */
    private final int f4668p;

    /* JADX INFO: renamed from: q */
    private final int f4669q;

    /* JADX INFO: renamed from: r */
    private final int f4670r;

    /* JADX INFO: renamed from: s */
    private final int f4671s;

    /* JADX INFO: renamed from: t */
    private final int f4672t;

    /* JADX INFO: renamed from: u */
    private final AbstractC1449n f4673u;

    C1436a(int i10, SecureRandom secureRandom) {
        int i11;
        int i12;
        int i13;
        this.f4659g = i10;
        if (i10 != 2) {
            if (i10 == 3) {
                this.f4660h = 6;
                this.f4661i = 5;
                this.f4662j = 4;
                this.f4663k = 49;
                this.f4664l = 196;
                this.f4665m = 524288;
                this.f4666n = 261888;
                this.f4667o = 55;
                this.f4656d = 640;
                this.f4657e = 128;
                this.f4658f = 128;
                i13 = 48;
            } else {
                if (i10 != 5) {
                    throw new IllegalArgumentException("The mode " + i10 + "is not supported by Crystals Dilithium!");
                }
                this.f4660h = 8;
                this.f4661i = 7;
                this.f4662j = 2;
                this.f4663k = 60;
                this.f4664l = 120;
                this.f4665m = 524288;
                this.f4666n = 261888;
                this.f4667o = 75;
                this.f4656d = 640;
                this.f4657e = 128;
                this.f4658f = 96;
                i13 = 64;
            }
            this.f4668p = i13;
        } else {
            this.f4660h = 4;
            this.f4661i = 4;
            this.f4662j = 2;
            this.f4663k = 39;
            this.f4664l = 78;
            this.f4665m = 131072;
            this.f4666n = 95232;
            this.f4667o = 80;
            this.f4656d = 576;
            this.f4657e = JfifUtil.MARKER_SOFn;
            this.f4658f = 96;
            this.f4668p = 32;
        }
        AbstractC1449n.a aVar = new AbstractC1449n.a();
        this.f4673u = aVar;
        this.f4653a = secureRandom;
        int i14 = this.f4667o;
        int i15 = this.f4660h;
        int i16 = i14 + i15;
        this.f4655c = i16;
        this.f4669q = (i15 * 320) + 32;
        int i17 = this.f4661i;
        int i18 = this.f4658f;
        this.f4670r = (i17 * i18) + 128 + (i18 * i15) + (i15 * 416);
        this.f4671s = this.f4668p + (i17 * this.f4656d) + i16;
        int i19 = this.f4665m;
        if (i19 == 131072) {
            i11 = aVar.f4704b;
            i12 = i11 + 575;
        } else {
            if (i19 != 524288) {
                throw new RuntimeException("Wrong Dilithium Gamma1!");
            }
            i11 = aVar.f4704b;
            i12 = i11 + 639;
        }
        this.f4672t = i12 / i11;
    }

    /* JADX INFO: renamed from: a */
    protected AbstractC1449n m5300a() {
        return this.f4673u;
    }

    /* JADX INFO: renamed from: b */
    byte[] m5301b(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, byte[] bArr6) {
        C1446k c1446k = new C1446k(this);
        C1445j c1445j = new C1445j(this);
        C1444i c1444i = new C1444i(this);
        C1444i c1444i2 = new C1444i(this);
        C1444i c1444i3 = new C1444i(this);
        AbstractC1442g.m5319c(c1444i3, c1445j, c1444i, bArr6, bArr4, bArr5, this);
        c1446k.m5354a(bArr);
        C1445j c1445j2 = new C1445j(this);
        c1445j.m5349a(c1445j2);
        c1445j2.m5351c();
        c1446k.m5355b(c1444i2, c1445j2);
        c1444i2.m5347f();
        c1444i2.m5345d();
        c1444i2.m5342a(c1444i);
        c1444i2.m5343b();
        c1444i2.m5346e(c1444i3);
        return AbstractC1442g.m5317a(c1444i2, this);
    }

    /* JADX INFO: renamed from: c */
    byte[][] m5302c(byte[] bArr) {
        byte[] bArr2 = new byte[128];
        byte[] bArr3 = new byte[64];
        byte[] bArr4 = new byte[32];
        byte[] bArr5 = new byte[64];
        byte[] bArr6 = new byte[32];
        C1446k c1446k = new C1446k(this);
        C1445j c1445j = new C1445j(this);
        C1444i c1444i = new C1444i(this);
        C1444i c1444i2 = new C1444i(this);
        C1444i c1444i3 = new C1444i(this);
        this.f4654b.update(bArr, 0, 32);
        this.f4654b.mo4274b((byte) this.f4660h);
        this.f4654b.mo4274b((byte) this.f4661i);
        this.f4654b.mo35283c(bArr2, 0, 128);
        System.arraycopy(bArr2, 0, bArr4, 0, 32);
        System.arraycopy(bArr2, 32, bArr5, 0, 64);
        System.arraycopy(bArr2, 96, bArr6, 0, 32);
        c1446k.m5354a(bArr4);
        c1445j.m5353e(bArr5, (short) 0);
        c1444i.m5348g(bArr5, (short) this.f4661i);
        C1445j c1445j2 = new C1445j(this);
        c1445j.m5349a(c1445j2);
        c1445j2.m5351c();
        c1446k.m5355b(c1444i2, c1445j2);
        c1444i2.m5347f();
        c1444i2.m5345d();
        c1444i2.m5342a(c1444i);
        c1444i2.m5343b();
        c1444i2.m5346e(c1444i3);
        byte[] bArrM5317a = AbstractC1442g.m5317a(c1444i2, this);
        this.f4654b.update(bArr4, 0, 32);
        this.f4654b.update(bArrM5317a, 0, bArrM5317a.length);
        this.f4654b.mo35283c(bArr3, 0, 64);
        byte[][] bArrM5318b = AbstractC1442g.m5318b(bArr4, bArr3, bArr6, c1444i3, c1445j, c1444i, this);
        return new byte[][]{bArrM5318b[0], bArrM5318b[1], bArrM5318b[2], bArrM5318b[3], bArrM5318b[4], bArrM5318b[5], bArrM5317a, bArr};
    }

    /* JADX INFO: renamed from: d */
    int m5303d() {
        return this.f4669q;
    }

    /* JADX INFO: renamed from: e */
    int m5304e() {
        return this.f4662j;
    }

    /* JADX INFO: renamed from: f */
    int m5305f() {
        return this.f4660h;
    }

    /* JADX INFO: renamed from: g */
    int m5306g() {
        return this.f4661i;
    }

    /* JADX INFO: renamed from: h */
    int m5307h() {
        return this.f4658f;
    }
}
