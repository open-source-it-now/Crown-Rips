package androidx.collection;

import kotlin.jvm.internal.Intrinsics;
import p515q.AbstractC8655a;

/* JADX INFO: renamed from: androidx.collection.s */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3505s {

    /* JADX INFO: renamed from: a */
    private static final Object f13045a = new Object();

    /* JADX INFO: renamed from: c */
    public static final Object m14215c(C3504r c3504r, int i10) {
        Object obj;
        Intrinsics.checkNotNullParameter(c3504r, "<this>");
        int iM37218a = AbstractC8655a.m37218a(c3504r.f13042b, c3504r.f13044d, i10);
        if (iM37218a < 0 || (obj = c3504r.f13043c[iM37218a]) == f13045a) {
            return null;
        }
        return obj;
    }

    /* JADX INFO: renamed from: d */
    public static final void m14216d(C3504r c3504r, int i10) {
        Intrinsics.checkNotNullParameter(c3504r, "<this>");
        int iM37218a = AbstractC8655a.m37218a(c3504r.f13042b, c3504r.f13044d, i10);
        if (iM37218a >= 0) {
            Object[] objArr = c3504r.f13043c;
            Object obj = objArr[iM37218a];
            Object obj2 = f13045a;
            if (obj != obj2) {
                objArr[iM37218a] = obj2;
                c3504r.f13041a = true;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final void m14217e(C3504r c3504r) {
        int i10 = c3504r.f13044d;
        int[] iArr = c3504r.f13042b;
        Object[] objArr = c3504r.f13043c;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            Object obj = objArr[i12];
            if (obj != f13045a) {
                if (i12 != i11) {
                    iArr[i11] = iArr[i12];
                    objArr[i11] = obj;
                    objArr[i12] = null;
                }
                i11++;
            }
        }
        c3504r.f13041a = false;
        c3504r.f13044d = i11;
    }
}
