package p207R2;

import p110J1.AbstractC1026a;

/* JADX INFO: renamed from: R2.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2138h extends AbstractC2131a {
    protected void finalize() throws Throwable {
        if (isClosed()) {
            return;
        }
        AbstractC1026a.m3946H("CloseableImage", "finalize: %s %x still open.", getClass().getSimpleName(), Integer.valueOf(System.identityHashCode(this)));
        try {
            close();
        } finally {
            super.finalize();
        }
    }
}
