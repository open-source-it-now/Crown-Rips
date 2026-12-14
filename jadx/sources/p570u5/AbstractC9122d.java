package p570u5;

import java.io.Serializable;
import p546s5.AbstractC8985n;

/* JADX INFO: renamed from: u5.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC9122d {

    /* JADX INFO: renamed from: a */
    private static final char[] f34275a = "0123456789abcdef".toCharArray();

    /* JADX INFO: renamed from: u5.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a extends AbstractC9122d implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: b */
        final byte[] f34276b;

        a(byte[] bArr) {
            this.f34276b = (byte[]) AbstractC8985n.m38504j(bArr);
        }

        @Override // p570u5.AbstractC9122d
        /* JADX INFO: renamed from: a */
        public byte[] mo39241a() {
            return (byte[]) this.f34276b.clone();
        }

        @Override // p570u5.AbstractC9122d
        /* JADX INFO: renamed from: b */
        public int mo39242b() {
            byte[] bArr = this.f34276b;
            AbstractC8985n.m38512r(bArr.length >= 4, "HashCode#asInt() requires >= 4 bytes (it only has %s bytes).", bArr.length);
            byte[] bArr2 = this.f34276b;
            return ((bArr2[3] & 255) << 24) | (bArr2[0] & 255) | ((bArr2[1] & 255) << 8) | ((bArr2[2] & 255) << 16);
        }

        @Override // p570u5.AbstractC9122d
        /* JADX INFO: renamed from: c */
        public int mo39243c() {
            return this.f34276b.length * 8;
        }

        @Override // p570u5.AbstractC9122d
        /* JADX INFO: renamed from: d */
        boolean mo39244d(AbstractC9122d abstractC9122d) {
            if (this.f34276b.length != abstractC9122d.mo39245f().length) {
                return false;
            }
            boolean z10 = true;
            int i10 = 0;
            while (true) {
                byte[] bArr = this.f34276b;
                if (i10 >= bArr.length) {
                    return z10;
                }
                z10 &= bArr[i10] == abstractC9122d.mo39245f()[i10];
                i10++;
            }
        }

        @Override // p570u5.AbstractC9122d
        /* JADX INFO: renamed from: f */
        byte[] mo39245f() {
            return this.f34276b;
        }
    }

    AbstractC9122d() {
    }

    /* JADX INFO: renamed from: e */
    static AbstractC9122d m39240e(byte[] bArr) {
        return new a(bArr);
    }

    /* JADX INFO: renamed from: a */
    public abstract byte[] mo39241a();

    /* JADX INFO: renamed from: b */
    public abstract int mo39242b();

    /* JADX INFO: renamed from: c */
    public abstract int mo39243c();

    /* JADX INFO: renamed from: d */
    abstract boolean mo39244d(AbstractC9122d abstractC9122d);

    public final boolean equals(Object obj) {
        if (obj instanceof AbstractC9122d) {
            AbstractC9122d abstractC9122d = (AbstractC9122d) obj;
            if (mo39243c() == abstractC9122d.mo39243c() && mo39244d(abstractC9122d)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    abstract byte[] mo39245f();

    public final int hashCode() {
        if (mo39243c() >= 32) {
            return mo39242b();
        }
        byte[] bArrMo39245f = mo39245f();
        int i10 = bArrMo39245f[0] & 255;
        for (int i11 = 1; i11 < bArrMo39245f.length; i11++) {
            i10 |= (bArrMo39245f[i11] & 255) << (i11 * 8);
        }
        return i10;
    }

    public final String toString() {
        byte[] bArrMo39245f = mo39245f();
        StringBuilder sb2 = new StringBuilder(bArrMo39245f.length * 2);
        for (byte b10 : bArrMo39245f) {
            char[] cArr = f34275a;
            sb2.append(cArr[(b10 >> 4) & 15]);
            sb2.append(cArr[b10 & 15]);
        }
        return sb2.toString();
    }
}
