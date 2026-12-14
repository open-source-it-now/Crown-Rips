package androidx.datastore.preferences.protobuf;

import com.google.android.gms.common.api.Api;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3616g {

    /* JADX INFO: renamed from: f */
    private static volatile int f14170f = 100;

    /* JADX INFO: renamed from: a */
    int f14171a;

    /* JADX INFO: renamed from: b */
    int f14172b;

    /* JADX INFO: renamed from: c */
    int f14173c;

    /* JADX INFO: renamed from: d */
    C3618h f14174d;

    /* JADX INFO: renamed from: e */
    private boolean f14175e;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.g$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class b extends AbstractC3616g {

        /* JADX INFO: renamed from: g */
        private final byte[] f14176g;

        /* JADX INFO: renamed from: h */
        private final boolean f14177h;

        /* JADX INFO: renamed from: i */
        private int f14178i;

        /* JADX INFO: renamed from: j */
        private int f14179j;

        /* JADX INFO: renamed from: k */
        private int f14180k;

        /* JADX INFO: renamed from: l */
        private int f14181l;

        /* JADX INFO: renamed from: m */
        private int f14182m;

        /* JADX INFO: renamed from: n */
        private boolean f14183n;

        /* JADX INFO: renamed from: o */
        private int f14184o;

        /* JADX INFO: renamed from: O */
        private void m15159O() {
            int i10 = this.f14178i + this.f14179j;
            this.f14178i = i10;
            int i11 = i10 - this.f14181l;
            int i12 = this.f14184o;
            if (i11 <= i12) {
                this.f14179j = 0;
                return;
            }
            int i13 = i11 - i12;
            this.f14179j = i13;
            this.f14178i = i10 - i13;
        }

        /* JADX INFO: renamed from: Q */
        private void m15160Q() throws C3637v {
            if (this.f14178i - this.f14180k >= 10) {
                m15161R();
            } else {
                m15162S();
            }
        }

        /* JADX INFO: renamed from: R */
        private void m15161R() throws C3637v {
            for (int i10 = 0; i10 < 10; i10++) {
                byte[] bArr = this.f14176g;
                int i11 = this.f14180k;
                this.f14180k = i11 + 1;
                if (bArr[i11] >= 0) {
                    return;
                }
            }
            throw C3637v.m15592f();
        }

        /* JADX INFO: renamed from: S */
        private void m15162S() throws C3637v {
            for (int i10 = 0; i10 < 10; i10++) {
                if (m15163H() >= 0) {
                    return;
                }
            }
            throw C3637v.m15592f();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3616g
        /* JADX INFO: renamed from: A */
        public String mo15133A() throws C3637v {
            int iM15167L = m15167L();
            if (iM15167L > 0) {
                int i10 = this.f14178i;
                int i11 = this.f14180k;
                if (iM15167L <= i10 - i11) {
                    String str = new String(this.f14176g, i11, iM15167L, AbstractC3636u.f14373b);
                    this.f14180k += iM15167L;
                    return str;
                }
            }
            if (iM15167L == 0) {
                return "";
            }
            if (iM15167L < 0) {
                throw C3637v.m15593g();
            }
            throw C3637v.m15597m();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3616g
        /* JADX INFO: renamed from: B */
        public String mo15134B() throws C3637v {
            int iM15167L = m15167L();
            if (iM15167L > 0) {
                int i10 = this.f14178i;
                int i11 = this.f14180k;
                if (iM15167L <= i10 - i11) {
                    String strM15467a = AbstractC3623j0.m15467a(this.f14176g, i11, iM15167L);
                    this.f14180k += iM15167L;
                    return strM15467a;
                }
            }
            if (iM15167L == 0) {
                return "";
            }
            if (iM15167L <= 0) {
                throw C3637v.m15593g();
            }
            throw C3637v.m15597m();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3616g
        /* JADX INFO: renamed from: C */
        public int mo15135C() throws C3637v {
            if (mo15143f()) {
                this.f14182m = 0;
                return 0;
            }
            int iM15167L = m15167L();
            this.f14182m = iM15167L;
            if (AbstractC3625k0.m15492a(iM15167L) != 0) {
                return this.f14182m;
            }
            throw C3637v.m15589c();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3616g
        /* JADX INFO: renamed from: D */
        public int mo15136D() {
            return m15167L();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3616g
        /* JADX INFO: renamed from: E */
        public long mo15137E() {
            return m15168M();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3616g
        /* JADX INFO: renamed from: F */
        public boolean mo15138F(int i10) throws C3637v {
            int iM15493b = AbstractC3625k0.m15493b(i10);
            if (iM15493b == 0) {
                m15160Q();
                return true;
            }
            if (iM15493b == 1) {
                m15170P(8);
                return true;
            }
            if (iM15493b == 2) {
                m15170P(m15167L());
                return true;
            }
            if (iM15493b == 3) {
                m15139G();
                mo15140a(AbstractC3625k0.m15494c(AbstractC3625k0.m15492a(i10), 4));
                return true;
            }
            if (iM15493b == 4) {
                return false;
            }
            if (iM15493b != 5) {
                throw C3637v.m15591e();
            }
            m15170P(4);
            return true;
        }

        /* JADX INFO: renamed from: H */
        public byte m15163H() throws C3637v {
            int i10 = this.f14180k;
            if (i10 == this.f14178i) {
                throw C3637v.m15597m();
            }
            byte[] bArr = this.f14176g;
            this.f14180k = i10 + 1;
            return bArr[i10];
        }

        /* JADX INFO: renamed from: I */
        public byte[] m15164I(int i10) throws C3637v {
            if (i10 > 0) {
                int i11 = this.f14178i;
                int i12 = this.f14180k;
                if (i10 <= i11 - i12) {
                    int i13 = i10 + i12;
                    this.f14180k = i13;
                    return Arrays.copyOfRange(this.f14176g, i12, i13);
                }
            }
            if (i10 > 0) {
                throw C3637v.m15597m();
            }
            if (i10 == 0) {
                return AbstractC3636u.f14375d;
            }
            throw C3637v.m15593g();
        }

        /* JADX INFO: renamed from: J */
        public int m15165J() throws C3637v {
            int i10 = this.f14180k;
            if (this.f14178i - i10 < 4) {
                throw C3637v.m15597m();
            }
            byte[] bArr = this.f14176g;
            this.f14180k = i10 + 4;
            return (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16) | ((bArr[i10 + 3] & 255) << 24);
        }

        /* JADX INFO: renamed from: K */
        public long m15166K() throws C3637v {
            int i10 = this.f14180k;
            if (this.f14178i - i10 < 8) {
                throw C3637v.m15597m();
            }
            byte[] bArr = this.f14176g;
            this.f14180k = i10 + 8;
            return ((((long) bArr[i10 + 7]) & 255) << 56) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48);
        }

        /* JADX INFO: renamed from: L */
        public int m15167L() {
            int i10;
            int i11 = this.f14180k;
            int i12 = this.f14178i;
            if (i12 != i11) {
                byte[] bArr = this.f14176g;
                int i13 = i11 + 1;
                byte b10 = bArr[i11];
                if (b10 >= 0) {
                    this.f14180k = i13;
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
                    this.f14180k = i14;
                    return i10;
                }
            }
            return (int) m15169N();
        }

        /* JADX INFO: renamed from: M */
        public long m15168M() {
            long j10;
            long j11;
            long j12;
            int i10 = this.f14180k;
            int i11 = this.f14178i;
            if (i11 != i10) {
                byte[] bArr = this.f14176g;
                int i12 = i10 + 1;
                byte b10 = bArr[i10];
                if (b10 >= 0) {
                    this.f14180k = i12;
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
                    this.f14180k = i13;
                    return j10;
                }
            }
            return m15169N();
        }

        /* JADX INFO: renamed from: N */
        long m15169N() throws C3637v {
            long j10 = 0;
            for (int i10 = 0; i10 < 64; i10 += 7) {
                byte bM15163H = m15163H();
                j10 |= ((long) (bM15163H & 127)) << i10;
                if ((bM15163H & 128) == 0) {
                    return j10;
                }
            }
            throw C3637v.m15592f();
        }

        /* JADX INFO: renamed from: P */
        public void m15170P(int i10) throws C3637v {
            if (i10 >= 0) {
                int i11 = this.f14178i;
                int i12 = this.f14180k;
                if (i10 <= i11 - i12) {
                    this.f14180k = i12 + i10;
                    return;
                }
            }
            if (i10 >= 0) {
                throw C3637v.m15597m();
            }
            throw C3637v.m15593g();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3616g
        /* JADX INFO: renamed from: a */
        public void mo15140a(int i10) throws C3637v {
            if (this.f14182m != i10) {
                throw C3637v.m15588b();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3616g
        /* JADX INFO: renamed from: e */
        public int mo15142e() {
            return this.f14180k - this.f14181l;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3616g
        /* JADX INFO: renamed from: f */
        public boolean mo15143f() {
            return this.f14180k == this.f14178i;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3616g
        /* JADX INFO: renamed from: l */
        public void mo15144l(int i10) {
            this.f14184o = i10;
            m15159O();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3616g
        /* JADX INFO: renamed from: m */
        public int mo15145m(int i10) throws C3637v {
            if (i10 < 0) {
                throw C3637v.m15593g();
            }
            int iMo15142e = i10 + mo15142e();
            if (iMo15142e < 0) {
                throw C3637v.m15594h();
            }
            int i11 = this.f14184o;
            if (iMo15142e > i11) {
                throw C3637v.m15597m();
            }
            this.f14184o = iMo15142e;
            m15159O();
            return i11;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3616g
        /* JADX INFO: renamed from: n */
        public boolean mo15146n() {
            return m15168M() != 0;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3616g
        /* JADX INFO: renamed from: o */
        public AbstractC3614f mo15147o() {
            int iM15167L = m15167L();
            if (iM15167L > 0) {
                int i10 = this.f14178i;
                int i11 = this.f14180k;
                if (iM15167L <= i10 - i11) {
                    AbstractC3614f abstractC3614fM15090y = (this.f14177h && this.f14183n) ? AbstractC3614f.m15090y(this.f14176g, i11, iM15167L) : AbstractC3614f.m15085g(this.f14176g, i11, iM15167L);
                    this.f14180k += iM15167L;
                    return abstractC3614fM15090y;
                }
            }
            return iM15167L == 0 ? AbstractC3614f.f14159b : AbstractC3614f.m15089x(m15164I(iM15167L));
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3616g
        /* JADX INFO: renamed from: p */
        public double mo15148p() {
            return Double.longBitsToDouble(m15166K());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3616g
        /* JADX INFO: renamed from: q */
        public int mo15149q() {
            return m15167L();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3616g
        /* JADX INFO: renamed from: r */
        public int mo15150r() {
            return m15165J();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3616g
        /* JADX INFO: renamed from: s */
        public long mo15151s() {
            return m15166K();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3616g
        /* JADX INFO: renamed from: t */
        public float mo15152t() {
            return Float.intBitsToFloat(m15165J());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3616g
        /* JADX INFO: renamed from: u */
        public int mo15153u() {
            return m15167L();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3616g
        /* JADX INFO: renamed from: v */
        public long mo15154v() {
            return m15168M();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3616g
        /* JADX INFO: renamed from: w */
        public int mo15155w() {
            return m15165J();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3616g
        /* JADX INFO: renamed from: x */
        public long mo15156x() {
            return m15166K();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3616g
        /* JADX INFO: renamed from: y */
        public int mo15157y() {
            return AbstractC3616g.m15126c(m15167L());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3616g
        /* JADX INFO: renamed from: z */
        public long mo15158z() {
            return AbstractC3616g.m15127d(m15168M());
        }

        private b(byte[] bArr, int i10, int i11, boolean z10) {
            super();
            this.f14184o = Api.BaseClientBuilder.API_PRIORITY_OTHER;
            this.f14176g = bArr;
            this.f14178i = i11 + i10;
            this.f14180k = i10;
            this.f14181l = i10;
            this.f14177h = z10;
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.g$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class c extends AbstractC3616g {

        /* JADX INFO: renamed from: g */
        private final InputStream f14185g;

        /* JADX INFO: renamed from: h */
        private final byte[] f14186h;

        /* JADX INFO: renamed from: i */
        private int f14187i;

        /* JADX INFO: renamed from: j */
        private int f14188j;

        /* JADX INFO: renamed from: k */
        private int f14189k;

        /* JADX INFO: renamed from: l */
        private int f14190l;

        /* JADX INFO: renamed from: m */
        private int f14191m;

        /* JADX INFO: renamed from: n */
        private int f14192n;

        /* JADX INFO: renamed from: H */
        private static int m15171H(InputStream inputStream) throws C3637v {
            try {
                return inputStream.available();
            } catch (C3637v e10) {
                e10.m15599j();
                throw e10;
            }
        }

        /* JADX INFO: renamed from: I */
        private static int m15172I(InputStream inputStream, byte[] bArr, int i10, int i11) throws C3637v {
            try {
                return inputStream.read(bArr, i10, i11);
            } catch (C3637v e10) {
                e10.m15599j();
                throw e10;
            }
        }

        /* JADX INFO: renamed from: J */
        private AbstractC3614f m15173J(int i10) throws IOException {
            byte[] bArrM15175M = m15175M(i10);
            if (bArrM15175M != null) {
                return AbstractC3614f.m15084f(bArrM15175M);
            }
            int i11 = this.f14189k;
            int i12 = this.f14187i;
            int length = i12 - i11;
            this.f14191m += i12;
            this.f14189k = 0;
            this.f14187i = 0;
            List<byte[]> listM15176N = m15176N(i10 - length);
            byte[] bArr = new byte[i10];
            System.arraycopy(this.f14186h, i11, bArr, 0, length);
            for (byte[] bArr2 : listM15176N) {
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return AbstractC3614f.m15089x(bArr);
        }

        /* JADX INFO: renamed from: L */
        private byte[] m15174L(int i10, boolean z10) throws IOException {
            byte[] bArrM15175M = m15175M(i10);
            if (bArrM15175M != null) {
                return z10 ? (byte[]) bArrM15175M.clone() : bArrM15175M;
            }
            int i11 = this.f14189k;
            int i12 = this.f14187i;
            int length = i12 - i11;
            this.f14191m += i12;
            this.f14189k = 0;
            this.f14187i = 0;
            List<byte[]> listM15176N = m15176N(i10 - length);
            byte[] bArr = new byte[i10];
            System.arraycopy(this.f14186h, i11, bArr, 0, length);
            for (byte[] bArr2 : listM15176N) {
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return bArr;
        }

        /* JADX INFO: renamed from: M */
        private byte[] m15175M(int i10) throws C3637v {
            if (i10 == 0) {
                return AbstractC3636u.f14375d;
            }
            if (i10 < 0) {
                throw C3637v.m15593g();
            }
            int i11 = this.f14191m;
            int i12 = this.f14189k;
            int i13 = i11 + i12 + i10;
            if (i13 - this.f14173c > 0) {
                throw C3637v.m15596l();
            }
            int i14 = this.f14192n;
            if (i13 > i14) {
                m15191W((i14 - i11) - i12);
                throw C3637v.m15597m();
            }
            int i15 = this.f14187i - i12;
            int i16 = i10 - i15;
            if (i16 >= 4096 && i16 > m15171H(this.f14185g)) {
                return null;
            }
            byte[] bArr = new byte[i10];
            System.arraycopy(this.f14186h, this.f14189k, bArr, 0, i15);
            this.f14191m += this.f14187i;
            this.f14189k = 0;
            this.f14187i = 0;
            while (i15 < i10) {
                int iM15172I = m15172I(this.f14185g, bArr, i15, i10 - i15);
                if (iM15172I == -1) {
                    throw C3637v.m15597m();
                }
                this.f14191m += iM15172I;
                i15 += iM15172I;
            }
            return bArr;
        }

        /* JADX INFO: renamed from: N */
        private List m15176N(int i10) throws IOException {
            ArrayList arrayList = new ArrayList();
            while (i10 > 0) {
                int iMin = Math.min(i10, 4096);
                byte[] bArr = new byte[iMin];
                int i11 = 0;
                while (i11 < iMin) {
                    int i12 = this.f14185g.read(bArr, i11, iMin - i11);
                    if (i12 == -1) {
                        throw C3637v.m15597m();
                    }
                    this.f14191m += i12;
                    i11 += i12;
                }
                i10 -= iMin;
                arrayList.add(bArr);
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: T */
        private void m15177T() {
            int i10 = this.f14187i + this.f14188j;
            this.f14187i = i10;
            int i11 = this.f14191m + i10;
            int i12 = this.f14192n;
            if (i11 <= i12) {
                this.f14188j = 0;
                return;
            }
            int i13 = i11 - i12;
            this.f14188j = i13;
            this.f14187i = i10 - i13;
        }

        /* JADX INFO: renamed from: U */
        private void m15178U(int i10) throws C3637v {
            if (m15184b0(i10)) {
                return;
            }
            if (i10 <= (this.f14173c - this.f14191m) - this.f14189k) {
                throw C3637v.m15597m();
            }
            throw C3637v.m15596l();
        }

        /* JADX INFO: renamed from: V */
        private static long m15179V(InputStream inputStream, long j10) throws C3637v {
            try {
                return inputStream.skip(j10);
            } catch (C3637v e10) {
                e10.m15599j();
                throw e10;
            }
        }

        /* JADX INFO: renamed from: X */
        private void m15180X(int i10) throws C3637v {
            if (i10 < 0) {
                throw C3637v.m15593g();
            }
            int i11 = this.f14191m;
            int i12 = this.f14189k;
            int i13 = i11 + i12 + i10;
            int i14 = this.f14192n;
            if (i13 > i14) {
                m15191W((i14 - i11) - i12);
                throw C3637v.m15597m();
            }
            this.f14191m = i11 + i12;
            int i15 = this.f14187i - i12;
            this.f14187i = 0;
            this.f14189k = 0;
            while (i15 < i10) {
                try {
                    long j10 = i10 - i15;
                    long jM15179V = m15179V(this.f14185g, j10);
                    if (jM15179V < 0 || jM15179V > j10) {
                        throw new IllegalStateException(this.f14185g.getClass() + "#skip returned invalid result: " + jM15179V + "\nThe InputStream implementation is buggy.");
                    }
                    if (jM15179V == 0) {
                        break;
                    } else {
                        i15 += (int) jM15179V;
                    }
                } catch (Throwable th) {
                    this.f14191m += i15;
                    m15177T();
                    throw th;
                }
            }
            this.f14191m += i15;
            m15177T();
            if (i15 >= i10) {
                return;
            }
            int i16 = this.f14187i;
            int i17 = i16 - this.f14189k;
            this.f14189k = i16;
            m15178U(1);
            while (true) {
                int i18 = i10 - i17;
                int i19 = this.f14187i;
                if (i18 <= i19) {
                    this.f14189k = i18;
                    return;
                } else {
                    i17 += i19;
                    this.f14189k = i19;
                    m15178U(1);
                }
            }
        }

        /* JADX INFO: renamed from: Y */
        private void m15181Y() throws C3637v {
            if (this.f14187i - this.f14189k >= 10) {
                m15182Z();
            } else {
                m15183a0();
            }
        }

        /* JADX INFO: renamed from: Z */
        private void m15182Z() throws C3637v {
            for (int i10 = 0; i10 < 10; i10++) {
                byte[] bArr = this.f14186h;
                int i11 = this.f14189k;
                this.f14189k = i11 + 1;
                if (bArr[i11] >= 0) {
                    return;
                }
            }
            throw C3637v.m15592f();
        }

        /* JADX INFO: renamed from: a0 */
        private void m15183a0() throws C3637v {
            for (int i10 = 0; i10 < 10; i10++) {
                if (m15185K() >= 0) {
                    return;
                }
            }
            throw C3637v.m15592f();
        }

        /* JADX INFO: renamed from: b0 */
        private boolean m15184b0(int i10) throws C3637v {
            int i11 = this.f14189k;
            int i12 = i11 + i10;
            int i13 = this.f14187i;
            if (i12 <= i13) {
                throw new IllegalStateException("refillBuffer() called when " + i10 + " bytes were already available in buffer");
            }
            int i14 = this.f14173c;
            int i15 = this.f14191m;
            if (i10 > (i14 - i15) - i11 || i15 + i11 + i10 > this.f14192n) {
                return false;
            }
            if (i11 > 0) {
                if (i13 > i11) {
                    byte[] bArr = this.f14186h;
                    System.arraycopy(bArr, i11, bArr, 0, i13 - i11);
                }
                this.f14191m += i11;
                this.f14187i -= i11;
                this.f14189k = 0;
            }
            InputStream inputStream = this.f14185g;
            byte[] bArr2 = this.f14186h;
            int i16 = this.f14187i;
            int iM15172I = m15172I(inputStream, bArr2, i16, Math.min(bArr2.length - i16, (this.f14173c - this.f14191m) - i16));
            if (iM15172I == 0 || iM15172I < -1 || iM15172I > this.f14186h.length) {
                throw new IllegalStateException(this.f14185g.getClass() + "#read(byte[]) returned invalid result: " + iM15172I + "\nThe InputStream implementation is buggy.");
            }
            if (iM15172I <= 0) {
                return false;
            }
            this.f14187i += iM15172I;
            m15177T();
            if (this.f14187i >= i10) {
                return true;
            }
            return m15184b0(i10);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3616g
        /* JADX INFO: renamed from: A */
        public String mo15133A() throws C3637v {
            int iM15188Q = m15188Q();
            if (iM15188Q > 0) {
                int i10 = this.f14187i;
                int i11 = this.f14189k;
                if (iM15188Q <= i10 - i11) {
                    String str = new String(this.f14186h, i11, iM15188Q, AbstractC3636u.f14373b);
                    this.f14189k += iM15188Q;
                    return str;
                }
            }
            if (iM15188Q == 0) {
                return "";
            }
            if (iM15188Q < 0) {
                throw C3637v.m15593g();
            }
            if (iM15188Q > this.f14187i) {
                return new String(m15174L(iM15188Q, false), AbstractC3636u.f14373b);
            }
            m15178U(iM15188Q);
            String str2 = new String(this.f14186h, this.f14189k, iM15188Q, AbstractC3636u.f14373b);
            this.f14189k += iM15188Q;
            return str2;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3616g
        /* JADX INFO: renamed from: B */
        public String mo15134B() throws IOException {
            byte[] bArrM15174L;
            int iM15188Q = m15188Q();
            int i10 = this.f14189k;
            int i11 = this.f14187i;
            if (iM15188Q <= i11 - i10 && iM15188Q > 0) {
                bArrM15174L = this.f14186h;
                this.f14189k = i10 + iM15188Q;
            } else {
                if (iM15188Q == 0) {
                    return "";
                }
                if (iM15188Q < 0) {
                    throw C3637v.m15593g();
                }
                i10 = 0;
                if (iM15188Q <= i11) {
                    m15178U(iM15188Q);
                    bArrM15174L = this.f14186h;
                    this.f14189k = iM15188Q;
                } else {
                    bArrM15174L = m15174L(iM15188Q, false);
                }
            }
            return AbstractC3623j0.m15467a(bArrM15174L, i10, iM15188Q);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3616g
        /* JADX INFO: renamed from: C */
        public int mo15135C() throws C3637v {
            if (mo15143f()) {
                this.f14190l = 0;
                return 0;
            }
            int iM15188Q = m15188Q();
            this.f14190l = iM15188Q;
            if (AbstractC3625k0.m15492a(iM15188Q) != 0) {
                return this.f14190l;
            }
            throw C3637v.m15589c();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3616g
        /* JADX INFO: renamed from: D */
        public int mo15136D() {
            return m15188Q();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3616g
        /* JADX INFO: renamed from: E */
        public long mo15137E() {
            return m15189R();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3616g
        /* JADX INFO: renamed from: F */
        public boolean mo15138F(int i10) throws C3637v {
            int iM15493b = AbstractC3625k0.m15493b(i10);
            if (iM15493b == 0) {
                m15181Y();
                return true;
            }
            if (iM15493b == 1) {
                m15191W(8);
                return true;
            }
            if (iM15493b == 2) {
                m15191W(m15188Q());
                return true;
            }
            if (iM15493b == 3) {
                m15139G();
                mo15140a(AbstractC3625k0.m15494c(AbstractC3625k0.m15492a(i10), 4));
                return true;
            }
            if (iM15493b == 4) {
                return false;
            }
            if (iM15493b != 5) {
                throw C3637v.m15591e();
            }
            m15191W(4);
            return true;
        }

        /* JADX INFO: renamed from: K */
        public byte m15185K() throws C3637v {
            if (this.f14189k == this.f14187i) {
                m15178U(1);
            }
            byte[] bArr = this.f14186h;
            int i10 = this.f14189k;
            this.f14189k = i10 + 1;
            return bArr[i10];
        }

        /* JADX INFO: renamed from: O */
        public int m15186O() throws C3637v {
            int i10 = this.f14189k;
            if (this.f14187i - i10 < 4) {
                m15178U(4);
                i10 = this.f14189k;
            }
            byte[] bArr = this.f14186h;
            this.f14189k = i10 + 4;
            return (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16) | ((bArr[i10 + 3] & 255) << 24);
        }

        /* JADX INFO: renamed from: P */
        public long m15187P() throws C3637v {
            int i10 = this.f14189k;
            if (this.f14187i - i10 < 8) {
                m15178U(8);
                i10 = this.f14189k;
            }
            byte[] bArr = this.f14186h;
            this.f14189k = i10 + 8;
            return ((((long) bArr[i10 + 7]) & 255) << 56) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48);
        }

        /* JADX INFO: renamed from: Q */
        public int m15188Q() {
            int i10;
            int i11 = this.f14189k;
            int i12 = this.f14187i;
            if (i12 != i11) {
                byte[] bArr = this.f14186h;
                int i13 = i11 + 1;
                byte b10 = bArr[i11];
                if (b10 >= 0) {
                    this.f14189k = i13;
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
                    this.f14189k = i14;
                    return i10;
                }
            }
            return (int) m15190S();
        }

        /* JADX INFO: renamed from: R */
        public long m15189R() {
            long j10;
            long j11;
            long j12;
            int i10 = this.f14189k;
            int i11 = this.f14187i;
            if (i11 != i10) {
                byte[] bArr = this.f14186h;
                int i12 = i10 + 1;
                byte b10 = bArr[i10];
                if (b10 >= 0) {
                    this.f14189k = i12;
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
                    this.f14189k = i13;
                    return j10;
                }
            }
            return m15190S();
        }

        /* JADX INFO: renamed from: S */
        long m15190S() throws C3637v {
            long j10 = 0;
            for (int i10 = 0; i10 < 64; i10 += 7) {
                byte bM15185K = m15185K();
                j10 |= ((long) (bM15185K & 127)) << i10;
                if ((bM15185K & 128) == 0) {
                    return j10;
                }
            }
            throw C3637v.m15592f();
        }

        /* JADX INFO: renamed from: W */
        public void m15191W(int i10) throws C3637v {
            int i11 = this.f14187i;
            int i12 = this.f14189k;
            if (i10 > i11 - i12 || i10 < 0) {
                m15180X(i10);
            } else {
                this.f14189k = i12 + i10;
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3616g
        /* JADX INFO: renamed from: a */
        public void mo15140a(int i10) throws C3637v {
            if (this.f14190l != i10) {
                throw C3637v.m15588b();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3616g
        /* JADX INFO: renamed from: e */
        public int mo15142e() {
            return this.f14191m + this.f14189k;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3616g
        /* JADX INFO: renamed from: f */
        public boolean mo15143f() {
            return this.f14189k == this.f14187i && !m15184b0(1);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3616g
        /* JADX INFO: renamed from: l */
        public void mo15144l(int i10) {
            this.f14192n = i10;
            m15177T();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3616g
        /* JADX INFO: renamed from: m */
        public int mo15145m(int i10) throws C3637v {
            if (i10 < 0) {
                throw C3637v.m15593g();
            }
            int i11 = i10 + this.f14191m + this.f14189k;
            if (i11 < 0) {
                throw C3637v.m15594h();
            }
            int i12 = this.f14192n;
            if (i11 > i12) {
                throw C3637v.m15597m();
            }
            this.f14192n = i11;
            m15177T();
            return i12;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3616g
        /* JADX INFO: renamed from: n */
        public boolean mo15146n() {
            return m15189R() != 0;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3616g
        /* JADX INFO: renamed from: o */
        public AbstractC3614f mo15147o() throws C3637v {
            int iM15188Q = m15188Q();
            int i10 = this.f14187i;
            int i11 = this.f14189k;
            if (iM15188Q <= i10 - i11 && iM15188Q > 0) {
                AbstractC3614f abstractC3614fM15085g = AbstractC3614f.m15085g(this.f14186h, i11, iM15188Q);
                this.f14189k += iM15188Q;
                return abstractC3614fM15085g;
            }
            if (iM15188Q == 0) {
                return AbstractC3614f.f14159b;
            }
            if (iM15188Q >= 0) {
                return m15173J(iM15188Q);
            }
            throw C3637v.m15593g();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3616g
        /* JADX INFO: renamed from: p */
        public double mo15148p() {
            return Double.longBitsToDouble(m15187P());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3616g
        /* JADX INFO: renamed from: q */
        public int mo15149q() {
            return m15188Q();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3616g
        /* JADX INFO: renamed from: r */
        public int mo15150r() {
            return m15186O();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3616g
        /* JADX INFO: renamed from: s */
        public long mo15151s() {
            return m15187P();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3616g
        /* JADX INFO: renamed from: t */
        public float mo15152t() {
            return Float.intBitsToFloat(m15186O());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3616g
        /* JADX INFO: renamed from: u */
        public int mo15153u() {
            return m15188Q();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3616g
        /* JADX INFO: renamed from: v */
        public long mo15154v() {
            return m15189R();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3616g
        /* JADX INFO: renamed from: w */
        public int mo15155w() {
            return m15186O();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3616g
        /* JADX INFO: renamed from: x */
        public long mo15156x() {
            return m15187P();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3616g
        /* JADX INFO: renamed from: y */
        public int mo15157y() {
            return AbstractC3616g.m15126c(m15188Q());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3616g
        /* JADX INFO: renamed from: z */
        public long mo15158z() {
            return AbstractC3616g.m15127d(m15189R());
        }

        private c(InputStream inputStream, int i10) {
            super();
            this.f14192n = Api.BaseClientBuilder.API_PRIORITY_OTHER;
            AbstractC3636u.m15581b(inputStream, "input");
            this.f14185g = inputStream;
            this.f14186h = new byte[i10];
            this.f14187i = 0;
            this.f14189k = 0;
            this.f14191m = 0;
        }
    }

    /* JADX INFO: renamed from: c */
    public static int m15126c(int i10) {
        return (-(i10 & 1)) ^ (i10 >>> 1);
    }

    /* JADX INFO: renamed from: d */
    public static long m15127d(long j10) {
        return (-(j10 & 1)) ^ (j10 >>> 1);
    }

    /* JADX INFO: renamed from: g */
    public static AbstractC3616g m15128g(InputStream inputStream) {
        return m15129h(inputStream, 4096);
    }

    /* JADX INFO: renamed from: h */
    public static AbstractC3616g m15129h(InputStream inputStream, int i10) {
        if (i10 > 0) {
            return inputStream == null ? m15130i(AbstractC3636u.f14375d) : new c(inputStream, i10);
        }
        throw new IllegalArgumentException("bufferSize must be > 0");
    }

    /* JADX INFO: renamed from: i */
    public static AbstractC3616g m15130i(byte[] bArr) {
        return m15131j(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: j */
    public static AbstractC3616g m15131j(byte[] bArr, int i10, int i11) {
        return m15132k(bArr, i10, i11, false);
    }

    /* JADX INFO: renamed from: k */
    static AbstractC3616g m15132k(byte[] bArr, int i10, int i11, boolean z10) {
        b bVar = new b(bArr, i10, i11, z10);
        try {
            bVar.mo15145m(i11);
            return bVar;
        } catch (C3637v e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    /* JADX INFO: renamed from: A */
    public abstract String mo15133A();

    /* JADX INFO: renamed from: B */
    public abstract String mo15134B();

    /* JADX INFO: renamed from: C */
    public abstract int mo15135C();

    /* JADX INFO: renamed from: D */
    public abstract int mo15136D();

    /* JADX INFO: renamed from: E */
    public abstract long mo15137E();

    /* JADX INFO: renamed from: F */
    public abstract boolean mo15138F(int i10);

    /* JADX INFO: renamed from: G */
    public void m15139G() throws C3637v {
        boolean zMo15138F;
        do {
            int iMo15135C = mo15135C();
            if (iMo15135C == 0) {
                return;
            }
            m15141b();
            this.f14171a++;
            zMo15138F = mo15138F(iMo15135C);
            this.f14171a--;
        } while (zMo15138F);
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo15140a(int i10);

    /* JADX INFO: renamed from: b */
    public void m15141b() throws C3637v {
        if (this.f14171a >= this.f14172b) {
            throw C3637v.m15595i();
        }
    }

    /* JADX INFO: renamed from: e */
    public abstract int mo15142e();

    /* JADX INFO: renamed from: f */
    public abstract boolean mo15143f();

    /* JADX INFO: renamed from: l */
    public abstract void mo15144l(int i10);

    /* JADX INFO: renamed from: m */
    public abstract int mo15145m(int i10);

    /* JADX INFO: renamed from: n */
    public abstract boolean mo15146n();

    /* JADX INFO: renamed from: o */
    public abstract AbstractC3614f mo15147o();

    /* JADX INFO: renamed from: p */
    public abstract double mo15148p();

    /* JADX INFO: renamed from: q */
    public abstract int mo15149q();

    /* JADX INFO: renamed from: r */
    public abstract int mo15150r();

    /* JADX INFO: renamed from: s */
    public abstract long mo15151s();

    /* JADX INFO: renamed from: t */
    public abstract float mo15152t();

    /* JADX INFO: renamed from: u */
    public abstract int mo15153u();

    /* JADX INFO: renamed from: v */
    public abstract long mo15154v();

    /* JADX INFO: renamed from: w */
    public abstract int mo15155w();

    /* JADX INFO: renamed from: x */
    public abstract long mo15156x();

    /* JADX INFO: renamed from: y */
    public abstract int mo15157y();

    /* JADX INFO: renamed from: z */
    public abstract long mo15158z();

    private AbstractC3616g() {
        this.f14172b = f14170f;
        this.f14173c = Api.BaseClientBuilder.API_PRIORITY_OTHER;
        this.f14175e = false;
    }
}
