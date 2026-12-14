package na;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import la.AbstractC8229g;
import la.EnumC8226d;
import la.InterfaceC8225c;
import la.InterfaceC8232j;
import p575ub.AbstractC9176g;

/* JADX INFO: renamed from: na.d */
/* JADX INFO: loaded from: classes3.dex */
public class C8385d extends AbstractC8382a implements InterfaceC8232j {

    /* JADX INFO: renamed from: o */
    static final int[] f31772o = {1116352408, 1899447441, -1245643825, -373957723, 961987163, 1508970993, -1841331548, -1424204075, -670586216, 310598401, 607225278, 1426881987, 1925078388, -2132889090, -1680079193, -1046744716, -459576895, -272742522, 264347078, 604807628, 770255983, 1249150122, 1555081692, 1996064986, -1740746414, -1473132947, -1341970488, -1084653625, -958395405, -710438585, 113926993, 338241895, 666307205, 773529912, 1294757372, 1396182291, 1695183700, 1986661051, -2117940946, -1838011259, -1564481375, -1474664885, -1035236496, -949202525, -778901479, -694614492, -200395387, 275423344, 430227734, 506948616, 659060556, 883997877, 958139571, 1322822218, 1537002063, 1747873779, 1955562222, 2024104815, -2067236844, -1933114872, -1866530822, -1538233109, -1090935817, -965641998};

    /* JADX INFO: renamed from: e */
    private int f31773e;

    /* JADX INFO: renamed from: f */
    private int f31774f;

    /* JADX INFO: renamed from: g */
    private int f31775g;

    /* JADX INFO: renamed from: h */
    private int f31776h;

    /* JADX INFO: renamed from: i */
    private int f31777i;

    /* JADX INFO: renamed from: j */
    private int f31778j;

    /* JADX INFO: renamed from: k */
    private int f31779k;

    /* JADX INFO: renamed from: l */
    private int f31780l;

    /* JADX INFO: renamed from: m */
    private int[] f31781m;

    /* JADX INFO: renamed from: n */
    private int f31782n;

    public C8385d() {
        this(EnumC8226d.ANY);
    }

    /* JADX INFO: renamed from: k */
    private static int m36243k(int i10, int i11, int i12) {
        return ((~i10) & i12) ^ (i11 & i10);
    }

    /* JADX INFO: renamed from: l */
    private static int m36244l(int i10, int i11, int i12) {
        return ((i10 ^ i11) & i12) | (i10 & i11);
    }

    /* JADX INFO: renamed from: m */
    private static int m36245m(int i10) {
        return ((i10 << 10) | (i10 >>> 22)) ^ (((i10 >>> 2) | (i10 << 30)) ^ ((i10 >>> 13) | (i10 << 19)));
    }

    /* JADX INFO: renamed from: n */
    private static int m36246n(int i10) {
        return ((i10 << 7) | (i10 >>> 25)) ^ (((i10 >>> 6) | (i10 << 26)) ^ ((i10 >>> 11) | (i10 << 21)));
    }

    /* JADX INFO: renamed from: o */
    private static int m36247o(int i10) {
        return (i10 >>> 3) ^ (((i10 >>> 7) | (i10 << 25)) ^ ((i10 >>> 18) | (i10 << 14)));
    }

    /* JADX INFO: renamed from: p */
    private static int m36248p(int i10) {
        return (i10 >>> 10) ^ (((i10 >>> 17) | (i10 << 15)) ^ ((i10 >>> 19) | (i10 << 13)));
    }

    @Override // la.InterfaceC8232j
    /* JADX INFO: renamed from: a */
    public int mo4273a(byte[] bArr, int i10) {
        m36214f();
        AbstractC9176g.m39396c(this.f31773e, bArr, i10);
        AbstractC9176g.m39396c(this.f31774f, bArr, i10 + 4);
        AbstractC9176g.m39396c(this.f31775g, bArr, i10 + 8);
        AbstractC9176g.m39396c(this.f31776h, bArr, i10 + 12);
        AbstractC9176g.m39396c(this.f31777i, bArr, i10 + 16);
        AbstractC9176g.m39396c(this.f31778j, bArr, i10 + 20);
        AbstractC9176g.m39396c(this.f31779k, bArr, i10 + 24);
        AbstractC9176g.m39396c(this.f31780l, bArr, i10 + 28);
        mo36218j();
        return 32;
    }

    @Override // la.InterfaceC8232j
    /* JADX INFO: renamed from: d */
    public String mo4275d() {
        return "SHA-256";
    }

    @Override // la.InterfaceC8232j
    /* JADX INFO: renamed from: e */
    public int mo4276e() {
        return 32;
    }

    @Override // na.AbstractC8382a
    /* JADX INFO: renamed from: g */
    protected void mo36215g() {
        for (int i10 = 16; i10 <= 63; i10++) {
            int[] iArr = this.f31781m;
            int iM36248p = m36248p(iArr[i10 - 2]);
            int[] iArr2 = this.f31781m;
            iArr[i10] = iM36248p + iArr2[i10 - 7] + m36247o(iArr2[i10 - 15]) + this.f31781m[i10 - 16];
        }
        int iM36245m = this.f31773e;
        int iM36245m2 = this.f31774f;
        int iM36245m3 = this.f31775g;
        int iM36245m4 = this.f31776h;
        int i11 = this.f31777i;
        int i12 = this.f31778j;
        int i13 = this.f31779k;
        int i14 = this.f31780l;
        int i15 = 0;
        for (int i16 = 0; i16 < 8; i16++) {
            int iM36246n = m36246n(i11) + m36243k(i11, i12, i13);
            int[] iArr3 = f31772o;
            int i17 = i14 + iM36246n + iArr3[i15] + this.f31781m[i15];
            int i18 = iM36245m4 + i17;
            int iM36245m5 = i17 + m36245m(iM36245m) + m36244l(iM36245m, iM36245m2, iM36245m3);
            int i19 = i15 + 1;
            int iM36246n2 = i13 + m36246n(i18) + m36243k(i18, i11, i12) + iArr3[i19] + this.f31781m[i19];
            int i20 = iM36245m3 + iM36246n2;
            int iM36245m6 = iM36246n2 + m36245m(iM36245m5) + m36244l(iM36245m5, iM36245m, iM36245m2);
            int i21 = i15 + 2;
            int iM36246n3 = i12 + m36246n(i20) + m36243k(i20, i18, i11) + iArr3[i21] + this.f31781m[i21];
            int i22 = iM36245m2 + iM36246n3;
            int iM36245m7 = iM36246n3 + m36245m(iM36245m6) + m36244l(iM36245m6, iM36245m5, iM36245m);
            int i23 = i15 + 3;
            int iM36246n4 = i11 + m36246n(i22) + m36243k(i22, i20, i18) + iArr3[i23] + this.f31781m[i23];
            int i24 = iM36245m + iM36246n4;
            int iM36245m8 = iM36246n4 + m36245m(iM36245m7) + m36244l(iM36245m7, iM36245m6, iM36245m5);
            int i25 = i15 + 4;
            int iM36246n5 = i18 + m36246n(i24) + m36243k(i24, i22, i20) + iArr3[i25] + this.f31781m[i25];
            i14 = iM36245m5 + iM36246n5;
            iM36245m4 = iM36246n5 + m36245m(iM36245m8) + m36244l(iM36245m8, iM36245m7, iM36245m6);
            int i26 = i15 + 5;
            int iM36246n6 = i20 + m36246n(i14) + m36243k(i14, i24, i22) + iArr3[i26] + this.f31781m[i26];
            i13 = iM36245m6 + iM36246n6;
            iM36245m3 = iM36246n6 + m36245m(iM36245m4) + m36244l(iM36245m4, iM36245m8, iM36245m7);
            int i27 = i15 + 6;
            int iM36246n7 = i22 + m36246n(i13) + m36243k(i13, i14, i24) + iArr3[i27] + this.f31781m[i27];
            i12 = iM36245m7 + iM36246n7;
            iM36245m2 = iM36246n7 + m36245m(iM36245m3) + m36244l(iM36245m3, iM36245m4, iM36245m8);
            int i28 = i15 + 7;
            int iM36246n8 = i24 + m36246n(i12) + m36243k(i12, i13, i14) + iArr3[i28] + this.f31781m[i28];
            i11 = iM36245m8 + iM36246n8;
            iM36245m = iM36246n8 + m36245m(iM36245m2) + m36244l(iM36245m2, iM36245m3, iM36245m4);
            i15 += 8;
        }
        this.f31773e += iM36245m;
        this.f31774f += iM36245m2;
        this.f31775g += iM36245m3;
        this.f31776h += iM36245m4;
        this.f31777i += i11;
        this.f31778j += i12;
        this.f31779k += i13;
        this.f31780l += i14;
        this.f31782n = 0;
        for (int i29 = 0; i29 < 16; i29++) {
            this.f31781m[i29] = 0;
        }
    }

    @Override // na.AbstractC8382a
    /* JADX INFO: renamed from: h */
    protected void mo36216h(long j10) {
        if (this.f31782n > 14) {
            mo36215g();
        }
        int[] iArr = this.f31781m;
        iArr[14] = (int) (j10 >>> 32);
        iArr[15] = (int) j10;
    }

    @Override // na.AbstractC8382a
    /* JADX INFO: renamed from: i */
    protected void mo36217i(byte[] bArr, int i10) {
        this.f31781m[this.f31782n] = AbstractC9176g.m39394a(bArr, i10);
        int i11 = this.f31782n + 1;
        this.f31782n = i11;
        if (i11 == 16) {
            mo36215g();
        }
    }

    @Override // na.AbstractC8382a
    /* JADX INFO: renamed from: j */
    public void mo36218j() {
        super.mo36218j();
        this.f31773e = 1779033703;
        this.f31774f = -1150833019;
        this.f31775g = 1013904242;
        this.f31776h = -1521486534;
        this.f31777i = 1359893119;
        this.f31778j = -1694144372;
        this.f31779k = 528734635;
        this.f31780l = 1541459225;
        this.f31782n = 0;
        int i10 = 0;
        while (true) {
            int[] iArr = this.f31781m;
            if (i10 == iArr.length) {
                return;
            }
            iArr[i10] = 0;
            i10++;
        }
    }

    /* JADX INFO: renamed from: q */
    protected InterfaceC8225c m36249q() {
        return AbstractC8390i.m36255a(this, UserVerificationMethods.USER_VERIFY_HANDPRINT, this.f31744a);
    }

    public C8385d(EnumC8226d enumC8226d) {
        super(enumC8226d);
        this.f31781m = new int[64];
        AbstractC8229g.m35275a(m36249q());
        mo36218j();
    }
}
