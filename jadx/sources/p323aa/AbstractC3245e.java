package p323aa;

import kotlin.jvm.internal.Intrinsics;
import okio.C8536D;

/* JADX INFO: renamed from: aa.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC3245e {
    /* JADX INFO: renamed from: a */
    public static final int m12581a(int[] iArr, int i10, int i11, int i12) {
        Intrinsics.checkNotNullParameter(iArr, "<this>");
        int i13 = i12 - 1;
        while (i11 <= i13) {
            int i14 = (i11 + i13) >>> 1;
            int i15 = iArr[i14];
            if (i15 < i10) {
                i11 = i14 + 1;
            } else {
                if (i15 <= i10) {
                    return i14;
                }
                i13 = i14 - 1;
            }
        }
        return (-i11) - 1;
    }

    /* JADX INFO: renamed from: b */
    public static final int m12582b(C8536D c8536d, int i10) {
        Intrinsics.checkNotNullParameter(c8536d, "<this>");
        int iM12581a = m12581a(c8536d.m36896E(), i10 + 1, 0, c8536d.m36897F().length);
        return iM12581a >= 0 ? iM12581a : ~iM12581a;
    }
}
