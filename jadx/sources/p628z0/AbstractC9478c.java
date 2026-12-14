package p628z0;

import android.os.Trace;

/* JADX INFO: renamed from: z0.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC9478c {
    /* JADX INFO: renamed from: a */
    public static void m40305a(String str, int i10) {
        Trace.beginAsyncSection(str, i10);
    }

    /* JADX INFO: renamed from: b */
    public static void m40306b(String str, int i10) {
        Trace.endAsyncSection(str, i10);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m40307c() {
        return Trace.isEnabled();
    }
}
