package androidx.collection;

import java.util.ConcurrentModificationException;
import kotlin.jvm.internal.Intrinsics;
import p515q.AbstractC8655a;

/* JADX INFO: renamed from: androidx.collection.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3490d {
    /* JADX INFO: renamed from: a */
    public static final void m14137a(C3488b c3488b, int i10) {
        Intrinsics.checkNotNullParameter(c3488b, "<this>");
        c3488b.m14133l(new int[i10]);
        c3488b.m14132k(new Object[i10]);
    }

    /* JADX INFO: renamed from: b */
    public static final int m14138b(C3488b c3488b, int i10) {
        Intrinsics.checkNotNullParameter(c3488b, "<this>");
        try {
            return AbstractC8655a.m37218a(c3488b.m14128e(), c3488b.m14130g(), i10);
        } catch (IndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    /* JADX INFO: renamed from: c */
    public static final int m14139c(C3488b c3488b, Object obj, int i10) {
        Intrinsics.checkNotNullParameter(c3488b, "<this>");
        int iM14130g = c3488b.m14130g();
        if (iM14130g == 0) {
            return -1;
        }
        int iM14138b = m14138b(c3488b, i10);
        if (iM14138b < 0 || Intrinsics.m34617b(obj, c3488b.m14127d()[iM14138b])) {
            return iM14138b;
        }
        int i11 = iM14138b + 1;
        while (i11 < iM14130g && c3488b.m14128e()[i11] == i10) {
            if (Intrinsics.m34617b(obj, c3488b.m14127d()[i11])) {
                return i11;
            }
            i11++;
        }
        for (int i12 = iM14138b - 1; i12 >= 0 && c3488b.m14128e()[i12] == i10; i12--) {
            if (Intrinsics.m34617b(obj, c3488b.m14127d()[i12])) {
                return i12;
            }
        }
        return ~i11;
    }

    /* JADX INFO: renamed from: d */
    public static final int m14140d(C3488b c3488b) {
        Intrinsics.checkNotNullParameter(c3488b, "<this>");
        return m14139c(c3488b, null, 0);
    }
}
