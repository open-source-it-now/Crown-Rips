package androidx.collection;

import kotlin.collections.AbstractC7967j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p462l8.C8217v;

/* JADX INFO: renamed from: androidx.collection.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C3498l extends AbstractC3492f {

    /* JADX INFO: renamed from: f */
    private int f13028f;

    public /* synthetic */ C3498l(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 6 : i10);
    }

    /* JADX INFO: renamed from: f */
    private final void m14164f() {
        if (this.f13015d <= 8 || Long.compareUnsigned(C8217v.m35261b(C8217v.m35261b(this.f13016e) * 32), C8217v.m35261b(C8217v.m35261b(this.f13015d) * 25)) > 0) {
            m14171p(AbstractC3502p.m14188b(this.f13015d));
        } else {
            m14170n();
        }
    }

    /* JADX INFO: renamed from: h */
    private final int m14165h(int i10) {
        int iHashCode = Integer.hashCode(i10) * (-862048943);
        int i11 = iHashCode ^ (iHashCode << 16);
        int i12 = i11 >>> 7;
        int i13 = i11 & 127;
        int i14 = this.f13015d;
        int i15 = i12 & i14;
        int i16 = 0;
        while (true) {
            long[] jArr = this.f13012a;
            int i17 = i15 >> 3;
            int i18 = (i15 & 7) << 3;
            int i19 = 1;
            long j10 = ((jArr[i17 + 1] << (64 - i18)) & ((-i18) >> 63)) | (jArr[i17] >>> i18);
            long j11 = i13;
            int i20 = i16;
            long j12 = j10 ^ (j11 * 72340172838076673L);
            long j13 = (~j12) & (j12 - 72340172838076673L) & (-9187201950435737472L);
            while (j13 != 0) {
                int iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j13) >> 3) + i15) & i14;
                int i21 = i19;
                if (this.f13013b[iNumberOfTrailingZeros] == i10) {
                    return iNumberOfTrailingZeros;
                }
                j13 &= j13 - 1;
                i19 = i21;
            }
            int i22 = i19;
            if ((((~j10) << 6) & j10 & (-9187201950435737472L)) != 0) {
                int iM14166i = m14166i(i12);
                if (this.f13028f == 0 && ((this.f13012a[iM14166i >> 3] >> ((iM14166i & 7) << 3)) & 255) != 254) {
                    m14164f();
                    iM14166i = m14166i(i12);
                }
                this.f13016e++;
                int i23 = this.f13028f;
                long[] jArr2 = this.f13012a;
                int i24 = iM14166i >> 3;
                long j14 = jArr2[i24];
                int i25 = (iM14166i & 7) << 3;
                this.f13028f = i23 - (((j14 >> i25) & 255) == 128 ? i22 : 0);
                jArr2[i24] = (j14 & (~(255 << i25))) | (j11 << i25);
                int i26 = this.f13015d;
                int i27 = ((iM14166i - 7) & i26) + (i26 & 7);
                int i28 = i27 >> 3;
                int i29 = (i27 & 7) << 3;
                jArr2[i28] = ((~(255 << i29)) & jArr2[i28]) | (j11 << i29);
                return iM14166i;
            }
            i16 = i20 + 8;
            i15 = (i15 + i16) & i14;
        }
    }

    /* JADX INFO: renamed from: i */
    private final int m14166i(int i10) {
        int i11 = this.f13015d;
        int i12 = i10 & i11;
        int i13 = 0;
        while (true) {
            long[] jArr = this.f13012a;
            int i14 = i12 >> 3;
            int i15 = (i12 & 7) << 3;
            long j10 = ((jArr[i14 + 1] << (64 - i15)) & ((-i15) >> 63)) | (jArr[i14] >>> i15);
            long j11 = j10 & ((~j10) << 7) & (-9187201950435737472L);
            if (j11 != 0) {
                return (i12 + (Long.numberOfTrailingZeros(j11) >> 3)) & i11;
            }
            i13 += 8;
            i12 = (i12 + i13) & i11;
        }
    }

    /* JADX INFO: renamed from: j */
    private final void m14167j() {
        this.f13028f = AbstractC3502p.m14187a(m14143c()) - this.f13016e;
    }

    /* JADX INFO: renamed from: k */
    private final void m14168k(int i10) {
        long[] jArr;
        if (i10 == 0) {
            jArr = AbstractC3502p.f13036a;
        } else {
            long[] jArr2 = new long[((i10 + 15) & (-8)) >> 3];
            AbstractC7967j.m34422r(jArr2, -9187201950435737472L, 0, 0, 6, null);
            jArr = jArr2;
        }
        this.f13012a = jArr;
        int i11 = i10 >> 3;
        long j10 = 255 << ((i10 & 7) << 3);
        jArr[i11] = (jArr[i11] & (~j10)) | j10;
        m14167j();
    }

    /* JADX INFO: renamed from: l */
    private final void m14169l(int i10) {
        int iMax = i10 > 0 ? Math.max(7, AbstractC3502p.m14189c(i10)) : 0;
        this.f13015d = iMax;
        m14168k(iMax);
        this.f13013b = new int[iMax];
        this.f13014c = new Object[iMax];
    }

    /* JADX INFO: renamed from: n */
    private final void m14170n() {
        long[] jArr = this.f13012a;
        int i10 = this.f13015d;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            int i13 = i12 >> 3;
            int i14 = (i12 & 7) << 3;
            if (((jArr[i13] >> i14) & 255) == 254) {
                long[] jArr2 = this.f13012a;
                jArr2[i13] = (128 << i14) | (jArr2[i13] & (~(255 << i14)));
                int i15 = this.f13015d;
                int i16 = ((i12 - 7) & i15) + (i15 & 7);
                int i17 = i16 >> 3;
                int i18 = (i16 & 7) << 3;
                jArr2[i17] = ((~(255 << i18)) & jArr2[i17]) | (128 << i18);
                i11++;
            }
        }
        this.f13028f += i11;
    }

    /* JADX INFO: renamed from: p */
    private final void m14171p(int i10) {
        C3498l c3498l = this;
        long[] jArr = c3498l.f13012a;
        int[] iArr = c3498l.f13013b;
        Object[] objArr = c3498l.f13014c;
        int i11 = c3498l.f13015d;
        m14169l(i10);
        int[] iArr2 = c3498l.f13013b;
        Object[] objArr2 = c3498l.f13014c;
        int i12 = 0;
        while (i12 < i11) {
            if (((jArr[i12 >> 3] >> ((i12 & 7) << 3)) & 255) < 128) {
                int i13 = iArr[i12];
                int iHashCode = Integer.hashCode(i13) * (-862048943);
                int i14 = iHashCode ^ (iHashCode << 16);
                int iM14166i = c3498l.m14166i(i14 >>> 7);
                long j10 = i14 & 127;
                long[] jArr2 = c3498l.f13012a;
                int i15 = iM14166i >> 3;
                int i16 = (iM14166i & 7) << 3;
                jArr2[i15] = (jArr2[i15] & (~(255 << i16))) | (j10 << i16);
                int i17 = c3498l.f13015d;
                int i18 = ((iM14166i - 7) & i17) + (i17 & 7);
                int i19 = i18 >> 3;
                int i20 = (i18 & 7) << 3;
                jArr2[i19] = ((~(255 << i20)) & jArr2[i19]) | (j10 << i20);
                iArr2[iM14166i] = i13;
                objArr2[iM14166i] = objArr[i12];
            }
            i12++;
            c3498l = this;
            jArr = jArr;
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m14172g() {
        this.f13016e = 0;
        long[] jArr = this.f13012a;
        if (jArr != AbstractC3502p.f13036a) {
            AbstractC7967j.m34422r(jArr, -9187201950435737472L, 0, 0, 6, null);
            long[] jArr2 = this.f13012a;
            int i10 = this.f13015d;
            int i11 = i10 >> 3;
            long j10 = 255 << ((i10 & 7) << 3);
            jArr2[i11] = (jArr2[i11] & (~j10)) | j10;
        }
        AbstractC7967j.m34420p(this.f13014c, null, 0, this.f13015d);
        m14167j();
    }

    /* JADX INFO: renamed from: m */
    public final Object m14173m(int i10) {
        int iNumberOfTrailingZeros;
        int iHashCode = Integer.hashCode(i10) * (-862048943);
        int i11 = iHashCode ^ (iHashCode << 16);
        int i12 = i11 & 127;
        int i13 = this.f13015d;
        int i14 = (i11 >>> 7) & i13;
        int i15 = 0;
        loop0: while (true) {
            long[] jArr = this.f13012a;
            int i16 = i14 >> 3;
            int i17 = (i14 & 7) << 3;
            long j10 = ((jArr[i16 + 1] << (64 - i17)) & ((-i17) >> 63)) | (jArr[i16] >>> i17);
            long j11 = (((long) i12) * 72340172838076673L) ^ j10;
            for (long j12 = (~j11) & (j11 - 72340172838076673L) & (-9187201950435737472L); j12 != 0; j12 &= j12 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j12) >> 3) + i14) & i13;
                if (this.f13013b[iNumberOfTrailingZeros] == i10) {
                    break loop0;
                }
            }
            if ((j10 & ((~j10) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i15 += 8;
            i14 = (i14 + i15) & i13;
        }
        if (iNumberOfTrailingZeros >= 0) {
            return m14174o(iNumberOfTrailingZeros);
        }
        return null;
    }

    /* JADX INFO: renamed from: o */
    public final Object m14174o(int i10) {
        this.f13016e--;
        long[] jArr = this.f13012a;
        int i11 = i10 >> 3;
        int i12 = (i10 & 7) << 3;
        jArr[i11] = (jArr[i11] & (~(255 << i12))) | (254 << i12);
        int i13 = this.f13015d;
        int i14 = ((i10 - 7) & i13) + (i13 & 7);
        int i15 = i14 >> 3;
        int i16 = (i14 & 7) << 3;
        jArr[i15] = (jArr[i15] & (~(255 << i16))) | (254 << i16);
        Object[] objArr = this.f13014c;
        Object obj = objArr[i10];
        objArr[i10] = null;
        return obj;
    }

    /* JADX INFO: renamed from: q */
    public final void m14175q(int i10, Object obj) {
        int iM14165h = m14165h(i10);
        this.f13013b[iM14165h] = i10;
        this.f13014c[iM14165h] = obj;
    }

    public C3498l(int i10) {
        super(null);
        if (i10 < 0) {
            throw new IllegalArgumentException("Capacity must be a positive value.");
        }
        m14169l(AbstractC3502p.m14190d(i10));
    }
}
