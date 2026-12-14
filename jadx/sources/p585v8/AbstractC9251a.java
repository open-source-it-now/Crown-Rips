package p585v8;

import p012B.AbstractC0094e;
import p462l8.AbstractC8196a;

/* JADX INFO: renamed from: v8.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC9251a {
    /* JADX INFO: renamed from: a */
    public static final void m39692a(AutoCloseable autoCloseable, Throwable th) throws Exception {
        if (autoCloseable != null) {
            if (th == null) {
                AbstractC0094e.m401a(autoCloseable);
                return;
            }
            try {
                AbstractC0094e.m401a(autoCloseable);
            } catch (Throwable th2) {
                AbstractC8196a.m35223a(th, th2);
            }
        }
    }
}
