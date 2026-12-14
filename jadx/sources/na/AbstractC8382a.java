package na;

import la.EnumC8226d;
import la.InterfaceC8232j;

/* JADX INFO: renamed from: na.a */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8382a implements InterfaceC8232j {

    /* JADX INFO: renamed from: a */
    protected final EnumC8226d f31744a;

    /* JADX INFO: renamed from: b */
    private final byte[] f31745b = new byte[4];

    /* JADX INFO: renamed from: c */
    private int f31746c = 0;

    /* JADX INFO: renamed from: d */
    private long f31747d;

    protected AbstractC8382a(EnumC8226d enumC8226d) {
        this.f31744a = enumC8226d;
    }

    @Override // la.InterfaceC8232j
    /* JADX INFO: renamed from: b */
    public void mo4274b(byte b10) {
        byte[] bArr = this.f31745b;
        int i10 = this.f31746c;
        int i11 = i10 + 1;
        this.f31746c = i11;
        bArr[i10] = b10;
        if (i11 == bArr.length) {
            mo36217i(bArr, 0);
            this.f31746c = 0;
        }
        this.f31747d++;
    }

    /* JADX INFO: renamed from: f */
    public void m36214f() {
        long j10 = this.f31747d << 3;
        byte b10 = -128;
        while (true) {
            mo4274b(b10);
            if (this.f31746c == 0) {
                mo36216h(j10);
                mo36215g();
                return;
            }
            b10 = 0;
        }
    }

    /* JADX INFO: renamed from: g */
    protected abstract void mo36215g();

    /* JADX INFO: renamed from: h */
    protected abstract void mo36216h(long j10);

    /* JADX INFO: renamed from: i */
    protected abstract void mo36217i(byte[] bArr, int i10);

    /* JADX INFO: renamed from: j */
    public void mo36218j() {
        this.f31747d = 0L;
        this.f31746c = 0;
        int i10 = 0;
        while (true) {
            byte[] bArr = this.f31745b;
            if (i10 >= bArr.length) {
                return;
            }
            bArr[i10] = 0;
            i10++;
        }
    }

    @Override // la.InterfaceC8232j
    public void update(byte[] bArr, int i10, int i11) {
        int i12 = 0;
        int iMax = Math.max(0, i11);
        if (this.f31746c != 0) {
            int i13 = 0;
            while (true) {
                if (i13 >= iMax) {
                    i12 = i13;
                    break;
                }
                byte[] bArr2 = this.f31745b;
                int i14 = this.f31746c;
                int i15 = i14 + 1;
                this.f31746c = i15;
                int i16 = i13 + 1;
                bArr2[i14] = bArr[i13 + i10];
                if (i15 == 4) {
                    mo36217i(bArr2, 0);
                    this.f31746c = 0;
                    i12 = i16;
                    break;
                }
                i13 = i16;
            }
        }
        int i17 = iMax - 3;
        while (i12 < i17) {
            mo36217i(bArr, i10 + i12);
            i12 += 4;
        }
        while (i12 < iMax) {
            byte[] bArr3 = this.f31745b;
            int i18 = this.f31746c;
            this.f31746c = i18 + 1;
            bArr3[i18] = bArr[i12 + i10];
            i12++;
        }
        this.f31747d += (long) iMax;
    }
}
