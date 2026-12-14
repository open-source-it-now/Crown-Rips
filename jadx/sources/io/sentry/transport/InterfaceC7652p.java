package io.sentry.transport;

import io.sentry.C6950H;
import io.sentry.C7580q2;
import java.io.Closeable;

/* JADX INFO: renamed from: io.sentry.transport.p */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC7652p extends Closeable {
    /* JADX INFO: renamed from: a */
    void mo33277a(boolean z10);

    /* JADX INFO: renamed from: b */
    void mo33278b(long j10);

    /* JADX INFO: renamed from: d */
    C7662z mo33279d();

    /* JADX INFO: renamed from: e */
    default boolean mo33280e() {
        return true;
    }

    /* JADX INFO: renamed from: h0 */
    void mo33281h0(C7580q2 c7580q2, C6950H c6950h);

    /* JADX INFO: renamed from: i1 */
    default void m33304i1(C7580q2 c7580q2) {
        mo33281h0(c7580q2, new C6950H());
    }
}
