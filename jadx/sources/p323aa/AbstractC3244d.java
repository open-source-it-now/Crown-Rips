package p323aa;

import kotlin.jvm.internal.Intrinsics;
import okio.AbstractC8546e;
import okio.C8533A;
import okio.C8549h;
import okio.C8552k;

/* JADX INFO: renamed from: aa.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC3244d {
    /* JADX INFO: renamed from: a */
    public static final long m12578a(C8533A c8533a, C8552k c8552k, int i10, int i11, long j10, long j11) {
        Intrinsics.checkNotNullParameter(c8533a, "<this>");
        C8552k bytes = c8552k;
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        int i12 = i10;
        long j12 = i11;
        AbstractC8546e.m36922b(bytes.m37013x(), i12, j12);
        if (c8533a.f32248c) {
            throw new IllegalStateException("closed");
        }
        long jMax = j10;
        while (true) {
            long jM12562b = AbstractC3241a.m12562b(c8533a.f32247b, bytes, jMax, j11, i12, i11);
            if (jM12562b != -1) {
                return jM12562b;
            }
            long size = (c8533a.f32247b.size() - j12) + 1;
            if (size >= j11) {
                return -1L;
            }
            long j13 = jMax;
            if (!m12580c(c8533a.f32247b, c8552k, i10, i11, j13, j11) || c8533a.f32246a.read(c8533a.f32247b, 8192L) == -1) {
                return -1L;
            }
            jMax = Math.max(j13, size);
            bytes = c8552k;
            i12 = i10;
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ long m12579b(C8533A c8533a, C8552k c8552k, int i10, int i11, long j10, long j11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        int i13 = i10;
        if ((i12 & 4) != 0) {
            i11 = c8552k.m37013x();
        }
        return m12578a(c8533a, c8552k, i13, i11, j10, (i12 & 16) != 0 ? Long.MAX_VALUE : j11);
    }

    /* JADX INFO: renamed from: c */
    private static final boolean m12580c(C8549h c8549h, C8552k c8552k, int i10, int i11, long j10, long j11) {
        if (c8549h.size() < j11) {
            return true;
        }
        int iMax = (int) Math.max(1L, (c8549h.size() - j11) + 1);
        int iMin = ((int) Math.min(i11, (c8549h.size() - j10) + 1)) - 1;
        if (iMax > iMin) {
            return false;
        }
        int i12 = iMin;
        while (true) {
            C8549h c8549h2 = c8549h;
            C8552k c8552k2 = c8552k;
            int i13 = i10;
            if (c8549h2.m36980f1(c8549h.size() - ((long) i12), c8552k2, i13, i12)) {
                return true;
            }
            if (i12 == iMax) {
                return false;
            }
            i12--;
            c8549h = c8549h2;
            c8552k = c8552k2;
            i10 = i13;
        }
    }
}
