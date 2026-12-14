package p198Q5;

import java.lang.reflect.Array;

/* JADX INFO: renamed from: Q5.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2069a {

    /* JADX INFO: renamed from: a */
    private final C2070b[] f7131a;

    /* JADX INFO: renamed from: b */
    private int f7132b;

    /* JADX INFO: renamed from: c */
    private final int f7133c;

    /* JADX INFO: renamed from: d */
    private final int f7134d;

    C2069a(int i10, int i11) {
        C2070b[] c2070bArr = new C2070b[i10];
        this.f7131a = c2070bArr;
        int length = c2070bArr.length;
        for (int i12 = 0; i12 < length; i12++) {
            this.f7131a[i12] = new C2070b(((i11 + 4) * 17) + 1);
        }
        this.f7134d = i11 * 17;
        this.f7133c = i10;
        this.f7132b = -1;
    }

    /* JADX INFO: renamed from: a */
    C2070b m7950a() {
        return this.f7131a[this.f7132b];
    }

    /* JADX INFO: renamed from: b */
    public byte[][] m7951b(int i10, int i11) {
        byte[][] bArr = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, this.f7133c * i11, this.f7134d * i10);
        int i12 = this.f7133c * i11;
        for (int i13 = 0; i13 < i12; i13++) {
            bArr[(i12 - i13) - 1] = this.f7131a[i13 / i11].m7955b(i10);
        }
        return bArr;
    }

    /* JADX INFO: renamed from: c */
    void m7952c() {
        this.f7132b++;
    }
}
