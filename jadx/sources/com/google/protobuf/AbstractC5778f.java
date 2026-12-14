package com.google.protobuf;

import com.google.android.gms.common.api.Api;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.google.protobuf.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC5778f {

    /* JADX INFO: renamed from: f */
    private static volatile int f22336f = 100;

    /* JADX INFO: renamed from: a */
    int f22337a;

    /* JADX INFO: renamed from: b */
    int f22338b;

    /* JADX INFO: renamed from: c */
    int f22339c;

    /* JADX INFO: renamed from: d */
    C5779g f22340d;

    /* JADX INFO: renamed from: e */
    private boolean f22341e;

    /* JADX INFO: renamed from: com.google.protobuf.f$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class b extends AbstractC5778f {

        /* JADX INFO: renamed from: g */
        private final byte[] f22342g;

        /* JADX INFO: renamed from: h */
        private final boolean f22343h;

        /* JADX INFO: renamed from: i */
        private int f22344i;

        /* JADX INFO: renamed from: j */
        private int f22345j;

        /* JADX INFO: renamed from: k */
        private int f22346k;

        /* JADX INFO: renamed from: l */
        private int f22347l;

        /* JADX INFO: renamed from: m */
        private int f22348m;

        /* JADX INFO: renamed from: n */
        private boolean f22349n;

        /* JADX INFO: renamed from: o */
        private int f22350o;

        /* JADX INFO: renamed from: O */
        private void m24857O() {
            int i10 = this.f22344i + this.f22345j;
            this.f22344i = i10;
            int i11 = i10 - this.f22347l;
            int i12 = this.f22350o;
            if (i11 <= i12) {
                this.f22345j = 0;
                return;
            }
            int i13 = i11 - i12;
            this.f22345j = i13;
            this.f22344i = i10 - i13;
        }

        /* JADX INFO: renamed from: Q */
        private void m24858Q() throws C5790r {
            if (this.f22344i - this.f22346k >= 10) {
                m24859R();
            } else {
                m24860S();
            }
        }

        /* JADX INFO: renamed from: R */
        private void m24859R() throws C5790r {
            for (int i10 = 0; i10 < 10; i10++) {
                byte[] bArr = this.f22342g;
                int i11 = this.f22346k;
                this.f22346k = i11 + 1;
                if (bArr[i11] >= 0) {
                    return;
                }
            }
            throw C5790r.m24968f();
        }

        /* JADX INFO: renamed from: S */
        private void m24860S() throws C5790r {
            for (int i10 = 0; i10 < 10; i10++) {
                if (m24861H() >= 0) {
                    return;
                }
            }
            throw C5790r.m24968f();
        }

        @Override // com.google.protobuf.AbstractC5778f
        /* JADX INFO: renamed from: A */
        public String mo24831A() throws C5790r {
            int iM24865L = m24865L();
            if (iM24865L > 0) {
                int i10 = this.f22344i;
                int i11 = this.f22346k;
                if (iM24865L <= i10 - i11) {
                    String str = new String(this.f22342g, i11, iM24865L, AbstractC5789q.f22389b);
                    this.f22346k += iM24865L;
                    return str;
                }
            }
            if (iM24865L == 0) {
                return "";
            }
            if (iM24865L < 0) {
                throw C5790r.m24969g();
            }
            throw C5790r.m24973m();
        }

        @Override // com.google.protobuf.AbstractC5778f
        /* JADX INFO: renamed from: B */
        public String mo24832B() throws C5790r {
            int iM24865L = m24865L();
            if (iM24865L > 0) {
                int i10 = this.f22344i;
                int i11 = this.f22346k;
                if (iM24865L <= i10 - i11) {
                    String strM24758e = AbstractC5775d0.m24758e(this.f22342g, i11, iM24865L);
                    this.f22346k += iM24865L;
                    return strM24758e;
                }
            }
            if (iM24865L == 0) {
                return "";
            }
            if (iM24865L <= 0) {
                throw C5790r.m24969g();
            }
            throw C5790r.m24973m();
        }

        @Override // com.google.protobuf.AbstractC5778f
        /* JADX INFO: renamed from: C */
        public int mo24833C() throws C5790r {
            if (mo24841f()) {
                this.f22348m = 0;
                return 0;
            }
            int iM24865L = m24865L();
            this.f22348m = iM24865L;
            if (AbstractC5777e0.m24820a(iM24865L) != 0) {
                return this.f22348m;
            }
            throw C5790r.m24965c();
        }

        @Override // com.google.protobuf.AbstractC5778f
        /* JADX INFO: renamed from: D */
        public int mo24834D() {
            return m24865L();
        }

        @Override // com.google.protobuf.AbstractC5778f
        /* JADX INFO: renamed from: E */
        public long mo24835E() {
            return m24866M();
        }

        @Override // com.google.protobuf.AbstractC5778f
        /* JADX INFO: renamed from: F */
        public boolean mo24836F(int i10) throws C5790r {
            int iM24821b = AbstractC5777e0.m24821b(i10);
            if (iM24821b == 0) {
                m24858Q();
                return true;
            }
            if (iM24821b == 1) {
                m24868P(8);
                return true;
            }
            if (iM24821b == 2) {
                m24868P(m24865L());
                return true;
            }
            if (iM24821b == 3) {
                m24837G();
                mo24838a(AbstractC5777e0.m24822c(AbstractC5777e0.m24820a(i10), 4));
                return true;
            }
            if (iM24821b == 4) {
                return false;
            }
            if (iM24821b != 5) {
                throw C5790r.m24967e();
            }
            m24868P(4);
            return true;
        }

        /* JADX INFO: renamed from: H */
        public byte m24861H() throws C5790r {
            int i10 = this.f22346k;
            if (i10 == this.f22344i) {
                throw C5790r.m24973m();
            }
            byte[] bArr = this.f22342g;
            this.f22346k = i10 + 1;
            return bArr[i10];
        }

        /* JADX INFO: renamed from: I */
        public byte[] m24862I(int i10) throws C5790r {
            if (i10 > 0) {
                int i11 = this.f22344i;
                int i12 = this.f22346k;
                if (i10 <= i11 - i12) {
                    int i13 = i10 + i12;
                    this.f22346k = i13;
                    return Arrays.copyOfRange(this.f22342g, i12, i13);
                }
            }
            if (i10 > 0) {
                throw C5790r.m24973m();
            }
            if (i10 == 0) {
                return AbstractC5789q.f22391d;
            }
            throw C5790r.m24969g();
        }

        /* JADX INFO: renamed from: J */
        public int m24863J() throws C5790r {
            int i10 = this.f22346k;
            if (this.f22344i - i10 < 4) {
                throw C5790r.m24973m();
            }
            byte[] bArr = this.f22342g;
            this.f22346k = i10 + 4;
            return (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16) | ((bArr[i10 + 3] & 255) << 24);
        }

        /* JADX INFO: renamed from: K */
        public long m24864K() throws C5790r {
            int i10 = this.f22346k;
            if (this.f22344i - i10 < 8) {
                throw C5790r.m24973m();
            }
            byte[] bArr = this.f22342g;
            this.f22346k = i10 + 8;
            return ((((long) bArr[i10 + 7]) & 255) << 56) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48);
        }

        /* JADX INFO: renamed from: L */
        public int m24865L() {
            int i10;
            int i11 = this.f22346k;
            int i12 = this.f22344i;
            if (i12 != i11) {
                byte[] bArr = this.f22342g;
                int i13 = i11 + 1;
                byte b10 = bArr[i11];
                if (b10 >= 0) {
                    this.f22346k = i13;
                    return b10;
                }
                if (i12 - i13 >= 9) {
                    int i14 = i11 + 2;
                    int i15 = (bArr[i13] << 7) ^ b10;
                    if (i15 < 0) {
                        i10 = i15 ^ (-128);
                    } else {
                        int i16 = i11 + 3;
                        int i17 = (bArr[i14] << 14) ^ i15;
                        if (i17 >= 0) {
                            i10 = i17 ^ 16256;
                        } else {
                            int i18 = i11 + 4;
                            int i19 = i17 ^ (bArr[i16] << 21);
                            if (i19 < 0) {
                                i10 = (-2080896) ^ i19;
                            } else {
                                i16 = i11 + 5;
                                byte b11 = bArr[i18];
                                int i20 = (i19 ^ (b11 << 28)) ^ 266354560;
                                if (b11 < 0) {
                                    i18 = i11 + 6;
                                    if (bArr[i16] < 0) {
                                        i16 = i11 + 7;
                                        if (bArr[i18] < 0) {
                                            i18 = i11 + 8;
                                            if (bArr[i16] < 0) {
                                                i16 = i11 + 9;
                                                if (bArr[i18] < 0) {
                                                    int i21 = i11 + 10;
                                                    if (bArr[i16] >= 0) {
                                                        i14 = i21;
                                                        i10 = i20;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i10 = i20;
                                }
                                i10 = i20;
                            }
                            i14 = i18;
                        }
                        i14 = i16;
                    }
                    this.f22346k = i14;
                    return i10;
                }
            }
            return (int) m24867N();
        }

        /* JADX INFO: renamed from: M */
        public long m24866M() {
            long j10;
            long j11;
            long j12;
            int i10 = this.f22346k;
            int i11 = this.f22344i;
            if (i11 != i10) {
                byte[] bArr = this.f22342g;
                int i12 = i10 + 1;
                byte b10 = bArr[i10];
                if (b10 >= 0) {
                    this.f22346k = i12;
                    return b10;
                }
                if (i11 - i12 >= 9) {
                    int i13 = i10 + 2;
                    int i14 = (bArr[i12] << 7) ^ b10;
                    if (i14 < 0) {
                        j10 = i14 ^ (-128);
                    } else {
                        int i15 = i10 + 3;
                        int i16 = (bArr[i13] << 14) ^ i14;
                        if (i16 >= 0) {
                            j10 = i16 ^ 16256;
                            i13 = i15;
                        } else {
                            int i17 = i10 + 4;
                            int i18 = i16 ^ (bArr[i15] << 21);
                            if (i18 < 0) {
                                long j13 = (-2080896) ^ i18;
                                i13 = i17;
                                j10 = j13;
                            } else {
                                long j14 = i18;
                                i13 = i10 + 5;
                                long j15 = j14 ^ (((long) bArr[i17]) << 28);
                                if (j15 >= 0) {
                                    j12 = 266354560;
                                } else {
                                    int i19 = i10 + 6;
                                    long j16 = j15 ^ (((long) bArr[i13]) << 35);
                                    if (j16 < 0) {
                                        j11 = -34093383808L;
                                    } else {
                                        i13 = i10 + 7;
                                        j15 = j16 ^ (((long) bArr[i19]) << 42);
                                        if (j15 >= 0) {
                                            j12 = 4363953127296L;
                                        } else {
                                            i19 = i10 + 8;
                                            j16 = j15 ^ (((long) bArr[i13]) << 49);
                                            if (j16 < 0) {
                                                j11 = -558586000294016L;
                                            } else {
                                                i13 = i10 + 9;
                                                long j17 = (j16 ^ (((long) bArr[i19]) << 56)) ^ 71499008037633920L;
                                                if (j17 < 0) {
                                                    int i20 = i10 + 10;
                                                    if (bArr[i13] >= 0) {
                                                        i13 = i20;
                                                    }
                                                }
                                                j10 = j17;
                                            }
                                        }
                                    }
                                    j10 = j16 ^ j11;
                                    i13 = i19;
                                }
                                j10 = j15 ^ j12;
                            }
                        }
                    }
                    this.f22346k = i13;
                    return j10;
                }
            }
            return m24867N();
        }

        /* JADX INFO: renamed from: N */
        long m24867N() throws C5790r {
            long j10 = 0;
            for (int i10 = 0; i10 < 64; i10 += 7) {
                byte bM24861H = m24861H();
                j10 |= ((long) (bM24861H & 127)) << i10;
                if ((bM24861H & 128) == 0) {
                    return j10;
                }
            }
            throw C5790r.m24968f();
        }

        /* JADX INFO: renamed from: P */
        public void m24868P(int i10) throws C5790r {
            if (i10 >= 0) {
                int i11 = this.f22344i;
                int i12 = this.f22346k;
                if (i10 <= i11 - i12) {
                    this.f22346k = i12 + i10;
                    return;
                }
            }
            if (i10 >= 0) {
                throw C5790r.m24973m();
            }
            throw C5790r.m24969g();
        }

        @Override // com.google.protobuf.AbstractC5778f
        /* JADX INFO: renamed from: a */
        public void mo24838a(int i10) throws C5790r {
            if (this.f22348m != i10) {
                throw C5790r.m24964b();
            }
        }

        @Override // com.google.protobuf.AbstractC5778f
        /* JADX INFO: renamed from: e */
        public int mo24840e() {
            return this.f22346k - this.f22347l;
        }

        @Override // com.google.protobuf.AbstractC5778f
        /* JADX INFO: renamed from: f */
        public boolean mo24841f() {
            return this.f22346k == this.f22344i;
        }

        @Override // com.google.protobuf.AbstractC5778f
        /* JADX INFO: renamed from: l */
        public void mo24842l(int i10) {
            this.f22350o = i10;
            m24857O();
        }

        @Override // com.google.protobuf.AbstractC5778f
        /* JADX INFO: renamed from: m */
        public int mo24843m(int i10) throws C5790r {
            if (i10 < 0) {
                throw C5790r.m24969g();
            }
            int iMo24840e = i10 + mo24840e();
            if (iMo24840e < 0) {
                throw C5790r.m24970h();
            }
            int i11 = this.f22350o;
            if (iMo24840e > i11) {
                throw C5790r.m24973m();
            }
            this.f22350o = iMo24840e;
            m24857O();
            return i11;
        }

        @Override // com.google.protobuf.AbstractC5778f
        /* JADX INFO: renamed from: n */
        public boolean mo24844n() {
            return m24866M() != 0;
        }

        @Override // com.google.protobuf.AbstractC5778f
        /* JADX INFO: renamed from: o */
        public AbstractC5776e mo24845o() {
            int iM24865L = m24865L();
            if (iM24865L > 0) {
                int i10 = this.f22344i;
                int i11 = this.f22346k;
                if (iM24865L <= i10 - i11) {
                    AbstractC5776e abstractC5776eM24794D = (this.f22343h && this.f22349n) ? AbstractC5776e.m24794D(this.f22342g, i11, iM24865L) : AbstractC5776e.m24799g(this.f22342g, i11, iM24865L);
                    this.f22346k += iM24865L;
                    return abstractC5776eM24794D;
                }
            }
            return iM24865L == 0 ? AbstractC5776e.f22290b : AbstractC5776e.m24793C(m24862I(iM24865L));
        }

        @Override // com.google.protobuf.AbstractC5778f
        /* JADX INFO: renamed from: p */
        public double mo24846p() {
            return Double.longBitsToDouble(m24864K());
        }

        @Override // com.google.protobuf.AbstractC5778f
        /* JADX INFO: renamed from: q */
        public int mo24847q() {
            return m24865L();
        }

        @Override // com.google.protobuf.AbstractC5778f
        /* JADX INFO: renamed from: r */
        public int mo24848r() {
            return m24863J();
        }

        @Override // com.google.protobuf.AbstractC5778f
        /* JADX INFO: renamed from: s */
        public long mo24849s() {
            return m24864K();
        }

        @Override // com.google.protobuf.AbstractC5778f
        /* JADX INFO: renamed from: t */
        public float mo24850t() {
            return Float.intBitsToFloat(m24863J());
        }

        @Override // com.google.protobuf.AbstractC5778f
        /* JADX INFO: renamed from: u */
        public int mo24851u() {
            return m24865L();
        }

        @Override // com.google.protobuf.AbstractC5778f
        /* JADX INFO: renamed from: v */
        public long mo24852v() {
            return m24866M();
        }

        @Override // com.google.protobuf.AbstractC5778f
        /* JADX INFO: renamed from: w */
        public int mo24853w() {
            return m24863J();
        }

        @Override // com.google.protobuf.AbstractC5778f
        /* JADX INFO: renamed from: x */
        public long mo24854x() {
            return m24864K();
        }

        @Override // com.google.protobuf.AbstractC5778f
        /* JADX INFO: renamed from: y */
        public int mo24855y() {
            return AbstractC5778f.m24824c(m24865L());
        }

        @Override // com.google.protobuf.AbstractC5778f
        /* JADX INFO: renamed from: z */
        public long mo24856z() {
            return AbstractC5778f.m24825d(m24866M());
        }

        private b(byte[] bArr, int i10, int i11, boolean z10) {
            super();
            this.f22350o = Api.BaseClientBuilder.API_PRIORITY_OTHER;
            this.f22342g = bArr;
            this.f22344i = i11 + i10;
            this.f22346k = i10;
            this.f22347l = i10;
            this.f22343h = z10;
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.f$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class c extends AbstractC5778f {

        /* JADX INFO: renamed from: g */
        private final InputStream f22351g;

        /* JADX INFO: renamed from: h */
        private final byte[] f22352h;

        /* JADX INFO: renamed from: i */
        private int f22353i;

        /* JADX INFO: renamed from: j */
        private int f22354j;

        /* JADX INFO: renamed from: k */
        private int f22355k;

        /* JADX INFO: renamed from: l */
        private int f22356l;

        /* JADX INFO: renamed from: m */
        private int f22357m;

        /* JADX INFO: renamed from: n */
        private int f22358n;

        /* JADX INFO: renamed from: H */
        private static int m24869H(InputStream inputStream) throws C5790r {
            try {
                return inputStream.available();
            } catch (C5790r e10) {
                e10.m24975j();
                throw e10;
            }
        }

        /* JADX INFO: renamed from: I */
        private static int m24870I(InputStream inputStream, byte[] bArr, int i10, int i11) throws C5790r {
            try {
                return inputStream.read(bArr, i10, i11);
            } catch (C5790r e10) {
                e10.m24975j();
                throw e10;
            }
        }

        /* JADX INFO: renamed from: J */
        private AbstractC5776e m24871J(int i10) throws IOException {
            byte[] bArrM24873M = m24873M(i10);
            if (bArrM24873M != null) {
                return AbstractC5776e.m24798f(bArrM24873M);
            }
            int i11 = this.f22355k;
            int i12 = this.f22353i;
            int length = i12 - i11;
            this.f22357m += i12;
            this.f22355k = 0;
            this.f22353i = 0;
            List<byte[]> listM24874N = m24874N(i10 - length);
            byte[] bArr = new byte[i10];
            System.arraycopy(this.f22352h, i11, bArr, 0, length);
            for (byte[] bArr2 : listM24874N) {
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return AbstractC5776e.m24793C(bArr);
        }

        /* JADX INFO: renamed from: L */
        private byte[] m24872L(int i10, boolean z10) throws IOException {
            byte[] bArrM24873M = m24873M(i10);
            if (bArrM24873M != null) {
                return z10 ? (byte[]) bArrM24873M.clone() : bArrM24873M;
            }
            int i11 = this.f22355k;
            int i12 = this.f22353i;
            int length = i12 - i11;
            this.f22357m += i12;
            this.f22355k = 0;
            this.f22353i = 0;
            List<byte[]> listM24874N = m24874N(i10 - length);
            byte[] bArr = new byte[i10];
            System.arraycopy(this.f22352h, i11, bArr, 0, length);
            for (byte[] bArr2 : listM24874N) {
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return bArr;
        }

        /* JADX INFO: renamed from: M */
        private byte[] m24873M(int i10) throws C5790r {
            if (i10 == 0) {
                return AbstractC5789q.f22391d;
            }
            if (i10 < 0) {
                throw C5790r.m24969g();
            }
            int i11 = this.f22357m;
            int i12 = this.f22355k;
            int i13 = i11 + i12 + i10;
            if (i13 - this.f22339c > 0) {
                throw C5790r.m24972l();
            }
            int i14 = this.f22358n;
            if (i13 > i14) {
                m24889W((i14 - i11) - i12);
                throw C5790r.m24973m();
            }
            int i15 = this.f22353i - i12;
            int i16 = i10 - i15;
            if (i16 >= 4096 && i16 > m24869H(this.f22351g)) {
                return null;
            }
            byte[] bArr = new byte[i10];
            System.arraycopy(this.f22352h, this.f22355k, bArr, 0, i15);
            this.f22357m += this.f22353i;
            this.f22355k = 0;
            this.f22353i = 0;
            while (i15 < i10) {
                int iM24870I = m24870I(this.f22351g, bArr, i15, i10 - i15);
                if (iM24870I == -1) {
                    throw C5790r.m24973m();
                }
                this.f22357m += iM24870I;
                i15 += iM24870I;
            }
            return bArr;
        }

        /* JADX INFO: renamed from: N */
        private List m24874N(int i10) throws IOException {
            ArrayList arrayList = new ArrayList();
            while (i10 > 0) {
                int iMin = Math.min(i10, 4096);
                byte[] bArr = new byte[iMin];
                int i11 = 0;
                while (i11 < iMin) {
                    int i12 = this.f22351g.read(bArr, i11, iMin - i11);
                    if (i12 == -1) {
                        throw C5790r.m24973m();
                    }
                    this.f22357m += i12;
                    i11 += i12;
                }
                i10 -= iMin;
                arrayList.add(bArr);
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: T */
        private void m24875T() {
            int i10 = this.f22353i + this.f22354j;
            this.f22353i = i10;
            int i11 = this.f22357m + i10;
            int i12 = this.f22358n;
            if (i11 <= i12) {
                this.f22354j = 0;
                return;
            }
            int i13 = i11 - i12;
            this.f22354j = i13;
            this.f22353i = i10 - i13;
        }

        /* JADX INFO: renamed from: U */
        private void m24876U(int i10) throws C5790r {
            if (m24882b0(i10)) {
                return;
            }
            if (i10 <= (this.f22339c - this.f22357m) - this.f22355k) {
                throw C5790r.m24973m();
            }
            throw C5790r.m24972l();
        }

        /* JADX INFO: renamed from: V */
        private static long m24877V(InputStream inputStream, long j10) throws C5790r {
            try {
                return inputStream.skip(j10);
            } catch (C5790r e10) {
                e10.m24975j();
                throw e10;
            }
        }

        /* JADX INFO: renamed from: X */
        private void m24878X(int i10) throws C5790r {
            if (i10 < 0) {
                throw C5790r.m24969g();
            }
            int i11 = this.f22357m;
            int i12 = this.f22355k;
            int i13 = i11 + i12 + i10;
            int i14 = this.f22358n;
            if (i13 > i14) {
                m24889W((i14 - i11) - i12);
                throw C5790r.m24973m();
            }
            this.f22357m = i11 + i12;
            int i15 = this.f22353i - i12;
            this.f22353i = 0;
            this.f22355k = 0;
            while (i15 < i10) {
                try {
                    long j10 = i10 - i15;
                    long jM24877V = m24877V(this.f22351g, j10);
                    if (jM24877V < 0 || jM24877V > j10) {
                        throw new IllegalStateException(this.f22351g.getClass() + "#skip returned invalid result: " + jM24877V + "\nThe InputStream implementation is buggy.");
                    }
                    if (jM24877V == 0) {
                        break;
                    } else {
                        i15 += (int) jM24877V;
                    }
                } catch (Throwable th) {
                    this.f22357m += i15;
                    m24875T();
                    throw th;
                }
            }
            this.f22357m += i15;
            m24875T();
            if (i15 >= i10) {
                return;
            }
            int i16 = this.f22353i;
            int i17 = i16 - this.f22355k;
            this.f22355k = i16;
            m24876U(1);
            while (true) {
                int i18 = i10 - i17;
                int i19 = this.f22353i;
                if (i18 <= i19) {
                    this.f22355k = i18;
                    return;
                } else {
                    i17 += i19;
                    this.f22355k = i19;
                    m24876U(1);
                }
            }
        }

        /* JADX INFO: renamed from: Y */
        private void m24879Y() throws C5790r {
            if (this.f22353i - this.f22355k >= 10) {
                m24880Z();
            } else {
                m24881a0();
            }
        }

        /* JADX INFO: renamed from: Z */
        private void m24880Z() throws C5790r {
            for (int i10 = 0; i10 < 10; i10++) {
                byte[] bArr = this.f22352h;
                int i11 = this.f22355k;
                this.f22355k = i11 + 1;
                if (bArr[i11] >= 0) {
                    return;
                }
            }
            throw C5790r.m24968f();
        }

        /* JADX INFO: renamed from: a0 */
        private void m24881a0() throws C5790r {
            for (int i10 = 0; i10 < 10; i10++) {
                if (m24883K() >= 0) {
                    return;
                }
            }
            throw C5790r.m24968f();
        }

        /* JADX INFO: renamed from: b0 */
        private boolean m24882b0(int i10) throws C5790r {
            int i11 = this.f22355k;
            int i12 = i11 + i10;
            int i13 = this.f22353i;
            if (i12 <= i13) {
                throw new IllegalStateException("refillBuffer() called when " + i10 + " bytes were already available in buffer");
            }
            int i14 = this.f22339c;
            int i15 = this.f22357m;
            if (i10 > (i14 - i15) - i11 || i15 + i11 + i10 > this.f22358n) {
                return false;
            }
            if (i11 > 0) {
                if (i13 > i11) {
                    byte[] bArr = this.f22352h;
                    System.arraycopy(bArr, i11, bArr, 0, i13 - i11);
                }
                this.f22357m += i11;
                this.f22353i -= i11;
                this.f22355k = 0;
            }
            InputStream inputStream = this.f22351g;
            byte[] bArr2 = this.f22352h;
            int i16 = this.f22353i;
            int iM24870I = m24870I(inputStream, bArr2, i16, Math.min(bArr2.length - i16, (this.f22339c - this.f22357m) - i16));
            if (iM24870I == 0 || iM24870I < -1 || iM24870I > this.f22352h.length) {
                throw new IllegalStateException(this.f22351g.getClass() + "#read(byte[]) returned invalid result: " + iM24870I + "\nThe InputStream implementation is buggy.");
            }
            if (iM24870I <= 0) {
                return false;
            }
            this.f22353i += iM24870I;
            m24875T();
            if (this.f22353i >= i10) {
                return true;
            }
            return m24882b0(i10);
        }

        @Override // com.google.protobuf.AbstractC5778f
        /* JADX INFO: renamed from: A */
        public String mo24831A() throws C5790r {
            int iM24886Q = m24886Q();
            if (iM24886Q > 0) {
                int i10 = this.f22353i;
                int i11 = this.f22355k;
                if (iM24886Q <= i10 - i11) {
                    String str = new String(this.f22352h, i11, iM24886Q, AbstractC5789q.f22389b);
                    this.f22355k += iM24886Q;
                    return str;
                }
            }
            if (iM24886Q == 0) {
                return "";
            }
            if (iM24886Q < 0) {
                throw C5790r.m24969g();
            }
            if (iM24886Q > this.f22353i) {
                return new String(m24872L(iM24886Q, false), AbstractC5789q.f22389b);
            }
            m24876U(iM24886Q);
            String str2 = new String(this.f22352h, this.f22355k, iM24886Q, AbstractC5789q.f22389b);
            this.f22355k += iM24886Q;
            return str2;
        }

        @Override // com.google.protobuf.AbstractC5778f
        /* JADX INFO: renamed from: B */
        public String mo24832B() throws IOException {
            byte[] bArrM24872L;
            int iM24886Q = m24886Q();
            int i10 = this.f22355k;
            int i11 = this.f22353i;
            if (iM24886Q <= i11 - i10 && iM24886Q > 0) {
                bArrM24872L = this.f22352h;
                this.f22355k = i10 + iM24886Q;
            } else {
                if (iM24886Q == 0) {
                    return "";
                }
                if (iM24886Q < 0) {
                    throw C5790r.m24969g();
                }
                i10 = 0;
                if (iM24886Q <= i11) {
                    m24876U(iM24886Q);
                    bArrM24872L = this.f22352h;
                    this.f22355k = iM24886Q;
                } else {
                    bArrM24872L = m24872L(iM24886Q, false);
                }
            }
            return AbstractC5775d0.m24758e(bArrM24872L, i10, iM24886Q);
        }

        @Override // com.google.protobuf.AbstractC5778f
        /* JADX INFO: renamed from: C */
        public int mo24833C() throws C5790r {
            if (mo24841f()) {
                this.f22356l = 0;
                return 0;
            }
            int iM24886Q = m24886Q();
            this.f22356l = iM24886Q;
            if (AbstractC5777e0.m24820a(iM24886Q) != 0) {
                return this.f22356l;
            }
            throw C5790r.m24965c();
        }

        @Override // com.google.protobuf.AbstractC5778f
        /* JADX INFO: renamed from: D */
        public int mo24834D() {
            return m24886Q();
        }

        @Override // com.google.protobuf.AbstractC5778f
        /* JADX INFO: renamed from: E */
        public long mo24835E() {
            return m24887R();
        }

        @Override // com.google.protobuf.AbstractC5778f
        /* JADX INFO: renamed from: F */
        public boolean mo24836F(int i10) throws C5790r {
            int iM24821b = AbstractC5777e0.m24821b(i10);
            if (iM24821b == 0) {
                m24879Y();
                return true;
            }
            if (iM24821b == 1) {
                m24889W(8);
                return true;
            }
            if (iM24821b == 2) {
                m24889W(m24886Q());
                return true;
            }
            if (iM24821b == 3) {
                m24837G();
                mo24838a(AbstractC5777e0.m24822c(AbstractC5777e0.m24820a(i10), 4));
                return true;
            }
            if (iM24821b == 4) {
                return false;
            }
            if (iM24821b != 5) {
                throw C5790r.m24967e();
            }
            m24889W(4);
            return true;
        }

        /* JADX INFO: renamed from: K */
        public byte m24883K() throws C5790r {
            if (this.f22355k == this.f22353i) {
                m24876U(1);
            }
            byte[] bArr = this.f22352h;
            int i10 = this.f22355k;
            this.f22355k = i10 + 1;
            return bArr[i10];
        }

        /* JADX INFO: renamed from: O */
        public int m24884O() throws C5790r {
            int i10 = this.f22355k;
            if (this.f22353i - i10 < 4) {
                m24876U(4);
                i10 = this.f22355k;
            }
            byte[] bArr = this.f22352h;
            this.f22355k = i10 + 4;
            return (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16) | ((bArr[i10 + 3] & 255) << 24);
        }

        /* JADX INFO: renamed from: P */
        public long m24885P() throws C5790r {
            int i10 = this.f22355k;
            if (this.f22353i - i10 < 8) {
                m24876U(8);
                i10 = this.f22355k;
            }
            byte[] bArr = this.f22352h;
            this.f22355k = i10 + 8;
            return ((((long) bArr[i10 + 7]) & 255) << 56) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48);
        }

        /* JADX INFO: renamed from: Q */
        public int m24886Q() {
            int i10;
            int i11 = this.f22355k;
            int i12 = this.f22353i;
            if (i12 != i11) {
                byte[] bArr = this.f22352h;
                int i13 = i11 + 1;
                byte b10 = bArr[i11];
                if (b10 >= 0) {
                    this.f22355k = i13;
                    return b10;
                }
                if (i12 - i13 >= 9) {
                    int i14 = i11 + 2;
                    int i15 = (bArr[i13] << 7) ^ b10;
                    if (i15 < 0) {
                        i10 = i15 ^ (-128);
                    } else {
                        int i16 = i11 + 3;
                        int i17 = (bArr[i14] << 14) ^ i15;
                        if (i17 >= 0) {
                            i10 = i17 ^ 16256;
                        } else {
                            int i18 = i11 + 4;
                            int i19 = i17 ^ (bArr[i16] << 21);
                            if (i19 < 0) {
                                i10 = (-2080896) ^ i19;
                            } else {
                                i16 = i11 + 5;
                                byte b11 = bArr[i18];
                                int i20 = (i19 ^ (b11 << 28)) ^ 266354560;
                                if (b11 < 0) {
                                    i18 = i11 + 6;
                                    if (bArr[i16] < 0) {
                                        i16 = i11 + 7;
                                        if (bArr[i18] < 0) {
                                            i18 = i11 + 8;
                                            if (bArr[i16] < 0) {
                                                i16 = i11 + 9;
                                                if (bArr[i18] < 0) {
                                                    int i21 = i11 + 10;
                                                    if (bArr[i16] >= 0) {
                                                        i14 = i21;
                                                        i10 = i20;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i10 = i20;
                                }
                                i10 = i20;
                            }
                            i14 = i18;
                        }
                        i14 = i16;
                    }
                    this.f22355k = i14;
                    return i10;
                }
            }
            return (int) m24888S();
        }

        /* JADX INFO: renamed from: R */
        public long m24887R() {
            long j10;
            long j11;
            long j12;
            int i10 = this.f22355k;
            int i11 = this.f22353i;
            if (i11 != i10) {
                byte[] bArr = this.f22352h;
                int i12 = i10 + 1;
                byte b10 = bArr[i10];
                if (b10 >= 0) {
                    this.f22355k = i12;
                    return b10;
                }
                if (i11 - i12 >= 9) {
                    int i13 = i10 + 2;
                    int i14 = (bArr[i12] << 7) ^ b10;
                    if (i14 < 0) {
                        j10 = i14 ^ (-128);
                    } else {
                        int i15 = i10 + 3;
                        int i16 = (bArr[i13] << 14) ^ i14;
                        if (i16 >= 0) {
                            j10 = i16 ^ 16256;
                            i13 = i15;
                        } else {
                            int i17 = i10 + 4;
                            int i18 = i16 ^ (bArr[i15] << 21);
                            if (i18 < 0) {
                                long j13 = (-2080896) ^ i18;
                                i13 = i17;
                                j10 = j13;
                            } else {
                                long j14 = i18;
                                i13 = i10 + 5;
                                long j15 = j14 ^ (((long) bArr[i17]) << 28);
                                if (j15 >= 0) {
                                    j12 = 266354560;
                                } else {
                                    int i19 = i10 + 6;
                                    long j16 = j15 ^ (((long) bArr[i13]) << 35);
                                    if (j16 < 0) {
                                        j11 = -34093383808L;
                                    } else {
                                        i13 = i10 + 7;
                                        j15 = j16 ^ (((long) bArr[i19]) << 42);
                                        if (j15 >= 0) {
                                            j12 = 4363953127296L;
                                        } else {
                                            i19 = i10 + 8;
                                            j16 = j15 ^ (((long) bArr[i13]) << 49);
                                            if (j16 < 0) {
                                                j11 = -558586000294016L;
                                            } else {
                                                i13 = i10 + 9;
                                                long j17 = (j16 ^ (((long) bArr[i19]) << 56)) ^ 71499008037633920L;
                                                if (j17 < 0) {
                                                    int i20 = i10 + 10;
                                                    if (bArr[i13] >= 0) {
                                                        i13 = i20;
                                                    }
                                                }
                                                j10 = j17;
                                            }
                                        }
                                    }
                                    j10 = j16 ^ j11;
                                    i13 = i19;
                                }
                                j10 = j15 ^ j12;
                            }
                        }
                    }
                    this.f22355k = i13;
                    return j10;
                }
            }
            return m24888S();
        }

        /* JADX INFO: renamed from: S */
        long m24888S() throws C5790r {
            long j10 = 0;
            for (int i10 = 0; i10 < 64; i10 += 7) {
                byte bM24883K = m24883K();
                j10 |= ((long) (bM24883K & 127)) << i10;
                if ((bM24883K & 128) == 0) {
                    return j10;
                }
            }
            throw C5790r.m24968f();
        }

        /* JADX INFO: renamed from: W */
        public void m24889W(int i10) throws C5790r {
            int i11 = this.f22353i;
            int i12 = this.f22355k;
            if (i10 > i11 - i12 || i10 < 0) {
                m24878X(i10);
            } else {
                this.f22355k = i12 + i10;
            }
        }

        @Override // com.google.protobuf.AbstractC5778f
        /* JADX INFO: renamed from: a */
        public void mo24838a(int i10) throws C5790r {
            if (this.f22356l != i10) {
                throw C5790r.m24964b();
            }
        }

        @Override // com.google.protobuf.AbstractC5778f
        /* JADX INFO: renamed from: e */
        public int mo24840e() {
            return this.f22357m + this.f22355k;
        }

        @Override // com.google.protobuf.AbstractC5778f
        /* JADX INFO: renamed from: f */
        public boolean mo24841f() {
            return this.f22355k == this.f22353i && !m24882b0(1);
        }

        @Override // com.google.protobuf.AbstractC5778f
        /* JADX INFO: renamed from: l */
        public void mo24842l(int i10) {
            this.f22358n = i10;
            m24875T();
        }

        @Override // com.google.protobuf.AbstractC5778f
        /* JADX INFO: renamed from: m */
        public int mo24843m(int i10) throws C5790r {
            if (i10 < 0) {
                throw C5790r.m24969g();
            }
            int i11 = i10 + this.f22357m + this.f22355k;
            int i12 = this.f22358n;
            if (i11 > i12) {
                throw C5790r.m24973m();
            }
            this.f22358n = i11;
            m24875T();
            return i12;
        }

        @Override // com.google.protobuf.AbstractC5778f
        /* JADX INFO: renamed from: n */
        public boolean mo24844n() {
            return m24887R() != 0;
        }

        @Override // com.google.protobuf.AbstractC5778f
        /* JADX INFO: renamed from: o */
        public AbstractC5776e mo24845o() throws C5790r {
            int iM24886Q = m24886Q();
            int i10 = this.f22353i;
            int i11 = this.f22355k;
            if (iM24886Q <= i10 - i11 && iM24886Q > 0) {
                AbstractC5776e abstractC5776eM24799g = AbstractC5776e.m24799g(this.f22352h, i11, iM24886Q);
                this.f22355k += iM24886Q;
                return abstractC5776eM24799g;
            }
            if (iM24886Q == 0) {
                return AbstractC5776e.f22290b;
            }
            if (iM24886Q >= 0) {
                return m24871J(iM24886Q);
            }
            throw C5790r.m24969g();
        }

        @Override // com.google.protobuf.AbstractC5778f
        /* JADX INFO: renamed from: p */
        public double mo24846p() {
            return Double.longBitsToDouble(m24885P());
        }

        @Override // com.google.protobuf.AbstractC5778f
        /* JADX INFO: renamed from: q */
        public int mo24847q() {
            return m24886Q();
        }

        @Override // com.google.protobuf.AbstractC5778f
        /* JADX INFO: renamed from: r */
        public int mo24848r() {
            return m24884O();
        }

        @Override // com.google.protobuf.AbstractC5778f
        /* JADX INFO: renamed from: s */
        public long mo24849s() {
            return m24885P();
        }

        @Override // com.google.protobuf.AbstractC5778f
        /* JADX INFO: renamed from: t */
        public float mo24850t() {
            return Float.intBitsToFloat(m24884O());
        }

        @Override // com.google.protobuf.AbstractC5778f
        /* JADX INFO: renamed from: u */
        public int mo24851u() {
            return m24886Q();
        }

        @Override // com.google.protobuf.AbstractC5778f
        /* JADX INFO: renamed from: v */
        public long mo24852v() {
            return m24887R();
        }

        @Override // com.google.protobuf.AbstractC5778f
        /* JADX INFO: renamed from: w */
        public int mo24853w() {
            return m24884O();
        }

        @Override // com.google.protobuf.AbstractC5778f
        /* JADX INFO: renamed from: x */
        public long mo24854x() {
            return m24885P();
        }

        @Override // com.google.protobuf.AbstractC5778f
        /* JADX INFO: renamed from: y */
        public int mo24855y() {
            return AbstractC5778f.m24824c(m24886Q());
        }

        @Override // com.google.protobuf.AbstractC5778f
        /* JADX INFO: renamed from: z */
        public long mo24856z() {
            return AbstractC5778f.m24825d(m24887R());
        }

        private c(InputStream inputStream, int i10) {
            super();
            this.f22358n = Api.BaseClientBuilder.API_PRIORITY_OTHER;
            AbstractC5789q.m24955b(inputStream, "input");
            this.f22351g = inputStream;
            this.f22352h = new byte[i10];
            this.f22353i = 0;
            this.f22355k = 0;
            this.f22357m = 0;
        }
    }

    /* JADX INFO: renamed from: c */
    public static int m24824c(int i10) {
        return (-(i10 & 1)) ^ (i10 >>> 1);
    }

    /* JADX INFO: renamed from: d */
    public static long m24825d(long j10) {
        return (-(j10 & 1)) ^ (j10 >>> 1);
    }

    /* JADX INFO: renamed from: g */
    public static AbstractC5778f m24826g(InputStream inputStream) {
        return m24827h(inputStream, 4096);
    }

    /* JADX INFO: renamed from: h */
    public static AbstractC5778f m24827h(InputStream inputStream, int i10) {
        if (i10 > 0) {
            return inputStream == null ? m24828i(AbstractC5789q.f22391d) : new c(inputStream, i10);
        }
        throw new IllegalArgumentException("bufferSize must be > 0");
    }

    /* JADX INFO: renamed from: i */
    public static AbstractC5778f m24828i(byte[] bArr) {
        return m24829j(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: j */
    public static AbstractC5778f m24829j(byte[] bArr, int i10, int i11) {
        return m24830k(bArr, i10, i11, false);
    }

    /* JADX INFO: renamed from: k */
    static AbstractC5778f m24830k(byte[] bArr, int i10, int i11, boolean z10) {
        b bVar = new b(bArr, i10, i11, z10);
        try {
            bVar.mo24843m(i11);
            return bVar;
        } catch (C5790r e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    /* JADX INFO: renamed from: A */
    public abstract String mo24831A();

    /* JADX INFO: renamed from: B */
    public abstract String mo24832B();

    /* JADX INFO: renamed from: C */
    public abstract int mo24833C();

    /* JADX INFO: renamed from: D */
    public abstract int mo24834D();

    /* JADX INFO: renamed from: E */
    public abstract long mo24835E();

    /* JADX INFO: renamed from: F */
    public abstract boolean mo24836F(int i10);

    /* JADX INFO: renamed from: G */
    public void m24837G() throws C5790r {
        boolean zMo24836F;
        do {
            int iMo24833C = mo24833C();
            if (iMo24833C == 0) {
                return;
            }
            m24839b();
            this.f22337a++;
            zMo24836F = mo24836F(iMo24833C);
            this.f22337a--;
        } while (zMo24836F);
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo24838a(int i10);

    /* JADX INFO: renamed from: b */
    public void m24839b() throws C5790r {
        if (this.f22337a >= this.f22338b) {
            throw C5790r.m24971i();
        }
    }

    /* JADX INFO: renamed from: e */
    public abstract int mo24840e();

    /* JADX INFO: renamed from: f */
    public abstract boolean mo24841f();

    /* JADX INFO: renamed from: l */
    public abstract void mo24842l(int i10);

    /* JADX INFO: renamed from: m */
    public abstract int mo24843m(int i10);

    /* JADX INFO: renamed from: n */
    public abstract boolean mo24844n();

    /* JADX INFO: renamed from: o */
    public abstract AbstractC5776e mo24845o();

    /* JADX INFO: renamed from: p */
    public abstract double mo24846p();

    /* JADX INFO: renamed from: q */
    public abstract int mo24847q();

    /* JADX INFO: renamed from: r */
    public abstract int mo24848r();

    /* JADX INFO: renamed from: s */
    public abstract long mo24849s();

    /* JADX INFO: renamed from: t */
    public abstract float mo24850t();

    /* JADX INFO: renamed from: u */
    public abstract int mo24851u();

    /* JADX INFO: renamed from: v */
    public abstract long mo24852v();

    /* JADX INFO: renamed from: w */
    public abstract int mo24853w();

    /* JADX INFO: renamed from: x */
    public abstract long mo24854x();

    /* JADX INFO: renamed from: y */
    public abstract int mo24855y();

    /* JADX INFO: renamed from: z */
    public abstract long mo24856z();

    private AbstractC5778f() {
        this.f22338b = f22336f;
        this.f22339c = Api.BaseClientBuilder.API_PRIORITY_OTHER;
        this.f22341e = false;
    }
}
