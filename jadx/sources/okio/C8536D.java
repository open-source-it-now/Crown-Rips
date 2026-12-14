package okio;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import kotlin.collections.AbstractC7967j;
import kotlin.jvm.internal.Intrinsics;
import p323aa.AbstractC3245e;

/* JADX INFO: renamed from: okio.D */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8536D extends C8552k {

    /* JADX INFO: renamed from: f */
    private final transient byte[][] f32263f;

    /* JADX INFO: renamed from: i */
    private final transient int[] f32264i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8536D(byte[][] segments, int[] directory) {
        super(C8552k.f32289e.m37005h());
        Intrinsics.checkNotNullParameter(segments, "segments");
        Intrinsics.checkNotNullParameter(directory, "directory");
        this.f32263f = segments;
        this.f32264i = directory;
    }

    /* JADX INFO: renamed from: G */
    private final C8552k m36893G() {
        return new C8552k(mo36894B());
    }

    private final Object writeReplace() {
        C8552k c8552kM36893G = m36893G();
        Intrinsics.m34620e(c8552kM36893G, "null cannot be cast to non-null type java.lang.Object");
        return c8552kM36893G;
    }

    @Override // okio.C8552k
    /* JADX INFO: renamed from: B */
    public byte[] mo36894B() {
        byte[] bArr = new byte[m37013x()];
        int length = m36897F().length;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (i10 < length) {
            int i13 = m36896E()[length + i10];
            int i14 = m36896E()[i10];
            int i15 = i14 - i11;
            AbstractC7967j.m34409e(m36897F()[i10], bArr, i12, i13, i13 + i15);
            i12 += i15;
            i10++;
            i11 = i14;
        }
        return bArr;
    }

    @Override // okio.C8552k
    /* JADX INFO: renamed from: D */
    public void mo36895D(C8549h buffer, int i10, int i11) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        int i12 = i10 + i11;
        int iM12582b = AbstractC3245e.m12582b(this, i10);
        while (i10 < i12) {
            int i13 = iM12582b == 0 ? 0 : m36896E()[iM12582b - 1];
            int i14 = m36896E()[iM12582b] - i13;
            int i15 = m36896E()[m36897F().length + iM12582b];
            int iMin = Math.min(i12, i14 + i13) - i10;
            int i16 = i15 + (i10 - i13);
            C8534B c8534b = new C8534B(m36897F()[iM12582b], i16, i16 + iMin, true, false);
            C8534B c8534b2 = buffer.f32277a;
            if (c8534b2 == null) {
                c8534b.f32257g = c8534b;
                c8534b.f32256f = c8534b;
                buffer.f32277a = c8534b;
            } else {
                Intrinsics.m34619d(c8534b2);
                C8534B c8534b3 = c8534b2.f32257g;
                Intrinsics.m34619d(c8534b3);
                c8534b3.m36885c(c8534b);
            }
            i10 += iMin;
            iM12582b++;
        }
        buffer.m36953J1(buffer.size() + ((long) i11));
    }

    /* JADX INFO: renamed from: E */
    public final int[] m36896E() {
        return this.f32264i;
    }

    /* JADX INFO: renamed from: F */
    public final byte[][] m36897F() {
        return this.f32263f;
    }

    @Override // okio.C8552k
    /* JADX INFO: renamed from: b */
    public String mo36898b() {
        return m36893G().mo36898b();
    }

    @Override // okio.C8552k
    /* JADX INFO: renamed from: d */
    public C8552k mo36899d(String algorithm) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(algorithm, "algorithm");
        MessageDigest messageDigest = MessageDigest.getInstance(algorithm);
        int length = m36897F().length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            int i12 = m36896E()[length + i10];
            int i13 = m36896E()[i10];
            messageDigest.update(m36897F()[i10], i12, i13 - i11);
            i10++;
            i11 = i13;
        }
        byte[] bArrDigest = messageDigest.digest();
        Intrinsics.m34619d(bArrDigest);
        return new C8552k(bArrDigest);
    }

    @Override // okio.C8552k
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C8552k) {
            C8552k c8552k = (C8552k) obj;
            if (c8552k.m37013x() == m37013x() && mo36904r(0, c8552k, 0, m37013x())) {
                return true;
            }
        }
        return false;
    }

    @Override // okio.C8552k
    public int hashCode() {
        int iM37006j = m37006j();
        if (iM37006j != 0) {
            return iM37006j;
        }
        int length = m36897F().length;
        int i10 = 0;
        int i11 = 1;
        int i12 = 0;
        while (i10 < length) {
            int i13 = m36896E()[length + i10];
            int i14 = m36896E()[i10];
            byte[] bArr = m36897F()[i10];
            int i15 = (i14 - i12) + i13;
            while (i13 < i15) {
                i11 = (i11 * 31) + bArr[i13];
                i13++;
            }
            i10++;
            i12 = i14;
        }
        m37009t(i11);
        return i11;
    }

    @Override // okio.C8552k
    /* JADX INFO: renamed from: k */
    public int mo36900k() {
        return m36896E()[m36897F().length - 1];
    }

    @Override // okio.C8552k
    /* JADX INFO: renamed from: m */
    public String mo36901m() {
        return m36893G().mo36901m();
    }

    @Override // okio.C8552k
    /* JADX INFO: renamed from: n */
    public byte[] mo36902n() {
        return mo36894B();
    }

    @Override // okio.C8552k
    /* JADX INFO: renamed from: o */
    public byte mo36903o(int i10) {
        AbstractC8546e.m36922b(m36896E()[m36897F().length - 1], i10, 1L);
        int iM12582b = AbstractC3245e.m12582b(this, i10);
        return m36897F()[iM12582b][(i10 - (iM12582b == 0 ? 0 : m36896E()[iM12582b - 1])) + m36896E()[m36897F().length + iM12582b]];
    }

    @Override // okio.C8552k
    /* JADX INFO: renamed from: r */
    public boolean mo36904r(int i10, C8552k other, int i11, int i12) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (i10 < 0 || i10 > m37013x() - i12) {
            return false;
        }
        int i13 = i12 + i10;
        int iM12582b = AbstractC3245e.m12582b(this, i10);
        while (i10 < i13) {
            int i14 = iM12582b == 0 ? 0 : m36896E()[iM12582b - 1];
            int i15 = m36896E()[iM12582b] - i14;
            int i16 = m36896E()[m36897F().length + iM12582b];
            int iMin = Math.min(i13, i15 + i14) - i10;
            if (!other.mo36905s(i11, m36897F()[iM12582b], i16 + (i10 - i14), iMin)) {
                return false;
            }
            i11 += iMin;
            i10 += iMin;
            iM12582b++;
        }
        return true;
    }

    @Override // okio.C8552k
    /* JADX INFO: renamed from: s */
    public boolean mo36905s(int i10, byte[] other, int i11, int i12) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (i10 < 0 || i10 > m37013x() - i12 || i11 < 0 || i11 > other.length - i12) {
            return false;
        }
        int i13 = i12 + i10;
        int iM12582b = AbstractC3245e.m12582b(this, i10);
        while (i10 < i13) {
            int i14 = iM12582b == 0 ? 0 : m36896E()[iM12582b - 1];
            int i15 = m36896E()[iM12582b] - i14;
            int i16 = m36896E()[m36897F().length + iM12582b];
            int iMin = Math.min(i13, i15 + i14) - i10;
            if (!AbstractC8546e.m36921a(m36897F()[iM12582b], i16 + (i10 - i14), other, i11, iMin)) {
                return false;
            }
            i11 += iMin;
            i10 += iMin;
            iM12582b++;
        }
        return true;
    }

    @Override // okio.C8552k
    public String toString() {
        return m36893G().toString();
    }

    @Override // okio.C8552k
    /* JADX INFO: renamed from: z */
    public C8552k mo36906z() {
        return m36893G().mo36906z();
    }
}
