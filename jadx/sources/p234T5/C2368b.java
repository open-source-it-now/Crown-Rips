package p234T5;

import java.lang.reflect.Array;
import java.util.Arrays;

/* JADX INFO: renamed from: T5.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2368b {

    /* JADX INFO: renamed from: a */
    private final byte[][] f8143a;

    /* JADX INFO: renamed from: b */
    private final int f8144b;

    /* JADX INFO: renamed from: c */
    private final int f8145c;

    public C2368b(int i10, int i11) {
        this.f8143a = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, i11, i10);
        this.f8144b = i10;
        this.f8145c = i11;
    }

    /* JADX INFO: renamed from: a */
    public void m9242a(byte b10) {
        for (byte[] bArr : this.f8143a) {
            Arrays.fill(bArr, b10);
        }
    }

    /* JADX INFO: renamed from: b */
    public byte m9243b(int i10, int i11) {
        return this.f8143a[i11][i10];
    }

    /* JADX INFO: renamed from: c */
    public byte[][] m9244c() {
        return this.f8143a;
    }

    /* JADX INFO: renamed from: d */
    public int m9245d() {
        return this.f8145c;
    }

    /* JADX INFO: renamed from: e */
    public int m9246e() {
        return this.f8144b;
    }

    /* JADX INFO: renamed from: f */
    public void m9247f(int i10, int i11, int i12) {
        this.f8143a[i11][i10] = (byte) i12;
    }

    /* JADX INFO: renamed from: g */
    public void m9248g(int i10, int i11, boolean z10) {
        this.f8143a[i11][i10] = z10 ? (byte) 1 : (byte) 0;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder((this.f8144b * 2 * this.f8145c) + 2);
        for (int i10 = 0; i10 < this.f8145c; i10++) {
            byte[] bArr = this.f8143a[i10];
            for (int i11 = 0; i11 < this.f8144b; i11++) {
                byte b10 = bArr[i11];
                if (b10 == 0) {
                    sb2.append(" 0");
                } else if (b10 != 1) {
                    sb2.append("  ");
                } else {
                    sb2.append(" 1");
                }
            }
            sb2.append('\n');
        }
        return sb2.toString();
    }
}
