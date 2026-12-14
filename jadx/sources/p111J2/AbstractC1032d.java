package p111J2;

import android.graphics.Bitmap;
import p146M1.AbstractC1460a;

/* JADX INFO: renamed from: J2.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1032d {
    /* JADX INFO: renamed from: a */
    public AbstractC1460a m3998a(int i10, int i11) {
        return m3999b(i10, i11, Bitmap.Config.ARGB_8888);
    }

    /* JADX INFO: renamed from: b */
    public AbstractC1460a m3999b(int i10, int i11, Bitmap.Config config) {
        return m4000c(i10, i11, config, null);
    }

    /* JADX INFO: renamed from: c */
    public AbstractC1460a m4000c(int i10, int i11, Bitmap.Config config, Object obj) {
        return mo3993d(i10, i11, config);
    }

    /* JADX INFO: renamed from: d */
    public abstract AbstractC1460a mo3993d(int i10, int i11, Bitmap.Config config);
}
