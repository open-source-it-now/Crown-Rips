package androidx.core.app;

import android.app.RemoteInput;

/* JADX INFO: renamed from: androidx.core.app.s */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3555s {

    /* JADX INFO: renamed from: androidx.core.app.s$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a {
        /* JADX INFO: renamed from: a */
        public static RemoteInput m14614a(AbstractC3555s abstractC3555s) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: a */
    static RemoteInput m14612a(AbstractC3555s abstractC3555s) {
        return a.m14614a(abstractC3555s);
    }

    /* JADX INFO: renamed from: b */
    static RemoteInput[] m14613b(AbstractC3555s[] abstractC3555sArr) {
        if (abstractC3555sArr == null) {
            return null;
        }
        RemoteInput[] remoteInputArr = new RemoteInput[abstractC3555sArr.length];
        for (int i10 = 0; i10 < abstractC3555sArr.length; i10++) {
            AbstractC3555s abstractC3555s = abstractC3555sArr[i10];
            remoteInputArr[i10] = m14612a(null);
        }
        return remoteInputArr;
    }
}
