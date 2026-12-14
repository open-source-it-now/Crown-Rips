package p570u5;

import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import p607x5.AbstractC9329a;

/* JADX INFO: renamed from: u5.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C9127i extends AbstractC9119a implements Serializable {

    /* JADX INFO: renamed from: b */
    static final InterfaceC9123e f34278b = new C9127i(0);

    /* JADX INFO: renamed from: c */
    static final InterfaceC9123e f34279c = new C9127i(AbstractC9125g.f34277a);
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a */
    private final int f34280a;

    /* JADX INFO: renamed from: u5.i$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a extends AbstractC9121c {

        /* JADX INFO: renamed from: d */
        private long f34281d;

        /* JADX INFO: renamed from: e */
        private long f34282e;

        /* JADX INFO: renamed from: f */
        private int f34283f;

        a(int i10) {
            super(16);
            long j10 = i10;
            this.f34281d = j10;
            this.f34282e = j10;
            this.f34283f = 0;
        }

        /* JADX INFO: renamed from: k */
        private void m39250k(long j10, long j11) {
            long jM39252m = m39252m(j10) ^ this.f34281d;
            this.f34281d = jM39252m;
            long jRotateLeft = Long.rotateLeft(jM39252m, 27);
            long j12 = this.f34282e;
            this.f34281d = ((jRotateLeft + j12) * 5) + 1390208809;
            long jM39253n = m39253n(j11) ^ j12;
            this.f34282e = jM39253n;
            this.f34282e = ((Long.rotateLeft(jM39253n, 31) + this.f34281d) * 5) + 944331445;
        }

        /* JADX INFO: renamed from: l */
        private static long m39251l(long j10) {
            long j11 = (j10 ^ (j10 >>> 33)) * (-49064778989728563L);
            long j12 = (j11 ^ (j11 >>> 33)) * (-4265267296055464877L);
            return j12 ^ (j12 >>> 33);
        }

        /* JADX INFO: renamed from: m */
        private static long m39252m(long j10) {
            return Long.rotateLeft(j10 * (-8663945395140668459L), 31) * 5545529020109919103L;
        }

        /* JADX INFO: renamed from: n */
        private static long m39253n(long j10) {
            return Long.rotateLeft(j10 * 5545529020109919103L, 33) * (-8663945395140668459L);
        }

        @Override // p570u5.AbstractC9121c
        /* JADX INFO: renamed from: e */
        protected AbstractC9122d mo39237e() {
            long j10 = this.f34281d;
            int i10 = this.f34283f;
            long j11 = j10 ^ ((long) i10);
            long j12 = this.f34282e ^ ((long) i10);
            long j13 = j11 + j12;
            this.f34281d = j13;
            this.f34282e = j12 + j13;
            this.f34281d = m39251l(j13);
            long jM39251l = m39251l(this.f34282e);
            long j14 = this.f34281d + jM39251l;
            this.f34281d = j14;
            this.f34282e = jM39251l + j14;
            return AbstractC9122d.m39240e(ByteBuffer.wrap(new byte[16]).order(ByteOrder.LITTLE_ENDIAN).putLong(this.f34281d).putLong(this.f34282e).array());
        }

        @Override // p570u5.AbstractC9121c
        /* JADX INFO: renamed from: h */
        protected void mo39238h(ByteBuffer byteBuffer) {
            m39250k(byteBuffer.getLong(), byteBuffer.getLong());
            this.f34283f += 16;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // p570u5.AbstractC9121c
        /* JADX INFO: renamed from: i */
        protected void mo39239i(ByteBuffer byteBuffer) {
            long jM39867a;
            long jM39867a2;
            long jM39867a3;
            long jM39867a4;
            long jM39867a5;
            long jM39867a6;
            long jM39867a7;
            this.f34283f += byteBuffer.remaining();
            long jM39867a8 = 0;
            switch (byteBuffer.remaining()) {
                case 1:
                    jM39867a = 0;
                    jM39867a7 = jM39867a ^ ((long) AbstractC9329a.m39867a(byteBuffer.get(0)));
                    this.f34281d = m39252m(jM39867a7) ^ this.f34281d;
                    this.f34282e ^= m39253n(jM39867a8);
                    return;
                case 2:
                    jM39867a2 = 0;
                    jM39867a = jM39867a2 ^ (((long) AbstractC9329a.m39867a(byteBuffer.get(1))) << 8);
                    jM39867a7 = jM39867a ^ ((long) AbstractC9329a.m39867a(byteBuffer.get(0)));
                    this.f34281d = m39252m(jM39867a7) ^ this.f34281d;
                    this.f34282e ^= m39253n(jM39867a8);
                    return;
                case 3:
                    jM39867a3 = 0;
                    jM39867a2 = (((long) AbstractC9329a.m39867a(byteBuffer.get(2))) << 16) ^ jM39867a3;
                    jM39867a = jM39867a2 ^ (((long) AbstractC9329a.m39867a(byteBuffer.get(1))) << 8);
                    jM39867a7 = jM39867a ^ ((long) AbstractC9329a.m39867a(byteBuffer.get(0)));
                    this.f34281d = m39252m(jM39867a7) ^ this.f34281d;
                    this.f34282e ^= m39253n(jM39867a8);
                    return;
                case 4:
                    jM39867a4 = 0;
                    jM39867a3 = jM39867a4 ^ (((long) AbstractC9329a.m39867a(byteBuffer.get(3))) << 24);
                    jM39867a2 = (((long) AbstractC9329a.m39867a(byteBuffer.get(2))) << 16) ^ jM39867a3;
                    jM39867a = jM39867a2 ^ (((long) AbstractC9329a.m39867a(byteBuffer.get(1))) << 8);
                    jM39867a7 = jM39867a ^ ((long) AbstractC9329a.m39867a(byteBuffer.get(0)));
                    this.f34281d = m39252m(jM39867a7) ^ this.f34281d;
                    this.f34282e ^= m39253n(jM39867a8);
                    return;
                case 5:
                    jM39867a5 = 0;
                    jM39867a4 = jM39867a5 ^ (((long) AbstractC9329a.m39867a(byteBuffer.get(4))) << 32);
                    jM39867a3 = jM39867a4 ^ (((long) AbstractC9329a.m39867a(byteBuffer.get(3))) << 24);
                    jM39867a2 = (((long) AbstractC9329a.m39867a(byteBuffer.get(2))) << 16) ^ jM39867a3;
                    jM39867a = jM39867a2 ^ (((long) AbstractC9329a.m39867a(byteBuffer.get(1))) << 8);
                    jM39867a7 = jM39867a ^ ((long) AbstractC9329a.m39867a(byteBuffer.get(0)));
                    this.f34281d = m39252m(jM39867a7) ^ this.f34281d;
                    this.f34282e ^= m39253n(jM39867a8);
                    return;
                case 6:
                    jM39867a6 = 0;
                    jM39867a5 = (((long) AbstractC9329a.m39867a(byteBuffer.get(5))) << 40) ^ jM39867a6;
                    jM39867a4 = jM39867a5 ^ (((long) AbstractC9329a.m39867a(byteBuffer.get(4))) << 32);
                    jM39867a3 = jM39867a4 ^ (((long) AbstractC9329a.m39867a(byteBuffer.get(3))) << 24);
                    jM39867a2 = (((long) AbstractC9329a.m39867a(byteBuffer.get(2))) << 16) ^ jM39867a3;
                    jM39867a = jM39867a2 ^ (((long) AbstractC9329a.m39867a(byteBuffer.get(1))) << 8);
                    jM39867a7 = jM39867a ^ ((long) AbstractC9329a.m39867a(byteBuffer.get(0)));
                    this.f34281d = m39252m(jM39867a7) ^ this.f34281d;
                    this.f34282e ^= m39253n(jM39867a8);
                    return;
                case 7:
                    jM39867a6 = ((long) AbstractC9329a.m39867a(byteBuffer.get(6))) << 48;
                    jM39867a5 = (((long) AbstractC9329a.m39867a(byteBuffer.get(5))) << 40) ^ jM39867a6;
                    jM39867a4 = jM39867a5 ^ (((long) AbstractC9329a.m39867a(byteBuffer.get(4))) << 32);
                    jM39867a3 = jM39867a4 ^ (((long) AbstractC9329a.m39867a(byteBuffer.get(3))) << 24);
                    jM39867a2 = (((long) AbstractC9329a.m39867a(byteBuffer.get(2))) << 16) ^ jM39867a3;
                    jM39867a = jM39867a2 ^ (((long) AbstractC9329a.m39867a(byteBuffer.get(1))) << 8);
                    jM39867a7 = jM39867a ^ ((long) AbstractC9329a.m39867a(byteBuffer.get(0)));
                    this.f34281d = m39252m(jM39867a7) ^ this.f34281d;
                    this.f34282e ^= m39253n(jM39867a8);
                    return;
                case 8:
                    jM39867a7 = byteBuffer.getLong();
                    this.f34281d = m39252m(jM39867a7) ^ this.f34281d;
                    this.f34282e ^= m39253n(jM39867a8);
                    return;
                case 9:
                    jM39867a8 ^= (long) AbstractC9329a.m39867a(byteBuffer.get(8));
                    jM39867a7 = byteBuffer.getLong();
                    this.f34281d = m39252m(jM39867a7) ^ this.f34281d;
                    this.f34282e ^= m39253n(jM39867a8);
                    return;
                case 10:
                    jM39867a8 ^= ((long) AbstractC9329a.m39867a(byteBuffer.get(9))) << 8;
                    jM39867a8 ^= (long) AbstractC9329a.m39867a(byteBuffer.get(8));
                    jM39867a7 = byteBuffer.getLong();
                    this.f34281d = m39252m(jM39867a7) ^ this.f34281d;
                    this.f34282e ^= m39253n(jM39867a8);
                    return;
                case 11:
                    jM39867a8 ^= ((long) AbstractC9329a.m39867a(byteBuffer.get(10))) << 16;
                    jM39867a8 ^= ((long) AbstractC9329a.m39867a(byteBuffer.get(9))) << 8;
                    jM39867a8 ^= (long) AbstractC9329a.m39867a(byteBuffer.get(8));
                    jM39867a7 = byteBuffer.getLong();
                    this.f34281d = m39252m(jM39867a7) ^ this.f34281d;
                    this.f34282e ^= m39253n(jM39867a8);
                    return;
                case 12:
                    jM39867a8 ^= ((long) AbstractC9329a.m39867a(byteBuffer.get(11))) << 24;
                    jM39867a8 ^= ((long) AbstractC9329a.m39867a(byteBuffer.get(10))) << 16;
                    jM39867a8 ^= ((long) AbstractC9329a.m39867a(byteBuffer.get(9))) << 8;
                    jM39867a8 ^= (long) AbstractC9329a.m39867a(byteBuffer.get(8));
                    jM39867a7 = byteBuffer.getLong();
                    this.f34281d = m39252m(jM39867a7) ^ this.f34281d;
                    this.f34282e ^= m39253n(jM39867a8);
                    return;
                case 13:
                    jM39867a8 ^= ((long) AbstractC9329a.m39867a(byteBuffer.get(12))) << 32;
                    jM39867a8 ^= ((long) AbstractC9329a.m39867a(byteBuffer.get(11))) << 24;
                    jM39867a8 ^= ((long) AbstractC9329a.m39867a(byteBuffer.get(10))) << 16;
                    jM39867a8 ^= ((long) AbstractC9329a.m39867a(byteBuffer.get(9))) << 8;
                    jM39867a8 ^= (long) AbstractC9329a.m39867a(byteBuffer.get(8));
                    jM39867a7 = byteBuffer.getLong();
                    this.f34281d = m39252m(jM39867a7) ^ this.f34281d;
                    this.f34282e ^= m39253n(jM39867a8);
                    return;
                case 14:
                    jM39867a8 ^= ((long) AbstractC9329a.m39867a(byteBuffer.get(13))) << 40;
                    jM39867a8 ^= ((long) AbstractC9329a.m39867a(byteBuffer.get(12))) << 32;
                    jM39867a8 ^= ((long) AbstractC9329a.m39867a(byteBuffer.get(11))) << 24;
                    jM39867a8 ^= ((long) AbstractC9329a.m39867a(byteBuffer.get(10))) << 16;
                    jM39867a8 ^= ((long) AbstractC9329a.m39867a(byteBuffer.get(9))) << 8;
                    jM39867a8 ^= (long) AbstractC9329a.m39867a(byteBuffer.get(8));
                    jM39867a7 = byteBuffer.getLong();
                    this.f34281d = m39252m(jM39867a7) ^ this.f34281d;
                    this.f34282e ^= m39253n(jM39867a8);
                    return;
                case 15:
                    jM39867a8 = ((long) AbstractC9329a.m39867a(byteBuffer.get(14))) << 48;
                    jM39867a8 ^= ((long) AbstractC9329a.m39867a(byteBuffer.get(13))) << 40;
                    jM39867a8 ^= ((long) AbstractC9329a.m39867a(byteBuffer.get(12))) << 32;
                    jM39867a8 ^= ((long) AbstractC9329a.m39867a(byteBuffer.get(11))) << 24;
                    jM39867a8 ^= ((long) AbstractC9329a.m39867a(byteBuffer.get(10))) << 16;
                    jM39867a8 ^= ((long) AbstractC9329a.m39867a(byteBuffer.get(9))) << 8;
                    jM39867a8 ^= (long) AbstractC9329a.m39867a(byteBuffer.get(8));
                    jM39867a7 = byteBuffer.getLong();
                    this.f34281d = m39252m(jM39867a7) ^ this.f34281d;
                    this.f34282e ^= m39253n(jM39867a8);
                    return;
                default:
                    throw new AssertionError("Should never get here.");
            }
        }
    }

    C9127i(int i10) {
        this.f34280a = i10;
    }

    @Override // p570u5.InterfaceC9123e
    /* JADX INFO: renamed from: a */
    public InterfaceC9124f mo39246a() {
        return new a(this.f34280a);
    }

    public boolean equals(Object obj) {
        return (obj instanceof C9127i) && this.f34280a == ((C9127i) obj).f34280a;
    }

    public int hashCode() {
        return this.f34280a ^ C9127i.class.hashCode();
    }

    public String toString() {
        int i10 = this.f34280a;
        StringBuilder sb2 = new StringBuilder(32);
        sb2.append("Hashing.murmur3_128(");
        sb2.append(i10);
        sb2.append(")");
        return sb2.toString();
    }
}
