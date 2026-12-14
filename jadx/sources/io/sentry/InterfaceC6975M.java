package io.sentry;

import java.io.Closeable;

/* JADX INFO: renamed from: io.sentry.M */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC6975M extends Closeable {

    /* JADX INFO: renamed from: io.sentry.M$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum a {
        UNKNOWN,
        CONNECTED,
        DISCONNECTED,
        NO_PERMISSION
    }

    /* JADX INFO: renamed from: io.sentry.M$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface b {
        /* JADX INFO: renamed from: h */
        void mo30592h(a aVar);
    }

    /* JADX INFO: renamed from: O0 */
    a mo30469O0();

    /* JADX INFO: renamed from: T */
    String mo30470T();

    /* JADX INFO: renamed from: T0 */
    boolean mo30471T0(b bVar);

    /* JADX INFO: renamed from: o1 */
    void mo30472o1(b bVar);
}
