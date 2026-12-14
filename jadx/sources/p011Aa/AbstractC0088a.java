package p011Aa;

import okhttp3.internal.http2.Settings;

/* JADX INFO: renamed from: Aa.a */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0088a {
    /* JADX INFO: renamed from: a */
    public static int m355a(int i10) {
        int i11 = i10 & Settings.DEFAULT_INITIAL_WINDOW_SIZE;
        int i12 = (i11 | (i11 << 8)) & 16711935;
        int i13 = (i12 | (i12 << 4)) & 252645135;
        int i14 = (i13 | (i13 << 2)) & 858993459;
        return (i14 | (i14 << 1)) & 1431655765;
    }
}
